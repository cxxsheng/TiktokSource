package com.bytedance.bdp.app.miniapp.se.video.anchor;

import X.C1808070x2g;

/* loaded from: classes30.dex */
public enum AnchorType {
    APP("app"),
    POI("poi"),
    INVALID("invalid");

    public static final C1808070x2g Companion = new Object() { // from class: X.0x2g
    };
    public final String type;

    public final String getType() {
        return this.type;
    }

    AnchorType(String str) {
        this.type = str;
    }
}
