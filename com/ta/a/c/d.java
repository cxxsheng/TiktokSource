package com.ta.a.c;

import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* loaded from: classes3.dex */
public class d {
    public static File a;

    /* renamed from: a, reason: collision with other field name */
    public static FileChannel f84a;

    /* renamed from: a, reason: collision with other field name */
    public static FileLock f85a;
    public static File b;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0019 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void d() {
        /*
            java.lang.Class<com.ta.a.c.d> r2 = com.ta.a.c.d.class
            monitor-enter(r2)
            com.ta.a.c.g.e()     // Catch: java.lang.Throwable -> L25
            java.nio.channels.FileLock r0 = com.ta.a.c.d.f85a     // Catch: java.lang.Throwable -> L25
            r1 = 0
            if (r0 == 0) goto L15
            r0.release()     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L13
            goto L13
        Lf:
            r0 = move-exception
            com.ta.a.c.d.f85a = r1     // Catch: java.lang.Throwable -> L25
            throw r0     // Catch: java.lang.Throwable -> L25
        L13:
            com.ta.a.c.d.f85a = r1     // Catch: java.lang.Throwable -> L25
        L15:
            java.nio.channels.FileChannel r0 = com.ta.a.c.d.f84a     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L23
            r0.close()     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L21
            goto L21
        L1d:
            r0 = move-exception
            com.ta.a.c.d.f84a = r1     // Catch: java.lang.Throwable -> L25
            throw r0     // Catch: java.lang.Throwable -> L25
        L21:
            com.ta.a.c.d.f84a = r1     // Catch: java.lang.Throwable -> L25
        L23:
            monitor-exit(r2)
            return
        L25:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.a.c.d.d():void");
    }

    public static synchronized void c() {
        g.e();
        if (a == null) {
            a = new File(com.ta.a.b.e.c());
        }
        if (!a.exists()) {
            try {
                a.createNewFile();
            } catch (Exception unused) {
                return;
            }
        }
        if (f84a == null) {
            try {
                f84a = new RandomAccessFile(a, "rw").getChannel();
            } catch (Exception unused2) {
                return;
            }
        }
        try {
            f85a = f84a.lock();
        } catch (Throwable unused3) {
        }
    }
}
