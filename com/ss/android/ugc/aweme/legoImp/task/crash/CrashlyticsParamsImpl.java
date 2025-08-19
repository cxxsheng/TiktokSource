package com.ss.android.ugc.aweme.legoImp.task.crash;

import X.C01YU;
import X.C2321441Fn9;
import X.InterfaceC588202Az;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.analysis.LogOnLogListener;
import com.ss.android.ugc.aweme.experiment.QPerformanceOptAB;
import com.ss.android.ugc.aweme.framework.analysis.ICrashlyticsParams;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class CrashlyticsParamsImpl implements ICrashlyticsParams {
    public static volatile CrashlyticsParamsImpl LIZ;

    public static CrashlyticsParamsImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (CrashlyticsParamsImpl.class) {
                if (LIZ == null) {
                    LIZ = new CrashlyticsParamsImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.framework.analysis.ICrashlyticsParams
    public final Context getContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.ss.android.ugc.aweme.framework.analysis.ICrashlyticsParams
    public final CopyOnWriteArrayList<InterfaceC588202Az> LIZ() {
        CopyOnWriteArrayList<InterfaceC588202Az> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        try {
            if (!QPerformanceOptAB.LIZ()) {
                copyOnWriteArrayList.add(new LogOnLogListener());
            }
            copyOnWriteArrayList.add(new C2321441Fn9(C01YU.LIZ()));
            return copyOnWriteArrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.cr.CrashlyticsParamsImpl", "getOnLogListeners", "java/lang/Throwable", ProfileManager.VERSION);
            return copyOnWriteArrayList;
        }
    }
}
