package kotlinx.coroutines.channels;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChannelResult<T> {
    public static final Companion Companion = new Companion(null);
    public static final Failed failed = new Failed();
    public final Object holder;

    public static class Failed {
        public String toString() {
            return "Failed";
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ChannelResult m3524boximpl(Object obj) {
        return new ChannelResult(obj);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static <T> Object m3525constructorimpl(Object obj) {
        return obj;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m3526equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof ChannelResult) && Intrinsics.areEqual(obj, ((ChannelResult) obj2).m3536unboximpl());
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3527equalsimpl0(Object obj, Object obj2) {
        return Intrinsics.areEqual(obj, obj2);
    }

    public static /* synthetic */ void getHolder$annotations() {
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m3531hashCodeimpl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public boolean equals(Object obj) {
        return m3526equalsimpl(this.holder, obj);
    }

    public int hashCode() {
        return m3531hashCodeimpl(this.holder);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m3536unboximpl() {
        return this.holder;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        /* renamed from: failure-PtdJZtk, reason: not valid java name */
        public final <E> Object m3538failurePtdJZtk() {
            Failed failed = ChannelResult.failed;
            ChannelResult.m3525constructorimpl(failed);
            return failed;
        }

        /* renamed from: success-JP2dKIU, reason: not valid java name */
        public final <E> Object m3539successJP2dKIU(E e) {
            ChannelResult.m3525constructorimpl(e);
            return e;
        }

        /* renamed from: closed-JP2dKIU, reason: not valid java name */
        public final <E> Object m3537closedJP2dKIU(Throwable th) {
            Closed closed = new Closed(th);
            ChannelResult.m3525constructorimpl(closed);
            return closed;
        }
    }

    public String toString() {
        return m3535toStringimpl(this.holder);
    }

    public static final class Closed extends Failed {
        public final Throwable cause;

        public int hashCode() {
            Throwable th = this.cause;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @Override // kotlinx.coroutines.channels.ChannelResult.Failed
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Closed(");
            sb.append(this.cause);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public Closed(Throwable th) {
            this.cause = th;
        }

        public boolean equals(Object obj) {
            if ((obj instanceof Closed) && Intrinsics.areEqual(this.cause, ((Closed) obj).cause)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: isClosed-impl, reason: not valid java name */
    public static final boolean m3532isClosedimpl(Object obj) {
        return obj instanceof Closed;
    }

    /* renamed from: isFailure-impl, reason: not valid java name */
    public static final boolean m3533isFailureimpl(Object obj) {
        return obj instanceof Failed;
    }

    public /* synthetic */ ChannelResult(Object obj) {
        this.holder = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: getOrNull-impl, reason: not valid java name */
    public static final T m3529getOrNullimpl(Object obj) {
        if (obj instanceof Failed) {
            return null;
        }
        return obj;
    }

    /* renamed from: isSuccess-impl, reason: not valid java name */
    public static final boolean m3534isSuccessimpl(Object obj) {
        return !(obj instanceof Failed);
    }

    /* renamed from: exceptionOrNull-impl, reason: not valid java name */
    public static final Throwable m3528exceptionOrNullimpl(Object obj) {
        Closed closed;
        if (!(obj instanceof Closed) || (closed = (Closed) obj) == null) {
            return null;
        }
        return closed.cause;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: getOrThrow-impl, reason: not valid java name */
    public static final T m3530getOrThrowimpl(Object obj) throws Throwable {
        Throwable th;
        if (!(obj instanceof Failed)) {
            return obj;
        }
        if ((obj instanceof Closed) && (th = ((Closed) obj).cause) != null) {
            throw th;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Trying to call 'getOrThrow' on a failed channel result: ");
        sb.append(obj);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3535toStringimpl(Object obj) {
        if (obj instanceof Closed) {
            return ((Closed) obj).toString();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Value(");
        sb.append(obj);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
