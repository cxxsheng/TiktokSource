package com.ss.android.ugc.aweme.ml.video.channel.repository.transformer;

import X.C942350aWM;
import X.C945400abH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveReplayLargeCardTransformer implements ICardTransformer {
    public static volatile LiveReplayLargeCardTransformer LIZ;

    public static LiveReplayLargeCardTransformer LIZJ() {
        if (LIZ == null) {
            synchronized (LiveReplayLargeCardTransformer.class) {
                if (LIZ == null) {
                    LIZ = new LiveReplayLargeCardTransformer();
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
        return new C945400abH(source);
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
                if (Intrinsics.areEqual(str, ProfileManager.VERSION) || PageLayoutSetting.LIZ()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
