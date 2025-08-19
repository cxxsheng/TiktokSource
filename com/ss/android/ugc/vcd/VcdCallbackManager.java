package com.ss.android.ugc.vcd;

import X.C808680Vh9;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes13.dex */
public final class VcdCallbackManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(982));

    public static void LIZ() {
        Iterator it = ((CopyOnWriteArrayList) LIZ.getValue()).iterator();
        while (it.hasNext()) {
            Function1 function1 = (Function1) it.next();
            function1.invoke(new C808680Vh9(false, true));
            Intrinsics.checkNotNull(function1);
            LIZLLL(function1);
        }
    }

    public static void LIZJ() {
        Iterator it = ((CopyOnWriteArrayList) LIZ.getValue()).iterator();
        while (it.hasNext()) {
            Function1 function1 = (Function1) it.next();
            function1.invoke(new C808680Vh9(true, false));
            Intrinsics.checkNotNull(function1);
            LIZLLL(function1);
        }
    }

    public static void LIZLLL(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        TypeIntrinsics.asMutableCollection(LIZ.getValue()).remove(callback);
    }

    public static void LIZIZ(int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Iterator it = ((CopyOnWriteArrayList) LIZ.getValue()).iterator();
        while (it.hasNext()) {
            Function1 function1 = (Function1) it.next();
            function1.invoke(new C808680Vh9(false, false, i, errorMessage));
            Intrinsics.checkNotNull(function1);
            LIZLLL(function1);
        }
    }
}
