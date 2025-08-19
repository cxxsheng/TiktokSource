package com.ss.ugc.live.sdk.msg.uplink;

import X.C1DJI;
import X.C2258001DJj;

/* loaded from: classes44.dex */
public enum UplinkStrategy {
    WS_MSG_ORIGIN,
    WS_ORIGIN,
    ORIGIN;

    public static final C2258001DJj Companion = new Object() { // from class: X.1DJj
    };

    public final String getStrategy(boolean z) {
        int i = C1DJI.LIZ[ordinal()];
        if (i != 1) {
            if (i != 2 || !z) {
                return "origin_http";
            }
        } else if (!z) {
            return "uplink_http";
        }
        return "ws";
    }
}
