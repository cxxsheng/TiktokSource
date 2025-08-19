package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.transformer;

import X.C1700480uF9;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PadWatchHistoryDataTransformer implements ICardTransformer {
    public static volatile PadWatchHistoryDataTransformer LIZ;

    public static PadWatchHistoryDataTransformer LIZJ() {
        if (LIZ == null) {
            synchronized (PadWatchHistoryDataTransformer.class) {
                if (LIZ == null) {
                    LIZ = new PadWatchHistoryDataTransformer();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final boolean LIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final C2Model LIZIZ(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new C1700480uF9(null);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final boolean isMeetCondition(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return Intrinsics.areEqual(source.getAid(), "pad_ml_watch_history_data");
    }
}
