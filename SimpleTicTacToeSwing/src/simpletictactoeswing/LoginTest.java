package simpletictactoeswing;

public class LoginTest {

    public static void main(String[] args) {
        PlayerService playerService = new PlayerService();

        Player player = playerService.login("student1", "12345");

        if (player != null) {
            System.out.println("Login berhasil.");
            System.out.println("ID       : " + player.getId());
            System.out.println("Username : " + player.getUsername());
            System.out.println("Wins     : " + player.getWins());
            System.out.println("Losses   : " + player.getLosses());
            System.out.println("Draws    : " + player.getDraws());
            System.out.println("Score    : " + player.getScore());
        } else {
            System.out.println("Login gagal.");
        }
    }
}