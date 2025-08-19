package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC878150YQg;
import X.C0YEY;
import X.C0YEZ;
import X.C0YR2;
import X.C1166420gLl;
import X.C562600LvD;
import X.C600602Ft;
import X.C873200Y7f;
import X.C878160YQh;
import X.C892800YtX;
import X.InterfaceC874970YEa;
import X.InterfaceC875000YEd;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.IXContextProvider;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.detail.model.DetailCityCardModel;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XEnterSearchVideoListMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.util.SearchMixFeedMobHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes15.dex */
public final class XEnterSearchVideoListMethod extends C0YEY implements StatefulMethod, ByteXGenericLifecycleObserver {
    public boolean d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 745));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.d) {
            this.d = false;
            ComponentActivity componentActivity = (ComponentActivity) this.e.getValue();
            if (componentActivity != null) {
                componentActivity.getLifecycle().removeObserver(this);
            }
            C0YR2.LJII(SearchResultActivity.M);
        }
    }

    public static void LIZJ(C0YEZ c0yez) {
        String string;
        String string2;
        Object objLIZ;
        String string3;
        Object objLIZ2;
        Object objLIZ3;
        DetailCityCardModel detailCityCardModel = new DetailCityCardModel();
        detailCityCardModel.LJJI().LIZ = c0yez.getAla_src();
        detailCityCardModel.LJJI().LIZIZ = c0yez.getKeyword();
        detailCityCardModel.LJJI().LJFF = 0L;
        Map<String, Object> city_info = c0yez.getCity_info();
        C873200Y7f c873200Y7fLJJI = detailCityCardModel.LJJI();
        String str = "";
        if (city_info == null || (objLIZ3 = C600602Ft.LIZ(city_info, "city_id")) == null || (string = objLIZ3.toString()) == null) {
            string = "";
        }
        c873200Y7fLJJI.LIZJ = string;
        C873200Y7f c873200Y7fLJJI2 = detailCityCardModel.LJJI();
        if (city_info == null || (objLIZ2 = C600602Ft.LIZ(city_info, "tab_id")) == null || (string2 = objLIZ2.toString()) == null) {
            string2 = "";
        }
        c873200Y7fLJJI2.LIZLLL = string2;
        C873200Y7f c873200Y7fLJJI3 = detailCityCardModel.LJJI();
        if (city_info != null && (objLIZ = C600602Ft.LIZ(city_info, "collection_id")) != null && (string3 = objLIZ.toString()) != null) {
            str = string3;
        }
        c873200Y7fLJJI3.LJ = str;
        C562600LvD.LIZ = detailCityCardModel;
    }

    public final void LIZLLL(C0YEZ c0yez) {
        int iIntValue;
        ItemMobParam itemMobParamLIZ;
        String search_id;
        String search_result_id;
        String search_result_page;
        Bundle bundle = new Bundle();
        bundle.putString("video_from", "from_city_card");
        bundle.putString("previous_page", "from_city_card");
        bundle.putBoolean("report_play_time_in_detail", true);
        bundle.putInt("page_type", 9);
        bundle.putString("search_keyword", c0yez.getKeyword());
        InterfaceC874970YEa log = c0yez.getLog();
        int iHashCode = 0;
        if (log != null) {
            bundle.putString("refer", log.getEnter_from());
            bundle.putString("enter_from", log.getEnter_from());
            Number rank = log.getRank();
            if (rank != null) {
                Integer numValueOf = Integer.valueOf(rank.intValue());
                if (numValueOf.intValue() >= 0 && (itemMobParamLIZ = SearchMixFeedMobHelper.LIZ(SearchResultActivity.M, (iIntValue = numValueOf.intValue()))) != null) {
                    ComponentActivity componentActivity = (ComponentActivity) this.e.getValue();
                    if (componentActivity != null) {
                        componentActivity.getLifecycle().addObserver(this);
                    }
                    String enter_from = log.getEnter_from();
                    if (enter_from != null && (search_id = log.getSearch_id()) != null && (search_result_id = log.getSearch_result_id()) != null && (search_result_page = log.getSearch_result_page()) != null) {
                        C878160YQh c878160YQh = C878160YQh.LIZ;
                        itemMobParamLIZ.LJIIZILJ = iIntValue;
                        itemMobParamLIZ.LJII = enter_from;
                        itemMobParamLIZ.LJIIL = search_id;
                        itemMobParamLIZ.LJIL = new ALambdaS63S1000000_12(search_result_id, 44);
                        itemMobParamLIZ.LJIIJJI(AFLambdaS362S0000000_9.get$arr$(107));
                        AFLambdaS353S0000000_1 provider = AFLambdaS353S0000000_1.get$arr$(148);
                        Intrinsics.checkNotNullParameter(provider, "provider");
                        itemMobParamLIZ.LJJII = provider;
                        itemMobParamLIZ.LJJIII = new ALambdaS63S1000000_12(search_result_page, 45);
                        c878160YQh.LIZ(itemMobParamLIZ);
                        AbstractC878150YQg abstractC878150YQg = new AbstractC878150YQg() { // from class: X.0YEc
                            @Override // X.AbstractC878150YQg
                            public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
                                String string;
                                if (itemMobParam == null || (string = Integer.valueOf(itemMobParam.LJIIZILJ).toString()) == null) {
                                    return "";
                                }
                                return string;
                            }
                        };
                        C0YR2.LJI("video_play", "rank", abstractC878150YQg, SearchResultActivity.M);
                        C0YR2.LJI("play_time", "rank", abstractC878150YQg, SearchResultActivity.M);
                        C0YR2.LJI("video_play_finish", "rank", abstractC878150YQg, SearchResultActivity.M);
                    }
                }
            }
        }
        Context topActivity = (Context) this.e.getValue();
        if (topActivity == null && (topActivity = ActivityStack.getTopActivity()) == null) {
            iHashCode = -1;
        } else {
            Activity activityByContext = AhaUtil.Companion.activity().getActivityByContext(topActivity);
            if (activityByContext != null) {
                iHashCode = activityByContext.hashCode();
            }
        }
        bundle.putInt("enter_from_hash_code", iHashCode);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(topActivity, "//aweme/detail");
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.0YEb
            @Override // com.bytedance.router.OpenResultCallback
            public final void onActionResult(Object obj) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onIntercept(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMatched(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMissed(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
                this.LIZ.d = true;
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onFail(String str, String str2) {
                XEnterSearchVideoListMethod xEnterSearchVideoListMethod = this.LIZ;
                ComponentActivity componentActivity2 = (ComponentActivity) xEnterSearchVideoListMethod.e.getValue();
                if (componentActivity2 != null) {
                    componentActivity2.getLifecycle().removeObserver(xEnterSearchVideoListMethod);
                }
                C0YR2.LJII(SearchResultActivity.M);
            }
        });
        smartRouteBuildRoute.open();
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        IXContextProvider provider;
        IBulletContainer iBulletContainer;
        String sessionId;
        C0YEZ params = (C0YEZ) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            if (Intrinsics.areEqual(params.getAla_src(), "douyin_l3_city_card")) {
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(IBulletContainer.class)) != null && (iBulletContainer = (IBulletContainer) provider.provideInstance()) != null && (sessionId = iBulletContainer.getSessionId()) != null) {
                    EventBusWrapper.post(new C892800YtX(sessionId, null));
                }
                LIZJ(params);
                LIZLLL(params);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC875000YEd.class)), null, 2, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xen1", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "EnterSearchVideoListMethod");
            String message = e.getMessage();
            if (message == null) {
                message = "enterSearchVideoList";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
