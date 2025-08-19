package com.hihonor.push.sdk;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public class d {
    public static volatile h1 a;
    public static final d b = new d();

    public final void a(Context context) {
        if (a == null) {
            a = new h1(context, "push");
        }
    }

    public synchronized String b(Context context) {
        String str;
        boolean z;
        String string;
        String string2;
        a(context);
        str = "";
        SharedPreferences sharedPreferences = a.a;
        boolean z2 = true;
        if (sharedPreferences != null && sharedPreferences.contains("key_push_token")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            SharedPreferences sharedPreferences2 = a.a;
            if (sharedPreferences2 == null || !sharedPreferences2.contains("key_aes_gcm")) {
                z2 = false;
            }
            if (z2) {
                SharedPreferences sharedPreferences3 = a.a;
                if (sharedPreferences3 != null) {
                    string = sharedPreferences3.getString("key_push_token", "");
                } else {
                    string = "";
                }
                SharedPreferences sharedPreferences4 = a.a;
                if (sharedPreferences4 != null) {
                    string2 = sharedPreferences4.getString("key_aes_gcm", "");
                } else {
                    string2 = "";
                }
                byte[] bArrDecode = Base64.decode(string2, 0);
                String str2 = "";
                if (!TextUtils.isEmpty(string) && bArrDecode != null && bArrDecode.length >= 16) {
                    try {
                        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, "AES");
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        String strSubstring = string.substring(0, 24);
                        String strSubstring2 = string.substring(24);
                        if (!TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strSubstring2)) {
                            cipher.init(2, secretKeySpec, new GCMParameterSpec(128, b.a(strSubstring)));
                            str2 = new String(cipher.doFinal(b.a(strSubstring2)), StandardCharsets.UTF_8);
                        }
                    } catch (Exception e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("GCM decrypt data exception: ");
                        sb.append(e.getMessage());
                        StringBuilderCache.release(sb);
                    }
                }
                if (TextUtils.isEmpty(str2)) {
                    a.a("key_aes_gcm");
                    a.a("key_push_token");
                } else {
                    str = str2;
                }
            } else {
                a.a("key_push_token");
            }
        }
        return str;
    }

    public synchronized void a(Context context, String str) {
        byte[] bArr;
        byte[] bArr2;
        a(context);
        if (TextUtils.isEmpty(str)) {
            a.a("key_push_token");
        } else {
            String strA = b.a(context, context.getPackageName());
            byte[] bArrA = b.a("EA23F5B8C7577CDC744ABD1C6D7E143D5123F8F282BF4E7853C1EC86BD2EDD22");
            byte[] bArrA2 = b.a(strA);
            try {
                bArr = new byte[32];
                new SecureRandom().nextBytes(bArr);
            } catch (Exception unused) {
                bArr = new byte[0];
            }
            b.a(bArrA, -4);
            byte[] bArrA3 = b.a(bArrA, bArrA2);
            b.a(bArrA3, 6);
            String strEncodeToString = Base64.encodeToString(b.a(bArrA3, bArr), 0);
            boolean zA = a.a("key_aes_gcm", strEncodeToString);
            byte[] bArrDecode = Base64.decode(strEncodeToString, 0);
            String strC = "";
            if (!TextUtils.isEmpty(str) && bArrDecode != null && bArrDecode.length >= 16) {
                try {
                    try {
                        bArr2 = new byte[12];
                        new SecureRandom().nextBytes(bArr2);
                    } catch (GeneralSecurityException e) {
                        e.getMessage();
                    }
                } catch (Exception unused2) {
                    bArr2 = new byte[0];
                }
                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, "AES");
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArr2));
                byte[] bArrDoFinal = cipher.doFinal(bytes);
                if (bArrDoFinal != null && bArrDoFinal.length != 0) {
                    String strA2 = b.a(bArr2);
                    String strA3 = b.a(bArrDoFinal);
                    new StringBuilder();
                    strC = O.C(strA2, strA3);
                }
            }
            if (zA && !TextUtils.isEmpty(strC)) {
                a.a("key_push_token", strC);
            }
        }
    }
}
