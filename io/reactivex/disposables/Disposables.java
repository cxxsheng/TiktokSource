package io.reactivex.disposables;

import io.reactivex.functions.Action;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;

/* loaded from: classes27.dex */
public final class Disposables {
    public static Disposable empty() {
        return LIZIZ(Functions.LIZIZ);
    }

    public Disposables() {
        throw new IllegalStateException("No instances!");
    }

    public static Disposable LIZ(Action action) {
        ObjectHelper.requireNonNull(action, "run is null");
        return new ActionDisposable(action);
    }

    public static Disposable LIZIZ(Runnable runnable) {
        ObjectHelper.requireNonNull(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }
}
