package com.ss.android.ugc.aweme.frontier.ws.mob;

import bolts.Task;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.frontier.ws.setting.WsEventSampleRateSetting;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class WsStateReportHelper {
    public static final WsStateReportHelper INSTANCE = new WsStateReportHelper();

    public final void merge(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys;
        if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.putOpt(next, jSONObject2.opt(next));
            }
        }
    }

    public final void report(final String service, final int i, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3, float f) {
        Intrinsics.checkNotNullParameter(service, "service");
        if (WsEventSampleRateSetting.INSTANCE.shouldReport(service, f)) {
            Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.frontier.ws.mob.WsStateReportHelper.report.1
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() throws JSONException {
                    call();
                    return Unit.INSTANCE;
                }

                @Override // java.util.concurrent.Callable
                public final void call() throws JSONException {
                    String str = service;
                    JSONObject jSONObject4 = new JSONObject();
                    int i2 = i;
                    JSONObject jSONObject5 = jSONObject;
                    JSONObject jSONObject6 = jSONObject2;
                    JSONObject jSONObject7 = jSONObject3;
                    jSONObject4.put("status_tea", i2);
                    WsStateReportHelper wsStateReportHelper = WsStateReportHelper.INSTANCE;
                    wsStateReportHelper.merge(jSONObject4, jSONObject5);
                    wsStateReportHelper.merge(jSONObject4, jSONObject6);
                    wsStateReportHelper.merge(jSONObject4, jSONObject7);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject4, "com.ss.android.ugc.aweme.frontier.ws.mob.WsStateReportHelper", "com.ss.android.ugc.aweme.frontier.ws.mob.WsStateReportHelper$report$1", "call", "()V", "0");
                }
            });
        }
    }
}
