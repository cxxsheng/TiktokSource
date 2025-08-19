package com.bytedance.pitaya.api.feature.store;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public abstract class PTYFeatureGroup implements ReflectionCall {
    public abstract List<PTYFeatureDescription> getDescription();

    public abstract String getGroupName();

    public abstract List<String> getTrackEvents();

    public abstract void traceEvent(String str, JSONObject jSONObject);

    private final void traceEvent(String str, String str2) {
        try {
            traceEvent(str, new JSONObject(str2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pit.api.fea.sto.PTYFeatureGroup", "tra1e", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
