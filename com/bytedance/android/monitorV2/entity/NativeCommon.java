package com.bytedance.android.monitorV2.entity;

import X.C0AR9;
import X.C1554950qSQ;
import X.C155R;
import X.C2337811GWi;
import com.bytedance.android.monitorV2.base.BaseMonitorData;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class NativeCommon extends BaseMonitorData {
    public long attachTs;
    public long clickStart;
    public long containerInitTs;
    public Boolean containerReuse;
    public String containerType;
    public JSONObject context;
    public JSONObject debugContext;
    public long detachTs;
    public String nativePage;
    public String navigationId;
    public String url;
    public String virtualAid;

    public NativeCommon() {
        this.navigationId = C0AR9.LIZ();
        this.containerType = null;
        this.nativePage = null;
        this.clickStart = 0L;
        this.debugContext = new JSONObject();
    }

    private boolean useVirtualAid() {
        try {
            C1554950qSQ c1554950qSQ = C2337811GWi.LIZIZ;
            if (c1554950qSQ != null && c1554950qSQ.LIZ(C155R.class) != null) {
                return ((C155R) C2337811GWi.LIZIZ.LIZ(C155R.class)).LIZLLL();
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.ent1.nat19", "useviraid", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    public void addContext(JSONObject jSONObject) {
        if (this.context == null) {
            this.context = new JSONObject();
        }
        JsonUtils.deepCopy(this.context, jSONObject);
    }

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public void fillInJsonObject(JSONObject jSONObject) throws JSONException {
        JsonUtils.safePut(jSONObject, "navigation_id", this.navigationId);
        JsonUtils.safePut(jSONObject, "url", this.url);
        JsonUtils.safePut(jSONObject, "container_type", this.containerType);
        JsonUtils.safePut(jSONObject, "native_page", this.nativePage);
        JsonUtils.safePut(jSONObject, "sdk_version", "9.2.0");
        if (useVirtualAid()) {
            JsonUtils.safePut(jSONObject, "virtual_aid", this.virtualAid);
        }
        JsonUtils.safePut(jSONObject, "context", this.context);
        JsonUtils.safePut(jSONObject, "sdk_version", "9.2.0");
        JsonUtils.safePut(jSONObject, "debug_context", this.debugContext);
        long j = this.containerInitTs;
        if (j != 0) {
            JsonUtils.safePut(jSONObject, "container_init_ts", j);
        }
        Boolean bool = this.containerReuse;
        if (bool != null) {
            JsonUtils.safePut(jSONObject, "container_reuse", bool);
        }
        JsonUtils.safePut(this.debugContext, "monitor_package", "monitorV2");
    }

    public void addContext(String str, Object obj) throws JSONException {
        if (this.context == null) {
            this.context = new JSONObject();
        }
        JsonUtils.safePut(this.context, str, String.valueOf(obj));
    }

    public NativeCommon(String str, String str2) {
        this.navigationId = C0AR9.LIZ();
        this.containerType = null;
        this.nativePage = null;
        this.clickStart = 0L;
        this.debugContext = new JSONObject();
        this.url = str;
        this.containerType = str2;
    }
}
