package com.ss.videoarch.liveplayer.lss;

import O.O;
import X.C434770GuW;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.ss.videoarch.strategy.streamFeature.StreamFeature;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LSSStrategyController extends C434770GuW {
    public final HashMap<Integer, String> kStrategyNameMap;
    public long mHandler;
    public long mPlayStatisticsHandlingInterval;
    public long mPreviousPlayStatisticsHandlingTime;
    public boolean mReportStatisticsInfoEnabled;
    public String mRequiredReqParams;

    private native long nativeCreateHandler(String str);

    private native String nativeGetStringifiedStatisticsInfo(long j);

    private native void nativeHandleRTMSenderInfo(long j, String str);

    private native void nativeHandleTriggerEvent(long j, String str, String str2);

    private native void nativeRelease(long j);

    private native void nativeStart(long j);

    private native void nativeStop(long j);

    public String getRequiredReqParams() {
        return this.mRequiredReqParams;
    }

    public void handleCommonFeaturesUpdate() {
        handleTriggerEvent("common_features_update", null);
    }

    public void handlePreviewFlagChanged() {
        handleTriggerEvent("preview_flag_changed", null);
    }

    public void handleStallStart() {
        handleTriggerEvent("stall_start", null);
    }

    public synchronized void release() {
        nativeRelease(this.mHandler);
        this.mHandler = 0L;
    }

    public String nativeCalledRequestStrategyResult(String str) {
        JSONObject jSONObjectCalledRequestStrategyResult = calledRequestStrategyResult(str);
        if (jSONObjectCalledRequestStrategyResult != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectCalledRequestStrategyResult);
        }
        return "";
    }

    public synchronized void handleRTMSenderInfoIfNeeded(String str) {
        long j = this.mHandler;
        if (j == 0) {
            return;
        }
        nativeHandleRTMSenderInfo(j, str);
    }

    public void handleAlgoSei(ByteBuffer byteBuffer) {
        try {
            JSONArray jSONArrayConvertAlgoSeiToJSONArray = StreamFeature.ConvertAlgoSeiToJSONArray(byteBuffer);
            if (jSONArrayConvertAlgoSeiToJSONArray == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("PLAY-StreamFeature", jSONArrayConvertAlgoSeiToJSONArray);
            handleTriggerEvent("stream_feature_received", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "handleAlgoSei", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void handleFirstFrame(JSONObject jSONObject) {
        try {
            handleTriggerEvent("first_frame", new JSONObject().put("FirstFrame", jSONObject.optInt("total_cost", 0)));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "handleFirstFrame", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void handleVideoTransmission(boolean z) {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            handleTriggerEvent("video_transmission", jSONObject.put("VideoTransmission", i).put("disposable", 0));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "handleVideoTransmission", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void nativeCalledABRStrategyResultHandler(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                performVideoLiveManagerMethod("handleLSSStrategyResult", new JSONObject(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "nativeCalledABRStrategyResultHandler", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public boolean nativeCalledEnableFixLSSThreadIssue(String str) {
        boolean zBooleanValue = false;
        try {
            zBooleanValue = ((Boolean) performVideoLiveManagerMethod("enableFixLSSThreadIssue", str)).booleanValue();
            return zBooleanValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "nativeCalledEnableFixLSSThreadIssue", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return zBooleanValue;
        }
    }

    public boolean nativeCalledStartUpStrategyResultHandler(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return ((Boolean) performVideoLiveManagerMethod("handleRecommendedStartUpResolution", jSONObject.optString("target_resolution", ""), jSONObject)).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "nativeCalledStartUpStrategyResultHandler", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    public void nativeCalledStrategyReportInfoHandler(String str) {
        try {
            performVideoLiveManagerMethod("handleStrategyReportInfo", new JSONObject(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "nativeCalledStrategyReportInfoHandler", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public synchronized JSONObject calledRequestStrategyResult(String str) {
        JSONObject jSONObject;
        if (this.mHandler == 0) {
            return null;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "calledRequestStrategyResult", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("PLAY-TriggerEvent", null);
        if (strOptString == null || strOptString.isEmpty()) {
            return null;
        }
        if (videoLiveManager() == null) {
            return null;
        }
        return (JSONObject) LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(0, 23, null, jSONObject);
    }

    public void handlePlayStop(JSONObject jSONObject) {
        String strNativeGetStringifiedStatisticsInfo = null;
        handleTriggerEvent("play_stop", null);
        synchronized (this) {
            long j = this.mHandler;
            if (j != 0) {
                nativeStop(j);
                strNativeGetStringifiedStatisticsInfo = nativeGetStringifiedStatisticsInfo(this.mHandler);
            }
        }
        if (strNativeGetStringifiedStatisticsInfo != null && this.mReportStatisticsInfoEnabled) {
            try {
                JSONObject jSONObject2 = new JSONObject(strNativeGetStringifiedStatisticsInfo);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.get(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "hplsto", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void handleRenderFrameInfo(String str) {
        if (str != null && !str.isEmpty() && str.contains("StatisticsInfo")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.mPlayStatisticsHandlingInterval;
            if (j > 0) {
                long j2 = this.mPreviousPlayStatisticsHandlingTime;
                if (j2 > 0 && jCurrentTimeMillis - j2 < j) {
                    return;
                }
                this.mPreviousPlayStatisticsHandlingTime = jCurrentTimeMillis;
                try {
                    JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "StatisticsInfo");
                    JSONObject jSONObject2 = new JSONObject();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj = jSONObject.get(next);
                        new StringBuilder();
                        jSONObject2.put(O.C("PLAY-", next), obj);
                    }
                    handleTriggerEvent("statistics_info_update", jSONObject2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "handleRenderFrameInfo", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public String nativeCalledFetchFeatureData(String str) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("featuresBundleList", new JSONArray(str));
                jSONObject.put("featuresData", jSONObject2);
                performVideoLiveManagerMethod("getFeaturesData", jSONObject);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "nativeCalledFetchFeatureData", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public void nativeCalledPlayerSettingsHandler(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                VideoLiveManager videoLiveManager = videoLiveManager();
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("llash_req_params", null);
                if (strOptString != null || (strOptString = jSONObject.optString("rtm_req_params", null)) != null) {
                    this.mRequiredReqParams = strOptString;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("low_latency_config");
                boolean z = false;
                if (jSONObjectOptJSONObject != null && videoLiveManager != null) {
                    performVideoLiveManagerMethod("updateLowLatencyConfig", jSONObjectOptJSONObject);
                }
                int iOptInt = jSONObject.optInt("video_rendering", -1);
                if (iOptInt >= 0) {
                    if (iOptInt == 0) {
                        z = true;
                    }
                    videoLiveManager.setDisableVideoRender(Boolean.valueOf(z));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "nativeCalledPlayerSettingsHandler", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void handleTriggerEvent(String str, JSONObject jSONObject) {
        if (str != null && !str.isEmpty()) {
            try {
                handleStrategyTriggerEvent(str, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "handleTriggerEvent", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    private synchronized void handleStrategyTriggerEvent(String str, JSONObject jSONObject) {
        if (this.mHandler == 0) {
            return;
        }
        if (str != null && !str.isEmpty()) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            nativeHandleTriggerEvent(this.mHandler, str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    public void handleStartUpResolutionRequest(boolean z, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        try {
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
            }
            JSONObject jSONObject2 = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            jSONObject2.put("sync_event", z);
            handleTriggerEvent("start_up_resolution_request", jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "handleStartUpResolutionRequest", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public LSSStrategyController(VideoLiveManager videoLiveManager, JSONArray jSONArray, boolean z, long j) throws JSONException {
        String strOptString;
        super(videoLiveManager);
        this.kStrategyNameMap = new HashMap<Integer, String>() { // from class: com.ss.videoarch.liveplayer.lss.LSSStrategyController.1
            {
                put(23, "live_stream_strategy_abr_predict_bitrate");
            }
        };
        this.mReportStatisticsInfoEnabled = z;
        this.mPlayStatisticsHandlingInterval = j;
        JSONObject jSONObject = new JSONObject();
        if (jSONArray != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("Name")) != null) {
                        jSONObject2.put(strOptString, jSONObjectOptJSONObject);
                    }
                }
                jSONObject.put("StrategyList", jSONObject2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.lss.LSSStrategyController", "<i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        long jNativeCreateHandler = nativeCreateHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        this.mHandler = jNativeCreateHandler;
        nativeStart(jNativeCreateHandler);
    }
}
