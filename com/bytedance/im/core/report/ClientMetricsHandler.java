package com.bytedance.im.core.report;

import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.MetricsInfo;
import com.bytedance.im.core.proto.ClientMetric;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ReportClientMetricsRequestBody;
import com.bytedance.im.core.proto.RequestBody;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class ClientMetricsHandler extends IMBaseHandler {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
    }

    public ClientMetricsHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.REPORT_CLIENT_METRICS.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.report_client_metrics_body != null) {
            return true;
        }
        return false;
    }

    public final void F3(List list) {
        if (list != null && !list.isEmpty() && !getIMClient().getOptions().disableReportMetrics) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MetricsInfo metricsInfo = (MetricsInfo) it.next();
                if (metricsInfo != null) {
                    ClientMetric.Builder builder = new ClientMetric.Builder();
                    builder.metric_type(metricsInfo.LIZ);
                    builder.k(metricsInfo.LIZIZ);
                    builder.v(Long.valueOf(metricsInfo.LIZJ));
                    Map<String, String> map = metricsInfo.LIZLLL;
                    if (map != null) {
                        builder.tags(map);
                    }
                    arrayList.add(builder.build());
                }
            }
            ReportClientMetricsRequestBody.Builder builder2 = new ReportClientMetricsRequestBody.Builder();
            builder2.report_metrics_list(arrayList);
            ReportClientMetricsRequestBody reportClientMetricsRequestBodyBuild = builder2.build();
            RequestBody.Builder builder3 = new RequestBody.Builder();
            builder3.report_client_metrics_body(reportClientMetricsRequestBodyBuild);
            B3(0, builder3.build(), new Object[0]);
        }
    }
}
