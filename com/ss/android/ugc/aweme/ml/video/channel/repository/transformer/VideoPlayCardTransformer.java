package com.ss.android.ugc.aweme.ml.video.channel.repository.transformer;

import X.C1686790tt4;
import X.C1688520tvr;
import X.C942350aWM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoPlayCardTransformer implements ICardTransformer {
    public static volatile VideoPlayCardTransformer LIZ;

    public static VideoPlayCardTransformer LIZJ() {
        if (LIZ == null) {
            synchronized (VideoPlayCardTransformer.class) {
                if (LIZ == null) {
                    LIZ = new VideoPlayCardTransformer();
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
        return new MLChannelPlayableCardModel(source, C1686790tt4.LIZ, C1686790tt4.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final boolean isMeetCondition(Aweme source) {
        String str;
        Intrinsics.checkNotNullParameter(source, "source");
        if (MLChannelFirstBannerUtils.LJIIJ(source)) {
            return false;
        }
        ChanFeedVideoStruct chanFeedVideoStruct = source.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            str = chanFeedVideoStruct.type;
        } else {
            str = null;
        }
        if ((!Intrinsics.areEqual(str, ProfileManager.VERSION) && !PageLayoutSetting.LIZ()) || !C1688520tvr.LIZJ(source) || C942350aWM.LJ(source)) {
            return false;
        }
        return true;
    }
}
