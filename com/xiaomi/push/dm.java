package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.ad;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class dm extends ad.a {
    public CallbackRunnable _d_p;
    public Context a;

    /* renamed from: a, reason: collision with other field name */
    public SharedPreferences f364a;

    /* renamed from: a, reason: collision with other field name */
    public com.xiaomi.push.service.ah f365a;

    @Override // com.xiaomi.push.ad.a
    /* renamed from: a */
    public String mo1257a() {
        return ProfileManager.VERSION;
    }

    private void a() {
        SharedPreferences.Editor editorEdit = this.f364a.edit();
        editorEdit.putLong("last_upload_data_timestamp", System.currentTimeMillis() / 1000);
        editorEdit.commit();
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m1348a() {
        if (at.d(this.a)) {
            return false;
        }
        if ((at.f(this.a) || at.e(this.a)) && !c()) {
            return true;
        }
        if ((!at.g(this.a) || b()) && !at.h(this.a)) {
            return false;
        }
        return true;
    }

    private boolean b() {
        if (!this.f365a.a(gj.Upload3GSwitch.a(), true)) {
            return false;
        }
        if (Math.abs((System.currentTimeMillis() / 1000) - this.f364a.getLong("last_upload_data_timestamp", -1L)) > Math.max(86400, this.f365a.a(gj.Upload3GFrequency.a(), 432000))) {
            return true;
        }
        return false;
    }

    private boolean c() {
        if (!this.f365a.a(gj.Upload4GSwitch.a(), true)) {
            return false;
        }
        if (Math.abs((System.currentTimeMillis() / 1000) - this.f364a.getLong("last_upload_data_timestamp", -1L)) > Math.max(86400, this.f365a.a(gj.Upload4GFrequency.a(), 259200))) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.a), "push_cdata.data");
        if (!at.c(this.a)) {
            if (file.length() > 1863680) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return;
            }
            return;
        }
        if (m1348a() || !file.exists()) {
            return;
        }
        List<gm> listA = a(file);
        if (!y.a(listA)) {
            int size = listA.size();
            if (size > 4000) {
                listA = listA.subList(size - 4000, size);
            }
            gx gxVar = new gx();
            gxVar.a(listA);
            byte[] bArrA = v.a(ho.a(gxVar));
            hd hdVar = new hd(GeckoXAdapter.INVALID_BUCKET_ID, false);
            hdVar.c(go.DataCollection.f630a);
            hdVar.a(bArrA);
            de deVarM1343a = df.a().m1343a();
            if (deVarM1343a != null) {
                deVarM1343a.a(hdVar, ge.Notification, null);
            }
            a();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public dm(Context context) {
        this.a = context;
        this.f364a = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0);
        this.f365a = com.xiaomi.push.service.ah.a(context);
    }

    private void a(gm gmVar) {
        if (gmVar.f621a == gg.AppInstallList && !gmVar.f622a.startsWith("same_")) {
            SharedPreferences.Editor editorEdit = this.f364a.edit();
            editorEdit.putLong("dc_job_result_time_4", gmVar.f620a);
            editorEdit.putString("dc_job_result_4", ba.a(gmVar.f622a));
            editorEdit.commit();
        }
    }

    private List<gm> a(File file) {
        String strA;
        RandomAccessFile randomAccessFile;
        FileInputStream fileInputStream;
        de deVarM1343a = df.a().m1343a();
        if (deVarM1343a == null) {
            strA = "";
        } else {
            strA = deVarM1343a.a();
        }
        FileLock fileLock = null;
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        synchronized (di.a) {
            try {
                File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.a), "push_cdata.lock");
                v.m1844a(file2);
                randomAccessFile = new RandomAccessFile(file2, "rw");
                try {
                    FileLock fileLockLock = randomAccessFile.getChannel().lock();
                    try {
                        fileInputStream = new FileInputStream(file);
                        while (fileInputStream.read(bArr) == 4) {
                            try {
                                int iA = x.a(bArr);
                                byte[] bArr2 = new byte[iA];
                                if (fileInputStream.read(bArr2) != iA) {
                                    break;
                                }
                                byte[] bArrA = dh.a(strA, bArr2);
                                if (bArrA != null && bArrA.length != 0) {
                                    gm gmVar = new gm();
                                    ho.a(gmVar, bArrA);
                                    arrayList.add(gmVar);
                                    a(gmVar);
                                }
                            } catch (Exception unused) {
                                fileLock = fileLockLock;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused2) {
                                    }
                                }
                                v.a((Closeable) fileInputStream);
                                v.a(randomAccessFile);
                                return arrayList;
                            } catch (Throwable th) {
                                th = th;
                                fileLock = fileLockLock;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused3) {
                                    }
                                }
                                v.a((Closeable) fileInputStream);
                                v.a(randomAccessFile);
                                throw th;
                            }
                        }
                        if (fileLockLock != null && fileLockLock.isValid()) {
                            try {
                                fileLockLock.release();
                            } catch (IOException unused4) {
                            }
                        }
                        v.a((Closeable) fileInputStream);
                    } catch (Exception unused5) {
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = null;
                    }
                } catch (Exception unused6) {
                    fileInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = null;
                }
            } catch (Exception unused7) {
                randomAccessFile = null;
                fileInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                randomAccessFile = null;
                fileInputStream = null;
            }
            v.a(randomAccessFile);
        }
        return arrayList;
    }
}
