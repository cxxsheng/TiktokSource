package com.bytedance.ies.bullet.service.schema;

import X.C1517290pTg;
import X.C1517300pTh;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BulletSchemaMonitor implements ISchemaMonitor {
    public static final C1517290pTg Companion = new Object() { // from class: X.0pTg
    };
    public final String bid;

    public BulletSchemaMonitor(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.bid = bid;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaMonitor
    public void log(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        BulletLogger.INSTANCE.printLog(message, LogLevel.I, "XSchema");
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaMonitor
    public void report(SchemaMonitorEvent event, ISchemaData schemaData, Map<String, String> info, Map<String, String> map, Map<String, Long> map2) throws JSONException {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        Intrinsics.checkNotNullParameter(info, "info");
        int i = C1517300pTh.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "bdx_monitor_schema_generate";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "bdx_monitor_schema_convert";
        }
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(this.bid, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo(str, null, null, null, null, Boolean.FALSE, null, null);
            reportInfo.setUrl(schemaData.getOriginUrl().toString());
            String host = schemaData.getHost();
            if (host != null && StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "webview", false, 2, (Object) null)) {
                str2 = "web";
            } else {
                str2 = "lynx";
            }
            reportInfo.setPlatform(str2);
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : info.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            if (map != null) {
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    jSONObject.put(entry2.getKey(), entry2.getValue());
                }
            }
            reportInfo.setCategory(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            if (map2 != null) {
                for (Map.Entry<String, Long> entry3 : map2.entrySet()) {
                    jSONObject2.put(entry3.getKey(), entry3.getValue().longValue());
                }
            }
            reportInfo.setMetrics(jSONObject2);
            iMonitorReportService.report(reportInfo);
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append('{');
        if (map != null) {
            for (Map.Entry<String, String> entry4 : map.entrySet()) {
                sb.append(entry4.getKey());
                sb.append(':');
                sb.append(entry4.getValue());
                sb.append(';');
            }
        }
        if (map2 != null) {
            for (Map.Entry<String, Long> entry5 : map2.entrySet()) {
                sb.append(entry5.getKey());
                sb.append(':');
                sb.append(entry5.getValue().longValue());
                sb.append(';');
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "message.toString()");
        log(string);
    }
}
