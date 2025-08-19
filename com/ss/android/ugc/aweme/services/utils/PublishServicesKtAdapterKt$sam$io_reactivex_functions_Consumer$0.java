package com.ss.android.ugc.aweme.services.utils;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishServicesKtAdapterKt$sam$io_reactivex_functions_Consumer$0 implements Consumer {
    public final /* synthetic */ Function1 function;

    public PublishServicesKtAdapterKt$sam$io_reactivex_functions_Consumer$0(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    @Override // io.reactivex.functions.Consumer
    public final /* synthetic */ void accept(Object obj) {
        this.function.invoke(obj);
    }
}
