package com.ss.android.ugc.aweme.feedback.service;

import X.C108U;
import X.C192231102g;
import X.C2397761Imx;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feedback.IFeedbackService;
import com.ss.android.ugc.aweme.profile.model.HelpDeskInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeedbackService implements IFeedbackService {
    public static volatile FeedbackService LIZ;

    public static FeedbackService LJIIIZ() {
        if (LIZ == null) {
            synchronized (FeedbackService.class) {
                if (LIZ == null) {
                    LIZ = new FeedbackService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feedback.IFeedbackService
    public final void LIZ() {
        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), "aweme://webview?hide_bar=1&hide_nav_bar=1&hide_back=1&hide_back_close=1&hide_back_button=1&bounce_disable=1&disable_bounce=1&disable_bounces=1&status_bar_color=black&url=https%3A%2F%2Fhelpdesk.bytedance.com%2Fsites%2Fstandalone%2Fhelpcenter%2Fhome-aweme%2Findex.html%3Fbiz_id%3D71%26hide_nav_bar%3D1%26should_full_screen%3D1%26rifle_mega_object_id%3Dfcf9d457-ad92-479f-822e-aa5f197336f8%26font_scale%3D1.15%26hide_loading%3D1%26ss_cache_render_feat%3D1%26prefetch_feat%3D1%26ske%3D1&hide_loading=1&enable_prefetch=1").open();
    }

    @Override // com.ss.android.ugc.aweme.feedback.IFeedbackService
    public final List<String> LIZIZ() {
        List<String> listLIZ;
        C192231102g c192231102gLIZ = C108U.LIZ();
        if (c192231102gLIZ == null || (listLIZ = c192231102gLIZ.LIZ()) == null) {
            return new ArrayList();
        }
        return listLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feedback.IFeedbackService
    public final void LIZJ() {
        String strLIZJ;
        C192231102g c192231102gLIZ = C108U.LIZ();
        if (c192231102gLIZ == null || (strLIZJ = c192231102gLIZ.LIZJ()) == null) {
            strLIZJ = "aweme://webview/?url=https%3a%2f%2fhelpdesk.bytedance.com%2fsites%2fstandalone%2fhelpcenter%2ffeedback%2findex.html%3fbiz_id%3d2%26hide_nav_bar%3d1%26should_full_screen%3d0";
        }
        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), strLIZJ).open();
    }

    @Override // com.ss.android.ugc.aweme.feedback.IFeedbackService
    public final void LIZLLL() {
        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), C108U.LIZIZ()).open();
    }

    @Override // com.ss.android.ugc.aweme.feedback.IFeedbackService
    public final void LJFF() {
        String strLIZIZ;
        C192231102g c192231102gLIZ = C108U.LIZ();
        if (c192231102gLIZ == null || (strLIZIZ = c192231102gLIZ.LIZIZ()) == null) {
            strLIZIZ = "aweme://webview/?url=https%3a%2f%2fhelpdesk.bytedance.com%2fsites%2fstandalone%2fhelpcenter%2ffeedback-list%2findex.html%3fbiz_id%3d2%26hide_nav_bar%3d1%26should_full_screen%3d1";
        }
        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), strLIZIZ).open();
    }

    @Override // com.ss.android.ugc.aweme.feedback.IFeedbackService
    public final void LJII() {
        String helpDeskJumpUrl;
        HelpDeskInfo helpDeskInfo;
        HelpDeskInfo helpDeskInfo2;
        User curUser = AccountProxyService.userService().getCurUser();
        String helpDeskJumpUrl2 = null;
        if (curUser != null && (helpDeskInfo2 = curUser.getHelpDeskInfo()) != null) {
            helpDeskJumpUrl = helpDeskInfo2.getHelpDeskJumpUrl();
        } else {
            helpDeskJumpUrl = null;
        }
        if (TextUtils.isEmpty(helpDeskJumpUrl)) {
            helpDeskJumpUrl2 = C2397761Imx.LIZIZ.getHasHelpDeskEntranceSettingsUrl();
        } else if (curUser != null && (helpDeskInfo = curUser.getHelpDeskInfo()) != null) {
            helpDeskJumpUrl2 = helpDeskInfo.getHelpDeskJumpUrl();
        }
        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), helpDeskJumpUrl2).open();
    }

    @Override // com.ss.android.ugc.aweme.feedback.IFeedbackService
    public final void LJIIIIZZ() {
        String strLIZIZ;
        if (AccountProxyService.userService().isLogin()) {
            C192231102g c192231102gLIZ = C108U.LIZ();
            if (c192231102gLIZ == null || (strLIZIZ = c192231102gLIZ.LJ()) == null) {
                strLIZIZ = "aweme://webview/?url=https%3a%2f%2fhelpdesk.bytedance.com%2fsites%2fstandalone%2fhelpcenter%2fhome%2findex.html%3fbiz_id%3d2%26hide_nav_bar%3d1%26should_full_screen%3d1";
            }
        } else {
            strLIZIZ = C108U.LIZIZ();
        }
        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), strLIZIZ).open();
    }

    @Override // com.ss.android.ugc.aweme.feedback.IFeedbackService
    public final void LJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), url).open();
    }

    @Override // com.ss.android.ugc.aweme.feedback.IFeedbackService
    public final void LJI(String draftsId) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(draftsId, "draftsId");
        StringBuilder sb = StringBuilderCache.get();
        C192231102g c192231102gLIZ = C108U.LIZ();
        if (c192231102gLIZ == null || (strLIZLLL = c192231102gLIZ.LIZLLL()) == null) {
            strLIZLLL = "aweme://webview/?url=https%3a%2f%2fhelpdesk.bytedance.com%2fsites%2fstandalone%2fhelpcenter%2ffeedback%2findex.html%3fbiz_id%3d2%26hide_nav_bar%3d1%26should_full_screen%3d0%26drafts%3d";
        }
        sb.append(strLIZLLL);
        sb.append(draftsId);
        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), StringBuilderCache.release(sb)).open();
    }
}
