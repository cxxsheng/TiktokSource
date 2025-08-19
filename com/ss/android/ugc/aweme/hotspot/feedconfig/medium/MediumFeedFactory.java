package com.ss.android.ugc.aweme.hotspot.feedconfig.medium;

import com.ss.android.ugc.aweme.discover.extensions.IHotSpotFeedStyleFactory;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MediumFeedFactory implements IHotSpotFeedStyleFactory {
    public static MediumFeedFactory LIZIZ() {
        return new MediumFeedFactory();
    }

    @Override // com.ss.android.ugc.aweme.discover.extensions.IHotSpotFeedStyleFactory
    public final void getBizKey() {
    }

    @Override // com.ss.android.ugc.aweme.discover.extensions.IHotSpotFeedStyleFactory
    public final MediumFeedConfig LIZ(HotSpotParam hotSpotParam) {
        Intrinsics.checkNotNullParameter(hotSpotParam, "hotSpotParam");
        return new MediumFeedConfig(hotSpotParam);
    }
}
