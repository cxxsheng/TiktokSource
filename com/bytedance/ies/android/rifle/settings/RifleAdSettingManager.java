package com.bytedance.ies.android.rifle.settings;

import X.AbstractC1544210qB6;
import X.C0KZV;
import X.C1515010pQ0;
import X.C1541030q5y;
import X.C1541220q6H;
import X.C1544230qB8;
import X.C1544470qBW;
import X.InterfaceC1541270q6M;
import X.InterfaceC494501pU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.IRifleAdConfig;
import com.bytedance.ies.android.rifle.utils.RifleUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.depend.rifle.RifleAdConfigImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class RifleAdSettingManager {
    public C1541220q6H LIZ = new C1541220q6H(new C1544470qBW(null, null, true, true, true, null, null, true, 0, 0, null, null, null, null), new C1541030q5y(false, true, true, false, false, true, true));
    public static final C1515010pQ0 LIZLLL = new C1515010pQ0();
    public static final C1544230qB8 LIZIZ = new AbstractC1544210qB6<InterfaceC1541270q6M>() { // from class: X.0qB8
        @Override // X.AbstractC1544210qB6
        public final InterfaceC1541270q6M LIZ() {
            IRifleAdConfig rifleAdConfigImpl;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRifleAdConfig.class, false);
            if (serviceFromMap != null) {
                rifleAdConfigImpl = (IRifleAdConfig) serviceFromMap;
            } else {
                rifleAdConfigImpl = new RifleAdConfigImpl();
            }
            return rifleAdConfigImpl.getSettingDepend();
        }
    };
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(136));

    public final synchronized C1544470qBW LIZ() {
        return this.LIZ.LIZ();
    }

    public final synchronized C1541030q5y LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    public RifleAdSettingManager() {
        C1515010pQ0 c1515010pQ0 = LIZLLL;
        c1515010pQ0.getClass();
        final InterfaceC1541270q6M value = LIZIZ.getValue(c1515010pQ0, C1515010pQ0.LIZ[0]);
        if (value != null) {
            LIZJ(value.LIZIZ());
            value.LIZ(new InterfaceC494501pU() { // from class: X.0q6K
                @Override // X.InterfaceC494501pU
                public final void callback() {
                    this.LIZJ(value.LIZIZ());
                }
            });
        }
    }

    public final synchronized void LIZJ(String str) {
        if (str != null) {
            if (str.length() > 0) {
                try {
                    RifleUtils.LIZLLL.getClass();
                    Object objFromJson = RifleUtils.LIZIZ().fromJson(str, C1541220q6H.class);
                    Intrinsics.checkExpressionValueIsNotNull(objFromJson, "RifleUtils.gson.fromJson…ettingsModel::class.java)");
                    this.LIZ = (C1541220q6H) objFromJson;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.set1.RifleAdSettingManager", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                    C0KZV.LIZIZ("RifleSettingManager");
                }
            }
        }
    }
}
