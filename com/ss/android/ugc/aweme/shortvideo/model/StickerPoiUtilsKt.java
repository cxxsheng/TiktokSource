package com.ss.android.ugc.aweme.shortvideo.model;

import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.ui.StickerPoi;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes9.dex */
public final class StickerPoiUtilsKt {
    public static final StickerPoi LIZ(ShortVideoSegments segments) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        Object obj = null;
        for (Object obj2 : SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(segments), AFLambdaS371S0000000_16.get$arr$(209))) {
            if (((StickerPoi) obj2).isDoorplateLevel()) {
                obj = obj2;
            }
        }
        return (StickerPoi) obj;
    }
}
