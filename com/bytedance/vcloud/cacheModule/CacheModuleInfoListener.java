package com.bytedance.vcloud.cacheModule;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class CacheModuleInfoListener {
    public void cacheHit(String str, int i) {
    }

    public static class HitInfo {
        public String fileKey;
        public int hitType;

        public HitInfo() {
        }
    }

    private HitInfo parseHitInfo(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            HitInfo hitInfo = new HitInfo();
            hitInfo.fileKey = jSONObject.optString("fileKey", "");
            hitInfo.hitType = jSONObject.optInt("hitType", 0);
            return hitInfo;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.CacheModuleInfoListener", "parseHitInfo", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public void onInfoListener(int i, String str) {
        HitInfo hitInfo;
        if (i == 1 && (hitInfo = parseHitInfo(str)) != null) {
            cacheHit(hitInfo.fileKey, hitInfo.hitType);
        }
    }
}
