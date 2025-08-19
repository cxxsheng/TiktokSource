package com.bytedance.pia.core.spi;

import X.C1GBK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.spi.api.IPiaConfigTask;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.legoImp.task.PiaConfigTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public class ConfigTask implements IPiaConfigTask {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public void run() {
    }

    public static IPiaConfigTask get() {
        try {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPiaConfigTask.class, false);
            if (serviceFromMap != null) {
                return (IPiaConfigTask) serviceFromMap;
            }
            return PiaConfigTask.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.spi.ConfigTask", "g", "java/lang/Throwable", ProfileManager.VERSION);
            C1GBK.LJFF("[SPI] try get config task failed, fallback to default.");
            return new ConfigTask();
        }
    }
}
