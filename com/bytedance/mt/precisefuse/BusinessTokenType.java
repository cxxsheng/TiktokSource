package com.bytedance.mt.precisefuse;

/* loaded from: classes28.dex */
public enum BusinessTokenType {
    DRILL_SPECT_ACT("DRILL_SPECT_ACT"),
    SPEC_ACT("SPEC_ACT"),
    SPEC_MSG("SPEC_MSG"),
    SPEC_F2_POPUP("SPEC_F2_POPUP"),
    SPEC_BUTTON("SPEC_BUTTON"),
    SPEC_FEED_CARD("SPEC_FEED_CARD"),
    SPEC_INTERACT_VIDEO("SPEC_INTERACT_VIDEO"),
    LIVE_RESOURCE("LIVE_RESOURCE");

    public String token;

    public String getToken() {
        return this.token;
    }

    BusinessTokenType(String str) {
        this.token = str;
    }
}
