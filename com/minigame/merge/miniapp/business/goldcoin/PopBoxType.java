package com.minigame.merge.miniapp.business.goldcoin;

/* loaded from: classes23.dex */
public enum PopBoxType {
    NONE(0),
    CONFIRM(1),
    TOAST(2);

    public final int type;

    public final int getType() {
        return this.type;
    }

    PopBoxType(int i) {
        this.type = i;
    }
}
