package com.ss.android.ugc.aweme.closefriends.moment3.mob;

import X.C03B7;
import X.InterfaceC1400690mRc;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class MomentFeedPlayerMobTrackExtension$eventSet$3 extends FunctionReferenceImpl implements Function3<C03B7, InterfaceC1400690mRc, VideoItemParams, Unit> {
    public MomentFeedPlayerMobTrackExtension$eventSet$3(Object obj) {
        super(3, obj, MomentFeedPlayerMobTrackExtension.class, "onVideoPlayTime", "onVideoPlayTime(Lcom/bytedance/ies/ugc/aweme/track/chain/TrackParams;Lcom/ss/android/ugc/aweme/closefriends/moment3/feed/model/aweme/MomentAweme;Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(C03B7 c03b7, InterfaceC1400690mRc interfaceC1400690mRc, VideoItemParams videoItemParams) {
        invoke2(c03b7, interfaceC1400690mRc, videoItemParams);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C03B7 p0, InterfaceC1400690mRc p1, VideoItemParams p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        this.receiver.getClass();
        MomentFeedPlayerMobTrackExtension.LJFF(p0, p1);
    }
}
