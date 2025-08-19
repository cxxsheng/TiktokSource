package com.ss.android.ugc.aweme.poi.experiment;

import X.C0UM9;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.locallife.aweme.groupon.api.IGroupPageConfigService;
import com.bytedance.locallife.aweme.groupon.container.api.GroupPageConfigService;
import com.bytedance.locallife.aweme.groupon.struct.PoiHalfScreenFilterConfig;
import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonParser;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@ABKey("life_share_reflow_to_nearby_with_nine")
/* loaded from: classes17.dex */
public final class NearbyShareReflowExperiment {
    public static final NearbyShareReflowExperiment LIZ = new NearbyShareReflowExperiment();

    @Group(isDefault = true, value = "默认值")
    public static final Map<String, Object> LIZIZ;
    public static final JSONObject LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        JSONObject jSONObject;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZIZ = linkedHashMap;
        Map map = (Map) ABManager.getInstance().getValueSafely(true, "life_share_reflow_to_nearby_with_nine", 31744, Map.class, linkedHashMap);
        JSONObject jSONObject2 = null;
        if (map != null) {
            try {
                JSONObject jSONObject3 = new JSONObject(map);
                Result.m1866constructorimpl(jSONObject3);
                jSONObject = jSONObject3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ex.NearbyShareReflowExperiment", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                jSONObject = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(jSONObject)) {
                jSONObject2 = jSONObject;
            }
            jSONObject2 = jSONObject2;
        }
        LIZJ = jSONObject2;
    }

    public final void LJFF(Map<String, String> newParams) throws JSONException {
        Intrinsics.checkNotNullParameter(newParams, "newParams");
        LIZ(newParams, new NearbyShareReflowExperiment$goodsLifeExtraHandle$1(this));
    }

    public final void LJIIIZ(Map<String, String> newParams) {
        Intrinsics.checkNotNullParameter(newParams, "newParams");
        LIZ(newParams, new NearbyShareReflowExperiment$poiLifeExtraHandle$1(this));
    }

    public static boolean LJI(String poiDetailSchema) {
        IGroupPageConfigService iGroupPageConfigServiceLIZIZ;
        Intrinsics.checkNotNullParameter(poiDetailSchema, "poiDetailSchema");
        try {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGroupPageConfigService.class, false);
            if (serviceFromMap != null) {
                iGroupPageConfigServiceLIZIZ = (IGroupPageConfigService) serviceFromMap;
            } else {
                iGroupPageConfigServiceLIZIZ = GroupPageConfigService.LIZIZ();
            }
            PoiHalfScreenFilterConfig poiHalfScreenFilterConfigLIZ = iGroupPageConfigServiceLIZIZ.LIZ();
            Uri uri = Uri.parse(poiDetailSchema);
            String queryParameter = uri.getQueryParameter("life_reflow_disable");
            if (queryParameter != null && Integer.parseInt(queryParameter) == 1) {
                return false;
            }
            String queryParameter2 = uri.getQueryParameter("id");
            String queryParameter3 = uri.getQueryParameter("poi_backend_type");
            String queryParameter4 = uri.getQueryParameter("biz_code");
            if (poiHalfScreenFilterConfigLIZ != null) {
                List<String> poiIdList = poiHalfScreenFilterConfigLIZ.getPoiIdList();
                List<String> poiBackendTypePrefixList = poiHalfScreenFilterConfigLIZ.getPoiBackendTypePrefixList();
                List<String> bizCodeList = poiHalfScreenFilterConfigLIZ.getBizCodeList();
                if (bizCodeList != null && CollectionsKt___CollectionsKt.contains(bizCodeList, queryParameter4)) {
                    return false;
                }
                if (poiBackendTypePrefixList != null && CollectionsKt___CollectionsKt.contains(poiBackendTypePrefixList, queryParameter3)) {
                    return false;
                }
                if (poiIdList != null) {
                    if (CollectionsKt___CollectionsKt.contains(poiIdList, queryParameter2)) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ex.NearbyShareReflowExperiment", "isNotContainsPoiHalfScreenFilter", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public static Integer LJIIIIZZ(Uri uri) {
        Object objCreateFailure;
        String queryParameter;
        Object obj = null;
        try {
            queryParameter = uri.getQueryParameter("request_params");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ex.NearbyShareReflowExperiment", "parseLandingPageType", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (queryParameter == null) {
            return null;
        }
        JsonParser jsonParser = new JsonParser();
        objCreateFailure = Integer.valueOf(jsonParser.parse(jsonParser.parse(queryParameter).getAsJsonObject().get("offline_param").getAsString()).getAsJsonObject().getAsJsonPrimitive("landing_page_type").getAsInt());
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Integer) obj;
    }

    public static String LIZIZ(String originUri) {
        boolean z;
        INearbyService iNearbyService;
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        if (!LJI(originUri)) {
            return originUri;
        }
        try {
            Uri uri = Uri.parse(originUri);
            NearbyShareReflowExperiment nearbyShareReflowExperiment = LIZ;
            Intrinsics.checkNotNull(uri);
            nearbyShareReflowExperiment.getClass();
            Integer numLJIIIIZZ = LJIIIIZZ(uri);
            if (Intrinsics.areEqual(uri.getHost(), "poi") && Intrinsics.areEqual(uri.getPath(), "/detail") && Intrinsics.areEqual(uri.getQueryParameter("enter_from"), "material_offline") && numLJIIIIZZ != null && numLJIIIIZZ.intValue() == 5) {
                z = true;
            } else {
                z = false;
            }
            if (uri.isHierarchical() && z) {
                ServiceManager serviceManager = ServiceManager.get();
                if (serviceManager != null && (iNearbyService = (INearbyService) serviceManager.getService(INearbyService.class)) != null) {
                    iNearbyService.LJIJJ(RSState.ROUTE_START, null, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "material_offline"), TuplesKt.to(Scene.SCENE_SERVICE, "poi")));
                }
                Uri.Builder builderBuildUpon = Uri.parse("aweme://nearby/enter_nearby_with_undertake").buildUpon();
                long jLJFF = DataTransferHelperKt.LJFF(uri.getQueryParameter("id"));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("subpage_url", originUri);
                builderBuildUpon.appendQueryParameter("open_sub_page", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                JSONObject jSONObjectLJ = LJ(16, jLJFF, InsertAwemeType.POI, "offline_scan", "offline_scan");
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                originUri = LIZLLL(jSONObjectLJ, string, new NearbyShareReflowExperiment$createNearbySchemeWithOfflinePoiScan$1$2(nearbyShareReflowExperiment));
                return originUri;
            }
            return originUri;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ex.NearbyShareReflowExperiment", "createNearbySchemeWithOfflinePoiScan", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            return originUri;
        }
    }

    public static void LIZJ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            Object objLJII = LJII(next, jSONObject);
            Object objLJII2 = LJII(next, jSONObject2);
            if ((objLJII instanceof JSONObject) && (objLJII2 instanceof JSONObject)) {
                LIZJ((JSONObject) objLJII, (JSONObject) objLJII2);
            } else {
                jSONObject.put(next, objLJII2);
            }
        }
    }

    public static Object LJII(String str, JSONObject jSONObject) {
        Object objOpt = jSONObject.opt(str);
        if (objOpt instanceof Double) {
            Number number = (Number) objOpt;
            if (number.doubleValue() % 1 == 0.0d) {
                return Integer.valueOf((int) number.doubleValue());
            }
            return objOpt;
        }
        return objOpt;
    }

    public static void LIZ(Map map, Function1 function1) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String str = (String) map.get("extra_log");
        String strOptString = null;
        if (str != null) {
            jSONObject = new JSONObject(str);
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            jSONObject2 = jSONObject.optJSONObject("all");
        } else {
            jSONObject2 = null;
        }
        String str2 = (String) map.get("open_sub_page");
        if (str2 != null) {
            strOptString = new JSONObject(str2).optString("subpage_url");
        }
        Uri uri = Uri.parse(strOptString);
        Intrinsics.checkNotNull(uri);
        String str3 = (String) function1.invoke(uri);
        if (jSONObject2 != null || str3 != null) {
            if (str3 == null) {
                str3 = "{}";
            }
            JSONObject jSONObject3 = new JSONObject(str3);
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject("{}");
            }
            LIZJ(jSONObject3, jSONObject2);
            if (jSONObject != null) {
                jSONObject.put("all", jSONObject3);
            }
            map.put("extra_log", String.valueOf(jSONObject));
        }
    }

    public static String LIZLLL(JSONObject target, String originUri, Function1 lifeExtraHandle) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(lifeExtraHandle, "lifeExtraHandle");
        JSONObject jSONObject = LIZJ;
        if (jSONObject == null) {
            return originUri;
        }
        try {
            LIZJ(jSONObject, target);
            Uri uri = Uri.parse(originUri);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                linkedHashMap.put(str, queryParameter);
            }
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                NearbyShareReflowExperiment nearbyShareReflowExperiment = LIZ;
                Intrinsics.checkNotNull(next);
                nearbyShareReflowExperiment.getClass();
                Object objLJII = LJII(next, jSONObject);
                if (objLJII != null) {
                    String string = objLJII.toString();
                    if (!linkedHashMap.containsKey(next)) {
                        linkedHashMap.put(next, string);
                    } else {
                        Object obj = null;
                        try {
                            String str2 = (String) linkedHashMap.get(next);
                            if (str2 != null) {
                                objCreateFailure = new JSONObject(str2);
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ex.NearbyShareReflowExperiment", "getFinalMergedUri", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
                        try {
                            objCreateFailure2 = new JSONObject(string);
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.ex.NearbyShareReflowExperiment", "getFinalMergedUri", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                            obj = objCreateFailure2;
                        }
                        JSONObject jSONObject3 = (JSONObject) obj;
                        if (jSONObject2 != null && jSONObject3 != null) {
                            LIZ.getClass();
                            LIZJ(jSONObject2, jSONObject3);
                            linkedHashMap.put(next, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                        } else {
                            linkedHashMap.put(next, string);
                        }
                    }
                }
            }
            lifeExtraHandle.invoke(linkedHashMap);
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                builderClearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            String string2 = builderClearQuery.build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ex.NearbyShareReflowExperiment", "getFinalMergedUri", "java/lang/Exception", ProfileManager.VERSION);
            return originUri;
        }
    }

    public static JSONObject LJ(int i, long j, InsertAwemeType insertAwemeType, String str, String str2) {
        Intrinsics.checkNotNullParameter(insertAwemeType, "insertAwemeType");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enter_from", str);
            jSONObject.put("enter_method", str2);
            jSONObject.put("first_pull_scene", String.valueOf(i));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("PromotionType", i);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("InsertAwemeId", j);
            jSONObject3.put("InsertAwemeType", insertAwemeType.getId());
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("Text", "刚刚在看");
            jSONObject3.put("InsertAwemeTag", jSONObject4);
            jSONArray.put(jSONObject3);
            jSONObject2.put("InsertItemInfo", jSONArray);
            int[] iArr = C0UM9.LIZ;
            int i2 = iArr[insertAwemeType.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    JSONArray jSONArray2 = new JSONArray();
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("PoiId", j);
                    jSONArray2.put(jSONObject5);
                    jSONObject2.put("PoiList", jSONArray2);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                JSONArray jSONArray3 = new JSONArray();
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("ProductId", j);
                jSONArray3.put(jSONObject6);
                jSONObject2.put("ProductList", jSONArray3);
            }
            jSONObject.put("feed_origin_gid_info", jSONObject2);
            JSONObject jSONObject7 = new JSONObject();
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("promotion_type", i);
            int i3 = iArr[insertAwemeType.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    jSONObject8.put("poi_id", j);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                jSONObject8.put("product_id", j);
            }
            jSONObject8.put("enter_from", str);
            jSONObject8.put("enter_method", str2);
            jSONObject7.put("promotion_info", jSONObject8);
            jSONObject.put("common_trans_info", jSONObject7);
            JSONObject jSONObject9 = new JSONObject();
            JSONObject jSONObject10 = new JSONObject();
            JSONObject jSONObject11 = new JSONObject();
            jSONObject11.put("target_id", String.valueOf(j));
            jSONObject10.put("close_animation", jSONObject11);
            jSONObject9.put("half_closed_action", jSONObject10);
            jSONObject.put("open_sub_page", jSONObject9);
            JSONObject jSONObject12 = new JSONObject();
            JSONObject jSONObject13 = new JSONObject();
            jSONObject13.put("scene_category_detail", str2);
            jSONObject12.put("all", jSONObject13);
            Result.m1866constructorimpl(jSONObject.put("extra_log", jSONObject12));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ex.NearbyShareReflowExperiment", "getNativeConfigJson", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }
}
