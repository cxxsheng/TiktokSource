package com.ta.utdid2.device;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ta.a.c.f;
import com.ta.a.c.g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public class c {
    public static c a;

    /* renamed from: a, reason: collision with other field name */
    public com.ta.utdid2.b.a.a f91a;
    public String d;
    public Context mContext;
    public static Pattern b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[^0-9a-zA-Z=/+]+");

    /* renamed from: a, reason: collision with other field name */
    public static final Object f90a = new Object();

    private String n() {
        String strO = o();
        if (m1046c(strO)) {
            this.d = strO;
            return strO;
        }
        return null;
    }

    public synchronized String getValue() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        return m();
    }

    private String o() {
        com.ta.utdid2.b.a.a aVar = this.f91a;
        if (aVar != null) {
            String string = aVar.getString("UTDID2");
            if (!com.ta.utdid2.a.a.d.b(string)) {
                return string;
            }
            return null;
        }
        return null;
    }

    private synchronized String m() {
        String strN = n();
        this.d = strN;
        if (!com.ta.utdid2.a.a.d.b(strN)) {
            return this.d;
        }
        try {
            byte[] bArrA = a();
            if (bArrA != null) {
                String strEncodeToString = com.ta.utdid2.a.a.a.encodeToString(bArrA, 2);
                this.d = strEncodeToString;
                c(strEncodeToString);
                return this.d;
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return null;
    }

    private byte[] a() throws IOException {
        String strRelease;
        g.m1044a("UTUtdid", "generateUtdid");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNextInt = new Random().nextInt();
        byte[] bytes = com.ta.utdid2.a.a.b.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = com.ta.utdid2.a.a.b.getBytes(iNextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            strRelease = com.ta.utdid2.a.a.c.d(this.mContext);
        } catch (Exception unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(new Random().nextInt());
            strRelease = StringBuilderCache.release(sb);
        }
        byteArrayOutputStream.write(com.ta.utdid2.a.a.b.getBytes(com.ta.utdid2.a.a.d.a(strRelease)), 0, 4);
        byteArrayOutputStream.write(com.ta.utdid2.a.a.b.getBytes(com.ta.utdid2.a.a.d.a(b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    public c(Context context) {
        this.mContext = context;
        com.ta.a.a.a().a(context);
        this.f91a = new com.ta.utdid2.b.a.a(context, "Alvin2");
    }

    public static c a(Context context) {
        if (context != null && a == null) {
            synchronized (f90a) {
                if (a == null) {
                    a = new c(context);
                }
            }
        }
        return a;
    }

    private void c(String str) {
        com.ta.utdid2.b.a.a aVar;
        if (m1046c(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() == 24 && (aVar = this.f91a) != null) {
                aVar.putString("UTDID2", str);
                this.f91a.commit();
            }
        }
    }

    public static String b(byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(f.b(new byte[]{69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93}), mac.getAlgorithm()));
        return com.ta.utdid2.a.a.a.encodeToString(mac.doFinal(bArr), 2);
    }

    /* renamed from: c, reason: collision with other method in class */
    public static boolean m1046c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.endsWith("\n")) {
            str = str.substring(0, str.length() - 1);
        }
        if (24 != str.length()) {
            return false;
        }
        return !b.matcher(str).find();
    }
}
