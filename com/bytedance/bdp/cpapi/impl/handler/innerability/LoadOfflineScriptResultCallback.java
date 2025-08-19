package com.bytedance.bdp.cpapi.impl.handler.innerability;

/* loaded from: classes30.dex */
public interface LoadOfflineScriptResultCallback {

    public enum LoadOfflineScriptError {
        MODULE_DOWNLOAD_FAILED,
        MODULE_FILE_NOT_EXISTS
    }

    void LIZ(String str);

    void LIZIZ(LoadOfflineScriptError loadOfflineScriptError, String str);

    void onSuccess();
}
