package com.ss.android.ecom.pigeon.base.http;

import X.C1099700ec9;
import X.InterfaceC1100100ecn;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes19.dex */
public final class PigeonSyncToAsyncAdapter<E> {
    public final InterfaceC1100100ecn LIZ;
    public final IOperationCallback<E> LIZIZ;

    public final void LIZ(Function1<? super Continuation<? super C1099700ec9<E>>, ? extends Object> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new PigeonSyncToAsyncAdapter$call$1(func, this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PigeonSyncToAsyncAdapter(InterfaceC1100100ecn dep, IOperationCallback<? super E> callback) {
        Intrinsics.checkNotNullParameter(dep, "dep");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = dep;
        this.LIZIZ = callback;
    }
}
