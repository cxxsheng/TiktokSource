package com.bytedance.bdp.appbase.service.protocol.share;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShareParamHelper {
    public static final ShareParamHelper INSTANCE = new ShareParamHelper();

    public final JSONObject compatibleWithExtra(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            INSTANCE.getClass();
            LIZ("withVideoId", jSONObject);
            LIZIZ("videoPath", jSONObject);
            try {
                Object objRemove = jSONObject.remove("videoTopics");
                if (objRemove != null && (objRemove instanceof JSONArray)) {
                    jSONObject.putOpt("videoTopics", objRemove);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.se.pro12.sha.sha29", "com25wjsonar", "java/lang/Exception", ProfileManager.VERSION);
            }
            LIZ("createChallenge", jSONObject);
            LIZIZ("video_title", jSONObject);
            try {
                Object objRemove2 = jSONObject.remove("hashtag_list");
                if (objRemove2 != null && (objRemove2 instanceof JSONArray)) {
                    jSONObject.putOpt("hashtag_list", objRemove2);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.app.se.pro12.sha.sha29", "com25wjsonar", "java/lang/Exception", ProfileManager.VERSION);
            }
            LIZIZ("videoTag", jSONObject);
            LIZIZ("cutTemplateId", jSONObject);
            LIZ("abortWhenCutTemplateUnavailable", jSONObject);
            try {
                Object objRemove3 = jSONObject.remove("ecReferralParams");
                if (objRemove3 != null && (objRemove3 instanceof JSONObject)) {
                    jSONObject.putOpt("ecReferralParams", objRemove3);
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.bd.app.se.pro12.sha.sha29", "com25wjsonob", "java/lang/Exception", ProfileManager.VERSION);
            }
            LIZIZ("spu_id", jSONObject);
            try {
                Object objRemove4 = jSONObject.remove("poi_info");
                if (objRemove4 != null && (objRemove4 instanceof JSONObject)) {
                    jSONObject.putOpt("poi_info", objRemove4);
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.bd.app.se.pro12.sha.sha29", "com25wjsonob", "java/lang/Exception", ProfileManager.VERSION);
            }
            LIZIZ("group_activity_id", jSONObject);
            return jSONObject;
        }
        return null;
    }

    public static void LIZ(String str, JSONObject jSONObject) throws JSONException {
        try {
            Object objRemove = jSONObject.remove(str);
            if (objRemove != null && (objRemove instanceof Boolean)) {
                jSONObject.putOpt(str, objRemove);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.pro12.sha.sha29", "com25wboo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(String str, JSONObject jSONObject) throws JSONException {
        try {
            Object objRemove = jSONObject.remove(str);
            if (objRemove != null && (objRemove instanceof String)) {
                jSONObject.putOpt(str, objRemove);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.pro12.sha.sha29", "com25wstr", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
