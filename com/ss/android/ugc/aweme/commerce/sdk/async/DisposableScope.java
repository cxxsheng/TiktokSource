package com.ss.android.ugc.aweme.commerce.sdk.async;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class DisposableScope {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(80));

    public final Disposable LIZ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        ((CompositeDisposable) this.LIZ.getValue()).add(disposable);
        return disposable;
    }
}
