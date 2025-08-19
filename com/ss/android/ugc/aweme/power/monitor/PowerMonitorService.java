package com.ss.android.ugc.aweme.power.monitor;

import X.C20156813n9;
import X.C20157413nF;
import X.C20157513nG;
import X.C20158613nR;
import X.C20159113nW;
import X.InterfaceC1280200jJH;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PowerMonitorService implements IPowerMonitorService {
    public static volatile PowerMonitorService LIZ;

    public static PowerMonitorService LIZLLL() {
        if (LIZ == null) {
            synchronized (PowerMonitorService.class) {
                if (LIZ == null) {
                    LIZ = new PowerMonitorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.power.monitor.IPowerMonitorService
    public final C20156813n9 LIZIZ() {
        C20157513nG c20157513nG;
        C20157413nF c20157413nF = C20159113nW.LIZJ;
        if (c20157413nF != null && (c20157513nG = c20157413nF.LJI) != null) {
            return c20157513nG.LJFF;
        }
        return null;
    }

    public static IPowerMonitorService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPowerMonitorService.class, false);
        if (serviceFromMap != null) {
            return (IPowerMonitorService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.power.monitor.IPowerMonitorService
    public final void LIZ(InterfaceC1280200jJH listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!C20159113nW.LIZ) {
            ((ArrayList) C20159113nW.LJI).add(listener);
            return;
        }
        C20158613nR c20158613nR = C20159113nW.LJ;
        if (c20158613nR == null) {
            return;
        }
        c20158613nR.LIZLLL(listener);
    }
}
