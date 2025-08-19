package com.ss.android.ugc.aweme.album.ilasdk;

import X.C1776240wDL;
import X.InterfaceC1775500wC9;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ILASDKLoggerImpl implements InterfaceC1775500wC9 {
    public static final ILASDKLoggerImpl LIZ = new ILASDKLoggerImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(93));

    @Override // X.InterfaceC1775500wC9
    public final void print(int i, String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Function2 function2 = (Function2) ((Map) LIZIZ.getValue()).get(Integer.valueOf(i));
        if (function2 != null) {
            function2.invoke(tag, msg);
        } else {
            C1776240wDL.LIZJ.LJIIJJI(tag, msg);
        }
    }
}
