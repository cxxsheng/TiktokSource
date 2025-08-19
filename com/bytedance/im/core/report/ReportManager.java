package com.bytedance.im.core.report;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.metric.DbMetricCollect;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.MetricsInfo;
import com.bytedance.im.core.proto.ClientMetricType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class ReportManager extends MultiInstanceBaseObject implements Handler.Callback, IReportManager {
    public final ReportManagerHandler a;
    public final boolean b;
    public final ClientMetricsHandler c;
    public final List<MetricsInfo> d;

    public final void j3() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportBatch:");
        List<MetricsInfo> list = this.d;
        if (list == null) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(((CopyOnWriteArrayList) list).size());
        }
        sb.append(numValueOf);
        logi(StringBuilderCache.release(sb));
        List<MetricsInfo> list2 = this.d;
        if (list2 != null && !((CopyOnWriteArrayList) list2).isEmpty()) {
            this.c.F3(this.d);
            ((CopyOnWriteArrayList) this.d).clear();
        }
    }

    public final void m3() {
        if (getIMClient().getOptions().reportDBMetricByTea) {
            return;
        }
        g3(ClientMetricType.COUNTER, "db_op_start", 1L, null, getCloudConfig().getDBReportRate());
    }

    public final void release() {
        if (this.b) {
            logi("innerRelease");
            if (this.a.g3() != null) {
                QmiHandler.removeCallbacksAndMessages2(this.a.g3(), null);
            }
            ((CopyOnWriteArrayList) this.d).clear();
        }
    }

    public ReportManager(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.c = new ClientMetricsHandler(this.imSdkContext);
        this.d = new CopyOnWriteArrayList();
        this.a = new ReportManagerHandler(iMSdkContext, this);
        this.b = true;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            if (message != null && message.what == 0) {
                j3();
            }
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final void i3(List list) {
        if (list != null && !list.isEmpty()) {
            ((CopyOnWriteArrayList) this.d).addAll(list);
            if (((CopyOnWriteArrayList) this.d).size() >= 100) {
                j3();
                if (this.a.g3() != null) {
                    QmiHandler.removeMessages2(this.a.g3(), 0);
                    return;
                }
                return;
            }
            if (this.a.g3() == null || QmiHandler.hasMessages2(this.a.g3(), 0)) {
                return;
            }
            this.a.g3().sendEmptyMessageDelayed(0, 1000L);
        }
    }

    @Override // com.bytedance.im.core.report.IReportManager
    public final void reportDBCost(String str, long j) {
        k3(j, str, null);
    }

    public final void n3(DbType dbType, String tag) {
        if (getIMClient().getOptions().reportDBMetricByTea) {
            getIMPerfMonitor().z3(tag, true, -1, null, null, dbType);
        }
        DbMetricCollect.LIZ.getClass();
        Intrinsics.checkNotNullParameter(tag, "tag");
        DbMetricCollect.LIZIZ.LIZJ++;
    }

    public final void h3(ClientMetricType clientMetricType, String str, Map map) {
        g3(clientMetricType, str, 1L, map, 1.0f);
    }

    public final void k3(long j, String str, Map map) {
        HashMap map2;
        long jCurrentTimeMillis = 0;
        if (j > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - j;
            if (jCurrentTimeMillis > 10) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" cost ");
                sb.append(jCurrentTimeMillis);
                sb.append("ms");
                logi("ReportManager ", StringBuilderCache.release(sb));
            }
        }
        if (getIMClient().getOptions().reportDBMetricByTea) {
            getIMPerfMonitor().B3(jCurrentTimeMillis, str, map);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            map2 = new HashMap();
            map2.put("db_op_method", str);
        } else {
            map2 = null;
        }
        g3(ClientMetricType.TIMER, "db_op_cost", jCurrentTimeMillis, map2, getCloudConfig().getDBReportRate());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l3(java.lang.String r19, java.lang.Throwable r20, java.lang.String r21, com.bytedance.im.core.db.thread.DbType r22) {
        /*
            r18 = this;
            r12 = 1
            java.lang.Class<com.bytedance.im.core.internal.db.schema.DbSchemaChecker> r0 = com.bytedance.im.core.internal.db.schema.DbSchemaChecker.class
            r4 = r18
            java.lang.Object r5 = r4.getInstance(r0)
            com.bytedance.im.core.internal.db.schema.DbSchemaChecker r5 = (com.bytedance.im.core.internal.db.schema.DbSchemaChecker) r5
            r5.getClass()
            r13 = r20
            boolean r0 = r13 instanceof com.tencent.wcdb.base.WCDBException
            if (r0 == 0) goto Laf
            r0 = r13
            com.tencent.wcdb.base.WCDBException r0 = (com.tencent.wcdb.base.WCDBException) r0
            java.lang.String r11 = r0.message()
            if (r11 != 0) goto L1f
            java.lang.String r11 = ""
        L1f:
            java.lang.String r6 = "onDbOpFailed"
            r10 = 0
            boolean r0 = r5.g3(r6, r10)
            if (r0 == 0) goto L94
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            java.lang.String r1 = r11.toLowerCase(r9)
            java.lang.String r8 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r8)
            java.lang.String r0 = "no such table:"
            r7 = 2
            r2 = 0
            boolean r3 = kotlin.text.StringsKt.startsWith$default(r1, r0, r10, r7, r2)
            java.lang.String r1 = r11.toLowerCase(r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r8)
            java.lang.String r0 = "no such column:"
            boolean r2 = kotlin.text.StringsKt.startsWith$default(r1, r0, r10, r7, r2)
            if (r3 != 0) goto L51
            if (r2 == 0) goto L94
        L51:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onDbOpFailed isNoSuchTable="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", isNoSuchColumn="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DbSchemaChecker"
            r5.logi(r0, r1)
            boolean r0 = r5.l3()
            if (r0 != 0) goto L94
            com.bytedance.im.core.utils.IImHandler r0 = r5.k3()
            r0.removeMessages(r12)
            android.os.Message r3 = android.os.Message.obtain()
            r3.what = r12
            r3.obj = r6
            r5.b = r12
            com.bytedance.im.core.abtest.DbSchemaCheckAndFixConfig r0 = r5.i3()
            long r1 = r0.LIZ()
            com.bytedance.im.core.utils.IImHandler r0 = r5.k3()
            r0.sendMessageDelayed(r3, r1)
        L94:
            com.bytedance.im.core.client.IMClient r0 = r4.getIMClient()
            com.bytedance.im.core.client.IMOptions r0 = r0.getOptions()
            boolean r0 = r0.reportDBMetricByTea
            r10 = r19
            if (r0 == 0) goto Lb7
            com.bytedance.im.core.report.IMPerfMonitor r9 = r4.getIMPerfMonitor()
            r11 = 0
            r15 = r22
            r14 = r21
            r9.z3(r10, r11, r12, r13, r14, r15)
            return
        Laf:
            java.lang.String r11 = r13.getMessage()
            if (r11 == 0) goto L94
            goto L1f
        Lb7:
            com.bytedance.im.core.proto.ClientMetricType r12 = com.bytedance.im.core.proto.ClientMetricType.COUNTER
            java.lang.String r13 = "db_op_fail"
            r14 = 1
            r16 = 0
            com.bytedance.im.core.client.ICloudConfig r0 = r4.getCloudConfig()
            float r17 = r0.getDBReportRate()
            r11 = r4
            r11.g3(r12, r13, r14, r16, r17)
            com.bytedance.im.core.metric.DbMetricCollect r0 = com.bytedance.im.core.metric.DbMetricCollect.LIZ
            r0.getClass()
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.im.core.model.metrics.DbMetricStatics r1 = com.bytedance.im.core.metric.DbMetricCollect.LIZIZ
            int r0 = r1.LIZLLL
            int r0 = r0 + 1
            r1.LIZLLL = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.report.ReportManager.l3(java.lang.String, java.lang.Throwable, java.lang.String, com.bytedance.im.core.db.thread.DbType):void");
    }

    public final void g3(ClientMetricType clientMetricType, String str, long j, Map map, float f) {
        if (f >= 1.0f || Math.random() < f) {
            i3(Collections.singletonList(new MetricsInfo(clientMetricType, str, j, map)));
        }
    }

    public final void o3(String str, long j, String str2, String str3, DbType dbType) {
        boolean z;
        if (!getIMClient().getOptions().reportDBMetricByTea) {
            return;
        }
        IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
        if (IMMonitor.LIZIZ(iMPerfMonitor.imSdkContext, "im_sdk_db_sql_busy", 0.005f)) {
            if (!iMPerfMonitor.getIMDBManager().o3() && !iMPerfMonitor.getIMDBHelper().isEncrypt()) {
                z = false;
            } else {
                z = true;
            }
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_db_sql_busy";
            teaEventMonitorBuilder.LIZ(str, "tag");
            teaEventMonitorBuilder.LIZ(str3, "error_msg");
            teaEventMonitorBuilder.LIZ(Long.valueOf(j), "database_tag");
            teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "encrypted");
            teaEventMonitorBuilder.LIZ(str2, "database_path");
            teaEventMonitorBuilder.LIZ(dbType.name(), "db_name");
            teaEventMonitorBuilder.LIZIZ(iMPerfMonitor.h3());
            teaEventMonitorBuilder.LJFF();
        }
    }
}
