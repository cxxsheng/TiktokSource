package com.minigame.merge.miniapp.livecast.core;

/* loaded from: classes4.dex */
public enum LiveCastStatus {
    INIT("init"),
    PREPARING("preparing"),
    CASTING("casting"),
    PAUSED("paused"),
    STOPPING("stopping"),
    STOPPED("stopped");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    LiveCastStatus(String str) {
        this.value = str;
    }
}
