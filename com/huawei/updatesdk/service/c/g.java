package com.huawei.updatesdk.service.c;

import android.content.ContextWrapper;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.service.c.c;
import com.huawei.updatesdk.service.c.d;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.io.File;
import java.util.concurrent.ExecutorService;

/* loaded from: classes3.dex */
public class g {
    public static final d a = new d();
    public static final ExecutorService b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1);

    public static final class a extends AsyncTask<Void, Void, Boolean> {
        public final String a;
        public final int b;
        public boolean c;
        public b d;

        public a(String str, int i, boolean z) {
            this.a = str;
            this.b = i;
            this.c = z;
        }

        private void a() {
            if (TextUtils.isEmpty(this.d.d())) {
                return;
            }
            File file = new File(this.d.d());
            if (!file.exists() || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                return;
            }
            com.huawei.updatesdk.a.a.b.a.a.a.d("PackageService", "file delete error.");
        }

        public static void a(String str, int i) {
            AsyncTaskHook.execute(new a(str, i, false), new Void[0]);
        }

        public static void a(String str, int i, boolean z) {
            AsyncTaskHook.execute(new a(str, i, z), new Void[0]);
        }

        private void a(String str, File file) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            sb.append(file.getName());
            String strRelease = StringBuilderCache.release(sb);
            File file2 = new File(str);
            if (!file2.exists() && !file2.mkdirs()) {
                com.huawei.updatesdk.a.a.b.a.a.a.d("PackageService", "getbackFile mkdirs failed!");
            }
            File file3 = new File(strRelease);
            if (!f.a(file, file3)) {
                if (b()) {
                    this.c = false;
                    return;
                } else {
                    g.a(5, 0);
                    return;
                }
            }
            File parentFile = file3.getParentFile();
            if (parentFile != null) {
                parentFile.setExecutable(true, false);
            }
            file3.setReadable(true, false);
            this.d.b(strRelease);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("install|pkg:");
            sb2.append(this.d.c());
            sb2.append("|path:");
            sb2.append(this.d.d());
            String strRelease2 = StringBuilderCache.release(sb2);
            TransmitThread transmitThread = new TransmitThread(new e(com.huawei.updatesdk.a.b.a.a.a().b(), this.d));
            transmitThread.setName(strRelease2);
            transmitThread.start();
        }

        private boolean a(String str) {
            String str2;
            b bVarB = g.b(str);
            this.d = bVarB;
            if (bVarB == null) {
                return false;
            }
            if (1 != this.b) {
                if (!this.c) {
                    a();
                    return false;
                }
                bVarB.b(bVarB.f() + 1);
                if (this.d.f() >= h.a().length) {
                    str2 = "getRetryBackupPaths large,can not change file path to retry install";
                } else {
                    String str3 = h.a()[this.d.f()];
                    File file = new File(this.d.d());
                    if (file.exists()) {
                        a(str3, file);
                    } else {
                        str2 = "file do not exist,can not change file path to retry install";
                    }
                }
                com.huawei.updatesdk.a.a.b.a.a.a.d("PackageService", str2);
                this.c = false;
                return false;
            }
            if (!TextUtils.isEmpty(bVarB.d())) {
                g.a.remove(c.b.INSTALL);
                return com.huawei.updatesdk.service.e.c.a(this.d.d());
            }
            return false;
        }

        private boolean b() {
            return -1 != com_huawei_updatesdk_service_c_g$a_563304225_android_content_ContextWrapper_checkSelfPermission(new ContextWrapper(com.huawei.updatesdk.a.b.a.a.a().b()), "android.permission.WRITE_EXTERNAL_STORAGE");
        }

        public static int com_huawei_updatesdk_service_c_g$a_563304225_android_content_ContextWrapper_checkSelfPermission(ContextWrapper contextWrapper, String str) {
            if (HeliosOptimize.shouldSkip(102608, contextWrapper)) {
                return contextWrapper.checkSelfPermission(str);
            }
            Object[] objArr = {str};
            if (HeliosOptimize.shouldSkip(102608, contextWrapper, objArr)) {
                return contextWrapper.checkSelfPermission(str);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
            extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(563304225));
            extraInfo.setHashTokenValue(563304225);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/ContextWrapper", "checkSelfPermission", contextWrapper, objArr, "int", extraInfo);
            return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contextWrapper.checkSelfPermission(str);
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Void... voidArr) {
            boolean zA = a(this.a);
            b bVar = this.d;
            if (bVar != null && c.b.INSTALL == bVar.e() && 1 != this.b && !this.c && this.d.f() > -1) {
                a();
            }
            return Boolean.valueOf(zA);
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
        }
    }

    public static b a(String str, d.a aVar) {
        b bVarA = a.a(str, aVar);
        if (bVarA != null) {
            return bVarA;
        }
        return null;
    }

    public static void a(int i, int i2) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putInt("INSTALL_STATE", i);
        bundle.putInt("INSTALL_TYPE", i2);
        intent.putExtras(bundle);
        com.huawei.updatesdk.service.b.c.a().c(com.huawei.updatesdk.a.b.c.b.a(intent));
    }

    public static void a(String str, String str2) {
        b(str, str2);
    }

    public static b b(String str) {
        return a(str, d.a.INSTALL_TYPE);
    }

    public static synchronized void b(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process:processType=install,path=");
        sb.append(str);
        sb.append(",packageName:");
        sb.append(str2);
        sb.append(",isNow=");
        sb.append(false);
        com.huawei.updatesdk.a.a.b.a.a.a.a("PackageService", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            com.huawei.updatesdk.a.a.b.a.a.a.d("PackageService", "install failed!!!path is empty!!!!");
            return;
        }
        b bVar = new b(str2, str);
        bVar.a(c.a.WAIT_INSTALL);
        bVar.a(false);
        a.put(str2, bVar);
        bVar.a(c.b.INSTALL);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("install|pkg:");
        sb2.append(bVar.c());
        sb2.append("|path:");
        sb2.append(bVar.d());
        String strRelease = StringBuilderCache.release(sb2);
        TransmitThread transmitThread = new TransmitThread(new e(com.huawei.updatesdk.a.b.a.a.a().b(), bVar));
        transmitThread.setName(strRelease);
        transmitThread.start();
    }
}
