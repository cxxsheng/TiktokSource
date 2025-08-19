package com.ss.android.ugc.aweme.lancet;

import X.C02F2;
import X.C02JI;
import X.C1IIL;
import X.C2319031FjG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ConfigRepoLancet;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import me.ele.lancet.base.Origin;

/* loaded from: classes49.dex */
public class ConfigRepoLancet {
    public static boolean shouldHook;

    public static Boolean lambda$static$1() {
        boolean z;
        if (!C1IIL.LJI() && !C2319031FjG.LJFF()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$static$2() {
        boolean z;
        if (!C1IIL.LJIIJ() && C1IIL.LJIIIZ() == null) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    static {
        Keva repo = Keva.getRepo("ExpIntegration");
        boolean z = repo.getBoolean("should_hook", true);
        shouldHook = z;
        if (z) {
            shouldHook = ((Boolean) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1IIE
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ConfigRepoLancet.lambda$static$4((CallScope) obj);
                }
            })).booleanValue();
            repo.storeBoolean("should_hook", false);
        }
    }

    public static Boolean lambda$static$0() {
        boolean z = true;
        if (!C1IIL.LJII() && !C2319031FjG.LJ()) {
            Integer num = C02JI.LIZ;
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!IPadCommonServiceDelegate.INSTANCE.LJIIL() || C02JI.LIZIZ() < 1) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static float unsafeCaseFloat(Object obj) {
        if (obj instanceof Double) {
            return (float) ((Double) obj).doubleValue();
        }
        return ((Float) obj).floatValue();
    }

    public static /* synthetic */ CallResult lambda$static$4(CallScope callScope) {
        callScope.on(1, new Function0() { // from class: X.1IIH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfigRepoLancet.lambda$static$0();
            }
        });
        callScope.on(2, new Function0() { // from class: X.1III
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfigRepoLancet.lambda$static$1();
            }
        });
        callScope.on(4, new Function0() { // from class: X.1IIJ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfigRepoLancet.lambda$static$2();
            }
        });
        callScope.on(6, new Function0() { // from class: X.1IIF
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C1IIL.LJIIIIZZ());
            }
        });
        callScope.on(5, new Function0() { // from class: X.1IIG
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C1IIL.LJIIJJI());
            }
        });
        return callScope.onDefault(new Function0() { // from class: X.1IIK
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ConfigRepoLancet.shouldHook);
            }
        });
    }

    public double getDoubleValue(String str, double d) {
        Object value;
        if (shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                return ((Double) value).doubleValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.con18", "gdou1va", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Double) Origin.call()).doubleValue();
    }

    public float getFloatValue(String str, float f) {
        Object value;
        if (shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                return unsafeCaseFloat(value);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.con18", "gflva", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Float) Origin.call()).floatValue();
    }

    public int getIntValue(String str, int i) {
        Object value;
        if (shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                if (value.equals(Boolean.TRUE)) {
                    return 1;
                }
                if (value.equals(Boolean.FALSE)) {
                    return 0;
                }
                return Integer.parseInt(value.toString());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.con18", "gint3va", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Integer) Origin.call()).intValue();
    }

    public long getLongValue(String str, long j) {
        Object value;
        if (shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                return Long.parseLong(value.toString());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.con18", "glonva", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Long) Origin.call()).longValue();
    }

    public String getStringValue(String str, String str2) {
        Object value;
        if (shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                return value.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.con18", "gstrva", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (String) Origin.call();
    }

    public Object getValue(String str, Class cls) {
        Object value;
        if (shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                return C02F2.INSTANCE.getGson().fromJson(value.toString(), cls);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.con18", "gva", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Origin.call();
    }

    public boolean getBooleanValue(String str, boolean z) {
        Object value;
        if (shouldHook && (value = IntegrateConfigs.getValue(str)) != null) {
            try {
                if (value.equals(1)) {
                    return true;
                }
                if (value.equals(0)) {
                    return false;
                }
                return Boolean.parseBoolean(value.toString());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.con18", "gboova", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) Origin.call()).booleanValue();
    }
}
