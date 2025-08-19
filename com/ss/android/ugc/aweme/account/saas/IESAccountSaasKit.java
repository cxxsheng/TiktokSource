package com.ss.android.ugc.aweme.account.saas;

import X.C0VD4;
import X.C0VD5;
import X.C0VY0;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class IESAccountSaasKit {
    public static final IESAccountSaasKit LIZ = new IESAccountSaasKit();
    public static final IESAccountSaasKit$rootComponentProvider$1 LIZIZ = new IESAccountSaasKit$rootComponentProvider$1();
    public static transient boolean LIZJ;

    public static C0VD4 LIZ(Class clazz) {
        C0VD5 c0vd5;
        Map<Class<C0VD5>, C0VD5> mapLIZLLL;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        DIContainer dIContainerBH = LIZIZ.BH();
        if (dIContainerBH != null && (mapLIZLLL = dIContainerBH.LIZLLL()) != null) {
            c0vd5 = mapLIZLLL.get(clazz);
        } else {
            c0vd5 = null;
        }
        if (!(c0vd5 instanceof C0VD4)) {
            return null;
        }
        return (C0VD4) c0vd5;
    }

    public final void LIZIZ(C0VY0 iesAccountDependConfig) {
        Intrinsics.checkNotNullParameter(iesAccountDependConfig, "iesAccountDependConfig");
        if (LIZJ) {
            return;
        }
        synchronized (this) {
            if (LIZJ) {
                return;
            }
            DIContainer dIContainerBH = LIZIZ.BH();
            if (dIContainerBH != null) {
                new ALambdaS903S0100000_19(iesAccountDependConfig, 388).invoke(dIContainerBH);
            }
            LIZJ = true;
        }
    }
}
