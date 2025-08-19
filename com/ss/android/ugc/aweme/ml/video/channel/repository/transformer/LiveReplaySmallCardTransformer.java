package com.ss.android.ugc.aweme.ml.video.channel.repository.transformer;

import X.C942350aWM;
import X.C945370abE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveReplaySmallCardTransformer implements ICardTransformer {
    public static volatile LiveReplaySmallCardTransformer LIZ;

    public static LiveReplaySmallCardTransformer LIZJ() {
        if (LIZ == null) {
            synchronized (LiveReplaySmallCardTransformer.class) {
                if (LIZ == null) {
                    LIZ = new LiveReplaySmallCardTransformer();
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
        return new C945370abE(source);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final boolean isMeetCondition(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (C942350aWM.LJI(source)) {
            ChanFeedLiveStruct chanFeedLiveStruct = source.chanFeedLive;
            String str = null;
            if (chanFeedLiveStruct != null && chanFeedLiveStruct.replay != null) {
                ChanFeedVideoStruct chanFeedVideoStruct = source.chanFeedVideo;
                if (chanFeedVideoStruct != null) {
                    str = chanFeedVideoStruct.type;
                }
                if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && !PageLayoutSetting.LIZ()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
