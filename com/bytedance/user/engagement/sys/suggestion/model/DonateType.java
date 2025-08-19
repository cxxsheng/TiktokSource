package com.bytedance.user.engagement.sys.suggestion.model;

import X.C0I0N;

/* loaded from: classes3.dex */
public enum DonateType {
    INSERT("insert"),
    DELETE("delete"),
    UNKNOWN("unknown");

    public static final C0I0N Companion = new Object() { // from class: X.0I0N
    };
    public final String donateType;

    public final String getDonateType() {
        return this.donateType;
    }

    DonateType(String str) {
        this.donateType = str;
    }
}
