package com.ss.android.ugc.aweme.shortvideo.util;

import X.C0RIO;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.property.ToolPerformanceRecordPowerStatistic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class AVRecordPowerMonitor {
    public static final boolean LIZ = ToolPerformanceRecordPowerStatistic.LIZ();
    public static C0RIO LIZIZ = new C0RIO(0);
    public static C0RIO LIZJ = new C0RIO(0);

    public static boolean LIZJ(Context context) {
        PowerManager powerManager;
        Object systemService = context.getSystemService("power");
        if ((systemService instanceof PowerManager) && (powerManager = (PowerManager) systemService) != null && powerManager.isPowerSaveMode()) {
            return true;
        }
        return false;
    }

    public static Triple LIZIZ(Context context) {
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver;
        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
            intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 2);
        } else {
            intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        }
        if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver != null) {
            return new Triple(Float.valueOf(intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("temperature", 0) / 10.0f), Integer.valueOf(intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("level", 0)), Integer.valueOf(intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("status", 1)));
        }
        return new Triple(Float.valueOf(0.0f), 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Triple LJ(ShortVideoContext shortVideoContext) {
        EditReportModel editReportModel;
        String currentEffect;
        if (!LIZ || shortVideoContext == null || (editReportModel = shortVideoContext.getEditReportModel()) == null || (currentEffect = editReportModel.getCurrentEffect()) == null || StringsKt__StringsKt.isBlank(currentEffect)) {
            return null;
        }
        C0RIO c0rio = LIZJ;
        if (c0rio.LIZJ == 0 && c0rio.LIZLLL == 0 && c0rio.LIZIZ == 0.0f) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CreativeMonitorExperiment.LJII("tool_performance_record_power_consumption", new ALambdaS489S0200000_16(shortVideoContext, (ShortVideoContext) objectRef, (Ref.ObjectRef<Triple<Float, Integer, Integer>>) 265));
        LIZJ = new C0RIO(0);
        return (Triple) objectRef.element;
    }

    public static void LIZLLL(Context context, String str) {
        if (context == null || !Intrinsics.areEqual("record", str)) {
            return;
        }
        CreativeMonitorExperiment.LJII("tool_performance_record_power_consumption", new ALambdaS900S0100000_16(LIZIZ, 749));
        LIZIZ = new C0RIO(0);
    }

    public static void LJFF(Context context, String str) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        if (context == null || !Intrinsics.areEqual("record", str)) {
            return;
        }
        Triple tripleLIZIZ = LIZIZ(context);
        float fFloatValue = ((Number) tripleLIZIZ.getFirst()).floatValue();
        int iIntValue = ((Number) tripleLIZIZ.getSecond()).intValue();
        int iIntValue2 = ((Number) tripleLIZIZ.getThird()).intValue();
        boolean zLIZJ = LIZJ(context);
        C0RIO c0rio = LIZIZ;
        if (c0rio.LIZ > 0) {
            jCurrentTimeMillis = c0rio.LJIIJJI + (System.currentTimeMillis() - LIZIZ.LIZ);
        } else {
            jCurrentTimeMillis = 0;
        }
        C0RIO c0rio2 = LIZIZ;
        if (c0rio2.LJFF > 0) {
            jCurrentTimeMillis2 = c0rio2.LJIIL + (System.currentTimeMillis() - LIZIZ.LJFF);
        } else {
            jCurrentTimeMillis2 = 0;
        }
        LIZIZ = C0RIO.LIZ(c0rio, 0L, 0.0f, 0, 0, false, 0L, 0L, fFloatValue, iIntValue, iIntValue2, zLIZJ, jCurrentTimeMillis, jCurrentTimeMillis2, 0L, 24606);
    }

    public static void LIZ(Context context, String str, Long l) {
        long jCurrentTimeMillis;
        if (context == null || !Intrinsics.areEqual("record", str)) {
            return;
        }
        Triple tripleLIZIZ = LIZIZ(context);
        float fFloatValue = ((Number) tripleLIZIZ.getFirst()).floatValue();
        int iIntValue = ((Number) tripleLIZIZ.getSecond()).intValue();
        int iIntValue2 = ((Number) tripleLIZIZ.getThird()).intValue();
        boolean zLIZJ = LIZJ(context);
        C0RIO c0rio = LIZIZ;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        LIZIZ = C0RIO.LIZ(c0rio, jCurrentTimeMillis, fFloatValue, iIntValue, iIntValue2, zLIZJ, 0L, 0L, 0.0f, 0, 0, false, 0L, 0L, 0L, 32736);
    }
}
