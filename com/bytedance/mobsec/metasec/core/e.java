package com.bytedance.mobsec.metasec.core;

import X.C0WN9;
import X.C442320HFz;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class e implements C0WN9 {
    public final long LIZ;
    public final Context LIZIZ;
    public final c LIZJ;

    public e(c cVar, Context context, long j) {
        if (context == null) {
            throw new NullPointerException("context could not be null");
        }
        this.LIZJ = cVar;
        this.LIZIZ = context.getApplicationContext();
        this.LIZ = j;
    }

    @Override // X.C0WN9
    public final String getToken() {
        long j = this.LIZ;
        if (j != -1) {
            return (String) com.bytedance.mobsec.matrix.a.a(33554439, 0, j, null, null);
        }
        return "";
    }

    @Override // X.C0WN9
    public final void postEventMessage(C442320HFz c442320HFz) {
        if (this.LIZ != -1) {
            com.bytedance.mobsec.matrix.a.a(33554443, 0, 0L, null, c442320HFz);
        }
    }

    @Override // X.C0WN9
    public final void setBDDeviceID(String str) {
        this.LIZJ.LIZLLL = str;
        long j = this.LIZ;
        if (j != -1) {
            com.bytedance.mobsec.matrix.a.a(33554437, 0, j, str, this.LIZIZ);
        }
    }

    @Override // X.C0WN9
    public final void setCollectMode(int i) {
        long j = this.LIZ;
        if (j != -1) {
            com.bytedance.mobsec.matrix.a.a(33554441, i, j, null, null);
        }
    }

    @Override // X.C0WN9
    public final void setDeviceID(String str) {
        this.LIZJ.LIZJ = str;
        long j = this.LIZ;
        if (j != -1) {
            com.bytedance.mobsec.matrix.a.a(33554434, 0, j, str, this.LIZIZ);
        }
    }

    @Override // X.C0WN9
    public final void setInstallID(String str) {
        this.LIZJ.LJ = str;
        long j = this.LIZ;
        if (j != -1) {
            com.bytedance.mobsec.matrix.a.a(33554435, 0, j, str, this.LIZIZ);
        }
    }

    @Override // X.C0WN9
    public final void setSessionID(String str) {
        this.LIZJ.LJFF = str;
        long j = this.LIZ;
        if (j != -1) {
            com.bytedance.mobsec.matrix.a.a(33554436, 0, j, str, this.LIZIZ);
        }
    }

    @Override // X.C0WN9
    public final void setMsSettingConfig(String str) {
        String string = str;
        if (this.LIZ != -1) {
            try {
                if (!TextUtils.isEmpty(string)) {
                    if (string.contains(MiPushMessage.KEY_CONTENT)) {
                        string = JSONObjectProtectorUtils.getString(new JSONObject(string), MiPushMessage.KEY_CONTENT);
                    }
                    com.bytedance.mobsec.matrix.a.a(33554447, 0, this.LIZ, string, this.LIZIZ);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // X.C0WN9
    public final void report(String str, String str2) {
        if (this.LIZ != -1 && !TextUtils.isEmpty(str)) {
            com.bytedance.mobsec.matrix.a.a(33554433, 0, this.LIZ, str, str2);
        }
    }

    @Override // X.C0WN9
    public final Map<String, String> getFeatureHash(String str, byte[] bArr) {
        String[] strArr;
        HashMap map = new HashMap();
        if (str != null && str.length() != 0 && (strArr = (String[]) com.bytedance.mobsec.matrix.a.a(33554438, 0, this.LIZ, str, bArr)) != null && strArr.length % 2 == 0) {
            for (int i = 0; i < strArr.length; i += 2) {
                String str2 = strArr[i];
                String str3 = strArr[i + 1];
                if (str2 != null && str3 != null) {
                    map.put(str2, str3);
                }
            }
        }
        return map;
    }

    @Override // X.C0WN9
    public final Map<String, String> frameSign(String str, int i) {
        if (this.LIZ != -1) {
            HashMap map = new HashMap();
            if (TextUtils.isEmpty(str)) {
                return Collections.emptyMap();
            }
            String[] strArr = (String[]) com.bytedance.mobsec.matrix.a.a(33554442, i, this.LIZ, str, null);
            if ((strArr instanceof String[]) && strArr.length % 2 == 0) {
                for (int i2 = 0; i2 < strArr.length; i2 += 2) {
                    String str2 = strArr[i2];
                    String str3 = strArr[i2 + 1];
                    if (str2 != null && str3 != null) {
                        map.put(str2, str3);
                    }
                }
            }
            return map;
        }
        return Collections.emptyMap();
    }

    @Override // X.C0WN9
    public final void setCustomInfo(Map<String, String> map, boolean z) {
        String string;
        if (this.LIZ != -1) {
            if (map != null && !map.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        jSONArray.put(entry.getKey());
                        jSONArray.put(entry.getValue());
                    }
                }
                string = jSONArray.toString();
            } else {
                string = "";
            }
            com.bytedance.mobsec.matrix.a.a(33554448, z ? 1 : 0, this.LIZ, string, null);
        }
    }

    @Override // X.C0WN9
    public final Map<String, String> getReportRaw(String str, int i, Map<String, String> map) {
        String string;
        if (this.LIZ != -1) {
            if (map != null && !map.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        jSONArray.put(entry.getKey());
                        jSONArray.put(entry.getValue());
                    }
                }
                string = jSONArray.toString();
            } else {
                string = "";
            }
            Object objA = com.bytedance.mobsec.matrix.a.a(33554440, i, this.LIZ, str, string);
            if (objA instanceof Object[]) {
                Object[] objArr = (Object[]) objA;
                if (objArr.length >= 2 && objArr[0] != null && objArr[1] != null) {
                    HashMap map2 = new HashMap();
                    map2.put(objArr[0].toString(), objArr[1].toString());
                    return map2;
                }
            }
        }
        return Collections.emptyMap();
    }
}
