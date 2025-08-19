package com.ss.android.cert.manager;

import android.text.TextUtils;
import com.ss.android.cert.manager.ablity.ICertDialogDepend;
import java.util.List;
import java.util.Map;

/* loaded from: classes43.dex */
public class BytedCertSdkInitParam {
    public ICertDialogDepend certDialogDepend;
    public CnNetAuthParams cnNetAuthParams;
    public boolean enableReportQualityInfo = true;
    public List<FaceDetectCycleConfig> faceDetectCycleConfigs;
    public int infoDetectFrameBuff;
    public boolean isLocalTest;
    public boolean mergeAuthInit;
    public boolean mergeCompareResult;
    public NfcParams nfcParams;
    public boolean optPermissionRequest;
    public PermissionParam permissionParam;
    public PluginParams pluginParams;
    public List<String> recordUploadFailVideoScenes;
    public boolean upgradeV3;
    public boolean useCameraV2;
    public boolean withoutFaceDetect;

    /* loaded from: classes13.dex */
    public static abstract class PluginParams {

        /* loaded from: classes40.dex */
        public interface PluginPreloadCallback {
            void onFinish(boolean z, boolean z2);
        }

        public abstract boolean isAliyunPluginLoaded();

        public abstract boolean isCertPluginLoaded();

        public abstract void tryPreloadAliyunPlugin(PluginPreloadCallback pluginPreloadCallback);

        public abstract void tryPreloadCertPlugin(PluginPreloadCallback pluginPreloadCallback);
    }

    public static class CnNetAuthParams {
        public final String appId;
        public final String orgID;

        public String getAppId() {
            return this.appId;
        }

        public String getOrgID() {
            return this.orgID;
        }

        public CnNetAuthParams(String str, String str2) {
            this.orgID = str;
            this.appId = str2;
        }
    }

    public static class FaceDetectCycleConfig {
        public final int baseDpi;
        public final float offsetYScale;
        public final float radiusScale;

        public int getBaseDpi() {
            return this.baseDpi;
        }

        public float getOffsetYScale() {
            return this.offsetYScale;
        }

        public float getRadiusScale() {
            return this.radiusScale;
        }

        public FaceDetectCycleConfig(int i, float f, float f2) {
            this.baseDpi = i;
            this.radiusScale = f;
            this.offsetYScale = f2;
        }
    }

    public static class NfcParams {
        public final String appId;

        public String getAppId() {
            return this.appId;
        }

        public NfcParams(String str) {
            this.appId = str;
        }
    }

    /* loaded from: classes13.dex */
    public static class PermissionParam {
        public final Map<String, String> defaultUsageMap;
        public final Map<String, Map<String, String>> localizationUsageMap;
        public final boolean showMask;

        public Map<String, String> getDefaultUsageMap() {
            return this.defaultUsageMap;
        }

        public Map<String, Map<String, String>> getLocalizationUsageMap() {
            return this.localizationUsageMap;
        }

        public boolean isShowMask() {
            return this.showMask;
        }

        public boolean canShowMask(String str) {
            Map<String, Map<String, String>> map;
            if (!this.showMask) {
                return false;
            }
            if (!TextUtils.isEmpty(str) && (map = this.localizationUsageMap) != null && map.containsKey(str)) {
                return true;
            }
            Map<String, String> map2 = this.defaultUsageMap;
            if (map2 == null || map2.isEmpty()) {
                return false;
            }
            return true;
        }

        public PermissionParam(boolean z, Map<String, String> map) {
            this.showMask = z;
            this.defaultUsageMap = map;
        }

        public PermissionParam(boolean z, Map<String, String> map, Map<String, Map<String, String>> map2) {
            this.showMask = z;
            this.defaultUsageMap = map;
            this.localizationUsageMap = map2;
        }
    }

    public ICertDialogDepend getCertDialogDepend() {
        return this.certDialogDepend;
    }

    public CnNetAuthParams getCnNetAuthParams() {
        return this.cnNetAuthParams;
    }

    public List<FaceDetectCycleConfig> getFaceDetectCycleConfig() {
        return this.faceDetectCycleConfigs;
    }

    public int getInfoDetectFrameBuff() {
        return this.infoDetectFrameBuff;
    }

    public NfcParams getNfcParams() {
        return this.nfcParams;
    }

    public PermissionParam getPermissionParam() {
        return this.permissionParam;
    }

    public PluginParams getPluginParams() {
        return this.pluginParams;
    }

    public boolean isLocalTest() {
        return this.isLocalTest;
    }

    public boolean isMergeAuthInit() {
        return this.mergeAuthInit;
    }

    public boolean isMergeCompareResult() {
        return this.mergeCompareResult;
    }

    public boolean isOptPermissionRequest() {
        return this.optPermissionRequest;
    }

    public boolean isReportQualityInfo() {
        return this.enableReportQualityInfo;
    }

    public boolean isUpgradeV3() {
        return this.upgradeV3;
    }

    public boolean isUseCameraV2() {
        return this.useCameraV2;
    }

    public boolean isWithoutFaceDetect() {
        return this.withoutFaceDetect;
    }

    public BytedCertSdkInitParam setCertDialogDepend(ICertDialogDepend iCertDialogDepend) {
        this.certDialogDepend = iCertDialogDepend;
        return this;
    }

    public BytedCertSdkInitParam setCnNetAuthParams(CnNetAuthParams cnNetAuthParams) {
        this.cnNetAuthParams = cnNetAuthParams;
        return this;
    }

    public BytedCertSdkInitParam setEnableReportQualityInfo(boolean z) {
        this.enableReportQualityInfo = z;
        return this;
    }

    public BytedCertSdkInitParam setFaceDetectCycleConfig(List<FaceDetectCycleConfig> list) {
        this.faceDetectCycleConfigs = list;
        return this;
    }

    public BytedCertSdkInitParam setInfoDetectFrameBuff(int i) {
        this.infoDetectFrameBuff = i;
        return this;
    }

    public BytedCertSdkInitParam setLocalTest(boolean z) {
        this.isLocalTest = z;
        return this;
    }

    public BytedCertSdkInitParam setMergeAuthInit(boolean z) {
        this.mergeAuthInit = z;
        return this;
    }

    public BytedCertSdkInitParam setMergeCompareResult(boolean z) {
        this.mergeCompareResult = z;
        return this;
    }

    public BytedCertSdkInitParam setNfcParams(NfcParams nfcParams) {
        this.nfcParams = nfcParams;
        return this;
    }

    public BytedCertSdkInitParam setOptPermissionRequest(boolean z) {
        this.optPermissionRequest = z;
        return this;
    }

    public BytedCertSdkInitParam setPermissionParam(PermissionParam permissionParam) {
        this.permissionParam = permissionParam;
        return this;
    }

    public BytedCertSdkInitParam setPluginParams(PluginParams pluginParams) {
        this.pluginParams = pluginParams;
        return this;
    }

    public BytedCertSdkInitParam setRecordUploadFailVideo(List<String> list) {
        this.recordUploadFailVideoScenes = list;
        return this;
    }

    public BytedCertSdkInitParam setUpgradeV3(boolean z) {
        this.upgradeV3 = z;
        return this;
    }

    public BytedCertSdkInitParam setUseCameraV2(boolean z) {
        this.useCameraV2 = z;
        return this;
    }

    public BytedCertSdkInitParam setWithoutFaceDetect(boolean z) {
        this.withoutFaceDetect = z;
        return this;
    }

    public boolean isRecordUploadFailVideo(String str) {
        List<String> list = this.recordUploadFailVideoScenes;
        if (list != null && !list.isEmpty()) {
            return this.recordUploadFailVideoScenes.contains(str);
        }
        return false;
    }
}
