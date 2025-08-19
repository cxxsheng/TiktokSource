package com.bytedance.bdp.app.miniapp.se.subscribe.constant;

import X.C1I70;

/* loaded from: classes49.dex */
public enum SubscribeMessageConstant$ReminderType {
    UNKNOWN(0, "unknown"),
    PUSH(1, "push"),
    FEED(2, "feed"),
    MESSAGE_NOTICE(3, "message_notice");

    public static final C1I70 Companion = new C1I70();
    public final String desc;
    public final long type;

    public final String getDesc() {
        return this.desc;
    }

    public final long getType() {
        return this.type;
    }

    SubscribeMessageConstant$ReminderType(long j, String str) {
        this.type = j;
        this.desc = str;
    }
}
