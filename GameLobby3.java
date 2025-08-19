import java.util.ArrayList;
import java.util.List;


class PlayerFactory {
    public static Player createPlayer(String type, String name, GameLobby lobby)
    {
        switch(type.toLowerCase()) {
            case "human":
              return new HumanPlayer(name, lobby);
            case "ai":
              return new AIPlayer(name, lobby);
            case "spectator":
              return new Spectator(name, lobby);
            case "admin":
              return new AdminPlayer(name, lobby);
            default:
              return new HumanPlayer(name, lobby);
        }
        
    }
}
interface Player {
    void joinGame();
    void leaveGame();
    void sendMessage(String message);
    void receiveMessage(String message);
    String getPlayerType();
    String getName();
}

abstract class AbstractPlayer implements Player {
    protected String name;
    protected GameLobby lobby;

    public AbstractPlayer(String name, GameLobby lobby) {
        this.name = name;
        this.lobby = lobby;
    }

    @Override
    public void sendMessage(String message) {
        if (!getPlayerType().equals("Spectator")) {
            System.out.println("[" + name + "] sends: \"" + message + "\"");
        }
        lobby.sendMessage(message, this);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println("[" + name + "] received: \"" + message + "\"");
    }

    @Override
    public String getName() {
        return name;
    }

    public abstract String getPlayerType();
}
class AdminPlayer extends AbstractPlayer {
    public AdminPlayer(String name, GameLobby lobby)
    {
        super(name, lobby);
    }
    
    @Override
    public void joinGame() {
        lobby.registerPlayer(this);
        System.out.println("[GameLobby] AdminPlayer " + name + " has joined the lobby.");
    }

    @Override
    public void leaveGame() {
        lobby.removePlayer(this);
        System.out.println("[GameLobby] AdminPlayer " + name + " has left the lobby.");
    }


    @Override
    public String getPlayerType() {
        return "AdminPlayer";
    }

    public void kickPlayer(String name) {
        lobby.kickPlayer(name, this);
    }
}
class HumanPlayer extends AbstractPlayer {
    public HumanPlayer(String name, GameLobby lobby) {
        super(name, lobby);
    }

    @Override
    public void joinGame() {
        lobby.registerPlayer(this);
        System.out.println("[GameLobby] HumanPlayer " + name + " has joined the lobby.");
    }

    @Override
    public void leaveGame() {
        lobby.removePlayer(this);
        System.out.println("[GameLobby] HumanPlayer " + name + " has left the lobby.");
    }

    @Override
    public String getPlayerType() {
        return "HumanPlayer";
    }
}

class AIPlayer extends AbstractPlayer {
    public AIPlayer(String name, GameLobby lobby) {
        super(name, lobby);
    }

    @Override
    public void joinGame() {
        lobby.registerPlayer(this);
        System.out.println("[GameLobby] AIPlayer " + name + " has joined the lobby.");
    }

    @Override
    public void leaveGame() {
        lobby.removePlayer(this);
        System.out.println("[GameLobby] AIPlayer " + name + " has left the lobby.");
    }

    @Override
    public String getPlayerType() {
        return "AIPlayer";
    }
}

class Spectator extends AbstractPlayer {
    public Spectator(String name, GameLobby lobby) {
        super(name, lobby);
    }

    @Override
    public void joinGame() {
        lobby.registerPlayer(this);
        System.out.println("[GameLobby] Spectator " + name + " has joined the lobby.");
    }

    @Override
    public void leaveGame() {
        lobby.removePlayer(this);
        System.out.println("[GameLobby] Spectator " + name + " has left the lobby.");
    }

    @Override
    public String getPlayerType() {
        return "Spectator";
    }
}

class GameLobby {
    private List<Player> players = new ArrayList<>();

    public void registerPlayer(Player player) {
        players.add(player);
    }

    public void removePlayer(Player player) {
        players.remove(player);
    }

    public void sendMessage(String message, Player sender) {
        if (sender.getPlayerType().equals("Spectator")) {
            System.out.println("[GameLobby] Spectators cannot send messages.");
            return;
        }
        
        System.out.println("[GameLobby] Message from " + sender.getName() + ": \"" + message + "\"");
        
        for (Player player : players) {
            if (player != sender) {
                player.receiveMessage(message);
            }
        }
    }

    public void kickPlayer(String name, AdminPlayer admin)
    {
        if (name.equals(admin.getName())) {
            System.out.println("[GameLobby] Player " + admin.getName() + " not found.");
            return;
        }

        for (Player player : players)
        {
            if (player.getName().equals(name))      
            {
                players.remove(player);
                System.out.println("[GameLobby] Admin " + admin.getName() + " kicked " + player.getPlayerType() + " " + name + " from the lobby.");
                player.leaveGame();
                return;
            }
        }
        System.out.println("[GameLobby] Player " + name + " not found.");
        }

    public void startMatch() {
        int playerCount = 0;
        StringBuilder playerList = new StringBuilder();
        
        for (Player player : players) {
            if (!player.getPlayerType().equals("Spectator") && !player.getPlayerType().equals("AdminPlayer")) {
                playerCount++;
                if (playerList.length() > 0) {
                    playerList.append(", ");
                }
                playerList.append(player.getName());
            }
        }

        if (playerCount < 2) {
            System.out.println("[GameLobby] Not enough players to start a match.");
        } else {
            System.out.println("[GameLobby] Starting game with players: " + playerList.toString());
        }
    }
}


