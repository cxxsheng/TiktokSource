package com.bytedance.android.window.shop.home;

import X.C597630NPi;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.ParallelDurationCalculator;
import java.io.Serializable;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes7.dex */
public final class WindowMonitor implements Serializable {
    public String liveMonitorId;
    public final String shopMonitorId = CommerceMonitorManager.INSTANCE.createDurationMonitor(MonitorScenes.EC_WINDOW_NEW_MONITOR, new ParallelDurationCalculator(CollectionsKt__CollectionsKt.listOf((Object[]) new MetricNames[]{MetricNames.HEADER_DURATION, MetricNames.TAB_DURATION})));

    public final void addRenderMetric() {
        CommerceMonitorManager.INSTANCE.addRenderMetric(this.shopMonitorId, MetricNames.HEADER_DURATION, MetricNames.HEADER_RENDER_DURATION);
    }

    public final void startDurationMonitor() {
        CommerceMonitorManager.INSTANCE.startMetricDurationMonitor(this.shopMonitorId, MetricNames.DURATION, null);
    }

    public final void startHeaderDurationMonitor() {
        CommerceMonitorManager.INSTANCE.startMetricDurationMonitor(this.shopMonitorId, MetricNames.HEADER_DURATION, null);
    }

    public final void startTabDurationMonitor() {
        CommerceMonitorManager.INSTANCE.startMetricDurationMonitor(this.shopMonitorId, MetricNames.TAB_DURATION, null);
    }

    public final void stopHeaderDurationMonitor() {
        CommerceMonitorManager.INSTANCE.stopMetricDurationMonitor(this.shopMonitorId, MetricNames.HEADER_DURATION);
    }

    public final void stopTabDurationMonitor() {
        CommerceMonitorManager.INSTANCE.stopMetricDurationMonitor(this.shopMonitorId, MetricNames.TAB_DURATION);
    }

    public final void startFirstFrameTimeMonitor() {
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        String strCreateDurationMonitor = commerceMonitorManager.createDurationMonitor(MonitorScenes.EC_STORE_LIVE_FIRST_FRAME_MONITOR, null);
        this.liveMonitorId = strCreateDurationMonitor;
        commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.FIRST_FRAME_TIME, null);
    }

    public final void stopFirstFrameTimeMonitor() {
        String str = this.liveMonitorId;
        if (str == null) {
            return;
        }
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        commerceMonitorManager.stopMetricDurationMonitor(str, MetricNames.FIRST_FRAME_TIME);
        commerceMonitorManager.setCategory(this.liveMonitorId, "store_type", "window");
        commerceMonitorManager.setCategory(this.liveMonitorId, "flag_live_optimize", String.valueOf(C597630NPi.LIZLLL()));
        commerceMonitorManager.reportAndRemoveDurationMonitor(this.liveMonitorId);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void stopWindowDurationMonitor(java.util.Map<java.lang.String, java.lang.String> r6) {
        /*
            r5 = this;
            java.lang.String r0 = "categories"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r3 = r5.shopMonitorId
            com.bytedance.android.ec.core.monitor.CommerceMonitorManager r1 = com.bytedance.android.ec.core.monitor.CommerceMonitorManager.INSTANCE
            com.bytedance.android.ec.core.monitor.MetricNames r0 = com.bytedance.android.ec.core.monitor.MetricNames.DURATION
            r1.stopMetricDurationMonitor(r3, r0)
            java.util.Set r0 = r6.entrySet()
            java.util.Iterator r4 = r0.iterator()
        L16:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            com.bytedance.android.ec.core.monitor.CommerceMonitorManager r0 = com.bytedance.android.ec.core.monitor.CommerceMonitorManager.INSTANCE
            r0.setCategory(r3, r2, r1)
            goto L16
        L34:
            com.bytedance.android.ec.core.monitor.CommerceMonitorManager r4 = com.bytedance.android.ec.core.monitor.CommerceMonitorManager.INSTANCE
            java.lang.String r0 = "ecom_entrance"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.util.ArrayList r2 = kotlin.collections.CollectionsKt.arrayListOf(r0)
            r1 = 0
            r0 = 20
            com.bytedance.android.bcm.api.model.BcmRawChain r0 = com.bytedance.android.bcm.api.BcmSDK.LIZ(r1, r2, r0)
            if (r0 == 0) goto L78
            java.util.List r1 = r0.getList()
            if (r1 == 0) goto L78
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L5e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r1.next()
            com.bytedance.android.bcm.api.model.BcmRawChain$Item r0 = (com.bytedance.android.bcm.api.model.BcmRawChain.Item) r0
            java.lang.String r0 = r0.getBtm()
            r2.add(r0)
            goto L5e
        L72:
            java.lang.String r1 = com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt.toJSONString(r2)
            if (r1 != 0) goto L7a
        L78:
            java.lang.String r1 = ""
        L7a:
            java.lang.String r0 = "btm_list"
            r4.setCategory(r3, r0, r1)
            com.bytedance.android.ec.core.monitor.CommerceMonitorManager r0 = com.bytedance.android.ec.core.monitor.CommerceMonitorManager.INSTANCE
            r0.reportAndRemoveDurationMonitor(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.home.WindowMonitor.stopWindowDurationMonitor(java.util.Map):void");
    }
}
