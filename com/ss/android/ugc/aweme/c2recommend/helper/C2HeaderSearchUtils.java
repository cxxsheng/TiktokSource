package com.ss.android.ugc.aweme.c2recommend.helper;

import android.content.Context;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class C2HeaderSearchUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(55));
    public static final String LIZIZ = "cache_sug_words";

    public static void LIZIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_square");
        eventMapBuilderNewBuilder.appendParam("previous_page", "homepage_square");
        eventMapBuilderNewBuilder.appendParam("group_id", SearchEntranceService.INSTANCE.getSearchC2VariableCollector().LJIIIIZZ("homepage_square"));
        String pageBtm = null;
        BtmPageInfo btmPageInfo = BtmSDK.INSTANCE.getBtmPageInfo(null);
        if (btmPageInfo != null) {
            pageBtm = btmPageInfo.getPageBtm();
        }
        eventMapBuilderNewBuilder.appendParam("btm", pageBtm);
        eventMapBuilderNewBuilder.appendParam("search_entrance_style", "icon");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pull_search", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.helper.C2HeaderSearchUtils", "com.ss.android.ugc.aweme.c2recommend.helper.C2HeaderSearchUtils", "mobPullSearch", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZ(Context context, Word word, String str) {
        String word2;
        Intrinsics.checkNotNullParameter(context, "context");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//search");
        if (word != null) {
            word2 = word.getWord();
        } else {
            word2 = null;
        }
        smartRouteBuildRoute.withParam("video_ph_word", word2);
        smartRouteBuildRoute.withParam("search_from", "homepage_square_search_bar_inner");
        smartRouteBuildRoute.withParam("enter_from", "homepage_square");
        smartRouteBuildRoute.withParam("search_entrance_style", str);
        smartRouteBuildRoute.withParam("is_search_button", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("previous_page", "homepage_square");
        SearchEntranceService searchEntranceService = SearchEntranceService.INSTANCE;
        if (searchEntranceService.getSearchC2VariableCollector().isEnable()) {
            searchEntranceService.getSearchC2VariableCollector().LJFF(smartRouteBuildRoute, null, "homepage_square");
        }
        smartRouteBuildRoute.open();
    }
}
