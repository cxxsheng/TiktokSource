package com.ss.android.ugc.aweme.hubble.feed.router;

import X.C1170670gSc;
import X.C1217990hgw;
import X.C1218000hgx;
import X.C1218010hgy;
import X.C1224800hrv;
import X.C1230240i0h;
import Y.ACallableS121S0200000_26;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hubble.feed.mob.HubbleInnerMobExtension;
import com.ss.android.ugc.aweme.hubble.feed.utils.C2MiddlePageRounterKt;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class OpenAwemeDetail {
    public static String LIZ = "";

    public static void LIZ(C2CardContext cardContext) {
        FragmentActivity fragmentActivity;
        Aweme aweme;
        String previousPage;
        String shareUrl;
        String aid;
        String extra;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Context context = cardContext.c.getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (aweme = cardContext.l) == null) {
            return;
        }
        String aid2 = aweme.getAid();
        SearchEnterParam searchEnterParamLIZJ = C1230240i0h.LIZJ(fragmentActivity);
        if (searchEnterParamLIZJ == null || (previousPage = searchEnterParamLIZJ.getPreviousPage()) == null) {
            previousPage = "deeplink";
        }
        LIZ = C2MiddlePageRounterKt.LIZ(cardContext);
        Context context2 = cardContext.c.getContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://aweme/detail/");
        sb.append(aid2);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context2, StringBuilderCache.release(sb));
        smartRouteBuildRoute.withParam("react_session_id", LIZ);
        smartRouteBuildRoute.withParam("page_type", "search_middle_page");
        smartRouteBuildRoute.withParam("refer", "search_middle_page");
        smartRouteBuildRoute.withParam("video_from", "from_search_double_list");
        smartRouteBuildRoute.withParam(DetailFeedMobExtension.class.getCanonicalName(), HubbleInnerMobExtension.class);
        String str = C1224800hrv.LIZLLL;
        Integer numValueOf = Integer.valueOf(cardContext.LIZ());
        String strLIZJ = C2MiddlePageRounterKt.LIZJ(cardContext.j);
        String strLIZLLL = C1230240i0h.LIZLLL(cardContext.l);
        Aweme aweme2 = cardContext.l;
        String str2 = "";
        if (aweme2 == null || (shareUrl = aweme2.getShareUrl()) == null) {
            shareUrl = "";
        }
        C1218000hgx c1218000hgx = new C1218000hgx(new C1218010hgy("search_middle_page", "first", str, numValueOf, strLIZJ, strLIZLLL, shareUrl, previousPage, new C1170670gSc(LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(405))).toString()));
        String str3 = LIZ;
        Aweme aweme3 = cardContext.l;
        if (aweme3 == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        Aweme aweme4 = cardContext.l;
        if (aweme4 != null && (extra = aweme4.getExtra()) != null) {
            str2 = extra;
        }
        smartRouteBuildRoute.withParam("feed_param_extra", GsonProtectorUtils.toJson(new Gson(), new C1217990hgw(str3, aid, 0, "search_middle_page", str2, c1218000hgx)));
        smartRouteBuildRoute.withParam("feed_param_log_extra", GsonProtectorUtils.toJson(new Gson(), c1218000hgx));
        Task.call(new ACallableS121S0200000_26(cardContext, fragmentActivity, smartRouteBuildRoute, 4));
    }
}
