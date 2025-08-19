package ms.bd.c;

import android.content.Context;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class u1 extends r0 {
    public SDKMonitor d;

    public class a implements SDKMonitor.IGetExtendParams {
        public final /* synthetic */ JSONObject a;
        public final /* synthetic */ String b;

        public a(JSONObject jSONObject, String str) {
            this.a = jSONObject;
            this.b = str;
        }

        @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
        public final Map<String, String> getCommonParams() {
            HashMap map = new HashMap();
            try {
                map.put(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "3f886d", new byte[]{45, 114, 78, 94, 26, 118, 49}), JSONObjectProtectorUtils.getBoolean(this.a, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "03cb7a", new byte[]{46, 39, 21, 4, 27, 115, 50})) ? com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "072223", new byte[]{112}) : com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b30388", new byte[]{35}));
            } catch (JSONException unused) {
                com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "c3ae8d", new byte[]{97, 52, 31, 46, 0, 96});
            }
            map.put(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "45ecee", new byte[]{45, 56, 5, 3, 101, 115, 62, 16}), this.b);
            return map;
        }

        @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
        public final String getSessionId() {
            return null;
        }
    }

    @Override // ms.bd.c.r0
    public final void a(long j, long j2, String str, String str2, int i) {
        SDKMonitor sDKMonitor = this.d;
        if (sDKMonitor == null) {
            return;
        }
        sDKMonitor.monitorApiError(j, j2, str, null, str2, i, null);
    }

    @Override // ms.bd.c.r0
    public final void a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (this.d == null) {
            return;
        }
        if (jSONObject.length() > 0 || jSONObject2.length() > 0) {
            this.d.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    @Override // ms.bd.c.r0
    public final boolean a(String str) {
        JSONObject jSONObject;
        String str2;
        String string;
        ArrayList arrayList;
        ArrayList arrayList2;
        Context contextB = q0.a().b();
        String string2 = null;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
                com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "93a3d5", new byte[]{59, 52, 31});
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return false;
        }
        try {
            string = JSONObjectProtectorUtils.getString(jSONObject, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "808ae2", new byte[]{58, 54, 64, 42, 91, 44, 63}));
        } catch (JSONException unused2) {
            str2 = null;
        }
        try {
            string2 = JSONObjectProtectorUtils.getString(jSONObject, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "3f7991", new byte[]{42, 107, 87, 89, 57, 39, 57, 67}));
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "44109a", new byte[]{38, 57, 76, 66, 15, 113, 2, 39, 76, 115}));
            JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e18946", new byte[]{102, 54, 91, 66, 25, 53, 83, 34, 69, 122}));
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
            }
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                arrayList2.add(JSONArrayProtectorUtils.getString(jSONArray2, i2));
            }
        } catch (JSONException unused3) {
            str2 = string2;
            string2 = string;
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "8f5269", new byte[]{58, 97, 75, 121, 0});
            string = string2;
            string2 = str2;
            jSONObject.remove((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b74736", new byte[]{112, 58, 73, 69, 5, 38, 84, 36, 73, 116}));
            jSONObject.remove((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "9d21be", new byte[]{58, 99, 81, 74, 79, 102, 15, 119, 79, 114}));
            SDKMonitorUtils.initMonitor(contextB, string, jSONObject, new a(jSONObject, string2));
            this.d = SDKMonitorUtils.getInstance(string);
            return true;
        }
        if (arrayList.size() <= 0 || arrayList2.size() <= 0) {
            return false;
        }
        SDKMonitorUtils.setConfigUrl(string, arrayList);
        SDKMonitorUtils.setDefaultReportUrl(string, arrayList2);
        jSONObject.remove((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b74736", new byte[]{112, 58, 73, 69, 5, 38, 84, 36, 73, 116}));
        jSONObject.remove((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "9d21be", new byte[]{58, 99, 81, 74, 79, 102, 15, 119, 79, 114}));
        SDKMonitorUtils.initMonitor(contextB, string, jSONObject, new a(jSONObject, string2));
        this.d = SDKMonitorUtils.getInstance(string);
        return true;
    }

    @Override // ms.bd.c.r0
    public final void b(long j, long j2, String str, String str2, int i) {
        SDKMonitor sDKMonitor = this.d;
        if (sDKMonitor == null) {
            return;
        }
        sDKMonitor.monitorSLA(j, j2, str, null, str2, i, null);
    }
}
