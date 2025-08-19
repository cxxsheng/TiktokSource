package com.ss.android.ugc.aweme.search.utils;

import X.C0YXW;
import X.C1BGD;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.base.module.player.extension.SearchFeedParam;
import com.ss.android.ugc.aweme.base.module.player.extension.SearchInnerReRankDataExtension;
import com.ss.android.ugc.aweme.base.module.player.extension.SearchMobExtension;
import com.ss.android.ugc.aweme.base.module.player.extension.SearchRenderFirstFrameExtension;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchRouter {
    public static final SearchRouter LIZ = new SearchRouter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(554));

    public static C0YXW LIZIZ(SearchRouter searchRouter, Context context) {
        searchRouter.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        return new C0YXW(context, "//aweme/detail", "");
    }

    public static C0YXW LIZ(SearchRouter searchRouter, Context context, String url) {
        searchRouter.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return new C0YXW(context, url, "");
    }

    public static void LIZJ(Aweme aweme, View view, Context context, SearchInnerReRankModel listModel, Bundle bundle) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listModel, "listModel");
        SearchFeedParam searchFeedParam = new SearchFeedParam();
        searchFeedParam.setAid(aweme.getAid());
        searchFeedParam.setEnterFrom("homepage_search_result");
        searchFeedParam.setEventType("homepage_search_result");
        searchFeedParam.setSearchInnerReRank(true);
        String aid = aweme.getAid();
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        detailFeedRouterBuildRoute.feedParam(searchFeedParam);
        detailFeedRouterBuildRoute.dataExtension(SearchInnerReRankDataExtension.class, listModel);
        detailFeedRouterBuildRoute.mobExtension(SearchMobExtension.class);
        detailFeedRouterBuildRoute.componentExtension(SearchRenderFirstFrameExtension.class);
        if (aid != null && view != null) {
            detailFeedRouterBuildRoute.animConfig(new C1BGD(aweme, view, false, false, false, false, null, false, 252));
        }
        detailFeedRouterBuildRoute.withParam("exit_scale_in_duration", 100L);
        detailFeedRouterBuildRoute.withParam("EZ_SINGLETON_NOT_RELEASE_WHEN_REBUILD", true);
        detailFeedRouterBuildRoute.withParam(bundle);
        detailFeedRouterBuildRoute.open();
    }
}
