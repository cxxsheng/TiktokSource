package com.ss.android.ugc.aweme.ml.video.channel.repository.transformer;

import X.C945490abQ;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class BannerCardSmallTransformer implements ICardTransformer {
    public static volatile BannerCardSmallTransformer LIZ;

    public static BannerCardSmallTransformer LIZJ() {
        if (LIZ == null) {
            synchronized (BannerCardSmallTransformer.class) {
                if (LIZ == null) {
                    LIZ = new BannerCardSmallTransformer();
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
        return new C945490abQ(source);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final boolean isMeetCondition(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return MLChannelFirstBannerUtils.LJIIL(source);
    }
}
