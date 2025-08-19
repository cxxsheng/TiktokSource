package com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CreateTimeProvider implements IFeedInfoProvider {
    public static CreateTimeProvider LIZIZ() {
        return new CreateTimeProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider
    public final String name() {
        return "create_time_in_ms";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider
    public final Object LIZ(Aweme aweme, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return Long.valueOf(aweme.getCreatedTimeInMillSec());
    }
}
