package com.ss.android.ugc.aweme.ml.video.channel.repository.updateaweme;

import X.C03UR;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.RefreshRecallExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AutoRefreshRecallProcessor implements IAwemeProcessor {
    public static volatile AutoRefreshRecallProcessor LIZ;

    public static AutoRefreshRecallProcessor LJ() {
        if (LIZ == null) {
            synchronized (AutoRefreshRecallProcessor.class) {
                if (LIZ == null) {
                    LIZ = new AutoRefreshRecallProcessor();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.updateaweme.IAwemeProcessor
    public final boolean LIZ() {
        C03UR c03urLIZ = RefreshRecallExp.LIZ();
        if (c03urLIZ != null) {
            return c03urLIZ.LIZJ();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.updateaweme.IAwemeProcessor
    public final void LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.updateaweme.IAwemeProcessor
    public final void LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.updateaweme.IAwemeProcessor
    public final void LIZLLL(Aweme newAweme, Aweme cacheAweme) {
        Intrinsics.checkNotNullParameter(newAweme, "newAweme");
        Intrinsics.checkNotNullParameter(cacheAweme, "cacheAweme");
        cacheAweme.putOtherParams("ML_VIDEO_REFRESH_RECALL_CARD", null);
    }
}
