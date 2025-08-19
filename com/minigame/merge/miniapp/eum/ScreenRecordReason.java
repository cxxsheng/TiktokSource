package com.minigame.merge.miniapp.eum;

/* loaded from: classes30.dex */
public enum ScreenRecordReason {
    SCREEN_RECORD(0, "screen_record"),
    MESSAGE(1, "message"),
    DEFAULT(2, "default"),
    FREQUENCY(3, "frequency"),
    TIMES(4, "times"),
    NO_SETTINGS(5, "no_settings");

    public final String aliasName;
    public final int index;

    public final String getAliasName() {
        return this.aliasName;
    }

    public final int getIndex() {
        return this.index;
    }

    ScreenRecordReason(int i, String str) {
        this.index = i;
        this.aliasName = str;
    }
}
