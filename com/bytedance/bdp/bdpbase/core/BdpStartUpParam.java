package com.bytedance.bdp.bdpbase.core;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Surface;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.helper.BdpAppHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.entity.OatVerifyEntity;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BdpStartUpParam extends HashMap<String, Object> {
    public long mStartActivityCpuTime;
    public long mStartActivityTs;
    public String mRouteId = BdpAppHelper.createRouteId();
    public boolean isCloudPkgClean = false;
    public OatVerifyEntity oatVerifyResult = null;

    public OatVerifyEntity getOatVerifyResult() {
        return this.oatVerifyResult;
    }

    public String getRouteId() {
        return this.mRouteId;
    }

    public long getStartActivityCpuTime() {
        return this.mStartActivityCpuTime;
    }

    public long getStartActivityTs() {
        return this.mStartActivityTs;
    }

    public Object getLocalMeta() {
        if (containsKey("key_local_meta")) {
            return get("key_local_meta");
        }
        return null;
    }

    public Object getNetMeta() {
        if (containsKey("key_net_meta")) {
            return get("key_net_meta");
        }
        return null;
    }

    public void resetStartActivityTime() {
        this.mStartActivityTs = System.currentTimeMillis();
        this.mStartActivityCpuTime = SystemClock.uptimeMillis();
    }

    public BdpAppContainer getAppContainer() {
        if (containsKey("key_app_container")) {
            return (BdpAppContainer) get("key_app_container");
        }
        return null;
    }

    public BdpAppStatusListener getAppStatusListener() {
        if (containsKey("key_app_status_listener")) {
            return (BdpAppStatusListener) get("key_app_status_listener");
        }
        return null;
    }

    public int getAssignedTechType() {
        if (containsKey("key_assigned_tech_type")) {
            Object obj = get("key_assigned_tech_type");
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return 0;
        }
        return 0;
    }

    public JSONObject getExtConfigJSON() {
        if (containsKey("key_ext_config_json")) {
            Object obj = get("key_ext_config_json");
            if (obj instanceof JSONObject) {
                return (JSONObject) obj;
            }
            return null;
        }
        return null;
    }

    public Bundle getExtras() {
        if (containsKey("key_extras")) {
            return (Bundle) get("key_extras");
        }
        return null;
    }

    public String getFallbackUrl() {
        if (containsKey("key_fallback_url")) {
            return (String) get("key_fallback_url");
        }
        return null;
    }

    public long getOuterPluginStartTime() {
        Object obj = get("key_outer_plugin_load_start");
        if (obj == null) {
            return -1L;
        }
        try {
            return ((Long) obj).longValue();
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.co.bdp85", "gout1plustti", "java/lang/ClassCastException", ProfileManager.VERSION);
            return -1L;
        }
    }

    public Context getPluginInstallContext() {
        Object obj;
        if (containsKey("key_plugin_install_context") && (obj = get("key_plugin_install_context")) != null) {
            return (Context) obj;
        }
        return null;
    }

    public String getPluginName() {
        Object obj;
        if (containsKey("key_plugin_name") && (obj = get("key_plugin_name")) != null) {
            return obj.toString();
        }
        return "";
    }

    public long getStartCurTimeMs() {
        Object obj = get("bdp_open_start_timestamp");
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        return 0L;
    }

    public String getStartMode() {
        Object obj;
        if (containsKey("key_start_mode") && (obj = get("key_start_mode")) != null) {
            return obj.toString();
        }
        return "";
    }

    public long getStartUptimeMillis() {
        Object obj = get("bdp_open_start_uptime");
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        return 0L;
    }

    public Surface getSurface() {
        if (containsKey("key_live_surface")) {
            return (Surface) get("key_live_surface");
        }
        return null;
    }

    public void resetStartTime() {
        put("bdp_open_start_timestamp", Long.valueOf(System.currentTimeMillis()));
        put("bdp_open_start_uptime", Long.valueOf(SystemClock.uptimeMillis()));
    }

    public void setOatVerifyResult(OatVerifyEntity oatVerifyEntity) {
        this.oatVerifyResult = oatVerifyEntity;
    }

    public void setRouteId(String str) {
        this.mRouteId = str;
    }

    public <T> T getValue(String str) {
        return (T) get(str);
    }

    public BdpStartUpParam setAppContainer(BdpAppContainer bdpAppContainer) {
        put("key_app_container", bdpAppContainer);
        return this;
    }

    public BdpStartUpParam setAppStatusListener(BdpAppStatusListener bdpAppStatusListener) {
        put("key_app_status_listener", bdpAppStatusListener);
        return this;
    }

    public BdpStartUpParam setExtConfigJSON(JSONObject jSONObject) {
        put("key_ext_config_json", jSONObject);
        return this;
    }

    public BdpStartUpParam setExtras(Bundle bundle) {
        put("key_extras", bundle);
        return this;
    }

    public BdpStartUpParam setFallback(String str) {
        put("key_fallback_url", str);
        return this;
    }

    public BdpStartUpParam setLiveSurface(Surface surface) {
        put("key_live_surface", surface);
        return this;
    }

    public BdpStartUpParam setLocalMeta(Object obj) {
        put("key_local_meta", obj);
        return this;
    }

    public BdpStartUpParam setNetMeta(Object obj) {
        put("key_net_meta", obj);
        return this;
    }

    public BdpStartUpParam setPluginInstallContext(Context context) {
        put("key_plugin_install_context", context);
        return this;
    }

    public BdpStartUpParam setPluginName(String str) {
        put("key_plugin_name", str);
        return this;
    }

    public BdpStartUpParam setStartMode(String str) {
        put("key_start_mode", str);
        return this;
    }

    public BdpStartUpParam setAssignedTechType(int i) {
        put("key_assigned_tech_type", Integer.valueOf(i));
        return this;
    }

    public BdpStartUpParam setOuterPluginLoadStartTime(long j) {
        if (j < 0) {
            return this;
        }
        put("key_outer_plugin_load_start", Long.valueOf(j));
        return this;
    }

    public void setStartActivityTime(long j, long j2) {
        this.mStartActivityTs = j;
        this.mStartActivityCpuTime = j2;
    }

    public void setStartTime(long j, long j2) {
        put("bdp_open_start_timestamp", Long.valueOf(j));
        put("bdp_open_start_uptime", Long.valueOf(j2));
    }
}
