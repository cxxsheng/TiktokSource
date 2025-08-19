package com.bytedance.android.livesdkapi.room.handler.toolbar;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* loaded from: classes34.dex */
public abstract class NewToolbarButtonConstants {
    public static ArrayList<NewToolbarButtonConstants> LIZLLL;
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final int getId() {
        return this.LIZ;
    }

    public static final class CommerceCart extends NewToolbarButtonConstants {
        public static final CommerceCart INSTANCE = new CommerceCart();

        public CommerceCart() {
            super(1, 0, "CommerceCart");
        }
    }

    public static final class GamePromote extends NewToolbarButtonConstants {
        public static final GamePromote LJ = new GamePromote();

        public GamePromote() {
            super(5, 0, "GamePromote");
        }
    }

    public static final class LifeGroupon extends NewToolbarButtonConstants {
        public static final LifeGroupon LJ = new LifeGroupon();

        public LifeGroupon() {
            super(7, 0, "LifeGroupon");
        }
    }

    public static final class MiniApp extends NewToolbarButtonConstants {
        public static final MiniApp LJ = new MiniApp();

        public MiniApp() {
            super(3, 0, "MiniApp");
        }
    }

    public static final class Welfare extends NewToolbarButtonConstants {
        public static final Welfare LJ = new Welfare();

        public Welfare() {
            super(4, 0, "Welfare");
        }
    }

    public static final class TicketSale extends NewToolbarButtonConstants {
        public static final TicketSale LJ = new TicketSale();

        public TicketSale() {
            super(8, 0, "TicketSale");
        }
    }

    public static final class ToolbarMultiCamera extends NewToolbarButtonConstants {
        public static final ToolbarMultiCamera INSTANCE = new ToolbarMultiCamera();

        public ToolbarMultiCamera() {
            super(42, 4, "MultiCamera");
        }
    }

    public static final class ToolbarTreasureBox extends NewToolbarButtonConstants {
        public static final ToolbarTreasureBox INSTANCE = new ToolbarTreasureBox();

        public ToolbarTreasureBox() {
            super(41, 6, "TreasureBox");
        }
    }

    public static final class ToolbarVR extends NewToolbarButtonConstants {
        public static final ToolbarVR LJ = new ToolbarVR();

        public ToolbarVR() {
            super(23, 4, "VR");
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append('(');
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public NewToolbarButtonConstants(int i, int i2, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
    }
}
