package com.ss.android.ugc.aweme.search.popular;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ShowPopularRecommendEvent {
    public final String LIZ;

    public final String getAwemeId() {
        return this.LIZ;
    }

    public ShowPopularRecommendEvent(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = awemeId;
    }
}
