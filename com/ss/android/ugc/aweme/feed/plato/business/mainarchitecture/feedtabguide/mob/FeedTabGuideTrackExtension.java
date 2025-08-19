package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.mob;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.C1AS2;
import X.InterfaceC1992507kW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedTabGuideTrackExtension extends C032S {
    public static volatile FeedTabGuideTrackExtension LIZ;

    public static FeedTabGuideTrackExtension LJ() {
        if (LIZ == null) {
            synchronized (FeedTabGuideTrackExtension.class) {
                if (LIZ == null) {
                    LIZ = new FeedTabGuideTrackExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!Intrinsics.areEqual(eventName, "video_play") && !Intrinsics.areEqual(eventName, "video_play_finish")) {
            return false;
        }
        return true;
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        String str2 = (String) aweme.getOtherParam("tab_guide_btn_placeholder_tab");
        String str3 = null;
        if (str2 == null) {
            str2 = null;
        }
        String str4 = (String) aweme.getOtherParam("tab_guide_label_show_tab");
        if (str4 != null) {
            str3 = str4;
        }
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendFeedEventParams eventName ");
        sb.append(eventName);
        sb.append(", aid: ");
        sb.append(aweme.getAid());
        sb.append(", buttonPlaceHolder ");
        sb.append(str2);
        sb.append(", labelShow ");
        sb.append(str3);
        c1as2.LIZLLL("FeedTabGuideTrackExtension", StringBuilderCache.release(sb));
        if (str2 != null && str2.length() != 0) {
            C1068800doJ.LIZ(params, "tab_guide_btn_placeholder_tab", str2, InterfaceC1992507kW.LIZ);
        }
        if (str3 != null && str3.length() != 0) {
            C1068800doJ.LIZ(params, "tab_guide_label_show_tab", str3, InterfaceC1992507kW.LIZ);
        }
    }
}
