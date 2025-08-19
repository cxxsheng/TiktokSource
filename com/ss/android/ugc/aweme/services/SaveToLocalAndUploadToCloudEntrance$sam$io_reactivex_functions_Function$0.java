package com.ss.android.ugc.aweme.services;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Function$0 implements Function {
    public final /* synthetic */ Function1 function;

    public SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Function$0(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ Object apply(Object obj) {
        return this.function.invoke(obj);
    }
}
