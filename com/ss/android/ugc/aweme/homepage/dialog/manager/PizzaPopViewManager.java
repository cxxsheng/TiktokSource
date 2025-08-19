package com.ss.android.ugc.aweme.homepage.dialog.manager;

import X.C1790490waK;
import X.C856410Xbw;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PizzaPopViewManager {
    public static final PizzaPopViewManager LIZ = new PizzaPopViewManager();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public static Map LIZIZ() {
        return (Map) LIZJ.getValue();
    }

    public static InterfaceC1791130wbM LIZJ() {
        return (InterfaceC1791130wbM) LIZIZ.getValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(349));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS318S0000000_20.get$arr$(425));
    }

    public static C1790490waK LIZ(String componentId) {
        C1790490waK c1790490waKLJIIIIZZ;
        List<String> listLIZJ;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        InterfaceC1791130wbM interfaceC1791130wbMLIZJ = LIZJ();
        if (interfaceC1791130wbMLIZJ != null) {
            c1790490waKLJIIIIZZ = interfaceC1791130wbMLIZJ.LJIIIIZZ(componentId);
            if (c1790490waKLJIIIIZZ == null || (listLIZJ = c1790490waKLJIIIIZZ.LIZJ()) == null || listLIZJ.isEmpty()) {
            }
            return c1790490waKLJIIIIZZ;
        }
        c1790490waKLJIIIIZZ = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getComponentConfig null. componentId ");
        sb.append(componentId);
        sb.append(" config ");
        sb.append(c1790490waKLJIIIIZZ);
        sb.append(". pzEngine ");
        sb.append(LIZJ());
        ALog.i("LoggerPizzaConfig", StringBuilderCache.release(sb));
        return c1790490waKLJIIIIZZ;
    }

    public static void LIZLLL(String taskId) {
        InterfaceC1791130wbM interfaceC1791130wbMLIZJ;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) LIZIZ().get(taskId);
        if (interfaceC1790950wb4 == null) {
            return;
        }
        LIZIZ().remove(taskId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideDialog taskId: ");
        sb.append(taskId);
        sb.append(" componentId: ");
        sb.append(interfaceC1790950wb4.id());
        sb.append(" lastState ");
        sb.append(interfaceC1790950wb4.state());
        C856410Xbw.LIZJ(StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(interfaceC1790950wb4.state(), "none") && !Intrinsics.areEqual(interfaceC1790950wb4.state(), "added") && !Intrinsics.areEqual(interfaceC1790950wb4.state(), "hide") && (interfaceC1791130wbMLIZJ = LIZJ()) != null) {
            interfaceC1791130wbMLIZJ.z9(interfaceC1790950wb4);
        }
    }

    public static void LJ(String taskId) {
        String strId;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) LIZIZ().remove(taskId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removePopViewComponent taskId: ");
        sb.append(taskId);
        sb.append(" componentId: ");
        String strState = null;
        if (interfaceC1790950wb4 != null) {
            strId = interfaceC1790950wb4.id();
        } else {
            strId = null;
        }
        sb.append(strId);
        sb.append(" lastState ");
        if (interfaceC1790950wb4 != null) {
            strState = interfaceC1790950wb4.state();
        }
        sb.append(strState);
        C856410Xbw.LIZJ(StringBuilderCache.release(sb));
    }

    public static void LJFF(String taskId) {
        InterfaceC1791130wbM interfaceC1791130wbMLIZJ;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) LIZIZ().get(taskId);
        if (interfaceC1790950wb4 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showDialog taskId: ");
        sb.append(taskId);
        sb.append(" componentId: ");
        sb.append(interfaceC1790950wb4.id());
        sb.append(" lastState ");
        sb.append(interfaceC1790950wb4.state());
        C856410Xbw.LIZJ(StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(interfaceC1790950wb4.state(), "show") && (interfaceC1791130wbMLIZJ = LIZJ()) != null) {
            interfaceC1791130wbMLIZJ.ka(interfaceC1790950wb4);
        }
    }
}
