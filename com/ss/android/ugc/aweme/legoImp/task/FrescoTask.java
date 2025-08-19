package com.ss.android.ugc.aweme.legoImp.task;

import X.C1278410jGO;
import X.C1885440z3T;
import X.C1892010zE4;
import X.InterfaceC1214770hbk;
import X.InterfaceC1278430jGQ;
import android.content.Context;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.librarian.Librarian;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.memory.MemoryTrimType;
import com.facebook.common.memory.MemoryTrimmable;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.ss.android.ugc.aweme.experiment.EnableFrescoLazyExperiment;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask;
import com.ss.android.ugc.aweme.legoImp.task.FrescoTask;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.android.ugc.nimbleworker.ScheduleType;

/* loaded from: classes21.dex */
public class FrescoTask extends LegoRunStateTask {
    public static volatile boolean a;

    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        if (EnableFrescoLazyExperiment.LIZ() != 0 && EnableFrescoLazyExperiment.LIZ() != 3) {
            return WorkType.MAIN;
        }
        return WorkType.BACKGROUND;
    }

    public static void LIZJ() throws Exception {
        try {
            C1885440z3T.LIZIZ = new InterfaceC1278430jGQ() { // from class: X.0jGN
                @Override // X.InterfaceC1278430jGQ
                public final void loadLibrary(String str) {
                    Librarian.LIZLLL(str);
                }
            };
            C1892010zE4.LIZ();
            C1278410jGO.LIZ.registerMemoryTrimmable(new MemoryTrimmable() { // from class: X.0zCH
                @Override // com.facebook.common.memory.MemoryTrimmable
                public final void trim(MemoryTrimType memoryTrimType) {
                    int i = C159100cU.LIZ;
                    int i2 = C159100cU.LIZ;
                    try {
                        if (memoryTrimType == MemoryTrimType.OnSystemLowMemoryWhileAppInForeground) {
                            if (i2 != 2 && i2 != 4) {
                                FrescoTask.LIZ(i2);
                                C679100Qdd.LIZ.LIZIZ();
                                return;
                            }
                            return;
                        }
                        if (memoryTrimType == MemoryTrimType.OnCloseToDalvikHeapLimit) {
                            FrescoTask.LIZ(i2);
                            C679100Qdd.LIZ.LIZIZ();
                        } else if (memoryTrimType == MemoryTrimType.OnSystemLowMemoryWhileAppInBackground && i2 != 3 && i2 != 4) {
                            FrescoTask.LIZ(i2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.FrescoTask$2", "trim", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.fre34", "runCore", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(e, "[Lighten][Fresco][Initializer][Throwable]");
            throw e;
        }
    }

    public static void LIZ(int i) {
        if (i == 1) {
            InterfaceC1214770hbk interfaceC1214770hbkLIZ = Lighten.LIZ();
            if (interfaceC1214770hbkLIZ != null) {
                interfaceC1214770hbkLIZ.LJFF();
                return;
            }
            return;
        }
        ImagePipelineFactory.getInstance().getImagePipeline().clearMemoryCaches();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        try {
            NimbleWorker.checkPointStartLock(0);
            if (!a) {
                synchronized (FrescoTask.class) {
                    if (!a) {
                        LIZJ();
                        a = true;
                    }
                }
            }
            if (EnableFrescoLazyExperiment.LIZ() == 0 || EnableFrescoLazyExperiment.LIZ() == 3 || EnableFrescoLazyExperiment.LIZ() == 4) {
                PreNitaViewRunnable preNitaViewRunnable = PreNitaViewRunnable.c;
                if (preNitaViewRunnable.getScheduleType() == ScheduleType.IMMEDIATELY) {
                    preNitaViewRunnable.run(context);
                } else {
                    Lego.INSTANCE.commit(preNitaViewRunnable);
                }
            }
        } finally {
            NimbleWorker.checkPointEndLock(0);
        }
    }
}
