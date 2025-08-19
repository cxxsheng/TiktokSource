package com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz;

import X.AbstractC762950Tpa;
import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.forward.gesture.IBaseGestureProcessorProvider;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class FeedShareGestureProcessorProvider implements IBaseGestureProcessorProvider {
    public static FeedShareGestureProcessorProvider LIZJ() {
        return new FeedShareGestureProcessorProvider();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.forward.gesture.IBaseGestureProcessorProvider
    public final boolean LIZIZ(String layoutTag) {
        Intrinsics.checkNotNullParameter(layoutTag, "layoutTag");
        return Intrinsics.areEqual(layoutTag, "feedSharePostscriptEnhanced");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.forward.gesture.IBaseGestureProcessorProvider
    public final AbstractC762950Tpa LIZ(Context context, CreationData creationData, Pair<Integer, Integer> previewSize) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        return new FeedShareGestureProcessorV2(context, creationData, previewSize);
    }
}
