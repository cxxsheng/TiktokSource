package com.facebook.common.references;

import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import java.util.IdentityHashMap;
import java.util.Map;

/* loaded from: classes32.dex */
public final class SharedReference<T> {
    public static final Map<Object, Integer> LIZLLL = new IdentityHashMap();
    public T LIZ;
    public int LIZIZ;
    public final ResourceReleaser<T> LIZJ;

    public static class NullReferenceException extends RuntimeException {
        public NullReferenceException() {
            super("Null shared reference");
        }
    }

    public final synchronized T LIZJ() {
        return this.LIZ;
    }

    public final synchronized boolean LIZLLL() {
        boolean z;
        if (this.LIZIZ <= 0) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public final void LIZIZ() {
        T t2;
        if (LIZ() == 0) {
            synchronized (this) {
                t2 = this.LIZ;
                this.LIZ = null;
            }
            this.LIZJ.release(t2);
            LJ(t2);
        }
    }

    public final synchronized int LIZ() {
        boolean z;
        int i;
        if (LIZLLL()) {
            if (this.LIZIZ > 0) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkArgument(z);
            i = this.LIZIZ - 1;
            this.LIZIZ = i;
        } else {
            throw new NullReferenceException();
        }
        return i;
    }

    public static void LJ(Object obj) {
        Map<Object, Integer> map = LIZLLL;
        synchronized (map) {
            Integer num = (Integer) ((IdentityHashMap) map).get(obj);
            if (num == null) {
                FLog.wtf("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
            } else if (num.intValue() == 1) {
                ((IdentityHashMap) map).remove(obj);
            } else {
                ((IdentityHashMap) map).put(obj, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    public SharedReference(T t2, ResourceReleaser<T> resourceReleaser) {
        Preconditions.checkNotNull(t2);
        this.LIZ = t2;
        Preconditions.checkNotNull(resourceReleaser);
        this.LIZJ = resourceReleaser;
        this.LIZIZ = 1;
        Map<Object, Integer> map = LIZLLL;
        synchronized (map) {
            Integer num = (Integer) ((IdentityHashMap) map).get(t2);
            if (num == null) {
                ((IdentityHashMap) map).put(t2, 1);
            } else {
                ((IdentityHashMap) map).put(t2, Integer.valueOf(num.intValue() + 1));
            }
        }
    }
}
