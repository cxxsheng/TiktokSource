package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;

/* loaded from: classes3.dex */
public class ga {
    public static boolean a;

    public static class a implements Runnable {
        public CallbackRunnable _d_p;
        public Context a;

        /* renamed from: a, reason: collision with other field name */
        public gd f589a;

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            ga.c(this.a, this.f589a);
        }

        public a(Context context, gd gdVar) {
            this.f589a = gdVar;
            this.a = context;
        }
    }

    public static void b(Context context) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 4).edit();
        editorEdit.putLong("last_tiny_data_upload_timestamp", System.currentTimeMillis() / 1000);
        editorEdit.commit();
    }

    public static void a(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context));
        sb.append("/tdReadTemp");
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public static void a(Context context, gd gdVar) {
        ad.a(context).a(new a(context, gdVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(android.content.Context r11, com.xiaomi.push.gd r12) throws java.lang.Throwable {
        /*
            java.lang.String r6 = "/"
            java.lang.String r5 = "/tdReadTemp"
            boolean r0 = com.xiaomi.push.ga.a
            if (r0 != 0) goto Lde
            r0 = 1
            com.xiaomi.push.ga.a = r0
            java.io.File r8 = new java.io.File
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r11)
            java.lang.String r4 = "tiny_data.data"
            r8.<init>(r0, r4)
            boolean r0 = r8.exists()
            java.lang.String r10 = "TinyData no ready file to get data."
            if (r0 != 0) goto L23
            com.xiaomi.channel.commonutils.logger.b.m1119a(r10)
            return
        L23:
            a(r11)
            byte[] r3 = com.xiaomi.push.service.ba.a(r11)
            r9 = 0
            java.io.File r7 = new java.io.File     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r11)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.lang.String r0 = "tiny_data.lock"
            r7.<init>(r1, r0)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            com.xiaomi.push.v.m1844a(r7)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.lang.String r0 = "rw"
            r2.<init>(r7, r0)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.nio.channels.FileChannel r0 = r2.getChannel()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc9
            java.nio.channels.FileLock r9 = r0.lock()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc9
            java.io.File r7 = new java.io.File     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc9
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r11)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc9
            r1.append(r0)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc9
            r1.append(r5)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc9
            r1.append(r6)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc9
            r1.append(r4)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc9
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc9
            r7.<init>(r0)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc9
            r8.renameTo(r7)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc9
            if (r9 == 0) goto L92
            boolean r0 = r9.isValid()
            if (r0 == 0) goto L92
            r9.release()     // Catch: java.io.IOException -> L8e
            goto L92
        L76:
            r0 = move-exception
            goto L7d
        L78:
            r1 = move-exception
            r2 = r9
            goto Lda
        L7b:
            r0 = move-exception
            r2 = r9
        L7d:
            com.xiaomi.channel.commonutils.logger.b.a(r0)     // Catch: java.lang.Throwable -> Lc9
            if (r9 == 0) goto L92
            boolean r0 = r9.isValid()
            if (r0 == 0) goto L92
            r9.release()     // Catch: java.io.IOException -> L8c
            goto L92
        L8c:
            r0 = move-exception
            goto L8f
        L8e:
            r0 = move-exception
        L8f:
            com.xiaomi.channel.commonutils.logger.b.a(r0)
        L92:
            com.xiaomi.push.v.a(r2)
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r11)
            r1.append(r0)
            r1.append(r5)
            r1.append(r6)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            boolean r0 = r2.exists()
            if (r0 != 0) goto Lbc
            com.xiaomi.channel.commonutils.logger.b.m1119a(r10)
            return
        Lbc:
            a(r11, r12, r2, r3)
            r0 = 0
            com.xiaomi.push.fz.a(r0)
            b(r11)
            com.xiaomi.push.ga.a = r0
            return
        Lc9:
            r1 = move-exception
            if (r9 == 0) goto Lda
            boolean r0 = r9.isValid()
            if (r0 == 0) goto Lda
            r9.release()     // Catch: java.io.IOException -> Ld6
            goto Lda
        Ld6:
            r0 = move-exception
            com.xiaomi.channel.commonutils.logger.b.a(r0)
        Lda:
            com.xiaomi.push.v.a(r2)
            throw r1
        Lde:
            java.lang.String r0 = "TinyData extractTinyData is running"
            com.xiaomi.channel.commonutils.logger.b.m1119a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.ga.c(android.content.Context, com.xiaomi.push.gd):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("TinyData read from cache file failed cause lengthBuffer < 1 || too big. length:");
        r1.append(r9);
        com.xiaomi.channel.commonutils.logger.b.d(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r11, com.xiaomi.push.gd r12, java.io.File r13, byte[] r14) throws java.lang.Throwable {
        /*
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r8 = 4
            byte[] r7 = new byte[r8]
            r1 = 0
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch: java.lang.Exception -> Lcb java.lang.Throwable -> Ld3
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Exception -> Lcb java.lang.Throwable -> Ld3
            r0.<init>(r13)     // Catch: java.lang.Exception -> Lcb java.lang.Throwable -> Ld3
            r2.<init>(r0)     // Catch: java.lang.Exception -> Lcb java.lang.Throwable -> Ld3
        L13:
            r6 = 0
            r4 = 0
        L15:
            int r3 = r2.read(r7)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            r0 = -1
            if (r3 == r0) goto L75
            if (r3 == r8) goto L32
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            java.lang.String r0 = "TinyData read from cache file failed cause lengthBuffer error. size:"
            r1.append(r0)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            r1.append(r3)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            com.xiaomi.channel.commonutils.logger.b.d(r0)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            goto L75
        L32:
            int r9 = com.xiaomi.push.x.a(r7)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            r0 = 1
            if (r9 < r0) goto L3e
            r3 = 30720(0x7800, float:4.3048E-41)
            if (r9 > r3) goto L3e
            goto L52
        L3e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            java.lang.String r0 = "TinyData read from cache file failed cause lengthBuffer < 1 || too big. length:"
            r1.append(r0)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            r1.append(r9)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            com.xiaomi.channel.commonutils.logger.b.d(r0)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            goto L75
        L52:
            byte[] r0 = new byte[r9]     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            int r10 = r2.read(r0)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            if (r10 == r9) goto L79
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            java.lang.String r0 = "TinyData read from cache file failed cause buffer size not equal length. size:"
            r1.append(r0)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            r1.append(r10)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            java.lang.String r0 = "__length:"
            r1.append(r0)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            r1.append(r9)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            com.xiaomi.channel.commonutils.logger.b.d(r0)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
        L75:
            com.xiaomi.push.gb.a(r11, r12, r5)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            goto Lb1
        L79:
            byte[] r10 = com.xiaomi.push.h.a(r14, r0)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            if (r10 == 0) goto La2
            int r0 = r10.length     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            if (r0 == 0) goto La2
            com.xiaomi.push.gi r9 = new com.xiaomi.push.gi     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            r9.<init>()     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            com.xiaomi.push.ho.a(r9, r10)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            java.lang.String r1 = "item_size"
            int r0 = r10.length     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            r9.a(r1, r0)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            r5.add(r9)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            int r6 = r6 + 1
            int r0 = r10.length     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            int r4 = r4 + r0
            r0 = 8
            if (r6 >= r0) goto La9
            if (r4 < r3) goto L15
            goto La9
        La2:
            java.lang.String r0 = "TinyData read from cache file failed cause decrypt fail"
            com.xiaomi.channel.commonutils.logger.b.d(r0)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            goto L15
        La9:
            com.xiaomi.push.gb.a(r11, r12, r5)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            r5.clear()     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            goto L13
        Lb1:
            if (r13 == 0) goto Lc4
            boolean r0 = r13.exists()     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            if (r0 == 0) goto Lc4
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r13)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
            if (r0 != 0) goto Lc4
            java.lang.String r0 = "TinyData delete reading temp file failed"
            com.xiaomi.channel.commonutils.logger.b.m1119a(r0)     // Catch: java.lang.Exception -> Lc8 java.lang.Throwable -> Ld5
        Lc4:
            com.xiaomi.push.v.a(r2)
            return
        Lc8:
            r0 = move-exception
            r1 = r2
            goto Lcc
        Lcb:
            r0 = move-exception
        Lcc:
            com.xiaomi.channel.commonutils.logger.b.a(r0)     // Catch: java.lang.Throwable -> Ld3
            com.xiaomi.push.v.a(r1)
            return
        Ld3:
            r0 = move-exception
            goto Ld7
        Ld5:
            r0 = move-exception
            r1 = r2
        Ld7:
            com.xiaomi.push.v.a(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.ga.a(android.content.Context, com.xiaomi.push.gd, java.io.File, byte[]):void");
    }
}
