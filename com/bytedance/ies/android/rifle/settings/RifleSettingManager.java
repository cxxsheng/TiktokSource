package com.bytedance.ies.android.rifle.settings;

import X.C1256270igg;
import X.C1540860q5h;
import X.C1541010q5w;
import X.C1541130q68;
import X.C1541170q6C;
import X.C1541180q6D;
import X.C1544460qBV;
import X.C2003807mL;
import X.C2077907yI;
import X.C418501dE;
import X.C453280HjH;
import X.InterfaceC1541270q6M;
import X.InterfaceC494501pU;
import X.RunnableC1541200q6F;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.android.rifle.settings.RifleSettingManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class RifleSettingManager {
    public C1541170q6C LIZ = new C1541170q6C(new C1541130q68(false, null, false, 7, null), new C1541180q6D(new C1540860q5h(false, false, true, false, true, true, false, false, false, true, true, true, true, true, true, true), new C418501dE(null)), new C1544460qBV(null, null, true, true, true, true, null, null, null, 0, true, 0, 0, null, null), new C2003807mL(null), new C2077907yI(null), new C1541010q5w(false, true, true, false, false, false, 0, false, false, true));
    public static final C453280HjH LIZJ = new C453280HjH();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(137));

    public final synchronized C1541010q5w LIZ() {
        return this.LIZ.LJFF();
    }

    public final synchronized C1541130q68 LIZIZ() {
        return this.LIZ.LJI();
    }

    public RifleSettingManager() {
        final InterfaceC1541270q6M interfaceC1541270q6M = C1256270igg.LIZJ.LIZIZ().LIZLLL;
        if (interfaceC1541270q6M != null) {
            ThreadUtils.LIZIZ().submit(new RunnableC1541200q6F(this, interfaceC1541270q6M.LIZIZ()));
            interfaceC1541270q6M.LIZ(new InterfaceC494501pU() { // from class: X.0q6E
                @Override // X.InterfaceC494501pU
                public final void callback() {
                    RifleSettingManager rifleSettingManager = this;
                    String strLIZIZ = interfaceC1541270q6M.LIZIZ();
                    rifleSettingManager.getClass();
                    ThreadUtils.LIZIZ().submit(new RunnableC1541200q6F(rifleSettingManager, strLIZIZ));
                }
            });
        }
    }
}
