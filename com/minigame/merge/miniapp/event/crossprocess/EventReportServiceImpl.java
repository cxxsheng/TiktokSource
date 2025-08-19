package com.minigame.merge.miniapp.event.crossprocess;

import X.C0IZ9;
import X.C473260IaP;
import X.C485620IuL;
import X.RunnableC485710IuU;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class EventReportServiceImpl extends EventReportService {
    public final String a;
    public final SandboxJsonObject b;

    @Override // com.bytedance.bdp.appbase.service.protocol.event.EventReportService
    public void batchReportEvent(List<? extends Pair<String, JSONObject>> nameParamsList) {
        Intrinsics.checkNotNullParameter(nameParamsList, "nameParamsList");
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final String getTAG() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventReportServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "EventReportServiceImpl";
        this.b = new SandboxJsonObject();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.EventReportService
    public void addDeveloperReportCommonParams(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (TextUtils.isEmpty(value)) {
            this.b.remove(key);
        } else {
            this.b.put(key, value);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.EventReportService
    public void reportEvent(String eventName, JSONObject eventParams) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ(eventName, getAppContext(), null, null);
        c473260IaPLIZ.LIZ.addKVJsonObject(eventParams);
        c473260IaPLIZ.LIZ();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.EventReportService
    public void logEvent(EventReportService.ReportEvent reportEvent, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(reportEvent, "reportEvent");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.a, "reportEvent", reportEvent);
        }
        JSONObject eventData = reportEvent.getEventData();
        if (eventData == null) {
            eventData = new JSONObject();
        }
        if (reportEvent.isDeveloperEvent()) {
            JSONObject json = this.b.toJson();
            if (json.length() > 0) {
                Iterator<String> itKeys = json.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "commonParams.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventData.put(next, json.get(next));
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.a, "developer report event with commonParams", eventData);
                }
            }
        }
        if (!z) {
            C485620IuL.LJII(reportEvent.getEventName(), eventData);
        } else {
            reportEvent(reportEvent.getEventName(), eventData);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.EventReportService
    public void sendLogV1(String category, String tag, String label, long j, long j2, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        if (jSONObject == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        BdpPoolUtils.postEventTask(new RunnableC485710IuU(category, tag, label, j, j2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
    }
}
