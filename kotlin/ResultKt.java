package kotlin;

import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ResultKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T getOrThrow(Object obj) {
        throwOnFailure(obj);
        return obj;
    }

    public static final Object createFailure(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new Result.Failure(exception);
    }

    public static final void throwOnFailure(Object obj) {
        if (!(obj instanceof Result.Failure)) {
        } else {
            throw ((Result.Failure) obj).exception;
        }
    }

    public static final <R> Object runCatching(Function0<? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            R rInvoke = block.invoke();
            Result.m1866constructorimpl(rInvoke);
            return rInvoke;
        } catch (Throwable th) {
            Object objCreateFailure = createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            return objCreateFailure;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <R, T extends R> R getOrDefault(Object obj, R r) {
        if (Result.m1872isFailureimpl(obj)) {
            return r;
        }
        return obj;
    }

    public static final <T> Object onFailure(Object obj, Function1<? super Throwable, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            action.invoke(thM1869exceptionOrNullimpl);
        }
        return obj;
    }

    public static final <T> Object onSuccess(Object obj, Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Result.m1873isSuccessimpl(obj)) {
            action.invoke(obj);
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <R, T extends R> R getOrElse(Object obj, Function1<? super Throwable, ? extends R> onFailure) {
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            return onFailure.invoke(thM1869exceptionOrNullimpl);
        }
        return obj;
    }

    public static final <R, T> Object map(Object obj, Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        if (Result.m1873isSuccessimpl(obj)) {
            R rInvoke = transform.invoke(obj);
            Result.m1866constructorimpl(rInvoke);
            return rInvoke;
        }
        Result.m1866constructorimpl(obj);
        return obj;
    }

    public static final <R, T extends R> Object recover(Object obj, Function1<? super Throwable, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            R rInvoke = transform.invoke(thM1869exceptionOrNullimpl);
            Result.m1866constructorimpl(rInvoke);
            return rInvoke;
        }
        return obj;
    }

    public static final <R, T extends R> Object recoverCatching(Object obj, Function1<? super Throwable, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            try {
                R rInvoke = transform.invoke(thM1869exceptionOrNullimpl);
                Result.m1866constructorimpl(rInvoke);
                return rInvoke;
            } catch (Throwable th) {
                Object objCreateFailure = createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                return objCreateFailure;
            }
        }
        return obj;
    }

    public static final <R, T> Object mapCatching(Object obj, Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        if (Result.m1873isSuccessimpl(obj)) {
            try {
                R rInvoke = transform.invoke(obj);
                Result.m1866constructorimpl(rInvoke);
                return rInvoke;
            } catch (Throwable th) {
                Object objCreateFailure = createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                return objCreateFailure;
            }
        }
        Result.m1866constructorimpl(obj);
        return obj;
    }

    public static final <T, R> Object runCatching(T t2, Function1<? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            R rInvoke = block.invoke(t2);
            Result.m1866constructorimpl(rInvoke);
            return rInvoke;
        } catch (Throwable th) {
            Object objCreateFailure = createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            return objCreateFailure;
        }
    }

    public static final <R, T> R fold(Object obj, Function1<? super T, ? extends R> onSuccess, Function1<? super Throwable, ? extends R> onFailure) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl == null) {
            return onSuccess.invoke(obj);
        }
        return onFailure.invoke(thM1869exceptionOrNullimpl);
    }
}
