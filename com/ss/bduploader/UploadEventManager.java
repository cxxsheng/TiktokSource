package com.ss.bduploader;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bduploader.logupload.AppLogEngineUploader;
import com.ss.bduploader.logupload.VideoEventEngineUploader;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public enum UploadEventManager {
    instance;

    public VideoEventEngineUploader mEngineUploader;
    public JSONArray mJsonArray = new JSONArray();
    public boolean mEnableUseEngineUploader = true;

    public JSONArray popAllEvents() {
        JSONArray jSONArray = this.mJsonArray;
        synchronized (UploadEventManager.class) {
            this.mJsonArray = new JSONArray();
        }
        return jSONArray;
    }

    public void setUseEngineUploader(boolean z) {
        this.mEnableUseEngineUploader = z;
    }

    public synchronized void setEngineUploader(VideoEventEngineUploader videoEventEngineUploader) {
        this.mEngineUploader = videoEventEngineUploader;
    }

    public void putEvent(JSONObject jSONObject) {
        synchronized (UploadEventManager.class) {
            this.mJsonArray.put(jSONObject);
        }
    }

    public void addEvent(JSONObject jSONObject) {
        String string;
        synchronized (UploadEventManager.class) {
            if (jSONObject != null) {
                if (this.mEngineUploader != null && this.mEnableUseEngineUploader) {
                    try {
                        string = jSONObject.getString("event");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.bdu.UploadEventManager", "addEvent", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        string = null;
                    }
                    if (!TextUtils.isEmpty(string)) {
                        this.mEngineUploader.onEventV3(string, jSONObject);
                    }
                } else {
                    this.mJsonArray.put(jSONObject);
                }
            }
        }
    }

    UploadEventManager() {
        setEngineUploader(AppLogEngineUploader.getInstance());
    }
}
