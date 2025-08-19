package com.bytedance.bdp.service.plug.event.applog.timeline;

/* loaded from: classes.dex */
public enum MatchType {
    ORDER("order"),
    INCLUDE("include");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    MatchType(String str) {
        this.value = str;
    }
}
