package com.bytedance.bdturing.sensor;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class SensorStatus {
    public boolean a;
    public List<Long> b = new ArrayList();
    public List<Long> c = new ArrayList();
    public boolean cb;
    public boolean ef;
    public boolean ka;
    public boolean ve;

    public JSONObject toJsonObj() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ka", this.ka);
            jSONObject.put("cb", this.cb);
            jSONObject.put("ef", this.ef);
            jSONObject.put("ve", this.ve);
            jSONObject.put("a", this.a);
            JSONArray jSONArray = new JSONArray();
            Iterator<Long> it = this.b.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("b", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator<Long> it2 = this.c.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next());
            }
            jSONObject.put("c", jSONArray2);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.sen16.SensorStatus", "tjobj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
