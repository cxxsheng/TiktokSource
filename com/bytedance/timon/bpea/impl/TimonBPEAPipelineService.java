package com.bytedance.timon.bpea.impl;

import X.C1243360iLr;
import X.C1243490iM4;
import X.C1243510iM6;
import X.C1243810iMa;
import X.C1243820iMb;
import X.C1243910iMk;
import X.C1243980iMr;
import X.C1244000iMt;
import X.C1244220iNF;
import android.app.Application;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public final class TimonBPEAPipelineService implements ITMLifecycleService {
    public static volatile TimonBPEAPipelineService LIZ;

    public static TimonBPEAPipelineService LIZIZ() {
        if (LIZ == null) {
            synchronized (TimonBPEAPipelineService.class) {
                if (LIZ == null) {
                    LIZ = new TimonBPEAPipelineService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "bpea_pipeline";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.MAIN;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.MIDDLE;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        if (TMEnv.LJIJ && C1243360iLr.LIZ("init.bpea_pipline.enable", true)) {
            return true;
        }
        return false;
    }

    public static void LIZJ() throws BPEAException, IllegalAccessException, InstantiationException {
        C1243820iMb c1243820iMb = new C1243820iMb("Collect", null);
        C1243820iMb c1243820iMb2 = new C1243820iMb("Collect", "HybridTokenCert");
        C1244220iNF.LIZJ(c1243820iMb);
        C1244220iNF.LIZJ(c1243820iMb2);
        Class[] clsArr = {C1243980iMr.class, C1243910iMk.class, C1244000iMt.class};
        if (C1243810iMa.LIZ) {
            clsArr = new Class[]{C1243980iMr.class, C1244000iMt.class};
        }
        C1244220iNF.LIZIZ(c1243820iMb, clsArr);
        C1244220iNF.LIZIZ(c1243820iMb2, clsArr);
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) {
        Object objCreateFailure;
        try {
            LIZJ();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.bp.im.TimonBPEAPipelineService", "in", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1243490iM4.LIZLLL().e("Timon-BPEA Service", "loadConfig failed!", thM1869exceptionOrNullimpl);
        }
    }
}
