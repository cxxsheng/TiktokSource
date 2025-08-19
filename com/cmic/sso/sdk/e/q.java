package com.cmic.sso.sdk.e;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.security.SecureRandom;
import java.util.UUID;

/* loaded from: classes41.dex */
public class q {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static byte[] a() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    public static String c() {
        return d().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
    }

    public static String d() {
        return UUID.randomUUID().toString();
    }

    public static String b() {
        return UUID.randomUUID().toString().replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
    }

    public static boolean a(com.cmic.sso.sdk.a.a aVar) {
        if (k.a("logCloseTime", 0L) + (aVar.l() * 60 * 60 * 1000) >= System.currentTimeMillis()) {
            return true;
        }
        return false;
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = a;
            cArr[i] = cArr2[(b >>> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static void a(com.cmic.sso.sdk.a aVar, String str) {
        if (TextUtils.isEmpty(aVar.b("interfaceType", ""))) {
            aVar.a("interfaceType", str);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aVar.b("interfaceType"));
        sb.append(";");
        sb.append(str);
        aVar.a("interfaceType", StringBuilderCache.release(sb));
    }

    public static void b(com.cmic.sso.sdk.a aVar, String str) {
        if (TextUtils.isEmpty(aVar.b("interfaceCode", ""))) {
            aVar.a("interfaceCode", str);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aVar.b("interfaceCode"));
        sb.append(";");
        sb.append(str);
        aVar.a("interfaceCode", StringBuilderCache.release(sb));
    }

    public static void c(com.cmic.sso.sdk.a aVar, String str) {
        if (TextUtils.isEmpty(aVar.b("interfaceElasped", ""))) {
            aVar.a("interfaceElasped", str);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aVar.b("interfaceElasped"));
        sb.append(";");
        sb.append(str);
        aVar.a("interfaceElasped", StringBuilderCache.release(sb));
    }
}
