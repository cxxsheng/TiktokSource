package com.loc;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes41.dex */
public final class o {

    public static class a {
        public String A;
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;

        /* renamed from: m, reason: collision with root package name */
        public String f8273m;
        public String n;
        public String o;
        public String p;
        public String q;
        public String r;
        public String s;

        /* renamed from: t, reason: collision with root package name */
        public String f8274t;
        public String u;
        public String v;
        public String w;
        public String x;
        public String y;
        public String z;

        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public static String a() {
        String strRelease = null;
        try {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String str = ProfileManager.VERSION;
            if (!m.a()) {
                str = "0";
            }
            int length = strValueOf.length();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strValueOf.substring(0, length - 2));
            sb.append(str);
            sb.append(strValueOf.substring(length - 1));
            strRelease = StringBuilderCache.release(sb);
            return strRelease;
        } catch (Throwable th) {
            at.a(th, "CI", "TS");
            return strRelease;
        }
    }

    public static String a(Context context) {
        return b(context);
    }

    public static String a(Context context, String str, String str2) {
        try {
            String strE = m.e(context);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strE);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str.substring(0, str.length() - 3));
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str2);
            return t.a(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            at.a(th, "CI", "Sco");
            return null;
        }
    }

    public static String a(a aVar) {
        return q.b(b(aVar));
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream, String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            y.a(byteArrayOutputStream, (byte) 0, new byte[0]);
        } else {
            y.a(byteArrayOutputStream, str.getBytes().length > 255 ? (byte) -1 : (byte) str.getBytes().length, y.a(str));
        }
    }

    public static byte[] a(Context context, boolean z, boolean z2) {
        try {
            return b(b(context, z, z2));
        } catch (Throwable th) {
            at.a(th, "CI", "gz");
            return null;
        }
    }

    public static byte[] a(byte[] bArr) {
        return q.a(bArr);
    }

    public static a b(Context context, boolean z, boolean z2) {
        a aVar = new a((byte) 0);
        aVar.a = p.k();
        aVar.b = p.h();
        String strF = p.f(context);
        if (strF == null) {
            strF = "";
        }
        aVar.c = strF;
        aVar.d = m.c(context);
        aVar.e = Build.MODEL;
        aVar.f = Build.MANUFACTURER;
        aVar.g = Build.DEVICE;
        aVar.h = m.b(context);
        aVar.i = m.d(context);
        aVar.j = String.valueOf(Build.VERSION.SDK_INT);
        aVar.k = p.n();
        aVar.l = p.m(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(p.j(context));
        aVar.f8273m = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(p.i(context));
        aVar.n = StringBuilderCache.release(sb2);
        aVar.o = p.s(context);
        aVar.p = p.h(context);
        aVar.q = "";
        aVar.r = "";
        if (z) {
            aVar.s = "";
            aVar.f8274t = "";
        } else {
            String[] strArrI = p.i();
            aVar.s = strArrI[0];
            aVar.f8274t = strArrI[1];
        }
        aVar.w = p.a();
        String strA = p.a(context);
        if (TextUtils.isEmpty(strA)) {
            aVar.x = "";
        } else {
            aVar.x = strA;
        }
        aVar.y = "aid=" + p.g();
        if ((z2 && ah.d) || ah.e) {
            String strE = p.e(context);
            if (!TextUtils.isEmpty(strE)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(aVar.y);
                sb3.append("|oaid=");
                sb3.append(strE);
                aVar.y = StringBuilderCache.release(sb3);
            }
        }
        String strJ = p.j();
        if (!TextUtils.isEmpty(strJ)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(aVar.y);
            sb4.append("|multiImeis=");
            sb4.append(strJ);
            aVar.y = StringBuilderCache.release(sb4);
        }
        String strM = p.m();
        if (!TextUtils.isEmpty(strM)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(aVar.y);
            sb5.append("|meid=");
            sb5.append(strM);
            aVar.y = StringBuilderCache.release(sb5);
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(aVar.y);
        sb6.append("|serial=");
        sb6.append(p.f());
        aVar.y = StringBuilderCache.release(sb6);
        String strB = p.b();
        if (!TextUtils.isEmpty(strB)) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(aVar.y);
            sb7.append("|adiuExtras=");
            sb7.append(strB);
            aVar.y = StringBuilderCache.release(sb7);
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(aVar.y);
        sb8.append("|storage=");
        sb8.append(p.o());
        sb8.append("|ram=");
        sb8.append(p.r(context));
        sb8.append("|arch=");
        sb8.append(p.p());
        aVar.y = StringBuilderCache.release(sb8);
        String strB2 = as.a().b();
        if (TextUtils.isEmpty(strB2)) {
            aVar.z = "";
        } else {
            aVar.z = strB2;
        }
        if (z) {
            String strA2 = ad.a(context).a();
            if (!TextUtils.isEmpty(strA2)) {
                aVar.A = strA2;
            }
        }
        return aVar;
    }

    public static String b(Context context) {
        try {
            return a(b(context, false, false));
        } catch (Throwable th) {
            at.a(th, "CI", "gCXi");
            return null;
        }
    }

    public static byte[] b(a aVar) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                a(byteArrayOutputStream, aVar.a);
                a(byteArrayOutputStream, aVar.b);
                a(byteArrayOutputStream, aVar.c);
                a(byteArrayOutputStream, aVar.d);
                a(byteArrayOutputStream, aVar.e);
                a(byteArrayOutputStream, aVar.f);
                a(byteArrayOutputStream, aVar.g);
                a(byteArrayOutputStream, aVar.h);
                a(byteArrayOutputStream, aVar.i);
                a(byteArrayOutputStream, aVar.j);
                a(byteArrayOutputStream, aVar.k);
                a(byteArrayOutputStream, aVar.l);
                a(byteArrayOutputStream, aVar.f8273m);
                a(byteArrayOutputStream, aVar.n);
                a(byteArrayOutputStream, aVar.o);
                a(byteArrayOutputStream, aVar.p);
                a(byteArrayOutputStream, aVar.q);
                a(byteArrayOutputStream, aVar.r);
                a(byteArrayOutputStream, aVar.s);
                a(byteArrayOutputStream, aVar.f8274t);
                a(byteArrayOutputStream, aVar.u);
                a(byteArrayOutputStream, aVar.v);
                a(byteArrayOutputStream, aVar.w);
                a(byteArrayOutputStream, aVar.x);
                a(byteArrayOutputStream, aVar.y);
                a(byteArrayOutputStream, aVar.z);
                a(byteArrayOutputStream, aVar.A);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                new String(byteArray);
                byte[] bArrB = b(y.b(byteArray));
                try {
                    byteArrayOutputStream.close();
                    return bArrB;
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return bArrB;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    at.a(th, "CI", "gzx");
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                            return null;
                        } catch (Throwable th3) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th4) {
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                            throw th4;
                        } catch (Throwable th5) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                            throw th4;
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            byteArrayOutputStream = null;
        }
    }

    public static byte[] b(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKeyD = y.d();
        if (bArr.length <= 117) {
            return q.a(bArr, publicKeyD);
        }
        byte[] bArr2 = new byte[117];
        System.arraycopy(bArr, 0, bArr2, 0, 117);
        byte[] bArrA = q.a(bArr2, publicKeyD);
        byte[] bArr3 = new byte[(bArr.length + 128) - 117];
        System.arraycopy(bArrA, 0, bArr3, 0, 128);
        System.arraycopy(bArr, 117, bArr3, 128, bArr.length - 117);
        return bArr3;
    }
}
