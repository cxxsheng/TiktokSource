package com.ss.android.ugc.aweme.closefriends.moment3.mob;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.C1301480jrb;
import X.C1402410mUO;
import X.C1402880mV9;
import X.C21629519e6;
import X.InterfaceC1400690mRc;
import X.InterfaceC1992507kW;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentInteractionMobTrackExtension extends C032S {
    public static volatile MomentInteractionMobTrackExtension LIZIZ;
    public final Map<String, Function2<C03B7, InterfaceC1400690mRc, Unit>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("like", new MomentInteractionMobTrackExtension$eventSet$1(this)), TuplesKt.to("like_cancel", new MomentInteractionMobTrackExtension$eventSet$2(this)));

    public static MomentInteractionMobTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (MomentInteractionMobTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MomentInteractionMobTrackExtension();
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

    public final void onLikeEvent(C03B7 c03b7, InterfaceC1400690mRc interfaceC1400690mRc) {
        C1068800doJ.LIZ(c03b7, "close_friends_relation_tag", C1402410mUO.LIZ(interfaceC1400690mRc.LJII().getAuthorUid()), InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(c03b7, "moment_type", C21629519e6.LJI(interfaceC1400690mRc.LJII()), InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(c03b7, "moment_privacy_status", C1402410mUO.LIZJ(interfaceC1400690mRc.LJII()), InterfaceC1992507kW.LIZ);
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
        Function2<C03B7, InterfaceC1400690mRc, Unit> function2 = this.LIZ.get(eventName);
        if (function2 != null) {
            function2.invoke(params, interfaceC1400690mRcYk1);
        }
    }
}
