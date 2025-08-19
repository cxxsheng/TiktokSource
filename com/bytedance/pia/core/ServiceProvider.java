package com.bytedance.pia.core;

import X.C1GB1;
import X.C1GB3;
import X.C1GB4;
import X.C1GB7;
import X.C2332111GAk;
import X.C2332191GAs;
import X.C2332261GAz;
import X.InterfaceC1483060oaT;
import X.InterfaceC2332031GAc;
import X.InterfaceC524901uO;
import X.InterfaceC530001vD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.pia.core.api.services.IPiaLifeCycleService;
import com.bytedance.pia.core.api.services.IPiaWorkerService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class ServiceProvider {
    public final Map<Class<?>, Object> services = new HashMap();

    public ServiceProvider() {
        put(IPiaWorkerService.class, C1GB1.LIZ);
        put(InterfaceC1483060oaT.class, C1GB4.LIZ);
        put(IPiaLifeCycleService.class, C2332191GAs.LIZ);
        put(InterfaceC530001vD.class, C2332111GAk.LIZ);
        put(InterfaceC2332031GAc.class, new InterfaceC2332031GAc() { // from class: X.1GAa
            @Override // X.InterfaceC2332031GAc
            public final void LIZ(C1GAZ appInfo) {
                C1GAW.LIZ.getClass();
                Intrinsics.checkNotNullParameter(appInfo, "appInfo");
                if (C1GAW.LIZIZ == null) {
                    C1GAW.LIZJ = appInfo;
                    C1GAW.LIZLLL = "abtest-ch.snssdk.com";
                    Keva repo = Keva.getRepo("pia_settings");
                    Intrinsics.checkNotNullExpressionValue(repo, "getRepo(SETTINGS_REPO_NAME)");
                    C1GAW.LIZIZ = repo;
                    C1GAZ c1gaz = C1GAW.LIZJ;
                    if (c1gaz == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appInfo");
                        c1gaz = null;
                    }
                    c1gaz.getClass();
                    C1GAW.LIZLLL();
                }
            }
        });
        put(InterfaceC524901uO.class, C1GB3.LIZ);
        put(C1GB7.class, C2332261GAz.LIZ);
    }

    public <T> T get(Class<T> cls) {
        try {
            return (T) this.services.get(cls);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.ServiceProvider", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    private <T> void put(Class<T> cls, T t2) {
        this.services.put(cls, t2);
    }
}
