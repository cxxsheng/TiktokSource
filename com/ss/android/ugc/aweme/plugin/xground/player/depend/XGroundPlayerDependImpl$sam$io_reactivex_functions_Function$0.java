package com.ss.android.ugc.aweme.plugin.xground.player.depend;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class XGroundPlayerDependImpl$sam$io_reactivex_functions_Function$0 implements Function {
    public final /* synthetic */ Function1 a;

    public XGroundPlayerDependImpl$sam$io_reactivex_functions_Function$0(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ Object apply(Object obj) {
        return this.a.invoke(obj);
    }
}
