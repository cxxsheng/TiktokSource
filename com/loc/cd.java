package com.loc;

import android.content.Context;
import com.GlobalProxyLancet;
import com.loc.bm;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* loaded from: classes41.dex */
public final class cd {
    public static bx a(WeakReference<bx> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new bx());
        }
        return weakReference.get();
    }

    public static String a() {
        return y.a(System.currentTimeMillis());
    }

    public static String a(Context context, x xVar) {
        StringBuilder sb = new StringBuilder();
        try {
            String strE = p.e();
            sb.append("\"sim\":\"");
            sb.append(strE);
            sb.append("\",\"sdkversion\":\"");
            sb.append(xVar.c());
            sb.append("\",\"product\":\"");
            sb.append(xVar.a());
            sb.append("\",\"ed\":\"");
            sb.append(xVar.d());
            sb.append("\",\"nt\":\"");
            sb.append(p.c(context));
            sb.append("\",\"np\":\"");
            sb.append(p.b(context));
            sb.append("\",\"mnc\":\"");
            sb.append(p.d());
            sb.append("\",\"ant\":\"");
            sb.append(p.d(context));
            sb.append("\"");
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return sb.toString();
    }

    public static String a(String str, String str2, int i, String str3, String str4) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(",\"timestamp\":\"");
        stringBuffer.append(str2);
        stringBuffer.append("\",\"et\":\"");
        stringBuffer.append(i);
        stringBuffer.append("\",\"classname\":\"");
        stringBuffer.append(str3);
        stringBuffer.append("\",\"detail\":\"");
        stringBuffer.append(str4);
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }

    public static void a(Context context, bx bxVar, String str, int i, int i2, String str2) {
        bxVar.a = au.c(context, str);
        bxVar.d = i;
        bxVar.b = i2;
        bxVar.c = str2;
    }

    public static byte[] a(bm bmVar, String str) {
        bm.b bVarA;
        byte[] bArr = new byte[0];
        InputStream inputStreamA = null;
        try {
            bVarA = bmVar.a(str);
            if (bVarA == null) {
                return bArr;
            }
            try {
                inputStreamA = bVarA.a();
                if (inputStreamA == null) {
                    try {
                        bVarA.close();
                        return bArr;
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return bArr;
                    }
                }
                bArr = new byte[inputStreamA.available()];
                inputStreamA.read(bArr);
                try {
                    inputStreamA.close();
                } catch (Throwable th2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
                try {
                    bVarA.close();
                    return bArr;
                } catch (Throwable th3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                    return bArr;
                }
            } catch (Throwable th4) {
                th = th4;
                try {
                    aw.b(th, "sui", "rdS");
                    if (inputStreamA != null) {
                        try {
                            inputStreamA.close();
                        } catch (Throwable th5) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                        }
                    }
                    if (bVarA != null) {
                        try {
                            bVarA.close();
                            return bArr;
                        } catch (Throwable th6) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
                            return bArr;
                        }
                    }
                    return bArr;
                } catch (Throwable th7) {
                    if (inputStreamA != null) {
                        try {
                            inputStreamA.close();
                        } catch (Throwable th8) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th8);
                        }
                    }
                    if (bVarA == null) {
                        throw th7;
                    }
                    try {
                        bVarA.close();
                        throw th7;
                    } catch (Throwable th9) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th9);
                        throw th7;
                    }
                }
            }
        } catch (Throwable th10) {
            th = th10;
            bVarA = null;
        }
    }
}
