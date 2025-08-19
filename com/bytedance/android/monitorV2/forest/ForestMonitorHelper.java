package com.bytedance.android.monitorV2.forest;

import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.forest.ResourceReporter;
import com.bytedance.forest.delegates.ReportDelegate;
import com.bytedance.forest.model.Response;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ForestMonitorHelper {
    public static final ForestMonitorHelper INSTANCE = new ForestMonitorHelper();

    public final void startMonitor() {
        ResourceReporter.INSTANCE.registerReportDelegate(new ReportDelegate() { // from class: X.0ppc
            @Override // com.bytedance.forest.delegates.ReportDelegate
            public final void onReportResult(String eventName, Map<String, ? extends Map<String, ? extends Object>> data, Map<String, ? extends Object> extra, Response response) {
                String str;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(extra, "extra");
                Intrinsics.checkNotNullParameter(response, "response");
                Object obj = extra.get("rl_container_uuid");
                if ((obj instanceof String) && (str = (String) obj) != null) {
                    ContainerStandardApi.INSTANCE.handleNativeInfo(null, str, eventName, new JSONObject(data));
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                MonitorLog.e("ForestMonitorHelper", "monitorId is null, skip");
            }

            @Override // com.bytedance.forest.delegates.ReportDelegate
            public final void customReport(String eventName, String url, String str, String str2, JSONObject category, JSONObject metrics, JSONObject extra, int i) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(metrics, "metrics");
                Intrinsics.checkNotNullParameter(extra, "extra");
                CustomInfo.Builder builder = new CustomInfo.Builder(eventName);
                builder.setBid(str);
                builder.setUrl(url);
                builder.setMonitorId(str2);
                builder.setCategory(category);
                builder.setMetric(metrics);
                builder.setExtra(extra);
                builder.setSample(i);
                CustomInfo customInfo = builder.build();
                ContainerStandardApi containerStandardApi = ContainerStandardApi.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(customInfo, "customInfo");
                containerStandardApi.customReport(customInfo);
            }
        });
    }
}
