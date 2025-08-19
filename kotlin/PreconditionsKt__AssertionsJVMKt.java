package kotlin;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class PreconditionsKt__AssertionsJVMKt {
    /* renamed from: assert, reason: not valid java name */
    public static final void m1863assert(boolean z) {
    }

    /* renamed from: assert, reason: not valid java name */
    public static final void m1864assert(boolean z, Function0<? extends Object> lazyMessage) {
        Intrinsics.checkNotNullParameter(lazyMessage, "lazyMessage");
    }
}
