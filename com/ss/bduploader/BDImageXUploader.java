package com.ss.bduploader;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.TreeMap;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class BDImageXUploader extends BDImageXUploaderBase {
    public void setPreUpload(boolean z) {
    }

    public void startPreHeat() {
        setPreheatUploader(2);
        start();
    }

    public void allowContinueUpload() {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDImageXUploaderBase._allowContinueUpload(j);
    }

    public void allowMergeUpload() {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDImageXUploaderBase._mergeUpload(j);
    }

    public void cancelUpload() {
        this.mWriteLock.lock();
        long j = this.mHandle;
        if (j == 0) {
            this.mWriteLock.unlock();
        } else {
            BDImageXUploaderBase._cancelUpload(j);
            this.mWriteLock.unlock();
        }
    }

    public void setObjectType(String str) {
        setStringValue(54, str);
    }

    public void setDataTransportProtocol(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            BDImageXUploaderBase._setIntValue(j, 411, i);
        }
    }

    public void setPreheatUploader(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDImageXUploaderBase._setIntValue(j, 419, i);
    }

    public void SetExtraParams(JSONObject jSONObject) {
        if (this.mHandle != 0 && jSONObject != null) {
            setStringValue(61, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    public void setPreheatUploader(boolean z) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDImageXUploaderBase._setIntValue(j, 419, z ? 1 : 0);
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
            CatcherTrace.reportThrowable(th, "c.s.bdu.BDImageXUploader", "setCustomConfig", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void setPreUploadEncryptionMode(int i) {
        String string;
        if (this.mHandle == 0) {
            return;
        }
        if (i == 2 && (string = UUID.randomUUID().toString()) != null && string.length() > 0) {
            BDImageXUploaderBase._setStringValue(this.mHandle, 420, string);
        }
        BDImageXUploaderBase._setIntValue(this.mHandle, 74, i);
    }

    public void setCustomNetworkTimeoutParams(int i, int i2, int i3, int i4, int i5) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        BDImageXUploaderBase._setIntValue(j, 422, i);
        BDImageXUploaderBase._setIntValue(this.mHandle, 423, i2);
        BDImageXUploaderBase._setIntValue(this.mHandle, 424, i3);
        BDImageXUploaderBase._setIntValue(this.mHandle, 425, i4);
        BDImageXUploaderBase._setIntValue(this.mHandle, 427, i5);
    }
}
