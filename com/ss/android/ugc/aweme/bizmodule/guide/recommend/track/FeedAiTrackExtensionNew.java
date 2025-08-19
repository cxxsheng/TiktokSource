package com.ss.android.ugc.aweme.bizmodule.guide.recommend.track;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.C20273814Ej;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.feedtabguide.exp.FeedTabGuideConfigExperiment;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.LabelCandidate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAiTrackExtensionNew extends C032S {
    public static volatile FeedAiTrackExtensionNew LIZ;

    public static FeedAiTrackExtensionNew LJ() {
        if (LIZ == null) {
            synchronized (FeedAiTrackExtensionNew.class) {
                if (LIZ == null) {
                    LIZ = new FeedAiTrackExtensionNew();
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
        List<LabelCandidate> listLJFF;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (!FeedTabGuideConfigExperiment.LIZIZ(str)) {
            return;
        }
        List<CommonBtnInfoStruct> listLIZJ = C20273814Ej.LIZJ(aweme);
        if (((listLIZJ == null || ((ArrayList) listLIZJ).isEmpty()) && ((listLJFF = C20273814Ej.LJFF(aweme)) == null || ((ArrayList) listLJFF).isEmpty())) || !aweme.isLifeItem) {
            return;
        }
        String strLIZIZ = C20273814Ej.LIZIZ(aweme, "homepage_groupon");
        String strLIZIZ2 = C20273814Ej.LIZIZ(aweme, "homepage_nearby");
        String strLJ = C20273814Ej.LJ(aweme, "homepage_groupon");
        String strLJ2 = C20273814Ej.LJ(aweme, "homepage_nearby");
        if (strLIZIZ == null) {
            strLIZIZ = strLIZIZ2;
        }
        if (strLJ == null) {
            strLJ = strLJ2;
        }
        C1068800doJ.LIZ(params, "life_jump_tab_info", strLIZIZ, InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "life_label_tab_info", strLJ, InterfaceC1992507kW.LIZ);
    }
}
