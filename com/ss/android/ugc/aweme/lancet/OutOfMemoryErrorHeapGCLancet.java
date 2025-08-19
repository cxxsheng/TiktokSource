package com.ss.android.ugc.aweme.lancet;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.HeapGCOptimizer;
import com.ss.android.ugc.aweme.ab.OutOfMemoryErrorHeapGCExperiment;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class OutOfMemoryErrorHeapGCLancet {
    public boolean moveToNext() throws Exception {
        try {
            return ((Boolean) Origin.call()).booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.out3", "movtnex", "java/lang/Exception", ProfileManager.VERSION);
            int iLIZ = OutOfMemoryErrorHeapGCExperiment.LIZ();
            if (iLIZ > 0) {
                HeapGCOptimizer.VssConfig vssConfig = new HeapGCOptimizer.VssConfig();
                vssConfig.periodOfCheck = -1;
                vssConfig.periodOfShrink = -1.0f;
                vssConfig.shrinkStep = iLIZ;
                HeapGCOptimizer.optimizeRegionSpaceVSS(AppContextManager.INSTANCE.getApplicationContext(), vssConfig);
                return ((Boolean) Origin.call()).booleanValue();
            }
            throw e;
        }
    }

    public Bitmap alloc(int i) {
        try {
            return (Bitmap) Origin.call();
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.out3", "all6", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            int iLIZ = OutOfMemoryErrorHeapGCExperiment.LIZ();
            if (iLIZ > 0) {
                HeapGCOptimizer.VssConfig vssConfig = new HeapGCOptimizer.VssConfig();
                vssConfig.periodOfCheck = -1;
                vssConfig.periodOfShrink = -1.0f;
                vssConfig.shrinkStep = iLIZ;
                HeapGCOptimizer.optimizeRegionSpaceVSS(AppContextManager.INSTANCE.getApplicationContext(), vssConfig);
                return (Bitmap) Origin.call();
            }
            throw e;
        }
    }

    public void execute(Runnable runnable) {
        try {
            Origin.callVoid();
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.out3", "exe", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            int iLIZ = OutOfMemoryErrorHeapGCExperiment.LIZ();
            if (iLIZ > 0) {
                HeapGCOptimizer.VssConfig vssConfig = new HeapGCOptimizer.VssConfig();
                vssConfig.periodOfCheck = -1;
                vssConfig.periodOfShrink = -1.0f;
                vssConfig.shrinkStep = iLIZ;
                HeapGCOptimizer.optimizeRegionSpaceVSS(AppContextManager.INSTANCE.getApplicationContext(), vssConfig);
                Origin.callVoid();
                return;
            }
            throw e;
        }
    }
}
