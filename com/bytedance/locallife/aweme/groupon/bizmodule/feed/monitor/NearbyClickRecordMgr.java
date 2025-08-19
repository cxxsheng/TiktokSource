package com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor;

import X.C1002310c54;
import X.C972830bJW;
import X.C975530bNs;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.GrouponTabFeedsSettings;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyClickRecordMgr {
    public static final C972830bJW<NearbyClickRecordMgr> LIZIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(48));
    public final ArrayList<C975530bNs> LIZ;

    public final synchronized JSONObject LIZIZ() {
        if (this.LIZ.isEmpty()) {
            return null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("length", this.LIZ.size());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_groupon_feed_card_click_records_info_tech", mapBuilder);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        Iterator<C975530bNs> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C975530bNs next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C975530bNs c975530bNs = next;
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(c975530bNs.LIZ);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            try {
                jSONArrayOptJSONArray.put(c975530bNs.LIZIZ);
                jSONObject2.put(c975530bNs.LIZ, jSONArrayOptJSONArray);
                jSONArray.put(c975530bNs.LIZJ);
                jSONArray2.put(c975530bNs.LIZLLL);
                Result.m1866constructorimpl(jSONArray3.put(c975530bNs.LJ));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mon.NearbyClickRecordMgr", "getClickRecords", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        jSONObject.put("realtime_click_list", jSONObject2);
        jSONObject.put("realtime_click_brand_list", jSONArray);
        jSONObject.put("realtime_click_cate_l3_list", jSONArray2);
        jSONObject.put("realtime_click_one_id_list", jSONArray3);
        return jSONObject;
    }

    public NearbyClickRecordMgr(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = new ArrayList<>();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final synchronized void LIZJ(JSONObject jSONObject) {
        Object objCreateFailure;
        if (jSONObject == null) {
            return;
        }
        try {
            objCreateFailure = new JSONObject(jSONObject.optString("recommend_info"));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mon.NearbyClickRecordMgr", "ocarcl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
        String strOptString = jSONObject.optString("feed_type");
        if (strOptString != null) {
            switch (strOptString.hashCode()) {
                case -309474065:
                    if (strOptString.equals("product")) {
                        String strOptString2 = jSONObject.optString("product_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        LIZ(strOptString, strOptString2, jSONObject2);
                        break;
                    }
                    break;
                case 111178:
                    if (strOptString.equals("poi")) {
                        String strOptString3 = jSONObject.optString("poi_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        LIZ(strOptString, strOptString3, jSONObject2);
                        break;
                    }
                    break;
                case 3322092:
                    if (strOptString.equals("live")) {
                        String strOptString4 = jSONObject.optString("room_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        LIZ(strOptString, strOptString4, jSONObject2);
                        break;
                    }
                    break;
                case 112202875:
                    if (strOptString.equals(UGCMonitor.TYPE_VIDEO)) {
                        String strOptString5 = jSONObject.optString("group_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                        LIZ(strOptString, strOptString5, jSONObject2);
                        break;
                    }
                    break;
            }
        }
    }

    public final void LIZ(String str, String str2, JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        if (str2.length() == 0) {
            return;
        }
        GrouponTabFeedsSettings.LIZ.getClass();
        Integer numLIZIZ = GrouponTabFeedsSettings.LIZ().LIZIZ();
        if (numLIZIZ != null && this.LIZ.size() >= numLIZIZ.intValue() && (true ^ this.LIZ.isEmpty())) {
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addRecord...remove first record while beyond maxLength = ");
            sb.append(numLIZIZ);
            log.d("NearbyShowRecordMgr", StringBuilderCache.release(sb));
            CollectionsKt__MutableCollectionsKt.removeFirst(this.LIZ);
        }
        String strOptString3 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("poi_brand_name_ex");
            strOptString2 = jSONObject.optString("poi_cate_l3");
            strOptString3 = jSONObject.optString("one_id");
        } else {
            strOptString = null;
            strOptString2 = null;
        }
        this.LIZ.add(new C975530bNs(str, str2, strOptString, strOptString2, strOptString3, System.currentTimeMillis()));
    }
}
