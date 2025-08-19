package com.bytedance.android.shopping.inflow.product.starter;

import X.C396401Zf;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ProductFeedParams implements Serializable {
    public final String carrierSource;
    public final String eSceneId;
    public final String enterFrom;
    public final String enterFromMerge;
    public final String metaParam;
    public final Uri openUri;
    public final String outflowRank;
    public final String pageName;
    public final String previousPage;
    public final String productId;
    public final String productSourcePage;
    public final String sourceBtmToken;
    public final String sourcePage;
    public final Map<String, String> tracker;

    public final String getCarrierSource() {
        return this.carrierSource;
    }

    public final String getESceneId() {
        return this.eSceneId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final Uri getOpenUri() {
        return this.openUri;
    }

    public final String getOutflowRank() {
        return this.outflowRank;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductSourcePage() {
        return this.productSourcePage;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final Map<String, String> getTracker() {
        return this.tracker;
    }

    public ProductFeedParams(Uri openUri) throws JSONException {
        Object obj;
        Intrinsics.checkNotNullParameter(openUri, "openUri");
        this.openUri = openUri;
        String queryParameter = openUri.getQueryParameter("product_id");
        this.productId = queryParameter == null ? "" : queryParameter;
        String queryParameter2 = openUri.getQueryParameter("previous_page");
        this.previousPage = queryParameter2 == null ? "" : queryParameter2;
        String queryParameter3 = openUri.getQueryParameter("outflow_rank");
        this.outflowRank = queryParameter3 == null ? "" : queryParameter3;
        this.sourceBtmToken = openUri.getQueryParameter("source_btm_token");
        try {
            String queryParameter4 = openUri.getQueryParameter("tracker");
            Map<String, Object> mapLIZIZ = C396401Zf.LIZIZ(JsonUtilKt.toJsonObject(queryParameter4 == null ? "" : queryParameter4));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((HashMap) mapLIZIZ).entrySet()) {
                if (entry.getValue() instanceof String) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put(key, (String) value);
                }
            }
            linkedHashMap.put("outflow_order", this.outflowRank);
            Result.m1866constructorimpl(linkedHashMap);
            obj = linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.inf6.pro14.sta17.pro225", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Map<String, String> map = (Map) (Result.m1872isFailureimpl(obj) ? MapsKt__MapsKt.emptyMap() : obj);
        this.tracker = map;
        String str = map.get("page_name");
        this.pageName = str == null ? "" : str;
        String str2 = map.get("enter_from_merge");
        this.enterFromMerge = str2 == null ? "" : str2;
        String str3 = map.get("enter_from");
        this.enterFrom = str3 == null ? "" : str3;
        String str4 = map.get("carrier_source");
        this.carrierSource = str4 == null ? "" : str4;
        String str5 = map.get("source_page");
        this.sourcePage = str5 == null ? "" : str5;
        String str6 = map.get("product_source_page");
        this.productSourcePage = str6 == null ? "" : str6;
        String str7 = map.get("ecom_scene_id");
        String str8 = str7 != null ? str7 : "";
        this.eSceneId = str8;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ecom_scene_id", str8);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        this.metaParam = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
