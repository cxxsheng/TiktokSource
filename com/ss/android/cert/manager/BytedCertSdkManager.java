package com.ss.android.cert.manager;

import com.ss.android.cert.manager.BytedCertSdkInitParam;
import com.ss.android.cert.manager.ablity.ICertDialogDepend;
import java.util.List;

/* loaded from: classes43.dex */
public class BytedCertSdkManager {
    public static BytedCertSdkManager instance;
    public BytedCertSdkInitParam initParam;

    public ICertDialogDepend getCertDialogDepend() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return null;
        }
        return bytedCertSdkInitParam.getCertDialogDepend();
    }

    public BytedCertSdkInitParam.CnNetAuthParams getCnNetAuthParams() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return null;
        }
        return bytedCertSdkInitParam.getCnNetAuthParams();
    }

    public List<BytedCertSdkInitParam.FaceDetectCycleConfig> getFaceDetectCycleConfig() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return null;
        }
        return bytedCertSdkInitParam.getFaceDetectCycleConfig();
    }

    public int getInfoDetectFrameBuff() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return 10;
        }
        return bytedCertSdkInitParam.getInfoDetectFrameBuff();
    }

    public BytedCertSdkInitParam.NfcParams getNfcParams() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return null;
        }
        return bytedCertSdkInitParam.getNfcParams();
    }

    public BytedCertSdkInitParam.PermissionParam getPermissionParam() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return null;
        }
        return bytedCertSdkInitParam.getPermissionParam();
    }

    public BytedCertSdkInitParam.PluginParams getPluginParams() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return null;
        }
        return bytedCertSdkInitParam.getPluginParams();
    }

    public boolean isLocalTest() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return false;
        }
        return bytedCertSdkInitParam.isLocalTest();
    }

    public boolean isMergeAuthInit() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return false;
        }
        return bytedCertSdkInitParam.isMergeAuthInit();
    }

    public boolean isMergeCompareResult() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return false;
        }
        return bytedCertSdkInitParam.isMergeCompareResult();
    }

    public boolean isOptPermissionRequest() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return false;
        }
        return bytedCertSdkInitParam.isOptPermissionRequest();
    }

    public boolean isReportQualityInfo() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return false;
        }
        return bytedCertSdkInitParam.isReportQualityInfo();
    }

    public boolean isUpgradeV3() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return false;
        }
        return bytedCertSdkInitParam.isUpgradeV3();
    }

    public boolean isUseCameraV2() {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return false;
        }
        return bytedCertSdkInitParam.isUseCameraV2();
    }

    public boolean withFaceDetect() {
        if (this.initParam == null) {
            return true;
        }
        return !r1.isWithoutFaceDetect();
    }

    public static BytedCertSdkManager getInstance() {
        if (instance == null) {
            synchronized (BytedCertSdkManager.class) {
                if (instance == null) {
                    instance = new BytedCertSdkManager();
                }
            }
        }
        return instance;
    }

    public void init(BytedCertSdkInitParam bytedCertSdkInitParam) {
        this.initParam = bytedCertSdkInitParam;
    }

    public boolean isRecordUploadFailVideo(String str) {
        BytedCertSdkInitParam bytedCertSdkInitParam = this.initParam;
        if (bytedCertSdkInitParam == null) {
            return false;
        }
        return bytedCertSdkInitParam.isRecordUploadFailVideo(str);
    }
}
