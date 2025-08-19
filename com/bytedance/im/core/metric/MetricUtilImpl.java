package com.bytedance.im.core.metric;

import X.InterfaceC20441214rv;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.metrics.DbDetailStatics;
import com.bytedance.im.core.model.metrics.DbMetricStatics;
import com.bytedance.im.core.model.metrics.FixedSizeQueue;
import com.bytedance.im.core.model.metrics.NetworkMetricStatics;
import com.bytedance.im.core.model.metrics.SingleNetworkMetric;
import com.bytedance.im.core.model.metrics.SqlDetail;
import com.bytedance.im.core.report.InitMsgMonitor;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MetricUtilImpl extends MultiInstanceBaseObject implements InterfaceC20441214rv {
    @Override // X.InterfaceC20441214rv
    public final DbDetailStatics G1() {
        DbMetricCollect.LIZ.getClass();
        return DbMetricCollect.LIZJ;
    }

    @Override // X.InterfaceC20441214rv
    public final NetworkMetricStatics X2() {
        NetworkMetricCollect.LIZ.getClass();
        ConcurrentHashMap<Integer, SingleNetworkMetric> concurrentHashMap = NetworkMetricCollect.LIZIZ;
        HashMap map = new HashMap(concurrentHashMap);
        concurrentHashMap.clear();
        return new NetworkMetricStatics(map);
    }

    @Override // X.InterfaceC20441214rv
    public final DbMetricStatics o2() {
        DbMetricCollect.LIZ.getClass();
        DbMetricStatics dbMetricStatics = DbMetricCollect.LIZIZ;
        DbMetricStatics dbMetricStatics2 = new DbMetricStatics(dbMetricStatics.LIZ, dbMetricStatics.LIZIZ, dbMetricStatics.LIZJ, dbMetricStatics.LIZLLL, dbMetricStatics.LJ, dbMetricStatics.LJFF);
        dbMetricStatics2.LJ = Math.max(0, (dbMetricStatics2.LIZ - dbMetricStatics2.LIZJ) - dbMetricStatics2.LIZLLL);
        dbMetricStatics.LIZ = 0;
        dbMetricStatics.LIZIZ = 0;
        dbMetricStatics.LIZJ = 0;
        dbMetricStatics.LIZLLL = 0;
        dbMetricStatics.LJFF = 0L;
        return dbMetricStatics2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricUtilImpl(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20441214rv
    public final void LJJZ(boolean z) {
        InitMsgMonitor.Companion companion = InitMsgMonitor.LJIIL;
        IMSdkContext imSdkContext = this.imSdkContext;
        companion.getClass();
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        if (InitMsgMonitor.LJIILJJIL) {
            InitMsgMonitor initMsgMonitor = InitMsgMonitor.LJIILIIL;
            if (initMsgMonitor == null) {
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(imSdkContext);
                teaEventMonitorBuilder.LIZ = "init_msg_event";
                teaEventMonitorBuilder.LIZ(0L, "cost_time_app_start_to_end");
                teaEventMonitorBuilder.LIZ(0L, "cost_time_app_start_to_login");
                teaEventMonitorBuilder.LIZ(0L, "cost_time_login_to_pull_start");
                teaEventMonitorBuilder.LIZ(0L, "cost_time_login_to_pull_end");
                teaEventMonitorBuilder.LIZ(0L, "cost_time_deal_resp");
                teaEventMonitorBuilder.LIZ(0L, "cost_time_real_end_to_pull_end");
                teaEventMonitorBuilder.LIZ(0L, "cost_time_response");
                teaEventMonitorBuilder.LIZ(0L, "cost_time_pull_to_end");
                teaEventMonitorBuilder.LIZ(0L, "page_count");
                Boolean bool = Boolean.FALSE;
                teaEventMonitorBuilder.LIZ(bool, "auto_report");
                teaEventMonitorBuilder.LIZ("0", "landing_from");
                teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "launch_login_status");
                teaEventMonitorBuilder.LIZ(0, "status");
                teaEventMonitorBuilder.LIZ(0, "inbox_type");
                teaEventMonitorBuilder.LIZ(bool, "is_new");
                teaEventMonitorBuilder.LIZ(bool, "is_finish");
                teaEventMonitorBuilder.LJ(1.0f);
            } else {
                initMsgMonitor.LIZIZ(imSdkContext, 1.0f, false, z, "0");
            }
            InitMsgMonitor.LJIILJJIL = false;
        }
    }

    @Override // X.InterfaceC20441214rv
    public final void f3(String str, String str2) {
        DbMetricCollect dbMetricCollect = DbMetricCollect.LIZ;
        IMSdkContext imSdkContext = this.imSdkContext;
        dbMetricCollect.getClass();
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        DbMetricCollect.LIZIZ.LIZ++;
        if (imSdkContext.LJIIIZ.getOptions().debuggable) {
            FixedSizeQueue<SqlDetail> fixedSizeQueue = DbMetricCollect.LIZJ.LIZ;
            SqlDetail sqlDetail = new SqlDetail(str, str2, null, null);
            synchronized (fixedSizeQueue) {
                while (((ConcurrentLinkedQueue) fixedSizeQueue.b).size() >= fixedSizeQueue.a) {
                    ((ConcurrentLinkedQueue) fixedSizeQueue.b).poll();
                }
                ((ConcurrentLinkedQueue) fixedSizeQueue.b).offer(sqlDetail);
            }
        }
    }
}
