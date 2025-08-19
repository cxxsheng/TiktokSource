package com.bytedance.bdp.app.miniapp.se.subscribe.constant;

/* loaded from: classes13.dex */
public enum SubscribeMessageConstant$TimesType {
    ONCE(1, "once"),
    PERMANENT(2, "permanent");

    public final String desc;
    public final long type;

    public final String getDesc() {
        return this.desc;
    }

    public final long getType() {
        return this.type;
    }

    SubscribeMessageConstant$TimesType(long j, String str) {
        this.type = j;
        this.desc = str;
    }
}
