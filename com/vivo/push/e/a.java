package com.vivo.push.e;

import O.O;
import android.content.Context;
import android.content.pm.ComponentInfo;
import android.content.pm.ServiceInfo;
import com.GlobalProxyLancet;
import com.vivo.push.util.t;
import com.vivo.push.util.z;

/* loaded from: classes37.dex */
public final class a {
    public volatile Boolean a;
    public volatile Boolean b;

    private synchronized boolean c(Context context) {
        if (this.b != null) {
            return this.b.booleanValue();
        }
        boolean z = true;
        if (context == null) {
            return true;
        }
        boolean zD = z.d(context, context.getPackageName());
        if (!z.c(context, context.getPackageName()) && !zD) {
            z = false;
        }
        this.b = Boolean.valueOf(z);
        return this.b.booleanValue();
    }

    public final synchronized byte[] a(Context context) {
        byte[] bArr;
        bArr = new byte[16];
        bArr[0] = 34;
        bArr[1] = 32;
        bArr[2] = 33;
        bArr[3] = 37;
        if (d(context)) {
            bArr[4] = 33;
            bArr[5] = 34;
            bArr[6] = 32;
            bArr[7] = 33;
        }
        bArr[8] = 33;
        bArr[9] = 33;
        bArr[10] = 34;
        bArr[11] = 41;
        if (c(context)) {
            bArr[12] = 35;
            bArr[13] = 32;
            bArr[14] = 32;
            bArr[15] = 32;
        }
        return bArr;
    }

    public final synchronized byte[] b(Context context) {
        byte[] bArr;
        bArr = new byte[16];
        bArr[0] = 33;
        bArr[1] = 34;
        bArr[2] = 35;
        bArr[3] = 36;
        if (d(context)) {
            bArr[4] = 37;
            bArr[5] = 38;
            bArr[6] = 39;
            bArr[7] = 40;
        }
        bArr[8] = 41;
        bArr[9] = 32;
        bArr[10] = 38;
        bArr[11] = 37;
        if (c(context)) {
            bArr[12] = 36;
            bArr[13] = 35;
            bArr[14] = 34;
            bArr[15] = 33;
        }
        return bArr;
    }

    private synchronized boolean d(Context context) {
        String str;
        if (this.a != null) {
            return this.a.booleanValue();
        }
        if (context == null) {
            t.c("ConfigSecureUtil", "checkHasService paramContext is empty ");
            return true;
        }
        try {
            if (z.c(context, context.getPackageName())) {
                str = "com.vivo.push.sdk.service.CommandClientService";
            } else {
                str = "com.vivo.push.sdk.service.CommandService";
            }
            ServiceInfo[] serviceInfoArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 4).services;
            if (serviceInfoArr == null) {
                t.c("ConfigSecureUtil", "checkHasService serviceInfos is empty ");
                this.a = Boolean.TRUE;
            }
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                if (str.equals(((ComponentInfo) serviceInfo).name)) {
                    this.a = Boolean.TRUE;
                    return this.a.booleanValue();
                }
            }
            this.a = Boolean.FALSE;
        } catch (Exception e) {
            t.a("ConfigSecureUtil", O.C("checkHasService error ", e.getMessage()));
            this.a = Boolean.TRUE;
        }
        return this.a.booleanValue();
    }
}
