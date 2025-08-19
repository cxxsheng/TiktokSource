package com.huawei.updatesdk.a.b.a;

import android.content.Context;
import android.net.ConnectivityManager;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class a {
    public static final Object a = new Object();
    public static a b = null;
    public Context c;
    public ConnectivityManager d;

    public a(Context context) {
        this.c = context.getApplicationContext();
    }

    public static a a() {
        a aVar;
        synchronized (a) {
            aVar = b;
        }
        return aVar;
    }

    public static void a(Context context) {
        synchronized (a) {
            if (b == null) {
                b = new a(context);
            }
        }
    }

    public Context b() {
        return this.c;
    }

    public String c() {
        Context context = this.c;
        return (context == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context) == null) ? "" : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.c).getAbsolutePath();
    }
}
