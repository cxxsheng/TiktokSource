package com.ss.android.ugc.aweme.closefriends.moment3.mob;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.C1301480jrb;
import X.C1402410mUO;
import X.C1402880mV9;
import X.InterfaceC1400690mRc;
import X.InterfaceC1992507kW;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentFeedPlayerMobTrackExtension extends C032S {
    public static volatile MomentFeedPlayerMobTrackExtension LIZIZ;
    public final Map<String, Function3<C03B7, InterfaceC1400690mRc, VideoItemParams, Unit>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("video_play", new MomentFeedPlayerMobTrackExtension$eventSet$1(this)), TuplesKt.to("video_play_finish", new MomentFeedPlayerMobTrackExtension$eventSet$2(this)), TuplesKt.to("play_time", new MomentFeedPlayerMobTrackExtension$eventSet$3(this)), TuplesKt.to("video_pause", new MomentFeedPlayerMobTrackExtension$eventSet$4(this)));

    public static MomentFeedPlayerMobTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (MomentFeedPlayerMobTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MomentFeedPlayerMobTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.keySet().contains(eventName);
    }

    public static void LJFF(C03B7 c03b7, InterfaceC1400690mRc interfaceC1400690mRc) {
        C1068800doJ.LIZ(c03b7, "moment_privacy_status", C1402410mUO.LIZJ(interfaceC1400690mRc.LJII()), InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(c03b7, "is_mask", "0", InterfaceC1992507kW.LIZ);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (!Intrinsics.areEqual(str, "close_friends_moment")) {
            return;
        }
        Fragment fragment = feedViewHolder.getVideoItemParams().fragment;
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        C1402880mV9 c1402880mV9LIZ = C1301480jrb.LIZ(fragment);
        Aweme aweme2 = feedViewHolder.getVideoItemParams().getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
        InterfaceC1400690mRc interfaceC1400690mRcYk1 = c1402880mV9LIZ.Yk1(aweme2);
        Function3<C03B7, InterfaceC1400690mRc, VideoItemParams, Unit> function3 = this.LIZ.get(eventName);
        if (function3 != null) {
            VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "getVideoItemParams(...)");
            function3.invoke(params, interfaceC1400690mRcYk1, videoItemParams);
        }
    }
}
