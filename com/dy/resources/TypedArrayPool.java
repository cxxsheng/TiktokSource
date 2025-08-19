package com.dy.resources;

import X.C1276060jCb;
import X.InterfaceC1233940i6f;
import android.util.Pools;

/* loaded from: classes21.dex */
public class TypedArrayPool<T> extends Pools.SynchronizedPool<T> {
    public final InterfaceC1233940i6f<T> creator;

    @Override // android.util.Pools.SynchronizedPool, android.util.Pools.SimplePool, android.util.Pools.Pool
    public T acquire() {
        T t2 = (T) super.acquire();
        if (t2 == null) {
            C1276060jCb c1276060jCb = (C1276060jCb) this.creator;
            c1276060jCb.getClass();
            return (T) new DyTypeArray(c1276060jCb.LIZ);
        }
        return t2;
    }

    public TypedArrayPool(int i, InterfaceC1233940i6f<T> interfaceC1233940i6f) {
        super(i);
        this.creator = interfaceC1233940i6f;
    }

    public TypedArrayPool(int i, Object obj, InterfaceC1233940i6f<T> interfaceC1233940i6f) {
        super(i, obj);
        this.creator = interfaceC1233940i6f;
    }
}
