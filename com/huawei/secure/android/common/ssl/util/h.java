package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class h {
    public static int b(String str) {
        Context contextA = c.a();
        if (contextA == null) {
            return 0;
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(contextA.getPackageManager(), str, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            g.b("h", "getVersion NameNotFoundException");
            return 0;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getVersion: ");
            sb.append(e.getMessage());
            g.b("h", StringBuilderCache.release(sb));
            return 0;
        }
    }

    public static String a(String str) {
        Context contextA = c.a();
        if (contextA == null) {
            return "";
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(contextA.getPackageManager(), str, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getVersion NameNotFoundException : ");
            sb.append(e.getMessage());
            g.b("h", StringBuilderCache.release(sb));
            return "";
        } catch (Exception e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getVersion: ");
            sb2.append(e2.getMessage());
            g.b("h", StringBuilderCache.release(sb2));
            return "";
        } catch (Throwable unused) {
            g.b("h", "throwable");
            return "";
        }
    }
}
