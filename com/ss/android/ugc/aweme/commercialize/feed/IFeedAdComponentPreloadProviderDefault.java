package com.ss.android.ugc.aweme.commercialize.feed;

import X.C19522411Jj;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class IFeedAdComponentPreloadProviderDefault implements IFeedAdComponentPreloadProvider {
    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void LIZ(Context context, Aweme aweme, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void LIZIZ(FeedAdComponentPreloadState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final long LIZJ() {
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void release(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final FeedAdComponentPreloadState state() {
        return FeedAdComponentPreloadState.IDLE;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final C19522411Jj condition() {
        return new C19522411Jj(FeedAdComponentPreloadStage.STAGE_NONE, 0);
    }
}
