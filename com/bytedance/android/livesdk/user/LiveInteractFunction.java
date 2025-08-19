package com.bytedance.android.livesdk.user;

import com.bytedance.ugc.glue.monitor.UGCMonitor;

/* loaded from: classes25.dex */
public enum LiveInteractFunction {
    COMMENT(UGCMonitor.EVENT_COMMENT),
    AT("AT"),
    INTERACT("interact"),
    GIFT("gift"),
    TASK_GIFT("task_gift"),
    RECHARGE("recharge"),
    TURNTABLE("turntable"),
    LUCKYBOX("lucky_box"),
    GUARD("guard"),
    START_LIVE("start_live"),
    COMMENT_GUIDE("comment_guide"),
    RECHARGE_GUIDE("recharge_guide");

    public String func;

    public String getFunc() {
        return this.func;
    }

    LiveInteractFunction(String str) {
        this.func = str;
    }
}
