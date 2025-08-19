package com.ss.android.ugc.aweme.ml.video.channel.repository.transformer;

import X.C1687080ttX;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class BannerCardBigTransformer implements ICardTransformer {
    public static volatile BannerCardBigTransformer LIZ;

    public static BannerCardBigTransformer LIZJ() {
        if (LIZ == null) {
            synchronized (BannerCardBigTransformer.class) {
                if (LIZ == null) {
                    LIZ = new BannerCardBigTransformer();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final C2Model LIZIZ(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new C1687080ttX(source);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final boolean isMeetCondition(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return MLChannelFirstBannerUtils.LJIIJJI(source);
    }
}
