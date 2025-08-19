package com.ss.android.ugc.aweme.experiment;

import X.C1277010jE8;
import X.C154400bj;
import X.C2236091CXc;
import X.C818850VxY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("nita_pre_inflate_v2")
/* loaded from: classes44.dex */
public final class NPreCreateV2AB {

    @Group(english = "default", isDefault = true, value = "默认值")
    public static final C2236091CXc LIZ = new C2236091CXc();
    public static final C2236091CXc LIZIZ;
    public static final Lazy LIZJ;

    public static final C2236091CXc LIZ() {
        return (C2236091CXc) LIZJ.getValue();
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        if (!LIZ().LIZJ() && !C154400bj.LIZ) {
            return false;
        }
        return true;
    }

    static {
        C2236091CXc c2236091CXc = new C2236091CXc();
        c2236091CXc.LJI();
        c2236091CXc.LJII();
        c2236091CXc.LJIIIZ();
        c2236091CXc.LJIIIIZZ();
        LIZIZ = c2236091CXc;
        LIZJ = LazyKt__LazyJVMKt.lazy((NPreCreateV2AB$config$2) new Function0<C2236091CXc>() { // from class: com.ss.android.ugc.aweme.experiment.NPreCreateV2AB$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C2236091CXc invoke() {
                try {
                    ABManager aBManager = ABManager.getInstance();
                    C2236091CXc c2236091CXc2 = NPreCreateV2AB.LIZ;
                    C2236091CXc c2236091CXc3 = (C2236091CXc) aBManager.getValueSafely(true, "nita_pre_inflate_v2", 31744, C2236091CXc.class, c2236091CXc2);
                    if (c2236091CXc3 == null) {
                        C2236091CXc c2236091CXc4 = NPreCreateV2AB.LIZ;
                        return c2236091CXc2;
                    }
                    return c2236091CXc3;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.NPreCreateV2AB$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                    C2236091CXc c2236091CXc5 = NPreCreateV2AB.LIZ;
                    return NPreCreateV2AB.LIZ;
                }
            }
        });
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        Object objInvoke;
        if (NunkiOptAB.LIZ()) {
            Boolean bool = Boolean.FALSE;
            AFLambdaS346S0000000_48 aFLambdaS346S0000000_48 = AFLambdaS346S0000000_48.get$arr$(112);
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                objInvoke = C1277010jE8.LIZIZ(nunki.LIZIZ().LJ("enable_nita_preload_degrade", bool, aFLambdaS346S0000000_48), aFLambdaS346S0000000_48);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                objInvoke = aFLambdaS346S0000000_48.invoke();
            }
            return ((Boolean) objInvoke).booleanValue();
        }
        if (LIZ().LIZ() && !BizDegradeStrategy.LIZ("enable_nita_preload_degrade")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        Object objInvoke;
        if (NunkiOptAB.LIZ()) {
            Boolean bool = Boolean.FALSE;
            AFLambdaS346S0000000_48 aFLambdaS346S0000000_48 = AFLambdaS346S0000000_48.get$arr$(113);
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                objInvoke = C1277010jE8.LIZIZ(nunki.LIZIZ().LJ("enable_nita_preload_degrade", bool, aFLambdaS346S0000000_48), aFLambdaS346S0000000_48);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                objInvoke = aFLambdaS346S0000000_48.invoke();
            }
            return ((Boolean) objInvoke).booleanValue();
        }
        if (LIZ().LIZIZ() && !BizDegradeStrategy.LIZ("enable_nita_preload_degrade")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ() {
        Object objInvoke;
        if (NunkiOptAB.LIZ()) {
            Boolean bool = Boolean.FALSE;
            AFLambdaS346S0000000_48 aFLambdaS346S0000000_48 = AFLambdaS346S0000000_48.get$arr$(114);
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                objInvoke = C1277010jE8.LIZIZ(nunki.LIZIZ().LJ("enable_nita_preload_degrade", bool, aFLambdaS346S0000000_48), aFLambdaS346S0000000_48);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                objInvoke = aFLambdaS346S0000000_48.invoke();
            }
            return ((Boolean) objInvoke).booleanValue();
        }
        if (LIZ().LIZLLL() && !BizDegradeStrategy.LIZ("enable_nita_preload_degrade")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJFF() {
        Object objInvoke;
        if (NunkiOptAB.LIZ()) {
            Boolean bool = Boolean.FALSE;
            AFLambdaS346S0000000_48 aFLambdaS346S0000000_48 = AFLambdaS346S0000000_48.get$arr$(115);
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                objInvoke = C1277010jE8.LIZIZ(nunki.LIZIZ().LJ("enable_nita_preload_degrade", bool, aFLambdaS346S0000000_48), aFLambdaS346S0000000_48);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                objInvoke = aFLambdaS346S0000000_48.invoke();
            }
            return ((Boolean) objInvoke).booleanValue();
        }
        if (LIZ().LJ() && !BizDegradeStrategy.LIZ("enable_nita_preload_degrade")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJI() {
        Object objInvoke;
        if (NunkiOptAB.LIZ()) {
            Boolean bool = Boolean.FALSE;
            AFLambdaS346S0000000_48 aFLambdaS346S0000000_48 = AFLambdaS346S0000000_48.get$arr$(116);
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                objInvoke = C1277010jE8.LIZIZ(nunki.LIZIZ().LJ("enable_nita_preload_degrade", bool, aFLambdaS346S0000000_48), aFLambdaS346S0000000_48);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                objInvoke = aFLambdaS346S0000000_48.invoke();
            }
            return ((Boolean) objInvoke).booleanValue();
        }
        if (LIZ().LJFF() && !BizDegradeStrategy.LIZ("enable_nita_preload_degrade")) {
            return true;
        }
        return false;
    }
}
