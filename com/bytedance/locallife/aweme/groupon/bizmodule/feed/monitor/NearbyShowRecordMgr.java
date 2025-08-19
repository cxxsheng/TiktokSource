package com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor;

import X.C1002310c54;
import X.C972830bJW;
import X.C975520bNr;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public final class NearbyShowRecordMgr {
    public static final C972830bJW<NearbyShowRecordMgr> LIZIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(49));
    public final ArrayList<C975520bNr> LIZ;

    public final synchronized JSONObject LIZIZ() {
        if (this.LIZ.isEmpty()) {
            return null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("length", this.LIZ.size());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("groupon_feed_card_show_records_info", mapBuilder);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        Iterator<C975520bNr> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C975520bNr next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C975520bNr c975520bNr = next;
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(c975520bNr.LIZ);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            try {
                jSONArrayOptJSONArray.put(c975520bNr.LIZIZ);
                jSONObject2.put(c975520bNr.LIZ, jSONArrayOptJSONArray);
                jSONArray.put(c975520bNr.LIZJ);
                jSONArray2.put(c975520bNr.LIZLLL);
                Result.m1866constructorimpl(jSONArray3.put(c975520bNr.LJ));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mon.nea130", "gsrec13", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        jSONObject.put("realtime_show_list", jSONObject2);
        jSONObject.put("realtime_brand_list", jSONArray);
        jSONObject.put("realtime_cate_l3_list", jSONArray2);
        jSONObject.put("realtime_one_id_list", jSONArray3);
        return jSONObject;
    }

    public NearbyShowRecordMgr(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = new ArrayList<>();
    }

    public final void LIZ(String str, String str2, JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        if (str2.length() == 0) {
            return;
        }
        GrouponTabFeedsSettings.LIZ.getClass();
        Integer numLJI = GrouponTabFeedsSettings.LIZ().LJI();
        if (numLJI != null && this.LIZ.size() >= numLJI.intValue() && (true ^ this.LIZ.isEmpty())) {
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addRecord...remove first record while beyond maxLength = ");
            sb.append(numLJI);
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
        this.LIZ.add(new C975520bNr(str, str2, strOptString, strOptString2, strOptString3, System.currentTimeMillis()));
    }
}
