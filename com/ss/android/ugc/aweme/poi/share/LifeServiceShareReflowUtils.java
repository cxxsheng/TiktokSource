package com.ss.android.ugc.aweme.poi.share;

import X.C041T;
import X.C16KL;
import X.C235100ok;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.feed.service.NearbyFragmentType;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.poi.experiment.InsertAwemeType;
import com.ss.android.ugc.aweme.poi.experiment.NearbyShareReflowExperiment;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class LifeServiceShareReflowUtils {
    public static final LocalLifeShareReflow LIZ;
    public static final LocalLifeShareReflowScene LIZIZ;
    public static final LocalLifeShareReflowScene LIZJ;
    public static final LocalLifeShareReflowScene LIZLLL;
    public static final Lazy LJ;

    public static JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("IsLocalLifeVideo", 1);
        jSONObject.put("NearbyLandingType", 2);
        jSONObject.put("LandingTypeForAllPull", true);
        jSONObject.put("PromotionType", 24);
        return jSONObject;
    }

    static {
        LocalLifeShareReflow localLifeShareReflowLJIILLIIL;
        LocalLifeShareReflowScene localLifeShareReflowScene;
        LocalLifeShareReflowScene localLifeShareReflowScene2;
        List<LocalLifeShareReflowScene> listLIZ;
        List<LocalLifeShareReflowScene> listLIZ2;
        List<LocalLifeShareReflowScene> listLIZ3;
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        LocalLifeShareReflowScene localLifeShareReflowScene3 = null;
        if (poiSettingLIZ != null) {
            localLifeShareReflowLJIILLIIL = poiSettingLIZ.LJIILLIIL();
        } else {
            localLifeShareReflowLJIILLIIL = null;
        }
        LIZ = localLifeShareReflowLJIILLIIL;
        if (localLifeShareReflowLJIILLIIL != null && (listLIZ3 = localLifeShareReflowLJIILLIIL.LIZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ3) {
                if (Intrinsics.areEqual(((LocalLifeShareReflowScene) obj).getType(), ShareReflowSceneEnum.VIDEO.getValue())) {
                    arrayList.add(obj);
                }
            }
            localLifeShareReflowScene = (LocalLifeShareReflowScene) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
        } else {
            localLifeShareReflowScene = null;
        }
        LIZIZ = localLifeShareReflowScene;
        LocalLifeShareReflow localLifeShareReflow = LIZ;
        if (localLifeShareReflow != null && (listLIZ2 = localLifeShareReflow.LIZ()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listLIZ2) {
                if (Intrinsics.areEqual(((LocalLifeShareReflowScene) obj2).getType(), ShareReflowSceneEnum.POI.getValue())) {
                    arrayList2.add(obj2);
                }
            }
            localLifeShareReflowScene2 = (LocalLifeShareReflowScene) CollectionsKt___CollectionsKt.getOrNull(arrayList2, 0);
        } else {
            localLifeShareReflowScene2 = null;
        }
        LIZJ = localLifeShareReflowScene2;
        LocalLifeShareReflow localLifeShareReflow2 = LIZ;
        if (localLifeShareReflow2 != null && (listLIZ = localLifeShareReflow2.LIZ()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listLIZ) {
                if (Intrinsics.areEqual(((LocalLifeShareReflowScene) obj3).getType(), ShareReflowSceneEnum.GOODS_DETAIL.getValue())) {
                    arrayList3.add(obj3);
                }
            }
            localLifeShareReflowScene3 = (LocalLifeShareReflowScene) CollectionsKt___CollectionsKt.getOrNull(arrayList3, 0);
        }
        LIZLLL = localLifeShareReflowScene3;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(801));
    }

    public static boolean LJFF(String str) {
        boolean z;
        boolean z2;
        Integer numLIZIZ;
        LocalLifeShareReflowScene localLifeShareReflowScene;
        Integer numLIZ;
        if (NearbyServiceImpl.LIZIZ().LLJIJIL() != NearbyFragmentType.None) {
            z = true;
        } else {
            z = false;
        }
        if (!Intrinsics.areEqual(str, "scan") && !Intrinsics.areEqual(str, "life_service_web") && !Intrinsics.areEqual(str, "life_service_token")) {
            z2 = false;
        } else {
            z2 = true;
        }
        LocalLifeShareReflow localLifeShareReflow = LIZ;
        if (localLifeShareReflow == null || (numLIZIZ = localLifeShareReflow.LIZIZ()) == null || numLIZIZ.intValue() != 1 || (localLifeShareReflowScene = LIZLLL) == null || (numLIZ = localLifeShareReflowScene.LIZ()) == null || numLIZ.intValue() != 1 || !z2 || !z || !C235100ok.LIZ()) {
            return false;
        }
        return true;
    }

    public static boolean LJI(String str) {
        boolean z;
        boolean z2;
        Integer numLIZIZ;
        LocalLifeShareReflowScene localLifeShareReflowScene;
        Integer numLIZ;
        if (NearbyServiceImpl.LIZIZ().LLJIJIL() != NearbyFragmentType.None) {
            z = true;
        } else {
            z = false;
        }
        if (!Intrinsics.areEqual(str, "scan") && !Intrinsics.areEqual(str, "life_service_token") && !Intrinsics.areEqual(str, "life_service_web")) {
            z2 = false;
        } else {
            z2 = true;
        }
        LocalLifeShareReflow localLifeShareReflow = LIZ;
        if (localLifeShareReflow == null || (numLIZIZ = localLifeShareReflow.LIZIZ()) == null || numLIZIZ.intValue() != 1 || (localLifeShareReflowScene = LIZJ) == null || (numLIZ = localLifeShareReflowScene.LIZ()) == null || numLIZ.intValue() != 1 || !z2 || !z || !C235100ok.LIZ()) {
            return false;
        }
        return true;
    }

    public static String LIZJ(Uri originUri) {
        String strLIZJ;
        boolean z;
        String strLIZIZ;
        boolean z2;
        INearbyService iNearbyService;
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        LocalLifeShareReflowScene localLifeShareReflowScene = LIZLLL;
        if (localLifeShareReflowScene != null) {
            strLIZJ = localLifeShareReflowScene.LIZJ();
        } else {
            strLIZJ = null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(strLIZJ).buildUpon();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
        Uri.Builder builderBuildUpon2 = Uri.parse("aweme://poi/goodsdetail").buildUpon();
        Set<String> queryParameterNames = originUri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            String queryParameter = originUri.getQueryParameter(str);
            if (C041T.LIZ(str) && C041T.LIZ(queryParameter)) {
                builderBuildUpon2.appendQueryParameter(str, queryParameter);
            }
        }
        if (ABManager.getInstance().getIntValue(true, "life_share_reflow_to_nearby", 31744, 0) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                LocalLifeShareReflowScene localLifeShareReflowScene2 = LIZLLL;
                if (localLifeShareReflowScene2 != null) {
                    strLIZIZ = localLifeShareReflowScene2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                JSONObject jSONObject2 = new JSONObject(strLIZIZ);
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    builderBuildUpon2.appendQueryParameter(next, jSONObject2.optString(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sha.lif12", "ggoodetsc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        String string = builderBuildUpon2.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        jSONObject.put("subpage_url", string);
        builderBuildUpon.appendQueryParameter("open_sub_page", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        builderBuildUpon.appendQueryParameter("feed_origin_gid_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZIZ()));
        String queryParameter2 = originUri.getQueryParameter("activity_id");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        builderBuildUpon.appendQueryParameter("diamond_trans_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ(3, queryParameter2)));
        String string2 = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        NearbyShareReflowExperiment nearbyShareReflowExperiment = NearbyShareReflowExperiment.LIZ;
        nearbyShareReflowExperiment.getClass();
        if (NearbyShareReflowExperiment.LIZJ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager != null && (iNearbyService = (INearbyService) serviceManager.getService(INearbyService.class)) != null) {
                iNearbyService.LJIJJ(RSState.ROUTE_START, null, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "share"), TuplesKt.to(Scene.SCENE_SERVICE, "goods")));
            }
            return NearbyShareReflowExperiment.LIZLLL(NearbyShareReflowExperiment.LJ(24, DataTransferHelperKt.LJFF(originUri.getQueryParameter("activity_id")), InsertAwemeType.GOODS, "share", "share"), string2, new LifeServiceShareReflowUtils$getGoodsDetailSceneNearbySchema$1(nearbyShareReflowExperiment));
        }
        return string2;
    }

    public static String LIZLLL(Uri originUri) {
        String strLIZJ;
        boolean z;
        String strLIZIZ;
        boolean z2;
        INearbyService iNearbyService;
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        LocalLifeShareReflowScene localLifeShareReflowScene = LIZJ;
        if (localLifeShareReflowScene != null) {
            strLIZJ = localLifeShareReflowScene.LIZJ();
        } else {
            strLIZJ = null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(strLIZJ).buildUpon();
        Uri.Builder builderBuildUpon2 = Uri.parse("aweme://poi/detail").buildUpon();
        Set<String> queryParameterNames = originUri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            String queryParameter = originUri.getQueryParameter(str);
            if (C041T.LIZ(str) && C041T.LIZ(queryParameter)) {
                builderBuildUpon2.appendQueryParameter(str, queryParameter);
            }
        }
        if (ABManager.getInstance().getIntValue(true, "life_share_reflow_to_nearby", 31744, 0) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                LocalLifeShareReflowScene localLifeShareReflowScene2 = LIZJ;
                if (localLifeShareReflowScene2 != null) {
                    strLIZIZ = localLifeShareReflowScene2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                JSONObject jSONObject = new JSONObject(strLIZIZ);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    builderBuildUpon2.appendQueryParameter(next, jSONObject.optString(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sha.lif12", "gpoidetsc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        String string = builderBuildUpon2.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
        jSONObject2.put("subpage_url", string);
        builderBuildUpon.appendQueryParameter("open_sub_page", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        builderBuildUpon.appendQueryParameter("feed_origin_gid_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZIZ()));
        String queryParameter2 = originUri.getQueryParameter("id");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        builderBuildUpon.appendQueryParameter("diamond_trans_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ(2, queryParameter2)));
        String string2 = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        NearbyShareReflowExperiment nearbyShareReflowExperiment = NearbyShareReflowExperiment.LIZ;
        nearbyShareReflowExperiment.getClass();
        if (NearbyShareReflowExperiment.LIZJ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && NearbyShareReflowExperiment.LJI(string)) {
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager != null && (iNearbyService = (INearbyService) serviceManager.getService(INearbyService.class)) != null) {
                iNearbyService.LJIJJ(RSState.ROUTE_START, null, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "share"), TuplesKt.to(Scene.SCENE_SERVICE, "poi")));
            }
            return NearbyShareReflowExperiment.LIZLLL(NearbyShareReflowExperiment.LJ(24, DataTransferHelperKt.LJFF(originUri.getQueryParameter("id")), InsertAwemeType.POI, "share", "share"), string2, new LifeServiceShareReflowUtils$getPoiSceneNearbySchema$1(nearbyShareReflowExperiment));
        }
        return string2;
    }

    public static JSONObject LIZ(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("SceneType", "24");
        jSONObject.put("UndertakeStyleList", new JSONArray().put(0));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("BackendTypeSourceType", i);
        jSONObject2.put("BackendTypeSourceId", str);
        jSONObject.put("CustomizedInfo", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        return jSONObject;
    }

    public static boolean LJII(String str, String str2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer numLIZIZ;
        LocalLifeShareReflowScene localLifeShareReflowScene;
        Integer numLIZ;
        if (!Intrinsics.areEqual(str, "2") && !Intrinsics.areEqual(str, "13010")) {
            z = false;
        } else {
            z = true;
        }
        if (!Intrinsics.areEqual(str2, "scan") && !Intrinsics.areEqual(str2, "web") && !Intrinsics.areEqual(str2, "life_service_token")) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (NearbyServiceImpl.LIZIZ().LLJIJIL() != NearbyFragmentType.None) {
            z3 = true;
        } else {
            z3 = false;
        }
        LocalLifeShareReflow localLifeShareReflow = LIZ;
        if (localLifeShareReflow != null && (numLIZIZ = localLifeShareReflow.LIZIZ()) != null && numLIZIZ.intValue() == 1 && (localLifeShareReflowScene = LIZIZ) != null && (numLIZ = localLifeShareReflowScene.LIZ()) != null && numLIZ.intValue() == 1 && z && z2 && z3 && C235100ok.LIZ()) {
            return true;
        }
        return false;
    }

    public static String LJ(Uri originUri, String aid) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        Intrinsics.checkNotNullParameter(aid, "aid");
        LocalLifeShareReflowScene localLifeShareReflowScene = LIZIZ;
        if (localLifeShareReflowScene != null) {
            strLIZJ = localLifeShareReflowScene.LIZJ();
        } else {
            strLIZJ = null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(strLIZJ).buildUpon();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://aweme/detail/");
        sb.append(aid);
        Uri.Builder builderBuildUpon2 = Uri.parse(StringBuilderCache.release(sb)).buildUpon();
        Set<String> queryParameterNames = originUri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            String queryParameter = originUri.getQueryParameter(str);
            if (C041T.LIZ(str) && C041T.LIZ(queryParameter)) {
                builderBuildUpon2.appendQueryParameter(str, queryParameter);
            }
        }
        String string = builderBuildUpon2.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        jSONObject.put("subpage_url", string);
        builderBuildUpon.appendQueryParameter("open_sub_page", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        builderBuildUpon.appendQueryParameter("feed_origin_gid_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZIZ()));
        builderBuildUpon.appendQueryParameter("diamond_trans_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ(1, aid)));
        String string2 = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
