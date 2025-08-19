package com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedTypeProvider implements IFeedInfoProvider {
    public static FeedTypeProvider LIZIZ() {
        return new FeedTypeProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider
    public final String name() {
        return "aweme_type";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider
    public final Object LIZ(Aweme aweme, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return Integer.valueOf(aweme.getAwemeType());
    }
}
