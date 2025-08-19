package com.bytedance.android.shopping.infeed.data;

import X.C337620D5h;
import android.os.SystemClock;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public final class InFeedQueryParam implements Serializable {
    public final String eSceneId;
    public final long generatedTime;
    public final List<String> innerActionList;
    public final String metaData;
    public final String productId;
    public final List<String> recFilterList;
    public final Map<String, Object> requestAddition;
    public final String sourceBtmToken;
    public final Map<String, Object> tracker;
    public final long uid;

    public final String getESceneId() {
        return this.eSceneId;
    }

    public final String getMetaData() {
        return this.metaData;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final Map<String, Object> getRequestAddition() {
        return this.requestAddition;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final Map<String, Object> getTracker() {
        return this.tracker;
    }

    public final long getUid() {
        return this.uid;
    }

    public final String getAuthorID() {
        String string;
        Object obj = this.requestAddition.get("author_id");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getBlockName() {
        String string;
        Object obj = this.requestAddition.get("block_name");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getCarrierSource() {
        Object obj = this.tracker.get("carrier_source");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getEcomEntranceForm() {
        Object obj = this.tracker.get("ecom_entrance_form");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getEnterFrom() {
        Object obj = this.tracker.get("enter_from");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getEnterFromMerge() {
        Object obj = this.tracker.get("enter_from_merge");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getInnerTitle() {
        String string;
        Object obj = this.requestAddition.get("inner_title");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getLastAction() {
        String string;
        Object obj = this.requestAddition.get("last_actions");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getMainImageAuthorId() {
        String string;
        Object obj = this.requestAddition.get("main_image_author_id");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getOutflowEcomType() {
        if (C337620D5h.LIZJ(getInnerTitle())) {
            return "product";
        }
        if (Intrinsics.areEqual(getProductActivityType(), "2")) {
            return "topic_activity2";
        }
        return "topic_activity3";
    }

    public final Integer getOutflowRank() {
        Object obj = this.tracker.get("outflow_order");
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        return null;
    }

    public final String getPackBlockName() {
        String string;
        Object obj = this.requestAddition.get("pack_block_name");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        if (string == null) {
            return "product_inner_head";
        }
        return string;
    }

    public final String getPageName() {
        Object obj = this.tracker.get("page_name");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getPrevPage() {
        Object obj = this.tracker.get("previous_page");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getProductSourcePage() {
        Object obj = this.tracker.get("product_source_page");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getRecRelated() {
        String string;
        Object obj = this.requestAddition.get("rec_related");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getRecommendInfo() {
        Object obj = this.tracker.get("recommend_info");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getRequestID() {
        Object obj = this.tracker.get("outer_reqid");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getSceneCode() {
        String string;
        Object obj = this.requestAddition.get("scene_code");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getSceneId() {
        String string;
        Object obj = this.requestAddition.get("scene_id");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getSourcePage() {
        Object obj = this.tracker.get("source_page");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getTabId() {
        Object obj = this.tracker.get("tab_id");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getTabName() {
        Object obj = this.tracker.get("tab_name");
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getTopicRecId() {
        String string;
        Object obj = this.requestAddition.get("topic_rec_id");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getVideoId() {
        String string;
        Object obj = this.requestAddition.get("video_id");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getProductActivityType() {
        String string;
        JSONObject jSONObjectOrNull;
        String strOptString;
        Object obj = this.tracker.get("label_info");
        if (obj == null || (string = obj.toString()) == null || (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(string)) == null || (strOptString = jSONObjectOrNull.optString("product_activity_type")) == null) {
            return "";
        }
        return strOptString;
    }

    public final String getRecFilters() {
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

    public final String getInnerActions() {
        List<String> list = this.innerActionList;
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (String str : this.innerActionList) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("1_2_");
                sb2.append(str);
                sb.append(StringBuilderCache.release(sb2));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.delete(sb.length() - 1, sb.length());
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    public final void appendRecFilters(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.recFilterList.addAll(ids);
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

    public InFeedQueryParam(String productId, String str, Map<String, ? extends Object> tracker, String metaData, Map<String, ? extends Object> requestAddition, String str2) {
        String string;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        Intrinsics.checkNotNullParameter(requestAddition, "requestAddition");
        this.productId = productId;
        this.eSceneId = str;
        this.tracker = tracker;
        this.metaData = metaData;
        this.requestAddition = requestAddition;
        this.sourceBtmToken = str2;
        this.generatedTime = SystemClock.uptimeMillis();
        ArrayList arrayList = new ArrayList();
        try {
            Object obj = requestAddition.get("rec_filters");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) ((obj == null || (string = obj.toString()) == null) ? "" : string), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            if (listSplit$default != null && !listSplit$default.isEmpty()) {
                arrayList.addAll(listSplit$default);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.inf8.dat.inf126", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.recFilterList = arrayList;
        this.innerActionList = new ArrayList();
        this.uid = this.generatedTime;
    }
}
