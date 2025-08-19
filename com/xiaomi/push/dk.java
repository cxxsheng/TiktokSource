package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.ad;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* loaded from: classes3.dex */
public abstract class dk extends ad.a {
    public CallbackRunnable _d_p;
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public Context f363a;

    public abstract gg a();

    public abstract String b();

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1346b() {
        return true;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1347c() {
        return false;
    }

    private String c() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dc_job_result_time_");
        sb.append(mo1257a());
        return StringBuilderCache.release(sb);
    }

    private String d() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dc_job_result_");
        sb.append(mo1257a());
        return StringBuilderCache.release(sb);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1345a() {
        return dh.a(this.f363a, String.valueOf(mo1257a()), this.a);
    }

    @Override // java.lang.Runnable
    public void run() {
        String strA;
        String strB = b();
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        if (m1345a()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DC run job mutual: ");
            sb.append(mo1257a());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return;
        }
        de deVarM1343a = df.a().m1343a();
        if (deVarM1343a == null) {
            strA = "";
        } else {
            strA = deVarM1343a.a();
        }
        if (TextUtils.isEmpty(strA) || !m1346b()) {
            return;
        }
        if (m1347c()) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.f363a, "mipush_extra", 0);
            if (ba.a(strB).equals(sharedPreferences.getString(d(), null))) {
                long j = sharedPreferences.getLong(c(), 0L);
                int iA = com.xiaomi.push.service.ah.a(this.f363a).a(gj.DCJobUploadRepeatedInterval.a(), 604800);
                if ((System.currentTimeMillis() - j) / 1000 < this.a) {
                    return;
                }
                if ((System.currentTimeMillis() - j) / 1000 < iA) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("same_");
                    sb2.append(j);
                    strB = StringBuilderCache.release(sb2);
                }
            }
        }
        gm gmVar = new gm();
        gmVar.a(strB);
        gmVar.a(System.currentTimeMillis());
        gmVar.a(a());
        a(this.f363a, gmVar, strA);
    }

    public dk(Context context, int i) {
        this.a = i;
        this.f363a = context;
    }

    public static void a(Context context, gm gmVar) {
        String strA;
        de deVarM1343a = df.a().m1343a();
        if (deVarM1343a == null) {
            strA = "";
        } else {
            strA = deVarM1343a.a();
        }
        if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(gmVar.a())) {
            return;
        }
        a(context, gmVar, strA);
    }

    public static void a(Context context, gm gmVar, String str) {
        BufferedOutputStream bufferedOutputStream;
        RandomAccessFile randomAccessFile;
        byte[] bArrB = dh.b(str, ho.a(gmVar));
        if (bArrB != null && bArrB.length != 0) {
            synchronized (di.a) {
                FileLock fileLock = null;
                BufferedOutputStream bufferedOutputStream2 = null;
                fileLock = null;
                try {
                    File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "push_cdata.lock");
                    v.m1844a(file);
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    try {
                        FileLock fileLockLock = randomAccessFile.getChannel().lock();
                        try {
                            File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "push_cdata.data");
                            if (u.m1843a(file2)) {
                                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2, true));
                                try {
                                    bufferedOutputStream.write(x.a(bArrB.length));
                                    bufferedOutputStream.write(bArrB);
                                    bufferedOutputStream.flush();
                                    file2.setLastModified(0L);
                                    bufferedOutputStream2 = bufferedOutputStream;
                                } catch (IOException e) {
                                    e = e;
                                    fileLock = fileLockLock;
                                    try {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        if (fileLock != null && fileLock.isValid()) {
                                            try {
                                                fileLock.release();
                                            } catch (IOException unused) {
                                            }
                                        }
                                        v.a(bufferedOutputStream);
                                        v.a(randomAccessFile);
                                    } catch (Throwable th) {
                                        th = th;
                                        if (fileLock != null && fileLock.isValid()) {
                                            try {
                                                fileLock.release();
                                            } catch (IOException unused2) {
                                            }
                                        }
                                        v.a(bufferedOutputStream);
                                        v.a(randomAccessFile);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileLock = fileLockLock;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    v.a(bufferedOutputStream);
                                    v.a(randomAccessFile);
                                    throw th;
                                }
                            }
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException unused3) {
                                }
                            }
                            v.a(bufferedOutputStream2);
                        } catch (IOException e2) {
                            e = e2;
                            bufferedOutputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedOutputStream = null;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        bufferedOutputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedOutputStream = null;
                        v.a(bufferedOutputStream);
                        v.a(randomAccessFile);
                        throw th;
                    }
                } catch (IOException e4) {
                    e = e4;
                    bufferedOutputStream = null;
                    randomAccessFile = null;
                } catch (Throwable th5) {
                    th = th5;
                    bufferedOutputStream = null;
                    randomAccessFile = null;
                }
                v.a(randomAccessFile);
            }
        }
    }
}
