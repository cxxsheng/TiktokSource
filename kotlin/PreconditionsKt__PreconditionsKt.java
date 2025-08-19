package kotlin;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class PreconditionsKt__PreconditionsKt extends PreconditionsKt__AssertionsJVMKt {
    public static final void check(boolean z) {
        if (z) {
            return;
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }

    public static final <T> T checkNotNull(T t2) {
        if (t2 != null) {
            return t2;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public static final Void error(Object message) {
        Intrinsics.checkNotNullParameter(message, "message");
        throw new IllegalStateException(message.toString());
    }

    public static final void require(boolean z) {
        if (z) {
            return;
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final <T> T requireNotNull(T t2) {
        if (t2 != null) {
            return t2;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public static final void check(boolean z, Function0<? extends Object> lazyMessage) {
        Intrinsics.checkNotNullParameter(lazyMessage, "lazyMessage");
        if (z) {
        } else {
            throw new IllegalStateException(lazyMessage.invoke().toString());
        }
    }

    public static final <T> T checkNotNull(T t2, Function0<? extends Object> lazyMessage) {
        Intrinsics.checkNotNullParameter(lazyMessage, "lazyMessage");
        if (t2 != null) {
            return t2;
        }
        throw new IllegalStateException(lazyMessage.invoke().toString());
    }

    public static final void require(boolean z, Function0<? extends Object> lazyMessage) {
        Intrinsics.checkNotNullParameter(lazyMessage, "lazyMessage");
        if (z) {
        } else {
            throw new IllegalArgumentException(lazyMessage.invoke().toString());
        }
    }

    public static final <T> T requireNotNull(T t2, Function0<? extends Object> lazyMessage) {
        Intrinsics.checkNotNullParameter(lazyMessage, "lazyMessage");
        if (t2 != null) {
            return t2;
        }
        throw new IllegalArgumentException(lazyMessage.invoke().toString());
    }
}
