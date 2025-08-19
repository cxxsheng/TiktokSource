package com.bytedance.common.utility.collection;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class WeakEqualReference<T> extends WeakReference<T> {
    public int hash;

    public int hashCode() {
        return this.hash;
    }

    public WeakEqualReference(T t2) {
        int iHashCode;
        super(t2);
        if (t2 == null) {
            iHashCode = 0;
        } else {
            iHashCode = t2.hashCode();
        }
        this.hash = iHashCode;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof WeakEqualReference)) {
            return false;
        }
        Object obj2 = super.get();
        Object obj3 = ((Reference) obj).get();
        if (obj2 == null) {
            if (obj2 != obj3) {
                return false;
            }
            return true;
        }
        return obj2.equals(obj3);
    }
}
