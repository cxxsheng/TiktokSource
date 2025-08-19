package com.ss.android.mannor.api.bridgecontext;

import X.C11JJ;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class MannorContextProviderFactory {
    public final Map<Class<?>, C11JJ<?>> LIZ = new LinkedHashMap();

    public final <T> T LIZIZ(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C11JJ c11jj = (C11JJ) ((LinkedHashMap) this.LIZ).get(clazz);
        if (c11jj == null || (t2 = (T) c11jj.provideInstance()) == null || !clazz.isAssignableFrom(t2.getClass())) {
            return null;
        }
        return t2;
    }

    public final <T> void LIZJ(Class<T> clazz, final T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C11JJ<T> c11jj = new C11JJ<T>(t2) { // from class: X.11JI
            public T LIZ;

            @Override // X.C11JJ
            public final void release() {
                this.LIZ = null;
            }

            @Override // X.C11JJ
            public final T provideInstance() {
                return this.LIZ;
            }

            {
                this.LIZ = t2;
            }
        };
        C11JJ<T> c11jj2 = (C11JJ) ((LinkedHashMap) this.LIZ).get(clazz);
        if (c11jj2 != null && c11jj2 != c11jj) {
            c11jj2.release();
        }
        this.LIZ.put(clazz, c11jj);
    }
}
