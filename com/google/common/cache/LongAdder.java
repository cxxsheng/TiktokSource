package com.google.common.cache;

import X.C2177461A3p;
import X.InterfaceC212759187u;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* loaded from: classes41.dex */
public final class LongAdder extends Striped64 implements Serializable, InterfaceC212759187u {
    public static final long serialVersionUID = 7249069246863182397L;

    @Override // com.google.common.cache.Striped64
    public final long fn(long j, long j2) {
        return j + j2;
    }

    public void decrement() {
        add(-1L);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return sum();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return sum();
    }

    @Override // X.InterfaceC212759187u
    public void increment() {
        add(1L);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) sum();
    }

    @Override // java.lang.Number
    public long longValue() {
        return sum();
    }

    public void reset() {
        internalReset(0L);
    }

    public String toString() {
        return Long.toString(sum());
    }

    @Override // X.InterfaceC212759187u
    public long sum() {
        long j = this.base;
        C2177461A3p[] c2177461A3pArr = this.cells;
        if (c2177461A3pArr != null) {
            for (C2177461A3p c2177461A3p : c2177461A3pArr) {
                if (c2177461A3p != null) {
                    j += c2177461A3p.LIZ;
                }
            }
        }
        return j;
    }

    public long sumThenReset() {
        long j = this.base;
        C2177461A3p[] c2177461A3pArr = this.cells;
        this.base = 0L;
        if (c2177461A3pArr != null) {
            for (C2177461A3p c2177461A3p : c2177461A3pArr) {
                if (c2177461A3p != null) {
                    j += c2177461A3p.LIZ;
                    c2177461A3p.LIZ = 0L;
                }
            }
        }
        return j;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.busy = 0;
        this.cells = null;
        this.base = objectInputStream.readLong();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(sum());
    }

    @Override // X.InterfaceC212759187u
    public void add(long j) {
        int length;
        C2177461A3p c2177461A3p;
        C2177461A3p[] c2177461A3pArr = this.cells;
        if (c2177461A3pArr == null) {
            long j2 = this.base;
            if (casBase(j2, j2 + j)) {
                return;
            }
        }
        int[] iArr = Striped64.threadHashCode.get();
        boolean zLIZ = true;
        if (iArr != null && c2177461A3pArr != null && (length = c2177461A3pArr.length) >= 1 && (c2177461A3p = c2177461A3pArr[(length - 1) & iArr[0]]) != null) {
            long j3 = c2177461A3p.LIZ;
            zLIZ = c2177461A3p.LIZ(j3, j3 + j);
            if (zLIZ) {
                return;
            }
        }
        retryUpdate(j, iArr, zLIZ);
    }
}
