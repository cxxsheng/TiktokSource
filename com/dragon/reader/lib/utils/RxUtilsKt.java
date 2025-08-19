package com.dragon.reader.lib.utils;

import io.reactivex.disposables.Disposable;

/* loaded from: classes15.dex */
public final class RxUtilsKt {
    public static final boolean LIZ(Disposable disposable) {
        if (disposable != null) {
            return disposable.isDisposed();
        }
        return true;
    }

    public static final void safeDispose(Disposable disposable) {
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }
}
