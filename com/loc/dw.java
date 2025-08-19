package com.loc;

import android.os.SystemClock;
import android.util.LongSparseArray;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public final class dw {
    public static volatile dw g;
    public static Object h = new Object();
    public Object e = new Object();
    public Object f = new Object();
    public LongSparseArray<a> a = new LongSparseArray<>();
    public LongSparseArray<a> b = new LongSparseArray<>();
    public LongSparseArray<a> c = new LongSparseArray<>();
    public LongSparseArray<a> d = new LongSparseArray<>();

    public static class a {
        public int a;
        public long b;
        public boolean c;

        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public static dw a() {
        if (g == null) {
            synchronized (h) {
                if (g == null) {
                    g = new dw();
                }
            }
        }
        return g;
    }

    public static short a(LongSparseArray<a> longSparseArray, long j) {
        synchronized (longSparseArray) {
            a aVar = longSparseArray.get(j);
            if (aVar == null) {
                return (short) 0;
            }
            short sMax = (short) Math.max(1L, Math.min(32767L, (b() - aVar.b) / 1000));
            if (!aVar.c) {
                sMax = (short) (-sMax);
            }
            return sMax;
        }
    }

    public static void a(List<dv> list, LongSparseArray<a> longSparseArray, LongSparseArray<a> longSparseArray2) {
        long jB = b();
        int size = longSparseArray.size();
        byte b = 0;
        Iterator<dv> it = list.iterator();
        if (size == 0) {
            while (it.hasNext()) {
                dv next = it.next();
                a aVar = new a(b);
                aVar.a = next.b();
                aVar.b = jB;
                aVar.c = false;
                longSparseArray2.put(next.a(), aVar);
            }
            return;
        }
        while (it.hasNext()) {
            dv next2 = it.next();
            long jA = next2.a();
            a aVar2 = longSparseArray.get(jA);
            if (aVar2 == null) {
                aVar2 = new a(b);
            } else {
                if (aVar2.a != next2.b()) {
                }
                longSparseArray2.put(jA, aVar2);
            }
            aVar2.a = next2.b();
            aVar2.b = jB;
            aVar2.c = true;
            longSparseArray2.put(jA, aVar2);
        }
    }

    public static long b() {
        return SystemClock.elapsedRealtime();
    }

    public final short a(long j) {
        return a(this.a, j);
    }

    public final void a(List<dv> list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.e) {
            a(list, this.a, this.b);
            LongSparseArray<a> longSparseArray = this.a;
            this.a = this.b;
            this.b = longSparseArray;
            longSparseArray.clear();
        }
    }

    public final short b(long j) {
        return a(this.c, j);
    }

    public final void b(List<dv> list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.f) {
            a(list, this.c, this.d);
            LongSparseArray<a> longSparseArray = this.c;
            this.c = this.d;
            this.d = longSparseArray;
            longSparseArray.clear();
        }
    }
}
