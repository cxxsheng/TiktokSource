package com.hihonor.push.sdk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class a1 {
    public boolean b;
    public Object c;
    public Exception d;
    public final Object a = new Object();
    public List<j0<Object>> e = new ArrayList();

    public final Exception b() {
        Exception exc;
        synchronized (this.a) {
            exc = this.d;
        }
        return exc;
    }

    public final boolean d() {
        synchronized (this.a) {
        }
        return false;
    }

    public final Object c() {
        Object obj;
        synchronized (this.a) {
            if (this.d == null) {
                obj = this.c;
            } else {
                throw new RuntimeException(this.d);
            }
        }
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e() {
        /*
            r2 = this;
            java.lang.Object r1 = r2.a
            monitor-enter(r1)
            boolean r0 = r2.b     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L10
            r2.d()     // Catch: java.lang.Throwable -> L13
            java.lang.Exception r0 = r2.d     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            return r0
        L13:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.push.sdk.a1.e():boolean");
    }

    public final void a() {
        synchronized (this.a) {
            Iterator<j0<Object>> it = this.e.iterator();
            while (it.hasNext()) {
                try {
                    it.next().a(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.e = null;
        }
    }

    public final a1 a(j0 j0Var) {
        synchronized (this.a) {
            if (!this.b) {
                this.e.add(j0Var);
            } else {
                j0Var.a(this);
            }
        }
        return this;
    }
}
