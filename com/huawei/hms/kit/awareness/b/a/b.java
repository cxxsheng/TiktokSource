package com.huawei.hms.kit.awareness.b.a;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class b {

    public static final class a extends C0156b {
        public a() {
            super(1);
        }

        public static a a() {
            return new a();
        }
    }

    /* renamed from: com.huawei.hms.kit.awareness.b.a.b$b, reason: collision with other inner class name */
    public static class C0156b {
        public final CountDownLatch a;

        public C0156b(int i) {
            this.a = new CountDownLatch(i);
        }

        public static C0156b a(int i) {
            return new C0156b(i);
        }

        public final boolean a(long j) {
            return b.b(this.a, j);
        }

        public final void b() {
            this.a.countDown();
        }

        public final boolean c() {
            return this.a.getCount() == 0;
        }
    }

    public static boolean b(CountDownLatch countDownLatch, long j) {
        try {
            return countDownLatch.await(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            c.d("ConcurrentUtils", "CountDownLatch Waiting Failed.", new Object[0]);
            return false;
        }
    }
}
