package io.reactivex.internal.functions;

import X.C1632090sSq;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.functions.ObjectHelper;

/* loaded from: classes27.dex */
public final class ObjectHelper {
    public static final C1632090sSq LIZ = new BiPredicate<Object, Object>() { // from class: X.0sSq
        @Override // io.reactivex.functions.BiPredicate
        public final boolean test(Object obj, Object obj2) {
            return ObjectHelper.LIZ(obj, obj2);
        }
    };

    public static <T> BiPredicate<T, T> equalsPredicate() {
        return LIZ;
    }

    public ObjectHelper() {
        throw new IllegalStateException("No instances!");
    }

    public static boolean LIZ(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null && obj.equals(obj2)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static <T> T requireNonNull(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(str);
    }

    public static void LIZIZ(int i, String str) {
        if (i > 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" > 0 required but it was ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static void LIZJ(long j, String str) {
        if (j > 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" > 0 required but it was ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
