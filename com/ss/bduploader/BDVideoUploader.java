package com.ss.bduploader;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.bduploader.smartserver.SmartRouting;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class BDVideoUploader extends BDVideoUploaderBase {
    public boolean hasInit;
    public int mEstimatedFileSize = -1;
    public int mEstimatedVideoDuration;
    public JSONObject mEstimatedVideoInfo;
    public int mEstimatedVideoRate;
    public SmartRouting mSmartRouting;

    private void preloadModel() {
        SmartRouting smartRouting = this.mSmartRouting;
        if (smartRouting != null) {
            smartRouting.preloadEnv();
        }
    }

    @Override // com.ss.bduploader.BDVideoUploaderBase
    public void allowMergeUpload() {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDVideoUploaderBase._mergeUpload(j);
    }

    public void cancelUpload() {
        this.mWriteLock.lock();
        long j = this.mHandle;
        if (j == 0) {
            this.mWriteLock.unlock();
        } else {
            BDVideoUploaderBase._cancelUpload(j);
            this.mWriteLock.unlock();
        }
    }

    public void setAuthType(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDVideoUploaderBase._setIntValue(j, 416, i);
    }

    public void setContext(String str) {
        long j = this.mHandle;
        if (j != 0 && str != null) {
            BDVideoUploaderBase._setContext(j, str);
        }
    }

    public void setDataTransportProtocol(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            BDVideoUploaderBase._setIntValue(j, 411, i);
        }
    }

    public void setExternMinSIze(int i) {
        long j = this.mHandle;
        if (j != 0 && i > 0) {
            BDVideoUploaderBase._setIntValue(j, 77, i);
        }
    }

    public void setExternalReaderMode(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            BDVideoUploaderBase._setIntValue(j, 412, i);
        }
    }

    @Override // com.ss.bduploader.BDVideoUploaderBase
    public void setPreUploadEncryptionMode(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDVideoUploaderBase._setIntValue(j, 74, i);
    }

    public void setPrivateVideo(boolean z) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDVideoUploaderBase._setIntValue(j, 414, z ? 1 : 0);
    }

    public void setProcessActionType(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDVideoUploaderBase._setIntValue(j, 65, i);
    }

    public void setQueryAuth(String str) {
        long j = this.mHandle;
        if (j != 0 && str != null) {
            BDVideoUploaderBase._setStringValue(j, 15, str);
        }
    }

    public void setRetryStatesOption(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDVideoUploaderBase._setIntValue(j, 434, i);
    }

    public void setSkipCode2ndFileSize(long j) {
        long j2 = this.mHandle;
        if (j2 == 0) {
            return;
        }
        BDVideoUploaderBase._setInt64Value(j2, 446, j);
    }

    public void setSpeedTestThresh(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDVideoUploaderBase._setIntValue(j, 406, i);
    }

    public void setSpeedTestValue(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDVideoUploaderBase._setIntValue(j, 405, i);
    }

    public void setTTNetEngineFallbackOption(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDVideoUploaderBase._setIntValue(j, 437, i);
    }

    public void setUserReference(String str) {
        long j = this.mHandle;
        if (j != 0 && str != null) {
            BDVideoUploaderBase._setStringValue(j, 62, str);
        }
    }

    public void setVideoMetaData(String str) {
        long j = this.mHandle;
        if (j != 0 && str != null) {
            BDVideoUploaderBase._setStringValue(j, 445, str);
        }
    }

    private void checkAndInit(String str) {
        if (this.hasInit) {
            return;
        }
        this.hasInit = true;
        SmartRouting smartRouting = new SmartRouting();
        this.mSmartRouting = smartRouting;
        smartRouting.init();
        this.mSmartRouting.parseUrl(str);
        this.mSmartRouting.configServer();
    }

    private float predictIntelligentTCPQUIC(String str) {
        if (this.mSmartRouting == null) {
            return -1.0f;
        }
        try {
            return this.mSmartRouting.predictSpeedSync(new JSONObject(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.BDVideoUploader", "predictIntelligentTCPQUIC", "java/lang/Exception", ProfileManager.VERSION);
            return -1.0f;
        }
    }

    public void setConfig(TreeMap<String, Object> treeMap) {
        String strMapToString;
        if (this.mHandle != 0 && treeMap != null && (strMapToString = BDUploadUtil.mapToString(treeMap)) != null) {
            setStringValue(56, strMapToString);
        }
    }

    public void setExternFileReader(BDExternalFileReader bDExternalFileReader) {
        long j = this.mHandle;
        if (j != 0 && bDExternalFileReader != null) {
            BDVideoUploaderBase._setIntValue(j, 71, 1);
            BDVideoUploaderBase._setObject(this.mHandle, CameraPositionSearchWaitTime.DEFAULT, bDExternalFileReader);
        }
    }

    public void setPolicyParams(TreeMap<String, Object> treeMap) {
        if (this.mHandle != 0 && treeMap != null) {
            String strMapToString = BDUploadUtil.mapToString(treeMap);
            if (!TextUtils.isEmpty(strMapToString)) {
                setStringValue(55, strMapToString);
            }
        }
    }

    private String insertFileSizeInfo(String str) throws JSONException {
        JSONObject jSONObject;
        try {
            int i = this.mEstimatedVideoDuration * this.mEstimatedVideoRate;
            if (i <= 0) {
                i = this.mEstimatedFileSize;
            }
            this.mEstimatedFileSize = i;
            jSONObject = new JSONObject(str);
            jSONObject.put("est_file_size", this.mEstimatedFileSize / 1024);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.BDVideoUploader", "insertFileSizeInfo", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = null;
        }
        if (jSONObject == null) {
            return str;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    private JSONObject processIntelligentPrediction(float f) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (f < 0.0f || f > 1.0f) {
            return null;
        }
        try {
            if (f < 0.5d) {
                jSONObject.put("intelligentRoutingResult", 0);
                return jSONObject;
            }
            jSONObject.put("intelligentRoutingResult", 1);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.BDVideoUploader", "processIntelligentPrediction", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public void setCustomConfig(TreeMap<String, Object> treeMap) {
        JSONObject jSONObjectMapToJSON;
        if (this.mHandle == 0 || treeMap == null || (jSONObjectMapToJSON = BDUploadUtil.mapToJSON(treeMap)) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("custom_config", jSONObjectMapToJSON);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                setStringValue(63, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.bdu.BDVideoUploader", "setCustomConfig", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void setEstimatedVideoInfo(TreeMap<String, Object> treeMap) {
        if (this.mHandle != 0 && !treeMap.isEmpty()) {
            JSONObject jSONObjectMapToJSON = BDUploadUtil.mapToJSON(treeMap);
            this.mEstimatedVideoInfo = jSONObjectMapToJSON;
            if (jSONObjectMapToJSON == null) {
                return;
            }
            try {
                this.mEstimatedVideoDuration = JSONObjectProtectorUtils.getInt(jSONObjectMapToJSON, "durationMs") / 1000;
                this.mEstimatedVideoRate = JSONObjectProtectorUtils.getInt(this.mEstimatedVideoInfo, "bitrateKb");
                BDVideoUploaderBase._setStringValue(this.mHandle, 436, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mEstimatedVideoInfo));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.bdu.BDVideoUploader", "setEstimatedVideoInfo", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.bduploader.BDAbstractUpload
    public String intelligentInterface(int i, String str) {
        JSONObject jSONObjectProcessIntelligentPrediction;
        if (i != 0) {
            if (i == 1 && (jSONObjectProcessIntelligentPrediction = processIntelligentPrediction(predictIntelligentTCPQUIC(insertFileSizeInfo(str)))) != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectProcessIntelligentPrediction);
            }
            return "";
        }
        checkAndInit(str);
        preloadModel();
        return "";
    }

    public void setCustomNetworkTimeoutParams(int i, int i2, int i3, int i4, int i5) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDVideoUploaderBase._setIntValue(j, 422, i);
        BDVideoUploaderBase._setIntValue(this.mHandle, 423, i2);
        BDVideoUploaderBase._setIntValue(this.mHandle, 424, i3);
        BDVideoUploaderBase._setIntValue(this.mHandle, 425, i4);
        BDVideoUploaderBase._setIntValue(this.mHandle, 427, i5);
    }
}
