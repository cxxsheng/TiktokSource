package com.minigame.merge.miniapp.game.announcement.p018enum;

/* loaded from: classes30.dex */
public enum AncType {
    SKIP_REAL_NAME_AUTH(7),
    INTERCEPT_GLOBAL(6),
    INTERCEPT(5),
    PRIVACY_GLOBAL(4),
    NOR_GLOBAL(3),
    PRIVACY(2),
    NOR(1);

    public final int type;

    public final int getType() {
        return this.type;
    }

    AncType(int i) {
        this.type = i;
    }
}
