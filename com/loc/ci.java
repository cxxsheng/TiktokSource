package com.loc;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import java.io.ByteArrayOutputStream;

/* loaded from: classes41.dex */
public final class ci extends ck {
    public static int a = 13;
    public static int b = 6;
    public Context e;

    public ci(Context context, ck ckVar) {
        super(ckVar);
        this.e = context;
    }

    public static byte[] a(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byteArray = new byte[0];
        try {
            try {
                y.a(byteArrayOutputStream, "1.2." + a + "." + b);
                y.a(byteArrayOutputStream, "Android");
                y.a(byteArrayOutputStream, p.k());
                y.a(byteArrayOutputStream, p.h());
                y.a(byteArrayOutputStream, p.f(context));
                y.a(byteArrayOutputStream, Build.MANUFACTURER);
                y.a(byteArrayOutputStream, Build.MODEL);
                y.a(byteArrayOutputStream, Build.DEVICE);
                y.a(byteArrayOutputStream, p.n());
                y.a(byteArrayOutputStream, m.c(context));
                y.a(byteArrayOutputStream, m.d(context));
                y.a(byteArrayOutputStream, m.f(context));
                byteArrayOutputStream.write(new byte[]{0});
                byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    aw.b(th, "sm", "gh");
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                        throw th2;
                    } finally {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        } catch (Throwable th3) {
            return byteArray;
        }
    }

    @Override // com.loc.ck
    public final byte[] a(byte[] bArr) {
        byte[] bArrA = a(this.e);
        byte[] bArr2 = new byte[bArrA.length + bArr.length];
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        System.arraycopy(bArr, 0, bArr2, bArrA.length, bArr.length);
        return bArr2;
    }
}
