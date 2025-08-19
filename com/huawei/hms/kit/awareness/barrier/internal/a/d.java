package com.huawei.hms.kit.awareness.barrier.internal.a;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.kit.awareness.barrier.BarrierStatus;
import java.util.Collection;
import java.util.Iterator;
import java.util.Stack;

/* loaded from: classes43.dex */
public final class d {
    public static int a(c cVar) {
        if (cVar == null) {
            return 2;
        }
        return cVar.a();
    }

    public static void a(c cVar, int i) {
        BarrierStatus barrierStatusM = cVar.m();
        if (barrierStatusM instanceof com.huawei.hms.kit.awareness.barrier.internal.d) {
            com.huawei.hms.kit.awareness.barrier.internal.d dVar = (com.huawei.hms.kit.awareness.barrier.internal.d) barrierStatusM;
            dVar.a(i);
            dVar.a(System.currentTimeMillis());
        }
    }

    public static void a(c cVar, a aVar) {
        cVar.i = aVar;
        if (cVar.f()) {
            aVar.a(cVar);
            return;
        }
        Iterator<c> it = cVar.g().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    public static void b(c cVar) {
        cVar.h = com.huawei.hms.kit.awareness.barrier.internal.d.a(cVar.n().c());
        if (cVar.f()) {
            cVar.v();
            return;
        }
        Iterator<c> it = cVar.g().iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public static boolean b(b bVar) {
        if (bVar.p() > 200) {
            com.huawei.hms.kit.awareness.b.a.c.d("Traversal", "amount of ComplexCondition is more than MAX_SUB_BARRIER_NUM", new Object[0]);
            return false;
        }
        if (com.huawei.hms.kit.awareness.barrier.internal.f.c.a((Collection) bVar.g())) {
            return false;
        }
        Stack stack = new Stack();
        Stack stack2 = new Stack();
        stack.push(bVar);
        while (true) {
            stack2.push(0);
            while (!stack.isEmpty()) {
                c cVar = (c) stack.pop();
                Integer num = (Integer) stack2.pop();
                if (cVar.f()) {
                    if (!cVar.j()) {
                        return false;
                    }
                } else if (num.intValue() < cVar.g().size()) {
                    c cVar2 = cVar.g().get(num.intValue());
                    stack.push(cVar);
                    stack2.push(Integer.valueOf(num.intValue() + 1));
                    if (stack.contains(cVar2)) {
                        return false;
                    }
                    stack.push(cVar2);
                }
            }
            return true;
        }
    }

    public static int c(c cVar) {
        int iF = f(cVar);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the current root result: ");
        sb.append(iF);
        com.huawei.hms.kit.awareness.b.a.c.b("Traversal", StringBuilderCache.release(sb), new Object[0]);
        return e(cVar);
    }

    public static int d(c cVar) {
        BarrierStatus barrierStatusM = cVar.m();
        if (barrierStatusM != null) {
            return barrierStatusM.getPresentStatus();
        }
        return 2;
    }

    public static int e(c cVar) {
        cVar.n().a(cVar.h);
        return d(cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int f(com.huawei.hms.kit.awareness.barrier.internal.a.c r4) {
        /*
            boolean r0 = r4.f()
            if (r0 == 0) goto Lb
            int r0 = d(r4)
            return r0
        Lb:
            int r3 = r4.h()
            r2 = 1
            if (r3 == r2) goto L56
            r2 = 0
            r1 = 2
            if (r3 == r1) goto L39
            r0 = 3
            if (r3 != r0) goto L2b
            java.util.List r0 = r4.g()
            java.lang.Object r0 = r0.get(r2)
            com.huawei.hms.kit.awareness.barrier.internal.a.c r0 = (com.huawei.hms.kit.awareness.barrier.internal.a.c) r0
            int r0 = f(r0)
            int r1 = com.huawei.hms.kit.awareness.barrier.internal.type.State.CC.not(r0)
        L2b:
            com.huawei.hms.kit.awareness.barrier.internal.a.a r0 = r4.n()
            boolean r0 = r0.k()
            if (r0 == 0) goto L38
            a(r4, r1)
        L38:
            return r1
        L39:
            java.util.List r0 = r4.g()
            java.util.Iterator r1 = r0.iterator()
        L41:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r0 = r1.next()
            com.huawei.hms.kit.awareness.barrier.internal.a.c r0 = (com.huawei.hms.kit.awareness.barrier.internal.a.c) r0
            int r0 = f(r0)
            int r2 = com.huawei.hms.kit.awareness.barrier.internal.type.State.CC.or(r2, r0)
            goto L41
        L56:
            java.util.List r0 = r4.g()
            java.util.Iterator r1 = r0.iterator()
        L5e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r0 = r1.next()
            com.huawei.hms.kit.awareness.barrier.internal.a.c r0 = (com.huawei.hms.kit.awareness.barrier.internal.a.c) r0
            int r0 = f(r0)
            int r2 = com.huawei.hms.kit.awareness.barrier.internal.type.State.CC.and(r2, r0)
            goto L5e
        L73:
            r1 = r2
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.kit.awareness.barrier.internal.a.d.f(com.huawei.hms.kit.awareness.barrier.internal.a.c):int");
    }
}
