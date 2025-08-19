package com.ss.android.ugc.aweme.experiment;

import X.C01CC;
import X.C1238200iDX;
import X.C1238210iDY;
import X.C1238230iDa;
import X.C934403eF;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.service.ILiveActiveInfoService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("live_init_opt_new_ab")
/* loaded from: classes21.dex */
public final class LiveInitOptNewAB {

    @Group(isDefault = true, value = "默认不开启")
    public static final C1238200iDX LIZ = new C1238200iDX();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(734));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(733));
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;

    public static final C1238200iDX LIZIZ() {
        return (C1238200iDX) LIZJ.getValue();
    }

    public static final C1238230iDa LIZJ() {
        return (C1238230iDa) LJFF.getValue();
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        if ((LIZIZ().LIZLLL() & 2) > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJFF() {
        if ((LIZIZ().LIZLLL() & 1) > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJI() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    @JvmStatic
    public static final int LIZ() {
        ILiveActiveInfoService.LIZ.getClass();
        ILiveActiveInfoService iLiveActiveInfoServiceLIZ = C934403eF.LIZ();
        if (iLiveActiveInfoServiceLIZ.LIZIZ()) {
            return 0;
        }
        if (iLiveActiveInfoServiceLIZ.LIZJ()) {
            return 1;
        }
        if (iLiveActiveInfoServiceLIZ.LJ()) {
            return 2;
        }
        if (iLiveActiveInfoServiceLIZ.LIZ()) {
            return 3;
        }
        iLiveActiveInfoServiceLIZ.LIZLLL();
        return 4;
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS325S0000000_27.get$arr$(732));
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS325S0000000_27.get$arr$(731));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(735));
    }

    @JvmStatic
    public static final void LJII() {
        C1238200iDX c1238200iDX;
        C1238210iDY c1238210iDYLIZIZ;
        Map<Integer, C1238230iDa> mapLIZ;
        try {
            ABManager aBManager = ABManager.getInstance();
            c1238200iDX = LIZ;
            C1238200iDX c1238200iDX2 = (C1238200iDX) aBManager.getValueSafely(true, "live_init_opt_new_ab", 31744, C1238200iDX.class, c1238200iDX);
            if (c1238200iDX2 != null) {
                c1238200iDX = c1238200iDX2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.liv550", "u", "java/lang/Throwable", ProfileManager.VERSION);
            c1238200iDX = LIZ;
        }
        if ((C01CC.LIZ & 2) > 0 && (c1238210iDYLIZIZ = c1238200iDX.LIZIZ()) != null && (mapLIZ = c1238210iDYLIZIZ.LIZ()) != null && !mapLIZ.isEmpty()) {
            int iLIZ = LIZ();
            C1238230iDa c1238230iDa = mapLIZ.get(Integer.valueOf(iLIZ));
            if (c1238230iDa != null) {
                c1238200iDX.LJII(new C1238210iDY(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(iLIZ), c1238230iDa))));
            } else {
                c1238200iDX.LJII(null);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_init_opt_new_ab_repo", 1).storeString("live_init_opt_new_ab", GsonProtectorUtils.toJson((Gson) LIZIZ.getValue(), c1238200iDX));
    }

    @JvmStatic
    public static final boolean LJ(int i) {
        if (LJI() && (i & LIZJ().LJI()) > 0) {
            return true;
        }
        return false;
    }
}
