package com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedIsModifiedChargeProvider implements IFeedInfoProvider {
    public static FeedIsModifiedChargeProvider LIZIZ() {
        return new FeedIsModifiedChargeProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider
    public final String name() {
        return "is_modified_charge";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider
    public final Object LIZ(Aweme aweme, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null) {
            return Boolean.valueOf(iAwemeServiceLJIJI.LJ(aweme));
        }
        return Boolean.FALSE;
    }
}
