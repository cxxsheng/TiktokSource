package io.reactivex.exceptions;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes14.dex */
public final class UndeliverableException extends IllegalStateException {
    public static final long serialVersionUID = 1644750035281290266L;

    /* JADX WARN: Illegal instructions before constructor call */
    public UndeliverableException(Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | ");
        sb.append(th);
        super(StringBuilderCache.release(sb), th);
    }
}
