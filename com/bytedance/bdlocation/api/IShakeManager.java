package com.bytedance.bdlocation.api;

import com.bytedance.bdlocation.callback.UploadCallback;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public interface IShakeManager extends IManager {
    void setConfig(JSONObject jSONObject);

    void startScanTask(Object obj);

    void startShakeUpload(Object obj, String str, JSONObject jSONObject, UploadCallback uploadCallback);

    void stopScanTask();
}
