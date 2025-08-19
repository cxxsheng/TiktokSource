package com.ss.android.ugc.aweme.services.utils;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishServicesKtAdapterKt$sam$io_reactivex_functions_Function$0 implements Function {
    public final /* synthetic */ Function1 function;

    public PublishServicesKtAdapterKt$sam$io_reactivex_functions_Function$0(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ Object apply(Object obj) {
        return this.function.invoke(obj);
    }
}
