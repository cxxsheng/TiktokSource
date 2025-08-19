package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.gi;
import com.xiaomi.push.ho;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class ba {
    public static final Object a = new Object();

    public static byte[] a(String str) {
        byte[] bArrCopyOf = Arrays.copyOf(com.xiaomi.push.ax.m1235a(str), 16);
        bArrCopyOf[0] = 68;
        bArrCopyOf[15] = 84;
        return bArrCopyOf;
    }

    public static byte[] a(Context context) {
        String strA = com.xiaomi.push.n.a(context).a("mipush", "td_key", "");
        if (TextUtils.isEmpty(strA)) {
            strA = com.xiaomi.push.ba.a(20);
            com.xiaomi.push.n.a(context).m1711a("mipush", "td_key", strA);
        }
        return a(strA);
    }

    public static void a(final Context context, final gi giVar) {
        if (!az.a(giVar.e())) {
            return;
        }
        com.xiaomi.push.ad.a(context).a(new Runnable() { // from class: com.xiaomi.push.service.ba.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RandomAccessFile randomAccessFile;
                synchronized (ba.a) {
                    FileLock fileLockLock = null;
                    try {
                        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "tiny_data.lock");
                        com.xiaomi.push.v.m1844a(file);
                        randomAccessFile = new RandomAccessFile(file, "rw");
                        try {
                            try {
                                fileLockLock = randomAccessFile.getChannel().lock();
                                ba.c(context, giVar);
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException e) {
                                        com.xiaomi.channel.commonutils.logger.b.a(e);
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                                com.xiaomi.channel.commonutils.logger.b.a(e);
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException e3) {
                                        com.xiaomi.channel.commonutils.logger.b.a(e3);
                                    }
                                }
                                com.xiaomi.push.v.a(randomAccessFile);
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException e4) {
                                    com.xiaomi.channel.commonutils.logger.b.a(e4);
                                }
                            }
                            com.xiaomi.push.v.a(randomAccessFile);
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        randomAccessFile = null;
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFile = null;
                        com.xiaomi.push.v.a(randomAccessFile);
                        throw th;
                    }
                    com.xiaomi.push.v.a(randomAccessFile);
                }
            }
        });
    }

    public static void c(Context context, gi giVar) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        try {
            try {
                byte[] bArrB = com.xiaomi.push.h.b(a(context), ho.a(giVar));
                if (bArrB != null && bArrB.length >= 1) {
                    if (bArrB.length > 30720) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("TinyData write to cache file failed case too much data content item:");
                        sb.append(giVar.d());
                        sb.append("  ts:");
                        sb.append(System.currentTimeMillis());
                        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                    } else {
                        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "tiny_data.data"), true));
                        try {
                            bufferedOutputStream.write(com.xiaomi.push.x.a(bArrB.length));
                            bufferedOutputStream.write(bArrB);
                            bufferedOutputStream.flush();
                            com.xiaomi.push.v.a((Closeable) null);
                            com.xiaomi.push.v.a(bufferedOutputStream);
                            return;
                        } catch (IOException e) {
                            e = e;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("TinyData write to cache file failed cause io exception item:");
                            sb2.append(giVar.d());
                            com.xiaomi.channel.commonutils.logger.b.a(StringBuilderCache.release(sb2), e);
                            com.xiaomi.push.v.a((Closeable) null);
                            com.xiaomi.push.v.a(bufferedOutputStream);
                            return;
                        } catch (Exception e2) {
                            e = e2;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("TinyData write to cache file  failed item:");
                            sb3.append(giVar.d());
                            com.xiaomi.channel.commonutils.logger.b.a(StringBuilderCache.release(sb3), e);
                            com.xiaomi.push.v.a((Closeable) null);
                            com.xiaomi.push.v.a(bufferedOutputStream);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            com.xiaomi.push.v.a((Closeable) null);
                            com.xiaomi.push.v.a(bufferedOutputStream);
                            throw th;
                        }
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("TinyData write to cache file failed case encryption fail item:");
                    sb4.append(giVar.d());
                    sb4.append("  ts:");
                    sb4.append(System.currentTimeMillis());
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb4));
                }
                com.xiaomi.push.v.a((Closeable) null);
                com.xiaomi.push.v.a((Closeable) null);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
            bufferedOutputStream = null;
        } catch (Exception e4) {
            e = e4;
            bufferedOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
        }
    }
}
