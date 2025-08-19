package com.tt.miniapp.ad;

/* loaded from: classes4.dex */
public enum TimeOutType {
    TIME1(1, "timeout 1"),
    TIME2(2, "timeout 2"),
    LOADINGERROR(3, "loading error");

    public final String msg;
    public final int type;

    TimeOutType(int i, String str) {
        this.type = i;
        this.msg = str;
    }
}
