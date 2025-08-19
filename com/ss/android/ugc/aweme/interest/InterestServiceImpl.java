package com.ss.android.ugc.aweme.interest;

import X.C1231950i3S;
import X.C1EAQ;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.ActivityOptionsCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interest.tab.detail.CommonInterestDetailDataExtension;
import com.ss.android.ugc.aweme.interest.tab.detail.DetailTitleUiExtension;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class InterestServiceImpl implements IInterestService {
    public static volatile InterestServiceImpl LIZ;

    public static InterestServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (InterestServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new InterestServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interest.IInterestService
    public final boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        if (!TextUtils.equals(str, "interest_square") && !TextUtils.equals(str, "interest_card")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.interest.IInterestService
    public final void LIZ(Context context, InterestLaunchParam param) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        if (!param.getInterestLabelList().isEmpty() && param.getDefaultLandingTab() < param.getInterestLabelList().size()) {
            C1EAQ c1eaqLIZIZ = ActivityOptionsCompat.LIZIZ(R.anim.slide_in_right, R.anim.slide_out_left, context);
            Intrinsics.checkNotNullExpressionValue(c1eaqLIZIZ, "makeCustomAnimation(...)");
            Bundle bundle = c1eaqLIZIZ.toBundle();
            Intent intent = new Intent(context, (Class<?>) InterestActivity.class);
            intent.putExtra("launch_param", param);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.interest.IInterestService
    public final void LIZJ(Context context, C1231950i3S param) {
        String aid;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null) {
            Iterator<T> it = param.LIZJ.iterator();
            while (it.hasNext()) {
                iAwemeServiceLJIJI.LLIIIZ((Aweme) it.next());
            }
        }
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        Aweme aweme = param.LIZIZ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        detailFeedParam.setAid(aid);
        detailFeedParam.setEnterFrom(param.LIZLLL);
        for (Map.Entry<String, Object> entry : param.LJ.entrySet()) {
            HashMap<String, String> logExtra = detailFeedParam.logExtra;
            Intrinsics.checkNotNullExpressionValue(logExtra, "logExtra");
            logExtra.put(entry.getKey(), entry.getValue().toString());
        }
        Object obj = param.LJ.get("cid");
        if ((obj instanceof String) && (str = (String) obj) != null && str.length() > 0) {
            detailFeedParam.setCid(str);
        }
        HashMap<String, String> extra = detailFeedParam.extra;
        Intrinsics.checkNotNullExpressionValue(extra, "extra");
        extra.put("detail_top_tile", param.LIZ);
        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
        detailFeedRouterBuildRoute.uiExtension(DetailTitleUiExtension.class);
        detailFeedRouterBuildRoute.dataExtension(CommonInterestDetailDataExtension.class, param);
        detailFeedRouterBuildRoute.open();
    }
}
