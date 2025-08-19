package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import X.C19868312hi;
import X.C20231413zB;
import X.C20231713zE;
import X.C3153014a;
import X.C3287019e;
import X.C807910Vfu;
import X.C807920Vfv;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParamKt;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderInfo;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.RouterService_extension;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class MiniAppLandingPageUtil {
    public static final ArrayList<String> LIZ = new ArrayList<>();

    public static void LJ(MiniAppLandingPageActivityV2 context, String appId, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, schema);
            Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
            RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroApp, appId));
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.v2.min16", "opsc", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RouterService#open occurred ofg exception! err=");
            sb.append(e);
            BdpLogger.i("MiniAppLandingPageUtil", StringBuilderCache.release(sb));
        }
    }

    public static void LJI(final String userId, final MiniAppOrderInfo miniAppOrderInfo, final boolean z, final boolean z2) {
        final String cardId;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(miniAppOrderInfo, "miniAppOrderInfo");
        if (!C3153014a.LIZ() || (cardId = miniAppOrderInfo.getCardId()) == null) {
            return;
        }
        BdpPool.execute(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageUtil$setLandingPageDeepRelationData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                boolean zOptBoolean;
                boolean zOptBoolean2;
                boolean z3;
                JSONObject jSONObjectOptJSONObject;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("miniapp_landing_page_deep_relation_native_key_");
                sb.append(userId);
                String strRelease = StringBuilderCache.release(sb);
                C807910Vfu c807910Vfu = C807920Vfv.LIZ;
                JSONObject jSONObject = AnchorV3PromotionRequestParamKt.toJSONObject(c807910Vfu.LIZ(strRelease, ""));
                boolean z4 = false;
                if (jSONObject.has(miniAppOrderInfo.getCardId()) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(miniAppOrderInfo.getCardId())) != null) {
                    zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("is_showed", false);
                    zOptBoolean = jSONObjectOptJSONObject.optBoolean("is_clicked", false);
                } else {
                    zOptBoolean = false;
                    zOptBoolean2 = false;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("undertake", miniAppOrderInfo.getUndertake());
                jSONObject2.put(Constants.APP_ID, miniAppOrderInfo.getAppId());
                if (!zOptBoolean2 && !z) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                jSONObject2.put("is_showed", z3);
                if (zOptBoolean || z2) {
                    z4 = true;
                }
                jSONObject2.put("is_clicked", z4);
                jSONObject2.put("card_type", miniAppOrderInfo.getCardType());
                jSONObject2.put("extra_data", miniAppOrderInfo.getExtra());
                jSONObject.put(cardId, jSONObject2);
                c807910Vfu.LIZIZ(strRelease, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(int i, String logExtra, j1 collectedMiniAppAdapter, HomePageLandingParam homePageLandingParam) {
        boolean z;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(collectedMiniAppAdapter, "collectedMiniAppAdapter");
        Intrinsics.checkNotNullParameter(homePageLandingParam, "homePageLandingParam");
        if (collectedMiniAppAdapter.getItemCount() == 0) {
            z = true;
        } else {
            z = false;
        }
        C20231413zB.LJIILIIL(i, collectedMiniAppAdapter.getItemCount(), "collect_use", z);
        int itemCount = collectedMiniAppAdapter.getItemCount();
        for (int i2 = 0; i2 < itemCount; i2++) {
            LandingPageMiniAppInfo landingPageMiniAppInfo = collectedMiniAppAdapter.h.get(i2);
            Pair[] pairArr = new Pair[9];
            pairArr[0] = TuplesKt.to("if_more_detail", "0");
            String index = landingPageMiniAppInfo.getIndex();
            String str = "";
            if (index == null) {
                index = "";
            }
            pairArr[1] = TuplesKt.to("order", index);
            pairArr[2] = TuplesKt.to("homepage_enter_from", homePageLandingParam.getHomepageEnterFrom());
            pairArr[3] = TuplesKt.to("homepage_enter_method", homePageLandingParam.getHomepageEnterMethod());
            pairArr[4] = TuplesKt.to("homepage_entrance_status", homePageLandingParam.getHomepageEntranceStatus());
            pairArr[5] = TuplesKt.to("homepage_group_id", homePageLandingParam.getHomepageGroupId());
            pairArr[6] = TuplesKt.to("homepage_biz_id", homePageLandingParam.getHomepageBizId());
            pairArr[7] = TuplesKt.to("homepage_component_id", homePageLandingParam.getHomepageComponentId());
            pairArr[8] = TuplesKt.to("sidebar_card_recommend", homePageLandingParam.getHomepageRightRecommend());
            C20231413zB.LJJIIZ("collection", i, landingPageMiniAppInfo, logExtra, MapsKt__MapsKt.mapOf(pairArr));
            if (!C3287019e.LIZ()) {
                ArrayList<String> arrayList = LIZ;
                if (!CollectionsKt___CollectionsKt.contains(arrayList, landingPageMiniAppInfo.getAppId())) {
                    String appId = landingPageMiniAppInfo.getAppId();
                    if (appId != null) {
                        str = appId;
                    }
                    arrayList.add(str);
                    MiniAppServiceProxy.inst().getService().preloadMiniApp(landingPageMiniAppInfo.getSchema());
                }
            }
        }
    }

    public static String LIZJ(int i, String subSource, String str, HomePageLandingParam homePageLandingParam) {
        boolean z;
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(subSource, "subSource");
        Intrinsics.checkNotNullParameter(homePageLandingParam, "homePageLandingParam");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (str == null) {
                return "";
            }
            return str;
        }
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.v2.min16", "glyur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        if (uri == null) {
            return str;
        }
        try {
            objCreateFailure2 = Uri.parse(URLDecoder.decode(uri.getQueryParameter("url"), "UTF-8"));
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.lan1.v2.min16", "glyur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        Uri uri2 = (Uri) obj;
        if (uri2 == null) {
            return str;
        }
        Uri uriBuild = uri2.buildUpon().appendQueryParameter("enter_from", String.valueOf(i)).appendQueryParameter("sub_source", subSource).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str2 : queryParameterNames) {
            if (!Intrinsics.areEqual(str2, "url")) {
                builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
        }
        builderClearQuery.appendQueryParameter("url", string);
        Uri uriBuild2 = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
        Uri uriBuild3 = uriBuild2.buildUpon().appendQueryParameter("enter_from", String.valueOf(i)).appendQueryParameter("homepage_param_dict", homePageLandingParam.toJson()).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild3, "build(...)");
        String string2 = uriBuild3.buildUpon().build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public static void LJFF(int i, String logExtra, j1 recentUsedMiniAppAdapter, HomePageLandingParam homePageLandingParam) {
        boolean z;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(recentUsedMiniAppAdapter, "recentUsedMiniAppAdapter");
        Intrinsics.checkNotNullParameter(homePageLandingParam, "homePageLandingParam");
        if (recentUsedMiniAppAdapter.getItemCount() == 0) {
            z = true;
        } else {
            z = false;
        }
        C20231413zB.LJIILIIL(i, recentUsedMiniAppAdapter.getItemCount(), "recently_use", z);
        int itemCount = recentUsedMiniAppAdapter.getItemCount();
        for (int i2 = 0; i2 < itemCount; i2++) {
            LandingPageMiniAppInfo landingPageMiniAppInfo = recentUsedMiniAppAdapter.h.get(i2);
            Pair[] pairArr = new Pair[9];
            pairArr[0] = TuplesKt.to("if_more_detail", "0");
            String index = landingPageMiniAppInfo.getIndex();
            String str = "";
            if (index == null) {
                index = "";
            }
            pairArr[1] = TuplesKt.to("order", index);
            pairArr[2] = TuplesKt.to("homepage_enter_from", homePageLandingParam.getHomepageEnterFrom());
            pairArr[3] = TuplesKt.to("homepage_enter_method", homePageLandingParam.getHomepageEnterMethod());
            pairArr[4] = TuplesKt.to("homepage_entrance_status", homePageLandingParam.getHomepageEntranceStatus());
            pairArr[5] = TuplesKt.to("homepage_group_id", homePageLandingParam.getHomepageGroupId());
            pairArr[6] = TuplesKt.to("homepage_biz_id", homePageLandingParam.getHomepageBizId());
            pairArr[7] = TuplesKt.to("homepage_component_id", homePageLandingParam.getHomepageComponentId());
            pairArr[8] = TuplesKt.to("sidebar_card_recommend", homePageLandingParam.getHomepageRightRecommend());
            C20231413zB.LJJIIZ("recently", i, landingPageMiniAppInfo, logExtra, MapsKt__MapsKt.mapOf(pairArr));
            if (!C3287019e.LIZ()) {
                ArrayList<String> arrayList = LIZ;
                if (!CollectionsKt___CollectionsKt.contains(arrayList, landingPageMiniAppInfo.getAppId())) {
                    String appId = landingPageMiniAppInfo.getAppId();
                    if (appId != null) {
                        str = appId;
                    }
                    arrayList.add(str);
                    MiniAppServiceProxy.inst().getService().preloadMiniApp(landingPageMiniAppInfo.getSchema());
                }
            }
        }
    }

    public static void LJII(String userId, int i, String logExtra, MiniAppOrderInfo miniAppOrderInfo, HomePageLandingParam homePageLandingParam) {
        C20231713zE c20231713zE;
        String str;
        String strLIZIZ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(miniAppOrderInfo, "miniAppOrderInfo");
        Intrinsics.checkNotNullParameter(homePageLandingParam, "homePageLandingParam");
        if (!miniAppOrderInfo.isShowed()) {
            miniAppOrderInfo.setShowed(true);
            LJI(userId, miniAppOrderInfo, true, false);
        }
        LandingPageMiniAppInfo toMiniAppInfo = miniAppOrderInfo.parseToMiniAppInfo();
        String str2 = ProfileManager.VERSION;
        String strLIZJ = null;
        try {
            c20231713zE = (C20231713zE) GsonUtil.fromJson(miniAppOrderInfo.getLogExtra(), C20231713zE.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.com.uti.lan3", "mplanpagdeemod2sv2", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            c20231713zE = null;
        }
        String str3 = "";
        switch (miniAppOrderInfo.getStyle()) {
            case 1:
                str = "order";
                break;
            case 2:
                if (miniAppOrderInfo.getType() == 1) {
                    str = "micro_app_use";
                    break;
                } else {
                    str = "micro_game_use";
                    break;
                }
            case 3:
            case 4:
            case 5:
            case 6:
                str = "coupon";
                break;
            default:
                str = "";
                break;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", C20231413zB.LJII(i));
        eventMapBuilderNewBuilder.appendParam("order", miniAppOrderInfo.getIndex());
        eventMapBuilderNewBuilder.appendParam("mp_tag", miniAppOrderInfo.getTag());
        eventMapBuilderNewBuilder.appendParam("mp_id", miniAppOrderInfo.getAppId());
        eventMapBuilderNewBuilder.appendParam("mp_condition", miniAppOrderInfo.getOrderStatusTag());
        if (c20231713zE != null) {
            strLIZIZ = c20231713zE.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("if_insert", strLIZIZ);
        if (c20231713zE != null) {
            strLIZ = c20231713zE.LIZ();
        } else {
            strLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("insert_reason", strLIZ);
        if (c20231713zE != null) {
            strLIZJ = c20231713zE.LIZJ();
        }
        eventMapBuilderNewBuilder.appendParam("module_type", strLIZJ);
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("show_reason", str);
        eventMapBuilderNewBuilder.appendParam("main_title", miniAppOrderInfo.getMainTitle());
        eventMapBuilderNewBuilder.appendParam("sub_title", miniAppOrderInfo.getSubTitle());
        eventMapBuilderNewBuilder.appendParam("if_more_detail", "0");
        if (!miniAppOrderInfo.isAuto()) {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("if_auto", str2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C20231413zB.LJJIIZI("mp_landing_page_deep_module_show", mapBuilder);
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("if_more_detail", "0");
        Object index = miniAppOrderInfo.getIndex();
        if (index == null) {
            index = 0;
        }
        pairArr[1] = TuplesKt.to("order", index.toString());
        pairArr[2] = TuplesKt.to("homepage_enter_from", homePageLandingParam.getHomepageEnterFrom());
        pairArr[3] = TuplesKt.to("homepage_enter_method", homePageLandingParam.getHomepageEnterMethod());
        pairArr[4] = TuplesKt.to("homepage_entrance_status", homePageLandingParam.getHomepageEntranceStatus());
        pairArr[5] = TuplesKt.to("homepage_group_id", homePageLandingParam.getHomepageGroupId());
        pairArr[6] = TuplesKt.to("homepage_biz_id", homePageLandingParam.getHomepageBizId());
        pairArr[7] = TuplesKt.to("homepage_component_id", homePageLandingParam.getHomepageComponentId());
        pairArr[8] = TuplesKt.to("sidebar_card_recommend", homePageLandingParam.getHomepageRightRecommend());
        C20231413zB.LJJIIZ("deep_module", i, toMiniAppInfo, logExtra, MapsKt__MapsKt.mapOf(pairArr));
        if (!C3287019e.LIZ()) {
            ArrayList<String> arrayList = LIZ;
            if (!CollectionsKt___CollectionsKt.contains(arrayList, toMiniAppInfo.getAppId())) {
                String appId = toMiniAppInfo.getAppId();
                if (appId != null) {
                    str3 = appId;
                }
                arrayList.add(str3);
                MiniAppServiceProxy.inst().getService().preloadMiniApp(miniAppOrderInfo.getSchema());
            }
        }
    }

    public static void LIZLLL(LandingPageMiniAppInfo miniAppInfo, MiniAppLandingPageActivityV2 context, int i, String location, String logExtra, Map map) {
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.enterFrom(C20231413zB.LIZLLL(i));
        builder.scene(C20231413zB.LJ(i));
        builder.position(location);
        String strLJFF = C20231413zB.LJFF(miniAppInfo, location, i, logExtra, map, null);
        if (strLJFF == null) {
            strLJFF = miniAppInfo.getSchema();
        }
        String strLIZLLL = C20231413zB.LIZLLL(i);
        com.ss.android.ugc.aweme.miniapp_distribute.a aVarLIZIZ = MiniAppDistributeService.LJ().LIZIZ(new C19868312hi(C20231413zB.LJ(i), location, strLIZLLL, C20231413zB.LIZIZ(i), C20231413zB.LIZ(i), location, DistributeType.NATIVE));
        aVarLIZIZ.LIZ = strLJFF;
        aVarLIZIZ.LIZIZ = builder.build();
        aVarLIZIZ.LIZ(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageActivityV2 r12, int r13, java.lang.String r14, java.lang.String r15, com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppDiamondInfo r16, com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam r17) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageUtil.LIZIZ(com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageActivityV2, int, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppDiamondInfo, com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam):void");
    }
}
