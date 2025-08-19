package com.tt.miniapp.jsbridge;

/* loaded from: classes4.dex */
public abstract class JscType {
    public final String name;

    public static final class Tma extends JscType {
        public static final Tma INSTANCE = new Tma();

        public Tma() {
            super("tma");
        }
    }

    public static final class Tmg extends JscType {
        public static final Tmg INSTANCE = new Tmg();

        public Tmg() {
            super("tmg");
        }
    }

    public static final class Tmi extends JscType {
        public static final Tmi INSTANCE = new Tmi();

        public Tmi() {
            super("tmi");
        }
    }

    public static final class Tmp extends JscType {
        public static final Tmp INSTANCE = new Tmp();

        public Tmp() {
            super("tmp");
        }
    }

    public JscType(String str) {
        this.name = str;
    }
}
