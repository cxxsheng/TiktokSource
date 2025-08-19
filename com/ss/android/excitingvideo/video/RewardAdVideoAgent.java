package com.ss.android.excitingvideo.video;

import X.C21466018sp;
import X.InterfaceC21476218uT;
import com.ss.android.excitingvideo.model.VideoAd;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RewardAdVideoAgent extends AbsAdVideoAgent {
    public static final /* synthetic */ int LJIIJJI = 0;

    @Override // com.ss.android.excitingvideo.video.AbsAdVideoAgent
    public final VideoPlayerEvent LIZLLL() {
        return new C21466018sp(getAd(), true);
    }

    @Override // com.ss.android.excitingvideo.video.AbsAdVideoAgent
    public final VideoBusinessContext LJ() {
        return new VideoBusinessContext("reward_lynx", true, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardAdVideoAgent(VideoAd ad, InterfaceC21476218uT adVideoAgent) {
        super(ad, adVideoAgent, "reward_ad");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(adVideoAgent, "adVideoAgent");
    }
}
