package com.bytedance.pitaya.api;

import android.content.Context;
import com.bytedance.pitaya.api.bean.PTYCleanStrategy;
import com.bytedance.pitaya.api.bean.PTYNativeTaskConfig;
import com.bytedance.pitaya.api.bean.PTYNativeTaskData;
import com.bytedance.pitaya.api.bean.PTYRequestConfig;
import com.bytedance.pitaya.api.bean.PTYSetupInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;

/* loaded from: classes36.dex */
public interface IPitayaCore extends PitayaFE {
    void cleanStorage(Context context, PTYCleanStrategy pTYCleanStrategy, PTYNormalCallback pTYNormalCallback);

    void downloadPackage(String str, PTYPackageCallback pTYPackageCallback);

    String getAid();

    boolean isPreloadReady();

    boolean isReady();

    void preDownloadAllPackage();

    void queryPackage(String str, PTYPackageCallback pTYPackageCallback);

    void releaseAllEngines();

    void releaseEngine(String str);

    void releaseNativeEngine(String str);

    void requestUpdate(String str, PTYRequestConfig pTYRequestConfig, PTYPackageCallback pTYPackageCallback);

    void requestUpdateAll();

    void runNativeTask(String str, PTYNativeTaskData pTYNativeTaskData, PTYNativeTaskConfig pTYNativeTaskConfig, PTYTaskResultCallback pTYTaskResultCallback);

    void runTask(String str, PTYTaskData pTYTaskData, PTYTaskConfig pTYTaskConfig, PTYTaskResultCallback pTYTaskResultCallback);

    void setAid(String str);

    void setup(Context context, PTYSetupInfo pTYSetupInfo, PTYSetupCallback pTYSetupCallback);

    void socketLogError(String str);

    void socketLogInfo(String str);

    void socketLogWarn(String str);

    void stopAllDownloadTask();

    public static final class DefaultImpls {
        public static /* synthetic */ void requestUpdate$default(IPitayaCore iPitayaCore, String str, PTYRequestConfig pTYRequestConfig, PTYPackageCallback pTYPackageCallback, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    pTYRequestConfig = new PTYRequestConfig(false, null);
                }
                if ((i & 4) != 0) {
                    pTYPackageCallback = null;
                }
                iPitayaCore.requestUpdate(str, pTYRequestConfig, pTYPackageCallback);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestUpdate");
        }

        public static /* synthetic */ void runTask$default(IPitayaCore iPitayaCore, String str, PTYTaskData pTYTaskData, PTYTaskConfig pTYTaskConfig, PTYTaskResultCallback pTYTaskResultCallback, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    pTYTaskData = null;
                }
                if ((i & 4) != 0) {
                    pTYTaskConfig = new PTYTaskConfig(false, null, -1.0f);
                }
                iPitayaCore.runTask(str, pTYTaskData, pTYTaskConfig, pTYTaskResultCallback);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runTask");
        }
    }
}
