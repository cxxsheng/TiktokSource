package io.reactivex.exceptions;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes27.dex */
public final class OnErrorNotImplementedException extends RuntimeException {
    public static final long serialVersionUID = -6298857009889503852L;

    /* JADX WARN: Illegal instructions before constructor call */
    public OnErrorNotImplementedException(Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | ");
        sb.append(th);
        this(StringBuilderCache.release(sb), th);
    }

    public OnErrorNotImplementedException(String str, Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }
}
