package com.bytedance.common.jato.memory;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.PrintStream;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.ArrayList;

/* loaded from: classes21.dex */
public class WeakRefUnblockTest {
    public static Runnable allocFinalizable = new Runnable() { // from class: com.bytedance.common.jato.memory.WeakRefUnblockTest.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList(10);
            for (int i = 0; i < 10; i++) {
                arrayList.add(new SoftReference(CBT.make(15)));
            }
            int i2 = 0;
            do {
                ResurrectingObject.allocOne();
                i2++;
            } while (i2 < 10);
            BigInteger bigIntegerAdd = BigInteger.ZERO;
            while (!WeakRefUnblockTest.pleaseStop) {
                int i3 = 0;
                do {
                    bigIntegerAdd = bigIntegerAdd.add(BigInteger.TEN);
                    i3++;
                } while (i3 < 10000);
                if (bigIntegerAdd.longValue() % 10 != 0) {
                    PrintStream printStream = System.out;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Bad allocFinalizable counter value: ");
                    sb.append(bigIntegerAdd);
                    printStream.println(StringBuilderCache.release(sb));
                }
                Runtime.getRuntime().gc();
            }
            CBT cbt = (CBT) ((SoftReference) arrayList.get(5)).get();
            if (cbt != null) {
                cbt.check(15, 47);
            }
        }
    };
    public static volatile boolean pleaseStop;
    public ArrayList<WeakReference<Integer>> weakRefs = new ArrayList<>(300000);

    public static class ResurrectingObject {
        public static ResurrectingObject[] a = new ResurrectingObject[2];
        public static int i;
        public CBT stuff = CBT.make(15);

        public void finalize() {
            this.stuff.check(15, 42);
            allocOne();
        }

        public static synchronized void allocOne() {
            ResurrectingObject[] resurrectingObjectArr = a;
            int i2 = i + 1;
            i = i2;
            resurrectingObjectArr[i2 % 2] = new ResurrectingObject();
            int i3 = i;
            if (i3 > 1) {
                a[(i3 + 1) % 2].stuff.check(15, i3);
            }
        }
    }

    public void fillWeakRefs() {
        int i = 0;
        do {
            this.weakRefs.add(null);
            i++;
        } while (i < 300000);
    }

    public void runTest() throws InterruptedException {
        System.out.println("Starting");
        fillWeakRefs();
        long jTimeUnreachable = timeUnreachable();
        long jTimeReachable = timeReachable();
        String str = String.format("%,.3f", Double.valueOf(jTimeUnreachable / 1000000.0d));
        String str2 = String.format("%,.3f", Double.valueOf(jTimeReachable / 1000000.0d));
        PrintStream printStream = System.out;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Max time for WeakReference.get (unreachable): ");
        sb.append(str);
        printStream.println(StringBuilderCache.release(sb));
        PrintStream printStream2 = System.out;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Max time for WeakReference.get (reachable): ");
        sb2.append(str2);
        printStream2.println(StringBuilderCache.release(sb2));
        if (jTimeUnreachable > 10000000000L) {
            System.out.println("WeakReference.get (unreachable) time unreasonably long");
        }
        if (jTimeReachable > 10000000000L) {
            System.out.println("WeakReference.get (reachable) time unreasonably long");
        }
    }

    public long timeUnreachable() throws InterruptedException {
        long jTimeUnreachableInner = timeUnreachableInner();
        Runtime.getRuntime().gc();
        System.runFinalization();
        int i = 0;
        do {
            if (this.weakRefs.get(i) != null && this.weakRefs.get(i).get() != null) {
                PrintStream printStream = System.out;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WeakReference to ");
                sb.append(i);
                sb.append(" wasn't cleared");
                printStream.println(StringBuilderCache.release(sb));
            }
            i++;
        } while (i < 300000);
        return jTimeUnreachableInner;
    }

    public long timeReachable() {
        int i;
        int i2;
        Integer[] numArr = new Integer[300000];
        long jMax = 0;
        int i3 = 0;
        do {
            int i4 = i3 * 30000;
            while (true) {
                i = i3 + 1;
                i2 = i * 30000;
                if (i4 >= i2) {
                    break;
                }
                Integer num = new Integer(i4);
                numArr[i4] = num;
                this.weakRefs.set(i4, new WeakReference<>(num));
                i4++;
            }
            for (int i5 = i2 - 1; i5 >= 0; i5--) {
                WeakReference<Integer> weakReference = this.weakRefs.get(i5);
                long jNanoTime = System.nanoTime();
                Integer num2 = weakReference.get();
                jMax = Math.max(jMax, System.nanoTime() - jNanoTime);
                if (num2 == null) {
                    PrintStream printStream = System.out;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unexpectedly cleared referent at ");
                    sb.append(i5);
                    printStream.println(StringBuilderCache.release(sb));
                } else if (num2.intValue() != i5) {
                    PrintStream printStream2 = System.out;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Unexpected reachable referent; expected ");
                    sb2.append(i5);
                    sb2.append(" got ");
                    sb2.append(num2.intValue());
                    printStream2.println(StringBuilderCache.release(sb2));
                }
            }
            i3 = i;
        } while (i3 < 10);
        Reference.reachabilityFence(numArr);
        return jMax;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.b.com.jat5.mem.WeakRefUnblockTest", "timeUnreachableInner", "java/lang/InterruptedException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        java.lang.System.out.println("Unexpected exception");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long timeUnreachableInner() throws java.lang.InterruptedException {
        /*
            r11 = this;
            r1 = 0
            r8 = 0
        L3:
            r6 = 0
        L4:
            java.util.ArrayList<java.lang.ref.WeakReference<java.lang.Integer>> r5 = r11.weakRefs
            int r4 = r8 * 30000
            int r4 = r4 + r6
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r4)
            r3.<init>(r0)
            r5.set(r4, r3)
            int r6 = r6 + 1
            r0 = 30000(0x7530, float:4.2039E-41)
            if (r6 < r0) goto L4
            r3 = 50
            java.lang.Thread.sleep(r3)     // Catch: java.lang.InterruptedException -> L22
            goto L35
        L22:
            r6 = move-exception
            java.lang.String r5 = "java/lang/InterruptedException"
            java.lang.String r4 = "1"
            java.lang.String r3 = "c.b.com.jat5.mem.WeakRefUnblockTest"
            java.lang.String r0 = "timeUnreachableInner"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r3, r0, r5, r4)
            java.io.PrintStream r3 = java.lang.System.out
            java.lang.String r0 = "Unexpected exception"
            r3.println(r0)
        L35:
            int r7 = r8 + 1
            int r0 = r7 * 30000
            int r0 = r0 - r8
            int r6 = r0 + (-1)
        L3c:
            if (r6 < 0) goto L8f
            java.util.ArrayList<java.lang.ref.WeakReference<java.lang.Integer>> r0 = r11.weakRefs
            java.lang.Object r0 = r0.get(r6)
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            if (r0 == 0) goto L8c
            long r9 = java.lang.System.nanoTime()
            java.lang.Object r8 = r0.get()
            java.lang.Integer r8 = (java.lang.Integer) r8
            long r4 = java.lang.System.nanoTime()
            long r4 = r4 - r9
            if (r8 != 0) goto L5f
            java.util.ArrayList<java.lang.ref.WeakReference<java.lang.Integer>> r3 = r11.weakRefs
            r0 = 0
            r3.set(r6, r0)
        L5f:
            long r1 = java.lang.Math.max(r1, r4)
            if (r8 == 0) goto L8c
            int r0 = r8.intValue()
            if (r0 == r6) goto L8c
            java.io.PrintStream r4 = java.lang.System.out
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Unexpected referent; expected "
            r3.append(r0)
            r3.append(r6)
            java.lang.String r0 = " got "
            r3.append(r0)
            int r0 = r8.intValue()
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r4.println(r0)
        L8c:
            int r6 = r6 + (-10)
            goto L3c
        L8f:
            r8 = r7
            r0 = 10
            if (r8 < r0) goto L3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.jato.memory.WeakRefUnblockTest.timeUnreachableInner():long");
    }

    public static class CBT {
        public CBT left;
        public CBT right;

        public static CBT make(int i) {
            if (i == 0) {
                return null;
            }
            int i2 = i - 1;
            return new CBT(make(i2), make(i2));
        }

        public CBT(CBT cbt, CBT cbt2) {
            this.left = cbt;
            this.right = cbt2;
        }

        public void check(int i, int i2) {
            int i3 = 0;
            CBT cbt = this;
            while (i3 < i) {
                if ((i2 & 1) == 0) {
                    cbt = cbt.left;
                } else {
                    cbt = cbt.right;
                }
                i3++;
                i2 >>>= 1;
            }
            if (cbt != null) {
                System.out.println("Complete binary tree path too long");
            }
        }
    }

    public static void test(String[] strArr) throws InterruptedException {
        WeakRefUnblockTest weakRefUnblockTest = new WeakRefUnblockTest();
        TransmitThread transmitThread = new TransmitThread(allocFinalizable);
        transmitThread.setDaemon(true);
        ThreadMethodProxy.start(transmitThread);
        weakRefUnblockTest.runTest();
        pleaseStop = true;
        ThreadMethodProxy.join(transmitThread);
        System.out.println("Finished");
    }
}
