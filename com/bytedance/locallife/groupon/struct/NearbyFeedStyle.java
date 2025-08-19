package com.bytedance.locallife.groupon.struct;

/* loaded from: classes.dex */
public enum NearbyFeedStyle {
    FULL,
    DUAL;

    public final boolean isDual() {
        if (this == DUAL) {
            return true;
        }
        return false;
    }

    public final boolean isFull() {
        if (this == FULL) {
            return true;
        }
        return false;
    }

    public final NearbyFeedStyle opposite() {
        NearbyFeedStyle nearbyFeedStyle = DUAL;
        if (this == nearbyFeedStyle) {
            return FULL;
        }
        NearbyFeedStyle nearbyFeedStyle2 = FULL;
        if (this == nearbyFeedStyle2) {
            return nearbyFeedStyle;
        }
        return nearbyFeedStyle2;
    }
}
