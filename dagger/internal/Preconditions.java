package dagger.internal;

import X.InterfaceC777600UVn;

/* loaded from: classes43.dex */
public final class Preconditions {
    public static <T> T checkNotNullFromProvides(T t2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public static void LIZIZ(Object obj, String str) {
        if (obj != null) {
        } else {
            throw new NullPointerException(str);
        }
    }

    public static void LIZ(InterfaceC777600UVn interfaceC777600UVn, Object obj) {
        if (interfaceC777600UVn != null) {
        } else {
            throw new NullPointerException("%s.androidInjector() returned null".replace("%s", ((Class) obj).getCanonicalName()));
        }
    }
}
