package ms.bd.c;

/* loaded from: classes3.dex */
public final class f {
    public static final String a = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "c18247", new byte[]{Byte.MAX_VALUE, 54, 69, 71, 69, 35, 122, 28});

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(android.content.Context r18) {
        /*
            r10 = 3
            r9 = 2
            r3 = 1
            r12 = 0
            r8 = 255(0xff, float:3.57E-43)
            r5 = 0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8d
            r0.<init>()     // Catch: java.lang.Throwable -> L8d
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r18)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r4 = r0.getAbsolutePath()     // Catch: java.lang.Throwable -> L8d
            r11 = 16777217(0x1000001, float:2.350989E-38)
            r13 = 0
            java.lang.String r15 = "538800"
            byte[] r1 = new byte[r3]     // Catch: java.lang.Throwable -> L8d
            r0 = 107(0x6b, float:1.5E-43)
            r1[r12] = r0     // Catch: java.lang.Throwable -> L8d
            r16 = r1
            java.lang.Object r0 = com.bytedance.mobsec.matrix.a.a(r11, r12, r13, r15, r16)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L8d
            java.lang.String r2 = ms.bd.c.f.a     // Catch: java.lang.Throwable -> L8d
            java.lang.String r7 = O.O.C(r4, r0, r2)     // Catch: java.lang.Throwable -> L8d
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L8d
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L8d
            boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> L8d
            if (r0 == 0) goto L3e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r1)     // Catch: java.lang.Throwable -> L8c
            r8 = 2
        L3e:
            android.content.res.Resources r0 = r18.getResources()     // Catch: java.lang.Throwable -> L8d
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch: java.lang.Throwable -> L8d
            java.io.InputStream r2 = r0.open(r2)     // Catch: java.lang.Throwable -> L8d
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L8e
            r6.<init>()     // Catch: java.lang.Throwable -> L8e
            r5 = 4096(0x1000, float:5.74E-42)
            byte[] r4 = new byte[r5]     // Catch: java.lang.Throwable -> L8a
        L53:
            int r1 = r2.read(r4, r12, r5)     // Catch: java.lang.Throwable -> L8a
            r0 = -1
            if (r1 == r0) goto L5e
            r6.write(r4, r12, r1)     // Catch: java.lang.Throwable -> L8a
            goto L53
        L5e:
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L8a
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L8a
            byte[] r0 = r6.toByteArray()     // Catch: java.lang.Throwable -> L8a
            r1.write(r0)     // Catch: java.lang.Throwable -> L8a
            r1.close()     // Catch: java.lang.Throwable -> L8a
            int r0 = r6.size()     // Catch: java.lang.Throwable -> L8a
            if (r0 <= 0) goto L81
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L8a
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L8a
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L80
            r10 = 0
            goto L81
        L80:
            r10 = r8
        L81:
            r2.close()     // Catch: java.lang.Throwable -> L84
        L84:
            r6.close()     // Catch: java.lang.Throwable -> L88
            goto L89
        L88:
            return r10
        L89:
            return r10
        L8a:
            r5 = r6
            goto L8e
        L8c:
            r8 = 2
        L8d:
            r2 = r5
        L8e:
            r13 = 16777217(0x1000001, float:2.350989E-38)
            r14 = 0
            r15 = 0
            java.lang.String r17 = "176ed8"
            r0 = 4
            byte[] r1 = new byte[r0]     // Catch: java.lang.Throwable -> Lb9
            r0 = 33
            r1[r12] = r0     // Catch: java.lang.Throwable -> Lb9
            r0 = 54
            r1[r3] = r0     // Catch: java.lang.Throwable -> Lb9
            r0 = 122(0x7a, float:1.71E-43)
            r1[r9] = r0     // Catch: java.lang.Throwable -> Lb9
            r0 = 22
            r1[r10] = r0     // Catch: java.lang.Throwable -> Lb9
            r18 = r1
            com.bytedance.mobsec.matrix.a.a(r13, r14, r15, r17, r18)     // Catch: java.lang.Throwable -> Lb9
            if (r2 == 0) goto Lb3
            r2.close()     // Catch: java.lang.Throwable -> Lb3
        Lb3:
            if (r5 == 0) goto Lb8
            r5.close()     // Catch: java.lang.Throwable -> Lb8
        Lb8:
            return r8
        Lb9:
            r0 = move-exception
            if (r2 == 0) goto Lbf
            r2.close()     // Catch: java.lang.Throwable -> Lbf
        Lbf:
            if (r5 == 0) goto Lc4
            r5.close()     // Catch: java.lang.Throwable -> Lc4
        Lc4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.f.a(android.content.Context):int");
    }
}
