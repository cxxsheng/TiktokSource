package com.ss.android.ugc.aweme.ml.video.channel.repository.updateaweme;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLListBannerUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BannerAwemeProcessor implements IAwemeProcessor {
    public static volatile BannerAwemeProcessor LIZ;

    public static BannerAwemeProcessor LJ() {
        if (LIZ == null) {
            synchronized (BannerAwemeProcessor.class) {
                if (LIZ == null) {
                    LIZ = new BannerAwemeProcessor();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.updateaweme.IAwemeProcessor
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.updateaweme.IAwemeProcessor
    public final void LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.updateaweme.IAwemeProcessor
    public final void LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() == 161) {
            MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
            MLListBannerUtils.LIZJ(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.updateaweme.IAwemeProcessor
    public final void LIZLLL(Aweme newAweme, Aweme cacheAweme) {
        Intrinsics.checkNotNullParameter(newAweme, "newAweme");
        Intrinsics.checkNotNullParameter(cacheAweme, "cacheAweme");
    }
}
