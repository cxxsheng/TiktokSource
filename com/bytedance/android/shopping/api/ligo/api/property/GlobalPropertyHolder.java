package com.bytedance.android.shopping.api.ligo.api.property;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes43.dex */
public final class GlobalPropertyHolder<T> {
    public int LIZ;
    public T LIZIZ;
    public IGlobalPropertyProvider<T> LIZJ;
    public final List<IGlobalPropertyChangeListener<T>> LIZLLL = new ArrayList();

    public final T getValue() {
        IGlobalPropertyProvider<T> iGlobalPropertyProvider;
        int i = this.LIZ;
        if (i != 1) {
            if (i != 2 || (iGlobalPropertyProvider = this.LIZJ) == null) {
                return null;
            }
            return iGlobalPropertyProvider.getValue();
        }
        return this.LIZIZ;
    }

    public final void removeGlobalPropertyChangeListener(IGlobalPropertyChangeListener<?> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TypeIntrinsics.asMutableCollection(this.LIZLLL).remove(listener);
    }

    public final void addGlobalPropertyChangeListener(IGlobalPropertyChangeListener<?> listener, boolean z) {
        T t2;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZ == 2) {
            return;
        }
        ((ArrayList) this.LIZLLL).add(listener);
        if (z && (t2 = this.LIZIZ) != null) {
            listener.onValueChanged(t2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setValueProvider(IGlobalPropertyProvider<?> provider, String str) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (this.LIZ == 1) {
            return;
        }
        this.LIZ = 2;
        this.LIZJ = provider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setValue(Object obj, String str) {
        if (this.LIZ == 2) {
            return;
        }
        this.LIZ = 1;
        if (obj != 0) {
            T t2 = this.LIZIZ;
            this.LIZIZ = obj;
            if (!Intrinsics.areEqual(t2, obj)) {
                Iterator it = ((ArrayList) this.LIZLLL).iterator();
                while (it.hasNext()) {
                    ((IGlobalPropertyChangeListener) it.next()).onValueChanged(this.LIZIZ);
                }
            }
        }
    }
}
