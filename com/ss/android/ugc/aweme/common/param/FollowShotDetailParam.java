package com.ss.android.ugc.aweme.common.param;

import X.C1340420ksP;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class FollowShotDetailParam implements Serializable {
    public static final C1340420ksP Companion = new Object() { // from class: X.0ksP
    };
    public final String trendsPassThroughJson;

    public final String getTrendsPassThroughJson() {
        return this.trendsPassThroughJson;
    }

    public FollowShotDetailParam() {
        this(null);
    }

    public FollowShotDetailParam(String str) {
        this.trendsPassThroughJson = str;
    }
}
