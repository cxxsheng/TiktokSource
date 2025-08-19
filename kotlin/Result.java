package kotlin;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Result<T> implements Serializable {
    public static final Companion Companion = new Companion(null);
    public final Object value;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Result m1865boximpl(Object obj) {
        return new Result(obj);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static <T> Object m1866constructorimpl(Object obj) {
        return obj;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m1867equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof Result) && Intrinsics.areEqual(obj, ((Result) obj2).m1875unboximpl());
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1868equalsimpl0(Object obj, Object obj2) {
        return Intrinsics.areEqual(obj, obj2);
    }

    public static /* synthetic */ void getValue$annotations() {
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m1871hashCodeimpl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public boolean equals(Object obj) {
        return m1867equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m1871hashCodeimpl(this.value);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m1875unboximpl() {
        return this.value;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        private final <T> Object success(T t2) {
            Result.m1866constructorimpl(t2);
            return t2;
        }

        private final <T> Object failure(Throwable exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            Object objCreateFailure = ResultKt.createFailure(exception);
            Result.m1866constructorimpl(objCreateFailure);
            return objCreateFailure;
        }
    }

    public static final class Failure implements Serializable {
        public final Throwable exception;

        public int hashCode() {
            return this.exception.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failure(");
            sb.append(this.exception);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public Failure(Throwable exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        public boolean equals(Object obj) {
            if ((obj instanceof Failure) && Intrinsics.areEqual(this.exception, ((Failure) obj).exception)) {
                return true;
            }
            return false;
        }
    }

    public String toString() {
        return m1874toStringimpl(this.value);
    }

    /* renamed from: isFailure-impl, reason: not valid java name */
    public static final boolean m1872isFailureimpl(Object obj) {
        return obj instanceof Failure;
    }

    public /* synthetic */ Result(Object obj) {
        this.value = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: getOrNull-impl, reason: not valid java name */
    public static final T m1870getOrNullimpl(Object obj) {
        if (m1872isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }

    /* renamed from: isSuccess-impl, reason: not valid java name */
    public static final boolean m1873isSuccessimpl(Object obj) {
        return !(obj instanceof Failure);
    }

    /* renamed from: exceptionOrNull-impl, reason: not valid java name */
    public static final Throwable m1869exceptionOrNullimpl(Object obj) {
        if (obj instanceof Failure) {
            return ((Failure) obj).exception;
        }
        return null;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m1874toStringimpl(Object obj) {
        if (obj instanceof Failure) {
            return obj.toString();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success(");
        sb.append(obj);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
