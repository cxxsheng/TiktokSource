package com.bytedance.bdp.live.livecontainer.miniapp;

/* loaded from: classes36.dex */
public enum PageStatus {
    ADD("ADD"),
    START_EXPLAIN("START_EXPLAIN"),
    CANCEL_EXPLAIN("CANCEL_EXPLAIN"),
    HIDE("HIDE");

    public final String des;

    public final String getDes() {
        return this.des;
    }

    PageStatus(String str) {
        this.des = str;
    }
}
