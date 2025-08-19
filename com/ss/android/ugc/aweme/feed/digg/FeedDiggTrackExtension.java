package com.ss.android.ugc.aweme.feed.digg;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.C2280281E7b;
import X.C404380Fmb;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.digg.DiggAlienationResManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedDiggTrackExtension extends C032S {
    public static volatile FeedDiggTrackExtension LIZ;

    public static FeedDiggTrackExtension LJ() {
        if (LIZ == null) {
            synchronized (FeedDiggTrackExtension.class) {
                if (LIZ == null) {
                    LIZ = new FeedDiggTrackExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return Intrinsics.areEqual(eventName, "video_play");
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        boolean z;
        boolean z2;
        boolean z3;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        C1068800doJ.LIZ(params, "digg_alienation_res_coverage", String.valueOf(((DiggAlienationResManager.LIZ(DiggAlienationResManager.ResType.ICON_DIGG) ? 1 : 0) << 0) | ((DiggAlienationResManager.LIZ(DiggAlienationResManager.ResType.DOUBLE_DIGG) ? 1 : 0) << 1)), InterfaceC1992507kW.LIZ);
        AwemeStatistics statistics = aweme.getStatistics();
        String string = null;
        if (statistics != null) {
            string = Long.valueOf(statistics.getDiggCount()).toString();
        }
        C1068800doJ.LIZ(params, "digg_count", string, InterfaceC1992507kW.LIZ);
        AwemeStatistics statistics2 = aweme.getStatistics();
        if (statistics2 != null && statistics2.getDiggCount() > 500000) {
            AwemeStatistics statistics3 = aweme.getStatistics();
            if (statistics3 != null && (lValueOf3 = Long.valueOf(statistics3.getCommentCount())) != null && lValueOf3.longValue() > 0) {
                z = false;
            } else {
                z = true;
            }
            int i = ObjectExtKt.toInt(z);
            AwemeStatistics statistics4 = aweme.getStatistics();
            if (statistics4 != null && (lValueOf2 = Long.valueOf(statistics4.getCollectCount())) != null && lValueOf2.longValue() > 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            int i2 = ObjectExtKt.toInt(z2);
            AwemeStatistics statistics5 = aweme.getStatistics();
            if (statistics5 != null && (lValueOf = Long.valueOf(statistics5.getShareCount())) != null && lValueOf.longValue() > 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            int i3 = (i << 2) | (i2 << 1) | (ObjectExtKt.toInt(z3) << 0);
            if (i3 != 0) {
                C1068800doJ.LIZ(params, "error_statistics", String.valueOf(i3), InterfaceC1992507kW.LIZ);
            }
        }
        String btnType = aweme.diggBtnType;
        if (btnType != null && btnType.length() != 0) {
            Intrinsics.checkNotNullParameter(btnType, "btnType");
            C1068800doJ.LIZ(params, "res_for_digg_style_resource", C404380Fmb.LJFF(C2280281E7b.LIZ(btnType)), InterfaceC1992507kW.LIZ);
        }
    }
}
