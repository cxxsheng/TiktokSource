package com.huawei.agconnect.config.impl;

import android.content.Context;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.huawei.agconnect.config.AesDecrypt;
import com.huawei.agconnect.config.IDecrypt;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class h implements AesDecrypt {
    public final Context a;
    public final String b;
    public IDecrypt c;

    public h(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    @Override // com.huawei.agconnect.config.AesDecrypt
    public String decrypt(String str, String str2) {
        if (this.c == null) {
            this.c = decryptComponent();
        }
        if (this.c == null) {
            this.c = new g(this.a, this.b).decryptComponent();
        }
        return this.c.decrypt(l.a(this.a, this.b, "agc_plugin_", str), str2);
    }

    @Override // com.huawei.agconnect.config.AesDecrypt
    public IDecrypt decryptComponent() {
        String strA = l.a(this.a, this.b, "agc_plugin_", "crypto_component");
        if (strA == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(Hex.decodeHexString(strA), "utf-8"));
            return new f(new d(JSONObjectProtectorUtils.getString(jSONObject, "rx"), JSONObjectProtectorUtils.getString(jSONObject, "ry"), JSONObjectProtectorUtils.getString(jSONObject, "rz"), JSONObjectProtectorUtils.getString(jSONObject, "salt"), JSONObjectProtectorUtils.getString(jSONObject, "algorithm"), JSONObjectProtectorUtils.getInt(jSONObject, "iterationCount")));
        } catch (UnsupportedEncodingException | IllegalArgumentException | JSONException unused) {
            return null;
        }
    }
}
