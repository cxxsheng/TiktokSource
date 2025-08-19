package com.ss.android.ugc.aweme.lancet;

import X.C1276860jDt;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.ss.android.ugc.aweme.experiment.HFreqPrinterOptAB;
import me.ele.lancet.base.Origin;

/* loaded from: classes21.dex */
public class LooperMonitorLancet {
    public static void init() {
        if (!MainThreadMonitor.LJJII.LJJIFFI) {
            C1276860jDt.LIZIZ = HFreqPrinterOptAB.LIZIZ();
        }
        Origin.callVoid();
    }
}
