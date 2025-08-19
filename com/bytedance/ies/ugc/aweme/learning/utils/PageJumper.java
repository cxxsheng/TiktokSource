package com.bytedance.ies.ugc.aweme.learning.utils;

import X.AbstractC2309008uT;
import X.C1006900cCT;
import X.C2308808uR;
import X.C2308908uS;
import X.C996940bwP;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.learning.base.LearningScene;
import com.bytedance.ies.ugc.aweme.learning.detail.LearningBigCardComponentExtension;
import com.bytedance.ies.ugc.aweme.learning.detail.LearningComponentExtension;
import com.bytedance.ies.ugc.aweme.learning.detail.LearningDetailDataExtension;
import com.bytedance.ies.ugc.aweme.learning.detail.LearningDetailMobExtension;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.io.Serializable;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PageJumper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, LearningScene scene, Aweme aweme) {
        User author;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (aweme == null || (author = aweme.getAuthor()) == null) {
            return;
        }
        C2308908uS c2308908uSLIZ = C2308808uR.LIZ(context, author.getUid());
        String secUid = author.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        c2308908uSLIZ.LIZLLL(secUid);
        c2308908uSLIZ.LIZIZ(scene.LIZIZ, "enter_from");
        c2308908uSLIZ.LIZIZ(aweme.getRequestId(), "enter_from_request_id");
        AbstractC2309008uT.LIZ(c2308908uSLIZ, new ALambdaS563S0200000_38(scene, aweme, 3), 2);
    }

    public static void LIZIZ(Context context, LearningScene scene, Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        detailFeedParam.setEnterFrom(scene.LIZIZ);
        detailFeedParam.setPageType(scene.LIZJ);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        detailFeedParam.setAid(aid);
        detailFeedParam.setChannelId(scene.LIZLLL);
        detailFeedParam.setLogExtra(scene.LJFF);
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        detailFeedRouterBuildRoute.dataExtension(LearningDetailDataExtension.class, aweme);
        detailFeedRouterBuildRoute.mobExtension(LearningDetailMobExtension.class);
        detailFeedRouterBuildRoute.componentExtension(LearningComponentExtension.class);
        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
        C1006900cCT c1006900cCTLIZIZ = C996940bwP.LIZIZ(aweme);
        detailFeedRouterBuildRoute.withParam("override_transition", true);
        detailFeedRouterBuildRoute.withParam("override_enter_transition", R.anim.slide_in_right);
        detailFeedRouterBuildRoute.withParam("override_exit_transition", 0);
        detailFeedRouterBuildRoute.withParam("override_close_enter_transition", 0);
        detailFeedRouterBuildRoute.withParam("override_close_exit_transition", R.anim.slide_out_right);
        detailFeedRouterBuildRoute.withParam("override_silent_transition", R.anim.__res_0x7f0101c8);
        detailFeedRouterBuildRoute.withParam("fake_cover_transition", true);
        detailFeedRouterBuildRoute.withParam(" outside_click_time_stamp", System.currentTimeMillis());
        detailFeedRouterBuildRoute.withParam("cover_model_url", (Serializable) c1006900cCTLIZIZ.LIZ);
        detailFeedRouterBuildRoute.withParam("cover_model_url_width", c1006900cCTLIZIZ.LIZIZ);
        detailFeedRouterBuildRoute.withParam("cover_model_url_height", c1006900cCTLIZIZ.LIZJ);
        detailFeedRouterBuildRoute.open();
    }

    public static void LIZJ(Context context, LearningScene scene, Aweme aweme, IPlayerManager iPlayerManager) {
        String aid;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        detailFeedParam.setEnterFrom(scene.LIZIZ);
        detailFeedParam.setPageType(scene.LIZJ);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        detailFeedParam.setAid(aid);
        detailFeedParam.setReportPlayTimeInDetail(true);
        detailFeedParam.setExtra(scene.LJFF);
        detailFeedParam.setLogExtra(scene.LJFF);
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        detailFeedRouterBuildRoute.dataExtension(LearningDetailDataExtension.class, aweme);
        detailFeedRouterBuildRoute.mobExtension(LearningDetailMobExtension.class);
        detailFeedRouterBuildRoute.componentExtension(LearningBigCardComponentExtension.class);
        if (iPlayerManager != null) {
            detailFeedRouterBuildRoute.continuePlay(iPlayerManager, -1L);
        }
        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
        C996940bwP.LIZIZ(aweme);
        detailFeedRouterBuildRoute.withParam("override_transition", true);
        detailFeedRouterBuildRoute.withParam("override_enter_transition", R.anim.slide_in_right);
        detailFeedRouterBuildRoute.withParam("override_exit_transition", 0);
        detailFeedRouterBuildRoute.withParam("override_close_enter_transition", 0);
        detailFeedRouterBuildRoute.withParam("override_close_exit_transition", R.anim.slide_out_right);
        detailFeedRouterBuildRoute.withParam("override_silent_transition", R.anim.__res_0x7f0101c8);
        detailFeedRouterBuildRoute.withParam("fake_cover_transition", true);
        detailFeedRouterBuildRoute.withParam(" outside_click_time_stamp", System.currentTimeMillis());
        detailFeedRouterBuildRoute.open();
    }
}
