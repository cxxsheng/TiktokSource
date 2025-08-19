package com.ss.android.ugc.aweme.degrade.experiment;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class FeedAnchorDegradeConfig {

    @SerializedName("enabled_anchor_list")
    public String[] enabledAnchors = new String[0];

    public final String[] getEnabledAnchors() {
        return this.enabledAnchors;
    }

    public final void setEnabledAnchors(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.enabledAnchors = strArr;
    }
}
