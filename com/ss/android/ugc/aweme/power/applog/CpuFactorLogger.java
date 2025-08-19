package com.ss.android.ugc.aweme.power.applog;

import X.C1282880jNb;
import X.InterfaceC1282780jNR;
import android.content.Context;
import android.util.Pair;
import com.bytedance.apm6.cpu.ApmCpuManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes21.dex */
public final class CpuFactorLogger {
    public final C1282880jNb LIZ;

    public CpuFactorLogger() {
        int intValue = ABManager.getInstance().getIntValue(true, "enable_cpu_deterioration", 31744, -1);
        if (intValue == -1) {
            return;
        }
        CpuDataListener cpuDataListener = new CpuDataListener(AppContextManager.INSTANCE.getApplicationContext());
        this.LIZ = new C1282880jNb(intValue);
        ApmCpuManager.getInstance().setCpuDataListener(cpuDataListener);
    }

    public class CpuDataListener implements InterfaceC1282780jNR {
        public final Pair LIZ = Pair.create("cpu_cluster_low_", 0);
        public final Pair LIZIZ = Pair.create("cpu_cluster_mid_low_", 1);
        public final Pair LIZJ = Pair.create("cpu_cluster_mid_high_", 2);
        public final Pair LIZLLL = Pair.create("cpu_cluster_high_", 3);
        public final Pair LJ = Pair.create("cpu_cluster_sum_", 4);
        public final ArrayList<Pair<String, Integer>> LJFF = new ArrayList<Pair<String, Integer>>() { // from class: com.ss.android.ugc.aweme.power.applog.CpuFactorLogger.CpuDataListener.1
            {
                add(CpuDataListener.this.LIZ);
                add(CpuDataListener.this.LIZIZ);
                add(CpuDataListener.this.LIZJ);
                add(CpuDataListener.this.LIZ);
                add(CpuDataListener.this.LIZLLL);
                add(CpuDataListener.this.LJ);
            }
        };
        public final HashMap<Integer, String> LJI = new HashMap<Integer, String>() { // from class: com.ss.android.ugc.aweme.power.applog.CpuFactorLogger.CpuDataListener.2
            {
                put(0, "NONE");
                put(1, "LIGHT");
                put(2, "MODERATE");
                put(3, "SEVERE");
                put(4, "CRITICAL");
                put(5, "EMERGENCY");
                put(6, "SHUTDOWN");
            }
        };
        public final Context LJII;

        public CpuDataListener(Context context) {
            this.LJII = null;
            this.LJII = context;
        }
    }
}
