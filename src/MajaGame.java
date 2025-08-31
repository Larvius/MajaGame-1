import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import javax.swing.JPanel;
import javax.swing.Timer;

public class MajaGame extends JPanel implements ActionListener, KeyListener {

    //Random Arraylists
    final private ArrayList<Platform> platforms;
    final private ArrayList<Spike> spikes;
    final private ArrayList<SplitGround> splitGrounds;
    final private ArrayList<Trampoline> trampolines;
    //Player Stats
    final int playerWidth = 50;
    final int playerHeight = 50;
    int velocityY = 0;
    final private int playerSpeed = 5, jumpHeight = 20;
    boolean onGround = true;
    private boolean left, right, jumping;
    //Rectangles
    final private Rectangle player;
    final private Rectangle ground;
    //Other stuff
    final private Timer timer;
    final int gravity = 1;
    private int respawnX = 25;
    private int respawnY = 500;
    private int roomNumber = 11;
    //Spike Stuff
    boolean spikeFeetTouching;
    boolean spikeHorizontallyAligned;
    boolean spikeHeadTouching;
    boolean spikeAssTouching;
    //splitGround Stuff
    boolean splitGroundActive = false;
    boolean splitGroundDetected;
    //Trampoline
    boolean trampFeetTouching;
    boolean trampHorizontallyAligned;
    boolean trampHeadTouching;
    boolean trampAssTouching;
    public MajaGame() {
        platforms = new ArrayList<>();
        spikes = new ArrayList<>();
        splitGrounds = new ArrayList<>();
        trampolines = new ArrayList<>();
        //Testing platforms
        platforms.add(new Platform(100, 400, 200, 20, -1));
        platforms.add(new Platform(400, 300, 200, 20, -1));
        platforms.add(new Platform(200, 200, 200, 20, -1));
        platforms.add(new Platform(500, 100, 200, 20, -1));
        platforms.add(new Platform(300, 450, 300, 30, -2));
        //Real Platforms
        platforms.add(new Platform(200, 450, 200, 20, 3));
        platforms.add(new Platform(450, 450, 200, 20, 3));
        platforms.add(new Platform(200, 450, 200, 20, 4));
        platforms.add(new Platform(450, 450, 200, 20, 4));
        platforms.add(new Platform(275, 450, 50, 20, 5));
        platforms.add(new Platform(525, 450, 50, 20, 5));
        platforms.add(new Platform(200, 450, 50, 20, 9));
        platforms.add(new Platform(300, 350, 50, 20, 9));
        platforms.add(new Platform(400, 250, 50, 20, 9));
        platforms.add(new Platform(75, 425, 40, 20, 10));
        platforms.add(new Platform(75, 300, 40, 20, 10));
        platforms.add(new Platform(250, 200, 185, 20, 10));
        platforms.add(new Platform(315, 275, 185, 20, 10));
        platforms.add(new Platform(250, 350, 185, 20, 10));
        platforms.add(new Platform(315, 425, 185, 20, 10));





        //Spikes
        spikes.add(new Spike(350, 530, 75, 20, 2));
        spikes.add(new Spike(450,530,200, 20,4));
        spikes.add(new Spike(200,530,200, 20,4));
        spikes.add(new Spike(450,530,200, 20,5));
        spikes.add(new Spike(200,530,300, 20,5));
        spikes.add(new Spike(375,530,50, 20,8));
        spikes.add(new Spike(500,230,50, 500,9));
        spikes.add(new Spike(200,201, 50, 350,10));
        spikes.add(new Spike(500,0, 50, 475,10));
        spikes.add(new Spike(385,180, 50, 20,10));
        spikes.add(new Spike(250,530, 30, 475,10));
        spikes.add(new Spike(250,530, 30, 475,10));
        spikes.add(new Spike(350,201, 50, 350,12));
        spikes.add(new Spike(185,530, 50, 20,12));
        spikes.add(new Spike(185,200, 120, 20,13));
        spikes.add(new Spike(360,200, 120, 20,13));
        spikes.add(new Spike(535,200, 120, 20,13));



        //splitGround
        splitGrounds.add(new SplitGround(0,550, 325, 50, 6));
        splitGrounds.add(new SplitGround(425,550, 375,50, 6));
        splitGrounds.add(new SplitGround(0,550, 200, 50, 7));
        splitGrounds.add(new SplitGround(350,550, 100, 50, 7));
        splitGrounds.add(new SplitGround(600,550, 200,50, 7));
        splitGrounds.add(new SplitGround(0,550, 200, 50, 8));
        splitGrounds.add(new SplitGround(325,550, 150, 50, 8));
        splitGrounds.add(new SplitGround(625,550, 175,50, 8));
        splitGrounds.add(new SplitGround(0,550, 125,50, 9));
        splitGrounds.add(new SplitGround(715,550, 100,50, 9));
        splitGrounds.add(new SplitGround(0,550, 75,50, 14));

        //trampolines
        trampolines.add(new Trampoline(350, 530, 75, 20, 11));
        trampolines.add(new Trampoline(250, 530, 75, 20, 12));
        trampolines.add(new Trampoline(375, 530, 75, 20, 13));
        trampolines.add(new Trampoline(200, 530, 75, 20, 13));
        trampolines.add(new Trampoline(550, 530, 75, 20, 13));
        trampolines.add(new Trampoline(550, 530, 75, 20, 14));
        trampolines.add(new Trampoline(5, 530, 75, 20, 14));
        //important stuff
        player = new Rectangle(100, 550, playerWidth, playerHeight);
        ground = new Rectangle(0, 550, 800, 50);
        //Buffer
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(10, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Platform p : platforms) {
            if (roomNumber == p.roomNumber) {
                g.fillRect(p.x, p.y, p.width, p.height);
            }
        }
        g.setColor(Color.BLUE);
        for (Trampoline p : trampolines) {
            if (roomNumber == p.roomNumber) {
                g.fillRect(p.x +5, p.y, p.width - 8, p.height);
            }
        }
        g.setColor(Color.RED);
        for (Spike p : spikes) {
            if (roomNumber == p.roomNumber) {
                g.fillRect(p.x, p.y , p.width, p.height);
            }
        }
        g.fillRect(player.x, player.y, player.width, player.height);
        g.setColor(Color.GREEN);

        splitGroundActive = false;
        for(SplitGround s:splitGrounds){
            if (s.roomNumber == roomNumber){
                g.fillRect(s.x,s.y,s.width,s.height);
                splitGroundActive = true;

            }}
        if (!splitGroundActive){
        g.fillRect(ground.x, ground.y, ground.width, ground.height);}

        g.setColor(Color.BLACK);
        g.setFont(new Font("SansSerif", Font.BOLD, 30));
        if (roomNumber == 1){
        g.drawString("WELCOME TO MAJA'S BIRTHDAY PRESENT!!!", 75, getHeight()/2);}
        if (roomNumber == 2){
            g.drawString("DON'T TOUCH THE RED SPIKES!!!", 100, getHeight()/2);
        }
        if (roomNumber == 3){
            g.drawString("YOU CAN STAND ON PLATFORMS", 125, getHeight()/2);
        }
        if (roomNumber == 6){
            g.drawString("DON'T FALL INTO THE HOLES!!!", 125, getHeight()/2);
        }
        if (roomNumber == 4){
            g.drawString("Good Luck! (:", 200, getHeight()/2);
        }
        if (roomNumber == 11){
            g.drawString("YOU CAN JUMP ON TRAMPOLINES!!!", 125, getHeight()/2);}
        g.drawString("X: " + player.x, 10, 50);
        g.drawString("Ground: "+ (trampAssTouching),10,110);
        g.drawString("Ground: "+ (trampHorizontallyAligned),10,140);
        g.drawString("Y: " + player.y, 10, 80);
        g.drawString("Room: " + roomNumber, 10, 170);
        for (Trampoline s : trampolines){
            g.drawString("s.y: " + (s.y + s.height), 10, 200);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //Movement
        if (!splitGroundActive){
        if (player.y + player.height >= ground.y) {
            player.y = ground.y - player.height;
            velocityY = 0;
            onGround = true;
        }}
        if(splitGroundActive){

            for (SplitGround s : splitGrounds){
                if (s.roomNumber == roomNumber){
                if (player.y + player.height >= s.y && player.x + player.width > s.x && player.x < s.x + s.width && player.y  < s.y  ) {
                    player.y = s.y - player.height;
                    velocityY = 0;
                    onGround = true;
                }}
            }
        }


        if (left && player.x > 0 ) {
            player.x -= playerSpeed;
        }
        if (player.y >= getHeight()){
            player.x = respawnX;
            player.y = respawnY;
        }
        if (right) {
            player.x += playerSpeed;
        }

        if (jumping && onGround) {
            velocityY = -jumpHeight;
            onGround = false;
            jumping = false;
        }

        velocityY += gravity;
        player.y += velocityY;
        onGround = false;
        if (player.x > getWidth()) {
            roomNumber++;
            player.x = respawnX;
            player.y = respawnY;
        }
        //Collision checking
        for (Platform s : platforms) {
            if (roomNumber == s.roomNumber) {
                boolean fallingDown = velocityY >= 0;
                boolean feetTouching = player.y + player.height <= s.y + velocityY && player.y + player.height + velocityY >= s.y;
                boolean horizontallyAligned = player.x + player.width > s.x && player.x < s.x + s.width;
                if (fallingDown && feetTouching && horizontallyAligned) {
                    player.y = s.y - player.height;
                    velocityY = 0;
                    onGround = true;
                }
            }
        }
        for (Trampoline s : trampolines) {
            if (roomNumber == s.roomNumber) {
                trampFeetTouching = player.y + player.height <= s.y + velocityY && player.y + player.height + velocityY >= s.y;
                trampHorizontallyAligned = player.x + player.width > s.x && player.x < s.x + s.width;
                trampHeadTouching = player.y >= s.y && player.y  <= s.y;
                trampAssTouching = player.y + player.height - 10 >= s.y  && player.y + player.height - 10 <= s.y + s.height ;
                if (trampFeetTouching && trampHorizontallyAligned || trampHeadTouching && trampHorizontallyAligned || trampAssTouching && trampHorizontallyAligned ){
                    velocityY = -30;
                    onGround = false;
                    player.y -= 2;
                }
            }
        }
        for (Spike s : spikes) {
            if (roomNumber == s.roomNumber) {
                spikeFeetTouching =false;
                spikeHorizontallyAligned = false;
                spikeHeadTouching = false;
                spikeAssTouching = false;
                spikeFeetTouching = player.y + player.height <= s.y + velocityY && player.y + player.height + velocityY >= s.y;
                spikeHorizontallyAligned = player.x + player.width > s.x && player.x < s.x + s.width;
                spikeHeadTouching = player.y >= s.y && player.y  <= s.y;
                spikeAssTouching = player.y + player.height - 10 >= s.y  && player.y + player.height - 10 <= s.y + s.height ;
            }
            if (spikeFeetTouching && spikeHorizontallyAligned || spikeHeadTouching && spikeHorizontallyAligned || spikeAssTouching && spikeHorizontallyAligned ){
                player.x = respawnX;
                player.y = respawnY;
            }
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            left = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            right = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_UP) {
            jumping = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            left = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            right = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}

class Platform {

    int x, y, width, height, roomNumber;

    Platform(int x, int y, int width, int height, int roomNumber) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.roomNumber = roomNumber;
    }
}
class Trampoline {

    int x, y, width, height, roomNumber;

    Trampoline(int x, int y, int width, int height, int roomNumber) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.roomNumber = roomNumber;
    }
}


class Spike {
    int x, y, width, height, roomNumber;

    Spike(int x, int y, int width, int height, int roomNumber) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.roomNumber = roomNumber;
    }
}
class SplitGround {
    int x, y, width, height, roomNumber;

    SplitGround(int x, int y, int width, int height, int roomNumber) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.roomNumber = roomNumber;
    }
}