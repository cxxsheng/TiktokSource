package com.ss.android.ugc.aweme.commercialize.feed.loki.controller;

import X.InterfaceC21510018zv;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LokiControllersRegister {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(105));

    public static ConcurrentHashSet LIZ(Function1 isEnterClearedProvider) {
        Intrinsics.checkNotNullParameter(isEnterClearedProvider, "isEnterClearedProvider");
        ConcurrentHashSet concurrentHashSet = new ConcurrentHashSet();
        concurrentHashSet.add(new ALambdaS970S0100000_33(isEnterClearedProvider, (Function1<? super InterfaceC21510018zv, Boolean>) 16));
        concurrentHashSet.add(new ALambdaS970S0100000_33(isEnterClearedProvider, (Function1<? super InterfaceC21510018zv, Boolean>) 17));
        concurrentHashSet.add(new ALambdaS970S0100000_33(isEnterClearedProvider, (Function1<? super InterfaceC21510018zv, Boolean>) 18));
        concurrentHashSet.add(new ALambdaS970S0100000_33(isEnterClearedProvider, (Function1<? super InterfaceC21510018zv, Boolean>) 19));
        concurrentHashSet.add(new ALambdaS968S0100000_31(isEnterClearedProvider, (Function1<? super String, Unit>) 12));
        concurrentHashSet.add(new ALambdaS970S0100000_33(isEnterClearedProvider, (Function1<? super InterfaceC21510018zv, Boolean>) 20));
        concurrentHashSet.add(new ALambdaS970S0100000_33(isEnterClearedProvider, (Function1<? super InterfaceC21510018zv, Boolean>) 21));
        concurrentHashSet.add(new ALambdaS970S0100000_33(isEnterClearedProvider, (Function1<? super InterfaceC21510018zv, Boolean>) 22));
        concurrentHashSet.add(new ALambdaS970S0100000_33(isEnterClearedProvider, (Function1<? super InterfaceC21510018zv, Boolean>) 23));
        return concurrentHashSet;
    }
}
