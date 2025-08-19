package com.bytedance.squirtle.security.sfw;

import X.AnonymousClass0260;
import X.C1233670i6E;
import X.C1233800i6R;
import X.C1235080i8V;
import X.C1235130i8a;
import X.C1235190i8g;
import X.C1235220i8j;
import X.C1235230i8k;
import X.C1235240i8l;
import X.C1235250i8m;
import X.C1235260i8n;
import X.C1235270i8o;
import X.C1235350i8w;
import X.C1236250iAO;
import X.C1239070iEw;
import X.C530501vI;
import X.C722102l6;
import Y.ACallableS414S0100000_27;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.bytedance.squirtle.security.sfw.config.SFWCheckControlSettings;
import com.bytedance.squirtle.security.sfw.config.StrategiesCenter;
import com.bytedance.squirtle.security.sfw.log.SFWLogTrace;
import com.bytedance.squirtle.security.sfw.monitor.PerformanceMetrics;
import com.bytedance.squirtle.security.sfw.scene.SceneIdentifyHelper;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class SFWManager {
    public static C1233800i6R LIZ;
    public static C1235080i8V LIZIZ;
    public static final AtomicBoolean LIZJ;
    public static C1235230i8k LIZLLL;
    public static C530501vI LJ;
    public static volatile boolean LJFF;

    static {
        C1236250iAO.LIZ();
        LIZJ = new AtomicBoolean(false);
    }

    public static C1235080i8V LIZLLL() {
        if (!LJFF) {
            return null;
        }
        C1235080i8V c1235080i8V = LIZIZ;
        if (c1235080i8V == null) {
            Intrinsics.throwUninitializedPropertyAccessException("space");
        }
        return c1235080i8V;
    }

    public static boolean LJFF(SFWModuleName sFWModuleName) {
        int i = C1235260i8n.LIZ[sFWModuleName.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                C1235230i8k c1235230i8k = LIZLLL;
                if (c1235230i8k == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("switchConfig");
                }
                return c1235230i8k.LIZJ.LIZIZ();
            }
            C1235230i8k c1235230i8k2 = LIZLLL;
            if (c1235230i8k2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("switchConfig");
            }
            return c1235230i8k2.LIZJ.LIZLLL();
        }
        C1235230i8k c1235230i8k3 = LIZLLL;
        if (c1235230i8k3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchConfig");
        }
        return c1235230i8k3.LIZJ.LIZ();
    }

    public static ACallableS414S0100000_27 LJII(SFWModuleName sFWModuleName) {
        boolean z;
        if (LJFF) {
            int i = C1235260i8n.LIZIZ[sFWModuleName.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    C1235230i8k c1235230i8k = LIZLLL;
                    if (c1235230i8k == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("switchConfig");
                    }
                    z = c1235230i8k.LIZ;
                } else {
                    return null;
                }
            } else {
                C1235230i8k c1235230i8k2 = LIZLLL;
                if (c1235230i8k2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("switchConfig");
                }
                z = c1235230i8k2.LIZIZ;
            }
            if (z) {
                return new ACallableS414S0100000_27(sFWModuleName, 3);
            }
            return null;
        }
        return null;
    }

    public static void LIZIZ(String str, JSONObject jSONObject) {
        Object objCreateFailure;
        if (LJFF) {
            try {
                C1235080i8V c1235080i8VLIZLLL = LIZLLL();
                objCreateFailure = null;
                if (c1235080i8VLIZLLL != null) {
                    c1235080i8VLIZLLL.onEvent("log", str, jSONObject, (String) null);
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sf.SFWManager", "dis2e", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1235250i8m.LIZ("SFWManager", "dispatchEvent", thM1869exceptionOrNullimpl);
            }
        }
    }

    public static boolean LJI(SFWModuleName sFWModuleName, Function0 function0) {
        C1235080i8V c1235080i8VLIZLLL;
        if (LJFF && LJFF(sFWModuleName) && (c1235080i8VLIZLLL = LIZLLL()) != null) {
            Map<String, ?> map = (Map) function0.invoke();
            StrategiesCenter strategiesCenter = c1235080i8VLIZLLL.LJII;
            String value = sFWModuleName.getValue();
            C1235350i8w c1235350i8w = strategiesCenter.LIZIZ;
            if (c1235350i8w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadConfig");
            }
            List<AnonymousClass0260> list = c1235350i8w.LJII().get(value);
            if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
                for (AnonymousClass0260 anonymousClass0260 : list) {
                    if (SecRulerAdapter.LIZJ.LIZ(anonymousClass0260.LIZ(), map)) {
                        if (C1235270i8o.LIZ(anonymousClass0260.LIZJ()) | SFWLogTrace.LIZIZ.LIZ()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static C722102l6 LIZJ(SFWModuleName sFWModuleName, Map map) {
        if (LJFF && LJFF(sFWModuleName)) {
            C1235080i8V c1235080i8VLIZLLL = LIZLLL();
            if (c1235080i8VLIZLLL != null) {
                SceneIdentifyHelper sceneIdentifyHelper = c1235080i8VLIZLLL.LJFF;
                sceneIdentifyHelper.getClass();
                try {
                    C1233670i6E c1233670i6ELIZ = sceneIdentifyHelper.LIZ.LIZ();
                    try {
                        if (TypeIntrinsics.isMutableMap(map)) {
                            map.put("BD", c1233670i6ELIZ);
                            map.put("NULL", null);
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("BD", c1233670i6ELIZ);
                            linkedHashMap.put("NULL", null);
                            linkedHashMap.putAll(map);
                        }
                        C722102l6 c722102l6LIZIZ = SecRulerAdapter.LIZJ.LIZIZ(map);
                        try {
                            sceneIdentifyHelper.LIZ.LIZJ();
                            Result.m1866constructorimpl(Unit.INSTANCE);
                            return c722102l6LIZIZ;
                        } catch (Throwable th) {
                            return c722102l6LIZIZ;
                        }
                    } catch (Throwable th2) {
                        try {
                            CatcherTrace.reportThrowable(th2, "c.b.squirtle.sec.sf.sce.SceneIdentifyHelper", "executeBySpace", "java/lang/Throwable", ProfileManager.VERSION);
                            C1235250i8m.LIZ("SceneIdentifyHelper", "executeBySpace", th2);
                            try {
                                sceneIdentifyHelper.LIZ.LIZJ();
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th3) {
                            }
                            return SecRulerAdapter.LIZJ.LIZIZ(map);
                        } catch (Throwable th4) {
                            try {
                                sceneIdentifyHelper.LIZ.LIZJ();
                                Result.m1866constructorimpl(Unit.INSTANCE);
                                throw th4;
                            } finally {
                                CatcherTrace.reportThrowable(th3, "c.b.squirtle.sec.sf.sce.SceneIdentifyHelper", "executeBySpace", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th3));
                            }
                        }
                    }
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.b.squirtle.sec.sf.sce.SceneIdentifyHelper", "executeBySpace", "java/lang/Throwable", ProfileManager.VERSION);
                    return SecRulerAdapter.LIZJ.LIZIZ(map);
                }
            }
            return SecRulerAdapter.LIZJ.LIZIZ(map);
        }
        return SecRulerAdapter.LIZJ.LIZIZ(map);
    }

    public static void LJ(Context context, C1233800i6R c1233800i6R) {
        int i;
        if (LIZJ.compareAndSet(false, true)) {
            C1235220i8j c1235220i8j = new C1235220i8j("initial_load", null, null, null, null, null, null);
            C1235190i8g c1235190i8g = PerformanceMetrics.LIZ;
            c1235220i8j.LJFF(Long.valueOf(PerformanceMetrics.LJ(new ALambdaS552S0200000_27(context, c1233800i6R, 12)).LIZ));
            C1235080i8V c1235080i8V = LIZIZ;
            if (c1235080i8V == null) {
                Intrinsics.throwUninitializedPropertyAccessException("space");
            }
            C1235130i8a c1235130i8a = c1235080i8V.LJII.LIZLLL;
            c1235220i8j.LIZIZ(c1235130i8a.LIZJ);
            if (c1235130i8a.LIZIZ) {
                i = 1;
            } else {
                i = 0;
            }
            c1235220i8j.LJI(i);
            c1235220i8j.LJ(c1235130i8a.LIZ);
            c1235220i8j.LIZLLL(Long.valueOf(c1235130i8a.LJ));
            c1235220i8j.LIZJ(Long.valueOf(c1235130i8a.LIZLLL));
            boolean zLIZ = C1239070iEw.LIZ("sfw_check_with_route_trace_v3", false);
            boolean zLIZ2 = C1239070iEw.LIZ("sfw_check_with_app_jump", false);
            C1235240i8l c1235240i8l = (C1235240i8l) C1239070iEw.LIZIZ(C1235240i8l.class, "sfw_engine_enable_of_module_v3");
            if (c1235240i8l == null) {
                c1235240i8l = new C1235240i8l(true, true, true);
            }
            LIZLLL = new C1235230i8k(zLIZ, zLIZ2, c1235240i8l);
            Lazy lazy = SFWCheckControlSettings.LIZ;
            C530501vI c530501vI = (C530501vI) C1239070iEw.LIZIZ(C530501vI.class, "sfw_check_control");
            if (c530501vI == null) {
                c530501vI = (C530501vI) SFWCheckControlSettings.LIZ.getValue();
            }
            LJ = c530501vI;
            PerformanceMetrics.LIZJ(c1235220i8j);
            LJFF = true;
            C1235250i8m.LIZJ("SFWManager", AFLambdaS325S0000000_27.get$arr$(280));
        }
    }

    public static void LIZ(String str, String str2, String str3, Map map) {
        Object objCreateFailure;
        if (!LJFF) {
            return;
        }
        try {
            C1235080i8V c1235080i8VLIZLLL = LIZLLL();
            if (c1235080i8VLIZLLL != null) {
                c1235080i8VLIZLLL.onEvent(str, str2, (Map<String, ?>) map, str3);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sf.SFWManager", "dis2e", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1235250i8m.LIZ("SFWManager", "dispatchEvent", thM1869exceptionOrNullimpl);
        }
    }
}
