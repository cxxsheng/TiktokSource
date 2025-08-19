package com.ss.android.ugc.aweme.feed.recommenduser.util;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RecUserCardFeedParam extends DetailFeedParam {
    public String relationTag = "";

    public final String getRelationTag() {
        return this.relationTag;
    }

    public final void setRelationTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.relationTag = str;
    }
}
