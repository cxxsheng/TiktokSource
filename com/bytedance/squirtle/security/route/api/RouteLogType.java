package com.bytedance.squirtle.security.route.api;

/* loaded from: classes21.dex */
public enum RouteLogType {
    External("external"),
    InternalCheckin("internal-checkin"),
    InternalCheckout("internal-checkout"),
    Hybrid("hybrid"),
    Empty("");

    public final String str;

    public final String getStr() {
        return this.str;
    }

    RouteLogType(String str) {
        this.str = str;
    }
}
