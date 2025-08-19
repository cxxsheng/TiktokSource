package com.ss.android.ugc.aweme.following.hybrid.fansLike;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FansLikeFeedParam extends DetailFeedParam {
    public String containerId = "";

    public final String getContainerId() {
        return this.containerId;
    }

    public final void setContainerId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.containerId = str;
    }
}
