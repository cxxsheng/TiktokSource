package com.heytap.mcssdk.utils;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.msp.push.encrypt.AESEncrypt;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public class b {
    public static String a = null;
    public static String c = "";

    public static String a() {
        if (TextUtils.isEmpty(c)) {
            c = new String(com.heytap.mcssdk.a.a.b("Y29tLm5lYXJtZS5tY3M="));
        }
        byte[] bArrA = a(c);
        a(bArrA);
        return bArrA != null ? new String(bArrA, Charset.forName("UTF-8")) : "";
    }

    public static byte[] a(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    public static byte[] a(byte[] bArr) {
        int length = bArr.length % 2 == 0 ? bArr.length : bArr.length - 1;
        for (int i = 0; i < length; i += 2) {
            byte b = bArr[i];
            int i2 = i + 1;
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }
        return bArr;
    }

    public static String b(String str) {
        boolean z;
        String strDecrypt = "";
        if (!TextUtils.isEmpty(str)) {
            try {
                strDecrypt = c.a(str, a());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sdkDecrypt desDecrypt des data ");
                sb.append(strDecrypt);
                d.b(StringBuilderCache.release(sb));
                z = true;
            } catch (Exception e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sdkDecrypt DES excepiton ");
                sb2.append(e.toString());
                d.b(StringBuilderCache.release(sb2));
                z = false;
            }
            if (!(TextUtils.isEmpty(strDecrypt) ? false : z)) {
                try {
                    strDecrypt = AESEncrypt.decrypt("isvrbeT7qUywVEZ1Ia0/aUVA/TcFaeV0wC8qFLc8rg4=", str);
                    a = "AES";
                    e.c().a(a);
                    d.b("sdkDecrypt desDecrypt aes data " + strDecrypt);
                    return strDecrypt;
                } catch (Exception e2) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("sdkDecrypt AES excepiton ");
                    sb3.append(e2.toString());
                    d.b(StringBuilderCache.release(sb3));
                }
            }
        }
        return strDecrypt;
    }

    public static String c(String str) {
        boolean z;
        String strA = "";
        if (!TextUtils.isEmpty(str)) {
            try {
                strA = AESEncrypt.decrypt("isvrbeT7qUywVEZ1Ia0/aUVA/TcFaeV0wC8qFLc8rg4=", str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sdkDecrypt aesDecrypt aes data ");
                sb.append(strA);
                d.b(StringBuilderCache.release(sb));
                z = true;
            } catch (Exception e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sdkDecrypt AES excepiton ");
                sb2.append(e.toString());
                d.b(StringBuilderCache.release(sb2));
                z = false;
            }
            if (!(TextUtils.isEmpty(strA) ? false : z)) {
                try {
                    strA = c.a(str, a());
                    a = "DES";
                    e.c().a(a);
                    d.b("sdkDecrypt aesDecrypt des data " + strA);
                    return strA;
                } catch (Exception e2) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("sdkDecrypt DES excepiton ");
                    sb3.append(e2.toString());
                    d.b(StringBuilderCache.release(sb3));
                }
            }
        }
        return strA;
    }

    public static String d(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sdkDecrypt start data ");
        sb.append(str);
        d.b(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(a)) {
            a = e.c().b();
        }
        if ("DES".equals(a)) {
            d.b("sdkDecrypt start DES");
            return b(str);
        }
        d.b("sdkDecrypt start AES");
        return c(str);
    }
}
