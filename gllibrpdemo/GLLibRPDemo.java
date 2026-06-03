import javax.microedition.midlet.MIDlet;

import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

// 
// Decompiled by Procyon v0.6.0
// 

public final class GLLibRPDemo extends MIDlet
{
    public static cGame s_game;
    public static GLLibRPDemo s_instance;
    
    public GLLibRPDemo() {
        GLLibRPDemo.s_instance = this;
    }
    
    public final void startApp() {
        if (GLLibRPDemo.s_game == null) 
        {
            GLLibRPDemo.s_game = new cGame(this, Display.getDisplay(this));
            GLLibRPDemo.s_game.Init();
        }
    }
    
    public final void pauseApp() {
        GLLibRPDemo.s_game.Pause();
    }
    
    public final void destroyApp(final boolean unconditional) {
        if (GLLibRPDemo.s_game != null) {
            GLLib.s_game_state = -1;
        }
    }
}

