package io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    public static final long serialVersionUID = 3949248817947090603L;

    public Throwable terminate() {
        return ExceptionHelper.LIZIZ(this);
    }

    public boolean isTerminated() {
        if (get() == ExceptionHelper.LIZ) {
            return true;
        }
        return false;
    }

    public boolean addThrowable(Throwable th) {
        return ExceptionHelper.LIZ(this, th);
    }
}
