package com.bytedance.apm.data.type;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.apm.data.ITypeData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ApiData implements ITypeData {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final JSONObject LJII;

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZ() {
        return null;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZJ(JSONObject jSONObject) {
        return false;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZLLL() {
        return null;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final JSONObject packLog() {
        if (TextUtils.isEmpty(this.LIZ)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_type", this.LIZ);
            jSONObject.put("duration", this.LIZIZ);
            jSONObject.put("uri", Uri.parse(this.LIZLLL));
            long j = this.LIZJ;
            if (j > 0) {
                jSONObject.put("timestamp", j);
            }
            jSONObject.put("status", this.LJI);
            if (!TextUtils.isEmpty(this.LJ)) {
                jSONObject.put("ip", this.LJ);
            }
            if (!TextUtils.isEmpty(this.LJFF)) {
                jSONObject.put("trace_code", this.LJFF);
                return jSONObject;
            }
            jSONObject.put("trace_code", "");
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.dat.typ.ApiData", "packLog", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public ApiData(String str, long j, long j2, String str2, String str3, String str4, int i, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = i;
        if (jSONObject == null) {
            this.LJII = new JSONObject();
        } else {
            this.LJII = jSONObject;
        }
    }
}
