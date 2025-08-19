package com.ss.android.ugc.aweme.ml.video.channel.repository.transformer;

import X.C942350aWM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.RecallReasonStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DoubleColumnCardTransformer implements ICardTransformer {
    public static volatile DoubleColumnCardTransformer LIZ;

    public static DoubleColumnCardTransformer LIZJ() {
        if (LIZ == null) {
            synchronized (DoubleColumnCardTransformer.class) {
                if (LIZ == null) {
                    LIZ = new DoubleColumnCardTransformer();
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
        int i;
        RecallReasonStruct recallReasonStruct;
        Intrinsics.checkNotNullParameter(source, "source");
        ChanFeedVideoStruct chanFeedVideoStruct = source.chanFeedVideo;
        if (chanFeedVideoStruct != null && (recallReasonStruct = chanFeedVideoStruct.recallReason) != null) {
            i = (int) recallReasonStruct.playProgress;
        } else {
            i = 0;
        }
        return new MLChannelStaticCardModel(source, i, 12);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final boolean isMeetCondition(Aweme source) {
        String str;
        Intrinsics.checkNotNullParameter(source, "source");
        if (C942350aWM.LJ(source)) {
            return false;
        }
        ChanFeedVideoStruct chanFeedVideoStruct = source.chanFeedVideo;
        String str2 = null;
        if (chanFeedVideoStruct != null) {
            str = chanFeedVideoStruct.type;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "pad_ml_special") || MLChannelFirstBannerUtils.LJIIJ(source)) {
            return false;
        }
        if (!PageLayoutSetting.LJFF() && !PageLayoutSetting.LIZIZ() && PageLayoutSetting.LIZLLL().LIZ() != 1) {
            if (PageLayoutSetting.LIZ()) {
                return false;
            }
            ChanFeedVideoStruct chanFeedVideoStruct2 = source.chanFeedVideo;
            if (chanFeedVideoStruct2 != null) {
                str2 = chanFeedVideoStruct2.type;
            }
            if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                return false;
            }
        }
        return true;
    }
}
