package com.bytedance.timon.pipeline;

import X.C0ITF;
import X.InterfaceC1246220iQT;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TimonEntity {
    public static final /* synthetic */ int LJ = 0;
    public final ReentrantReadWriteLock LIZ = new ReentrantReadWriteLock();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(328));
    public final boolean LIZJ;
    public final InterfaceC1246220iQT LIZLLL;

    public final C0ITF LIZIZ(Class<? extends C0ITF> cls) {
        if (this.LIZJ) {
            InterfaceC1246220iQT interfaceC1246220iQT = this.LIZLLL;
            if (interfaceC1246220iQT != null) {
                return interfaceC1246220iQT.get(cls);
            }
            return null;
        }
        return (C0ITF) ((Map) this.LIZIZ.getValue()).get(cls);
    }

    public final boolean LIZJ(Class<? extends C0ITF> cls) {
        if (this.LIZJ) {
            InterfaceC1246220iQT interfaceC1246220iQT = this.LIZLLL;
            if (interfaceC1246220iQT != null) {
                return interfaceC1246220iQT.LIZIZ(cls);
            }
            return false;
        }
        return ((Map) this.LIZIZ.getValue()).containsKey(cls);
    }

    public final C0ITF LIZLLL(Class<? extends C0ITF> cls) {
        C0ITF c0itf;
        if (this.LIZJ) {
            InterfaceC1246220iQT interfaceC1246220iQT = this.LIZLLL;
            if (interfaceC1246220iQT != null) {
                c0itf = interfaceC1246220iQT.get(cls);
                if (c0itf == null) {
                }
            } else {
                c0itf = null;
            }
            Intrinsics.throwNpe();
        } else {
            ReentrantReadWriteLock.ReadLock lock = this.LIZ.readLock();
            lock.lock();
            try {
                c0itf = (C0ITF) ((Map) this.LIZIZ.getValue()).get(cls);
                if (c0itf == null) {
                    Intrinsics.throwNpe();
                }
            } finally {
                lock.unlock();
            }
        }
        return c0itf;
    }

    public TimonEntity(boolean z, InterfaceC1246220iQT interfaceC1246220iQT) {
        this.LIZJ = z;
        this.LIZLLL = interfaceC1246220iQT;
    }

    public final void LIZ(Class<? extends C0ITF> cls, C0ITF c0itf) {
        int readHoldCount;
        if (this.LIZJ) {
            InterfaceC1246220iQT interfaceC1246220iQT = this.LIZLLL;
            if (interfaceC1246220iQT != null) {
                interfaceC1246220iQT.LIZ(cls, c0itf);
                return;
            }
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.LIZ;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            ((Map) this.LIZIZ.getValue()).put(cls, c0itf);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
