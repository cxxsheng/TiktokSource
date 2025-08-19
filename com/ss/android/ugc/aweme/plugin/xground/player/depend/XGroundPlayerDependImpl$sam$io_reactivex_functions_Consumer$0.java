package com.ss.android.ugc.aweme.plugin.xground.player.depend;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class XGroundPlayerDependImpl$sam$io_reactivex_functions_Consumer$0 implements Consumer {
    public final /* synthetic */ Function1 a;

    public XGroundPlayerDependImpl$sam$io_reactivex_functions_Consumer$0(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // io.reactivex.functions.Consumer
    public final /* synthetic */ void accept(Object obj) {
        this.a.invoke(obj);
    }
}
