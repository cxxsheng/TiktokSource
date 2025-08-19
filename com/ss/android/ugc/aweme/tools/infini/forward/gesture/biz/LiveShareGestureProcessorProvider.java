package com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz;

import X.AbstractC762950Tpa;
import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.forward.gesture.IBaseGestureProcessorProvider;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class LiveShareGestureProcessorProvider implements IBaseGestureProcessorProvider {
    public static LiveShareGestureProcessorProvider LIZJ() {
        return new LiveShareGestureProcessorProvider();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.forward.gesture.IBaseGestureProcessorProvider
    public final boolean LIZIZ(String layoutTag) {
        Intrinsics.checkNotNullParameter(layoutTag, "layoutTag");
        return Intrinsics.areEqual(layoutTag, "liveSharePostscriptEnhanced");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.forward.gesture.IBaseGestureProcessorProvider
    public final AbstractC762950Tpa LIZ(final Context context, final CreationData creationData, final Pair<Integer, Integer> previewSize) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        return new FeedShareGestureProcessorV2(context, creationData, previewSize) { // from class: X.0Tq0
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, creationData, previewSize);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(previewSize, "previewSize");
            }
        };
    }
}
