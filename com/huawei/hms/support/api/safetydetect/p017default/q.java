package com.huawei.hms.support.api.safetydetect.p017default;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class q {
    public static volatile a b;

    public static class a {
        public String a;
        public String b;
        public long c;
        public String d;

        public a(String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.a = jSONObject.optString("token");
                this.c = jSONObject.optLong("extime");
                this.d = jSONObject.optString("iv");
            } catch (JSONException unused) {
            }
        }

        public a(String str, long j) {
            this.b = str;
            this.c = j;
        }

        private void a(String str) {
            this.b = str;
        }

        public static String b(Context context) throws NoSuchPaddingException, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException, InvalidAlgorithmParameterException {
            if (q.b != null) {
                return System.currentTimeMillis() > q.b.c ? "" : q.b.b;
            }
            String strA = z.a(context).a("riskToken");
            if (TextUtils.isEmpty(strA)) {
                return "";
            }
            a aVar = new a(strA);
            if (System.currentTimeMillis() > aVar.c) {
                return "";
            }
            byte[] bArrA = m.a("riskTokenSdkCache", aVar.d, d.a(aVar.a));
            if (bArrA.length == 0) {
                return "";
            }
            String str = new String(bArrA, StandardCharsets.UTF_8);
            aVar.a(str);
            a unused = q.b = aVar;
            return str;
        }

        public static void b(Context context, String str) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException, InvalidAlgorithmParameterException {
            long jCurrentTimeMillis = System.currentTimeMillis() + 3300000;
            a unused = q.b = new a(str, jCurrentTimeMillis);
            String strEncodeToString = Base64.encodeToString(o.a(12), 2);
            byte[] bArrB = m.b("riskTokenSdkCache", strEncodeToString, str.getBytes(StandardCharsets.UTF_8));
            if (bArrB.length == 0) {
                return;
            }
            String strEncodeToString2 = Base64.encodeToString(bArrB, 2);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", strEncodeToString2);
                jSONObject.put("extime", jCurrentTimeMillis);
                jSONObject.put("iv", strEncodeToString);
                z.a(context).a("riskToken", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (JSONException unused2) {
            }
        }
    }

    public static /* synthetic */ String a() {
        return "q";
    }

    public static String a(Context context) {
        return a.b(context);
    }

    public static void a(Context context, String str) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException, InvalidAlgorithmParameterException {
        a.b(context, str);
    }
}
