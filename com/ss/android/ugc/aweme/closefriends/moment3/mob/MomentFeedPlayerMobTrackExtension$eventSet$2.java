package com.ss.android.ugc.aweme.closefriends.moment3.mob;

import X.C03B7;
import X.C1400670mRa;
import X.C1690690tzM;
import X.InterfaceC1400690mRc;
import X.InterfaceC1400710mRe;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class MomentFeedPlayerMobTrackExtension$eventSet$2 extends FunctionReferenceImpl implements Function3<C03B7, InterfaceC1400690mRc, VideoItemParams, Unit> {
    public MomentFeedPlayerMobTrackExtension$eventSet$2(Object obj) {
        super(3, obj, MomentFeedPlayerMobTrackExtension.class, "onVideoPlayFinish", "onVideoPlayFinish(Lcom/bytedance/ies/ugc/aweme/track/chain/TrackParams;Lcom/ss/android/ugc/aweme/closefriends/moment3/feed/model/aweme/MomentAweme;Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(C03B7 c03b7, InterfaceC1400690mRc interfaceC1400690mRc, VideoItemParams videoItemParams) {
        invoke2(c03b7, interfaceC1400690mRc, videoItemParams);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C03B7 p0, InterfaceC1400690mRc p1, VideoItemParams p2) {
        String str;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        this.receiver.getClass();
        MomentFeedPlayerMobTrackExtension.LJFF(p0, p1);
        if (p1 instanceof InterfaceC1400710mRe) {
            String enterFrom = p2.LJJ().getEnterFrom();
            boolean z = p1 instanceof C1400670mRa;
            Long lValueOf = Long.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration());
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_guide_video", str);
            eventMapBuilderNewBuilder.appendParam("duration", lValueOf);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_video_play_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "mobCloseFriendsVideoFinish", "(Ljava/lang/String;ZLjava/lang/Long;)V", "0");
        }
    }
}
