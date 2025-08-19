package com.bytedance.minigame.merge.bdpplatform.event;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpplatform.helper.BdpLogHelper;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BdpPlatformEvent {
    public static IFeedback sIFeedback;

    public interface IFeedback {
        void onLogEvent(String str, JSONObject jSONObject);
    }

    public static void unregisterIFeedback() {
        sIFeedback = null;
    }

    public static class Builder {
        public String eventName;
        public JSONObject paramsJsonObject = new JSONObject();

        private BdpEventService getEventService() {
            return (BdpEventService) BdpManager.getInst().getService(BdpEventService.class);
        }

        public void flush() {
            if (!TextUtils.isEmpty(this.eventName)) {
                getEventService().sendEventV3(this.eventName, this.paramsJsonObject);
            }
            IFeedback iFeedback = BdpPlatformEvent.sIFeedback;
            if (iFeedback != null) {
                iFeedback.onLogEvent(this.eventName, this.paramsJsonObject);
            }
        }

        public Builder(String str) {
            this.eventName = str;
        }

        public Builder addKVJsonObject(JSONObject jSONObject) throws JSONException {
            if (jSONObject == null) {
                return this;
            }
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.paramsJsonObject.put(next, jSONObject.get(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.bdp1.ev.bdp39", "akvjob", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(5, "BdpPlatformEvent", e.getStackTrace());
            }
            return this;
        }

        private void addCommonParams(SchemaInfo schemaInfo) throws JSONException {
            try {
                this.paramsJsonObject.put("mp_id", schemaInfo.getAppId());
                this.paramsJsonObject.put("tech_type", schemaInfo.getTechType());
                this.paramsJsonObject.put(Scene.SCENE_SERVICE, schemaInfo.getScene());
                this.paramsJsonObject.put("launch_from", schemaInfo.getLaunchFrom());
                this.paramsJsonObject.putOpt("location", schemaInfo.getLocation());
                this.paramsJsonObject.putOpt("biz_location", schemaInfo.getBizLocation());
                this.paramsJsonObject.put("_param_for_special", "micro_game");
                if (schemaInfo.getBdpLog() != null) {
                    Iterator<String> itKeys = schemaInfo.getBdpLog().keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        this.paramsJsonObject.putOpt(next, schemaInfo.getBdpLog().opt(next));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.bdp1.ev.bdp39", "acomp", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogHelper.LIZ("BdpPlatformEvent", e.getMessage());
            }
        }

        public Builder(String str, SchemaInfo schemaInfo) throws JSONException {
            this.eventName = str;
            if (schemaInfo != null) {
                addCommonParams(schemaInfo);
            }
        }

        public Builder kv(String str, Object obj) throws JSONException {
            if (str != null && obj != null) {
                try {
                    this.paramsJsonObject.put(str, obj);
                    return this;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.bdp1.ev.bdp39", "kv", "org/json/JSONException", ProfileManager.VERSION);
                    AppBrandLogger.stacktrace(5, "BdpPlatformEvent", e.getStackTrace());
                }
            }
            return this;
        }
    }

    public static void registerIFeedback(IFeedback iFeedback) {
        sIFeedback = iFeedback;
    }

    public static Builder builder(String str) {
        return new Builder(str);
    }

    public static Builder builder(String str, SchemaInfo schemaInfo) {
        return new Builder(str, schemaInfo);
    }
}
