package com.tt.miniapp.event.crossprocess;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import com.tt.miniapp.event.BatchEvent;
import com.tt.miniapp.event.Event;
import com.tt.miniapphost.process.HostProcessBridge;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class EventReportServiceImpl extends EventReportService {
    public final String TAG;
    public SandboxJsonObject developerReportCommonParams;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventReportServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "EventReportServiceImpl";
        this.developerReportCommonParams = new SandboxJsonObject();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.EventReportService
    public void batchReportEvent(List<? extends Pair<String, JSONObject>> nameParamsList) {
        Intrinsics.checkNotNullParameter(nameParamsList, "nameParamsList");
        BatchEvent.newBuilder(nameParamsList, getAppContext()).flush();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.EventReportService
    public void addDeveloperReportCommonParams(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (TextUtils.isEmpty(value)) {
            this.developerReportCommonParams.remove(key);
        } else {
            this.developerReportCommonParams.put(key, value);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.EventReportService
    public void reportEvent(String eventName, final JSONObject eventParams) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Event.Builder builder = Event.builder(eventName, getAppContext(), null, null);
        builder.lazyParamsProvider(new BdpAppEvent.ParamsProvider() { // from class: com.tt.miniapp.event.crossprocess.EventReportServiceImpl.reportEvent.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.ParamsProvider
            public final JSONObject getParams() {
                return eventParams;
            }
        });
        builder.flush();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.EventReportService
    public void logEvent(EventReportService.ReportEvent reportEvent, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(reportEvent, "reportEvent");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "reportEvent", reportEvent);
        }
        JSONObject eventData = reportEvent.getEventData();
        if (eventData == null) {
            eventData = new JSONObject();
        }
        if (reportEvent.isDeveloperEvent()) {
            JSONObject json = this.developerReportCommonParams.toJson();
            if (json.length() > 0) {
                Iterator<String> itKeys = json.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "commonParams.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventData.put(next, json.get(next));
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.TAG, "developer report event with commonParams", eventData);
                }
            }
        }
        if (!z) {
            HostProcessBridge.logEvent(reportEvent.getEventName(), eventData);
        } else {
            reportEvent(reportEvent.getEventName(), eventData);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.EventReportService
    public void sendLogV1(String category, String tag, String label, long j, long j2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        HostProcessBridge.sendLogV1(category, tag, label, j, j2, jSONObject);
    }
}
