package com.bytedance.squirtle.security.logbook.collector;

/* loaded from: classes21.dex */
public enum RecentEventType {
    OnStart("S"),
    OnStop("H");

    public final String str;

    public final String getStr() {
        return this.str;
    }

    RecentEventType(String str) {
        this.str = str;
    }
}
