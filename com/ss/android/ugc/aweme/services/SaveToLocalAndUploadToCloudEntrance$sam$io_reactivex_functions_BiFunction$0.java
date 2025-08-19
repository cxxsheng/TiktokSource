package com.ss.android.ugc.aweme.services;

import io.reactivex.functions.BiFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_BiFunction$0 implements BiFunction {
    public final /* synthetic */ Function2 function;

    public SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_BiFunction$0(Function2 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    @Override // io.reactivex.functions.BiFunction
    public final /* synthetic */ Object apply(Object obj, Object obj2) {
        return this.function.invoke(obj, obj2);
    }
}
