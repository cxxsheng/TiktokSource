package com.bytedance.ies.powerpreload.task;

import X.C1882130yy8;
import X.C1882150yyA;
import X.C1882170yyC;
import X.C1882240yyJ;
import X.InterfaceC1882230yyI;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.powerpreload.outer.PreloadInitConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TaskManager {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(103));

    public final HashMap<C1882240yyJ, Set<C1882150yyA>> LIZIZ() {
        return (HashMap) this.LIZ.getValue();
    }

    public final C1882240yyJ LIZJ(String str) {
        Set<C1882240yyJ> setKeySet = LIZIZ().keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet, "map.keys");
        for (C1882240yyJ c1882240yyJ : setKeySet) {
            if (Intrinsics.areEqual(str, c1882240yyJ.LJFF)) {
                return c1882240yyJ;
            }
        }
        return null;
    }

    public final C1882240yyJ LIZLLL(String str) {
        Set<C1882240yyJ> setKeySet = LIZIZ().keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet, "map.keys");
        for (C1882240yyJ c1882240yyJ : setKeySet) {
            if (Intrinsics.areEqual(str, c1882240yyJ.LJI)) {
                return c1882240yyJ;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C1882240yyJ c1882240yyJ, InterfaceC1882230yyI interfaceC1882230yyI, final Task<?> task, String str) {
        if (LIZIZ().containsKey(c1882240yyJ)) {
            Set<C1882150yyA> set = LIZIZ().get(c1882240yyJ);
            Object obj = null;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((C1882150yyA) next).LIZIZ(interfaceC1882230yyI.getClass(), str)) {
                        obj = next;
                        break;
                    }
                }
                C1882150yyA c1882150yyA = (C1882150yyA) obj;
                if (c1882150yyA == null) {
                    if (set != null) {
                        C1882150yyA c1882150yyA2 = new C1882150yyA(interfaceC1882230yyI.getClass(), str);
                        c1882150yyA2.LIZ = task;
                        set.add(c1882150yyA2);
                    }
                } else {
                    new ALambdaS868S0100000_37((Task) task, 80);
                    C1882170yyC.LIZJ.getClass();
                    if (C1882170yyC.LIZIZ != null && C1882130yy8.LIZ == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("config");
                    }
                    c1882150yyA.LIZ = task;
                }
            }
        } else {
            HashMap<C1882240yyJ, Set<C1882150yyA>> mapLIZIZ = LIZIZ();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            new C1882150yyA(interfaceC1882230yyI.getClass(), str);
            mapLIZIZ.put(c1882240yyJ, linkedHashSet);
        }
        PreloadInitConfig preloadInitConfig = C1882130yy8.LIZ;
        if (preloadInitConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        preloadInitConfig.LIZLLL.invoke().execute(new Runnable() { // from class: X.0yy9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                try {
                    task.run();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.powerpreload.ta.TaskManager$runIt$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C1882170yyC.LIZJ.getClass();
                    if (C1882170yyC.LIZIZ != null) {
                        PreloadInitConfig preloadInitConfig2 = C1882130yy8.LIZ;
                        if (preloadInitConfig2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("config");
                        }
                        if (preloadInitConfig2.LIZIZ) {
                            throw e;
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }
}
