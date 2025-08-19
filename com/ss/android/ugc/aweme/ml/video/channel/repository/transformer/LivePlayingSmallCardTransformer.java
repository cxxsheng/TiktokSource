package com.ss.android.ugc.aweme.ml.video.channel.repository.transformer;

import X.C942350aWM;
import X.C945380abF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlayingSmallCardTransformer implements ICardTransformer {
    public static volatile LivePlayingSmallCardTransformer LIZ;

    public static LivePlayingSmallCardTransformer LIZJ() {
        if (LIZ == null) {
            synchronized (LivePlayingSmallCardTransformer.class) {
                if (LIZ == null) {
                    LIZ = new LivePlayingSmallCardTransformer();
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
        return new C945380abF(source);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final boolean isMeetCondition(Aweme source) {
        String str;
        Intrinsics.checkNotNullParameter(source, "source");
        if (C942350aWM.LJFF(source) && source.getLiveRoom() != null) {
            ChanFeedVideoStruct chanFeedVideoStruct = source.chanFeedVideo;
            if (chanFeedVideoStruct != null) {
                str = chanFeedVideoStruct.type;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && !PageLayoutSetting.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
