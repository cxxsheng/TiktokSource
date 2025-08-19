package com.loc;

import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes41.dex */
public final class bz {
    public Context a;
    public x b;
    public String c;

    public bz(Context context, x xVar, String str) {
        this.a = context.getApplicationContext();
        this.b = xVar;
        this.c = str;
    }

    public static String a(Context context, x xVar, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("\"sdkversion\":\"");
            sb.append(xVar.c());
            sb.append("\",\"product\":\"");
            sb.append(xVar.a());
            sb.append("\",\"nt\":\"");
            sb.append(p.c(context));
            sb.append("\",\"details\":");
            sb.append(str);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return sb.toString();
    }

    public final byte[] a() {
        return y.a(a(this.a, this.b, this.c));
    }
}
