package com.bytedance.bdlocation.business;

import com.bytedance.bdlocation.api.IShakeManager;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation_impl.shake.ShakeUploadCallback;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class BDShakeHelper {
    public static IShakeManager mShakeManager;

    public static void stopScanTask() {
        getShakeManager().stopScanTask();
    }

    public static IShakeManager getShakeManager() {
        if (mShakeManager == null) {
            mShakeManager = BDLocationExtrasService.getShakeManager();
            if (BDLocationConfig.getShakeConfig() != null) {
                mShakeManager.setConfig(BDLocationConfig.getShakeConfig());
            }
        }
        return mShakeManager;
    }

    public static void startScanTask(Object obj) {
        getShakeManager().startScanTask(obj);
    }

    public static void startShakeUpload(Object obj, String str, JSONObject jSONObject, ShakeUploadCallback shakeUploadCallback) {
        getShakeManager().startShakeUpload(obj, str, jSONObject, shakeUploadCallback);
    }
}
