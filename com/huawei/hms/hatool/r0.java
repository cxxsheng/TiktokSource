package com.huawei.hms.hatool;

import O.O;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.encrypt.keystore.aes.AesGcmKS;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class r0 {
    public static void a(String str, String str2) {
        String strRelease;
        b0 b0VarA;
        String strReplace = "{url}/getPublicKey?keytype=2".replace("{url}", c.f(str, str2));
        String strF = b.f();
        HashMap map = new HashMap();
        map.put("App-Id", strF);
        try {
            b0VarA = a0.a(strReplace, new byte[0], map);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get pubKey response Exception :");
            sb.append(e.getMessage());
            y.e("GetPublicKey", StringBuilderCache.release(sb));
        }
        if (b0VarA == null) {
            strRelease = "get pubKey response is null";
        } else if (b0VarA.b() == 200) {
            if (TextUtils.isEmpty(b0VarA.a())) {
                return;
            }
            c(b0VarA.a(), str2);
            return;
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get pubKey fail HttpCode :");
            sb2.append(b0VarA.b());
            strRelease = StringBuilderCache.release(sb2);
        }
        y.e("GetPublicKey", strRelease);
    }

    public static boolean a() throws NumberFormatException {
        String strA = b.a();
        if (TextUtils.isEmpty(strA)) {
            strA = g0.a(b.i(), "Privacy_MY", "public_key_time_interval", "");
            b.f(strA);
        }
        String strM = b.m();
        if (TextUtils.isEmpty(strM)) {
            strM = g0.a(b.i(), "Privacy_MY", "public_key_time_last", "");
            b.c(strM);
        }
        if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strM)) {
            try {
                if (System.currentTimeMillis() - Long.parseLong(strM) <= Integer.parseInt(strA)) {
                    return false;
                }
            } catch (NumberFormatException e) {
                y.e("GetPublicKey", O.C("checkCachePubKey NumberFormatException :", e.getMessage()));
            }
        }
        return true;
    }

    public static String b(String str, String str2) {
        String strO;
        String strC = b.c();
        if (TextUtils.isEmpty(strC)) {
            strC = g0.a(b.i(), "Privacy_MY", "public_key_version", "");
            b.g(strC);
        }
        if ("maint".equals(str2)) {
            strO = b.n();
            if (TextUtils.isEmpty(strO)) {
                strO = AesGcmKS.decrypt("HiAnalytics_Sdk_Public_Sp_Key", g0.a(b.i(), "Privacy_MY", "public_key_maint", ""));
                b.d(strO);
            }
        } else {
            strO = b.o();
            if (TextUtils.isEmpty(strO)) {
                strO = AesGcmKS.decrypt("HiAnalytics_Sdk_Public_Sp_Key", g0.a(b.i(), "Privacy_MY", "public_key_oper", ""));
                b.e(strO);
            }
        }
        if (!TextUtils.isEmpty(strO) && !TextUtils.isEmpty(strC) && !a()) {
            return strO;
        }
        o0.a().a(new m0(str, str2));
        return null;
    }

    public static void c(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("publicKey");
            String strOptString2 = jSONObject.optString("publicKeyOM");
            String strOptString3 = jSONObject.optString("pubkey_version");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append("");
            String strRelease = StringBuilderCache.release(sb);
            String strOptString4 = jSONObject.optString("timeInterval");
            g0.b(b.i(), "Privacy_MY", "public_key_oper", AesGcmKS.encrypt("HiAnalytics_Sdk_Public_Sp_Key", strOptString));
            g0.b(b.i(), "Privacy_MY", "public_key_maint", AesGcmKS.encrypt("HiAnalytics_Sdk_Public_Sp_Key", strOptString2));
            g0.b(b.i(), "Privacy_MY", "public_key_time_interval", strOptString4);
            g0.b(b.i(), "Privacy_MY", "public_key_version", strOptString3);
            g0.b(b.i(), "Privacy_MY", "public_key_time_last", strRelease);
            b.e(strOptString);
            b.d(strOptString2);
            b.g(strOptString3);
            b.c(strRelease);
            b.f(strOptString4);
        } catch (JSONException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get pubKey parse json JSONException :");
            sb2.append(e.getMessage());
            y.e("GetPublicKey", StringBuilderCache.release(sb2));
        }
    }
}
