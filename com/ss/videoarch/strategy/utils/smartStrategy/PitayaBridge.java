package com.ss.videoarch.strategy.utils.smartStrategy;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.NativeObject;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.utils.smartStrategy.PitayaBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PitayaBridge extends NativeObject {
    private native void nativeSetObject();

    public PitayaBridge() {
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableNativeStrategyCenter == 1) {
            nativeSetObject();
        }
    }

    public String RunTask(String str, String str2) {
        JSONObject jSONObject;
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUsePTY != 1) {
            return "";
        }
        final JSONObject[] jSONObjectArr = {null};
        PTYTaskResultCallback pTYTaskResultCallback = new PTYTaskResultCallback() { // from class: X.0Gxt
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public final void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                PitayaBridge.lambda$RunTask$0(jSONObjectArr, z, pTYError, pTYTaskData, pTYPackageInfo);
            }
        };
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(str2)) {
                jSONObject2 = new JSONObject(str2);
            }
            if (PitayaWrapper.inst().runPtyPacket(str, jSONObject2, pTYTaskResultCallback) && (jSONObject = jSONObjectArr[0]) != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.ut.sma11.pit3", "run6ta", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return "";
    }

    public static /* synthetic */ void lambda$RunTask$0(JSONObject[] jSONObjectArr, boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
        if (pTYTaskData != null) {
            jSONObjectArr[0] = pTYTaskData.getParams();
        }
    }
}
