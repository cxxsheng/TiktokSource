package com.bytedance.android.shopping.deepfeed.data;

import android.os.SystemClock;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class DeepFeedQueryParam implements Serializable {

    @SerializedName("ab_values")
    public final Map<String, Object> abValues;

    @SerializedName("biz_code")
    public final String bizCode;

    @SerializedName("card_param")
    public final String cardParam;

    @SerializedName("ecom_scene_id")
    public final String eSceneId;

    @SerializedName("filters")
    public final String filters;
    public final List<String> filtersFromMall;
    public String firstCardProductId;
    public final long generatedTime;
    public final List<String> innerActionList;
    public final List<String> recFilterList;

    @SerializedName("rec_pass_params")
    public final Map<String, Object> requestAddition;

    @SerializedName("scene_code")
    public final String sceneCode;

    @SerializedName("share_element_view_id")
    public final String shareElementViewId;

    @SerializedName("source_btm_token")
    public final String sourceBtmToken;

    @SerializedName("tracker")
    public final Map<String, Object> tracker;

    @SerializedName("triggers")
    public final String triggers;
    public final long uid;

    public final Map<String, Object> getAbValues() {
        return this.abValues;
    }

    public final String getBizCode() {
        return this.bizCode;
    }

    public final String getCardParam() {
        return this.cardParam;
    }

    public final String getESceneId() {
        return this.eSceneId;
    }

    public final String getFilters() {
        return this.filters;
    }

    public final String getFirstCardProductId() {
        return this.firstCardProductId;
    }

    public final Map<String, Object> getRequestAddition() {
        return this.requestAddition;
    }

    public final String getSceneCode() {
        return this.sceneCode;
    }

    public final String getShareElementViewId() {
        return this.shareElementViewId;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final Map<String, Object> getTracker() {
        return this.tracker;
    }

    public final String getTriggers() {
        return this.triggers;
    }

    public final long getUid() {
        return this.uid;
    }

    public DeepFeedQueryParam() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public final String getCarrierSource() {
        Object obj;
        Map<String, Object> map = this.tracker;
        if (map != null && (obj = map.get("carrier_source")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getEcomEntranceForm() {
        Object obj;
        Map<String, Object> map = this.tracker;
        if (map != null && (obj = map.get("ecom_entrance_form")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getEnterFrom() {
        Object obj;
        Map<String, Object> map = this.tracker;
        if (map != null && (obj = map.get("enter_from")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getEnterFromMerge() {
        Object obj;
        Map<String, Object> map = this.tracker;
        if (map != null && (obj = map.get("enter_from_merge")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getLastAction() {
        Object obj;
        String string;
        Map<String, Object> map = this.requestAddition;
        if (map == null || (obj = map.get("last_actions")) == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final Integer getOutflowRank() {
        Object obj;
        Map<String, Object> map = this.tracker;
        if (map != null) {
            obj = map.get("outflow_order");
        } else {
            obj = null;
        }
        if (!(obj instanceof Integer)) {
            return null;
        }
        return (Integer) obj;
    }

    public final String getPageName() {
        Object obj;
        Map<String, Object> map = this.tracker;
        if (map != null && (obj = map.get("page_name")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getPrevPage() {
        Object obj;
        Map<String, Object> map = this.tracker;
        if (map != null && (obj = map.get("previous_page")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getProductSourcePage() {
        Object obj;
        Map<String, Object> map = this.tracker;
        if (map != null && (obj = map.get("product_source_page")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getRecommendInfo() {
        Object obj;
        Map<String, Object> map = this.tracker;
        if (map != null && (obj = map.get("recommend_info")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getRequestID() {
        Object obj;
        Map<String, Object> map = this.tracker;
        if (map != null && (obj = map.get("outer_reqid")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getSourcePage() {
        Object obj;
        Map<String, Object> map = this.tracker;
        if (map != null && (obj = map.get("source_page")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getTabId() {
        Object obj;
        Map<String, Object> map = this.tracker;
        if (map != null && (obj = map.get("tab_id")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getTabName() {
        Object obj;
        Map<String, Object> map = this.tracker;
        if (map != null && (obj = map.get("tab_name")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getProductActivityType() {
        Object obj;
        String string;
        JSONObject jSONObjectOrNull;
        String strOptString;
        Map<String, Object> map = this.tracker;
        if (map == null || (obj = map.get("label_info")) == null || (string = obj.toString()) == null || (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(string)) == null || (strOptString = jSONObjectOrNull.optString("product_activity_type")) == null) {
            return "";
        }
        return strOptString;
    }

    public final String allFilters() {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.filtersFromMall);
        arrayList.addAll(this.recFilterList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.delete(sb.length() - 1, sb.length());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String deepFeedFilters() {
        if (this.recFilterList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = this.recFilterList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.delete(sb.length() - 1, sb.length());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void setFirstCardProductId(String str) {
        this.firstCardProductId = str;
    }

    public final void appendFilters(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.recFilterList.add(id);
    }

    public final void appendInnerAction(String str) {
        if (str != null && str.length() != 0) {
            if (this.innerActionList.isEmpty()) {
                this.innerActionList.add(str);
            } else if (this.innerActionList.size() >= 5) {
                this.innerActionList.remove(0);
                this.innerActionList.add(str);
            } else {
                this.innerActionList.add(str);
            }
        }
    }

    public DeepFeedQueryParam(String str, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, ? extends Object> map3) {
        String str9 = str2;
        this.eSceneId = str;
        this.tracker = map;
        this.requestAddition = map2;
        this.filters = str9;
        this.sourceBtmToken = str3;
        this.bizCode = str4;
        this.sceneCode = str5;
        this.cardParam = str6;
        this.triggers = str7;
        this.shareElementViewId = str8;
        this.abValues = map3;
        this.generatedTime = SystemClock.uptimeMillis();
        this.recFilterList = new ArrayList();
        ArrayList arrayList = new ArrayList();
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) (str9 == null ? "" : str9), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty()) {
                arrayList.addAll(listSplit$default);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.deepfeed.dat.DeepFeedQueryParam", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.filtersFromMall = arrayList;
        this.innerActionList = new ArrayList();
        this.uid = this.generatedTime;
    }
}
