package com.bytedance.revenue.platform.api.core.rx;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DisposableKt {
    public static final <T extends Disposable> T bind(T t2, CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        if (compositeDisposable != null) {
            compositeDisposable.add(t2);
        }
        return t2;
    }
}
