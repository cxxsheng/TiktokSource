package com.ss.android.ugc.playerkit.coldboot;

import X.RunnableC665902c2;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public final class Cbof {
    public static volatile boolean LIZJ;
    public static boolean LJ;
    public static String LJFF;
    public static boolean LJI;
    public static final ArrayList<Runnable> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((Cbof$mainThreadHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.playerkit.coldboot.Cbof$mainThreadHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "Cbof$mainThreadHandler$2_invoke");
            return transmitHandler;
        }
    });
    public static boolean LIZLLL = true;
    public static final RunnableC665902c2 LJII = RunnableC665902c2.a;

    public static boolean LIZ() {
        return LJI;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        if (r1.equals("TASK_CONFIG_CHANGE_SIZE_ENABLE") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        if (r1.equals("TASK_DASP_SIGNAL_PORTRAIT_START") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008a, code lost:
    
        if (r1.equals("TASK_DASP_SIGNAL_APP_LIFECYCLE_START") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ea, code lost:
    
        if (r0 == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f4, code lost:
    
        if (r1.equals("TASK_BVC2_DSP_PLUGIN_INIT") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f8, code lost:
    
        com.ss.android.ugc.playerkit.coldboot.Cbof.LIZ.add(new X.RunnableC1257460iib(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        if (r1.equals("TASK_POWER_MONITOR_REGISTER") == false) goto L6;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final X.C1238740iEP r2) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.playerkit.coldboot.Cbof.LIZIZ(X.0iEP):void");
    }
}
