package com.bytedance.bdp.app.miniapp.se.subscribe.constant;

import X.C1801910wsk;

/* loaded from: classes30.dex */
public enum SubscribeMessageConstant$ReminderStatus {
    NOT_USED(0, "not_support"),
    OPEN(1, "accept"),
    CLOSE(2, "reject");

    public static final C1801910wsk Companion = new C1801910wsk();
    public final String desc;
    public final long status;

    public final String getDesc() {
        return this.desc;
    }

    public final long getStatus() {
        return this.status;
    }

    SubscribeMessageConstant$ReminderStatus(long j, String str) {
        this.status = j;
        this.desc = str;
    }
}
