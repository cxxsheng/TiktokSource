package kotlin;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class StandardKt__StandardKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final Void TODO() {
        throw new NotImplementedError(null, 1, 0 == true ? 1 : 0);
    }

    public static final Void TODO(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append(reason);
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    public static final <R> R run(Function0<? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return block.invoke();
    }

    public static final <T> T also(T t2, Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(t2);
        return t2;
    }

    public static final <T> T apply(T t2, Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(t2);
        return t2;
    }

    public static final <T, R> R let(T t2, Function1<? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return block.invoke(t2);
    }

    public static final <T, R> R run(T t2, Function1<? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return block.invoke(t2);
    }

    public static final <T, R> R with(T t2, Function1<? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return block.invoke(t2);
    }

    public static final void repeat(int i, Function1<? super Integer, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        for (int i2 = 0; i2 < i; i2++) {
            action.invoke(Integer.valueOf(i2));
        }
    }

    public static final <T> T takeIf(T t2, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (!predicate.invoke(t2).booleanValue()) {
            return null;
        }
        return t2;
    }

    public static final <T> T takeUnless(T t2, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (predicate.invoke(t2).booleanValue()) {
            return null;
        }
        return t2;
    }
}
