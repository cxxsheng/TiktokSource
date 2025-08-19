package com.ss.android.ugc.aweme.launcher;

import X.C2251611Cxo;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* loaded from: classes12.dex */
public class LauncherServiceImpl implements ILauncherService {
    public static volatile LauncherServiceImpl LIZ;

    public static LauncherServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (LauncherServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LauncherServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.launcher.ILauncherService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.launcher.ILauncherService
    public final boolean LIZ() {
        return C2251611Cxo.LIZ(AppContextManager.INSTANCE.getApplicationContext(), null);
    }
}
