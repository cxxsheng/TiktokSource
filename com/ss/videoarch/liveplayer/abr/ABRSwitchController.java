package com.ss.videoarch.liveplayer.abr;

import X.C434770GuW;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ABRSwitchController extends C434770GuW {
    public long mHandler;
    public boolean mReportStatisticsInfoEnabled;

    public interface PermissionRequest {
        int apply(String str);
    }

    public interface RequestRejected {
        void with(int i, String str);
    }

    public interface SwitchPerforming {
        int apply(String str);
    }

    private native long nativeCreateHandler();

    private native String nativeDecisionInfoWithIdentifier(long j, int i);

    private native String nativeGetStringifiedStatisticsInfo(long j, boolean z);

    private native void nativeHandleABRStrategyDecision(long j, String str, PermissionRequest permissionRequest, RequestRejected requestRejected, SwitchPerforming switchPerforming);

    private native void nativeRelease(long j);

    public synchronized void release() {
        nativeRelease(this.mHandler);
        this.mHandler = 0L;
    }

    public synchronized JSONObject getDecisionInfo(int i) {
        long j = this.mHandler;
        JSONObject jSONObject = null;
        if (j == 0) {
            return null;
        }
        String strNativeDecisionInfoWithIdentifier = nativeDecisionInfoWithIdentifier(j, i);
        if (strNativeDecisionInfoWithIdentifier != null && !strNativeDecisionInfoWithIdentifier.isEmpty()) {
            try {
                jSONObject = new JSONObject(strNativeDecisionInfoWithIdentifier);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.abr.abr1", "gdec11i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public void handleABRStrategyDecision(final JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.optInt("target_bitrate", -1) <= 0) {
            return;
        }
        final String strOptString = jSONObject.optString("source_resolution");
        final String strOptString2 = jSONObject.optString("target_resolution");
        PermissionRequest permissionRequest = new PermissionRequest() { // from class: X.0Gtw
            @Override // com.ss.videoarch.liveplayer.abr.ABRSwitchController.PermissionRequest
            public final int apply(String str) {
                return this.LIZ.lambda$handleABRStrategyDecision$0(strOptString, strOptString2, jSONObject, str);
            }
        };
        RequestRejected requestRejected = new RequestRejected() { // from class: X.0Gtx
            @Override // com.ss.videoarch.liveplayer.abr.ABRSwitchController.RequestRejected
            public final void with(int i, String str) {
                this.LIZ.lambda$handleABRStrategyDecision$1(jSONObject, i, str);
            }
        };
        SwitchPerforming switchPerforming = new SwitchPerforming() { // from class: X.0Gty
            @Override // com.ss.videoarch.liveplayer.abr.ABRSwitchController.SwitchPerforming
            public final int apply(String str) {
                return this.LIZ.lambda$handleABRStrategyDecision$2(jSONObject, str);
            }
        };
        synchronized (this) {
            long j = this.mHandler;
            if (j == 0) {
                return;
            }
            nativeHandleABRStrategyDecision(j, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), permissionRequest, requestRejected, switchPerforming);
        }
    }

    public synchronized void handlePlayStop(JSONObject jSONObject) {
        long j = this.mHandler;
        if (j == 0) {
            return;
        }
        String strNativeGetStringifiedStatisticsInfo = nativeGetStringifiedStatisticsInfo(j, this.mReportStatisticsInfoEnabled);
        if (strNativeGetStringifiedStatisticsInfo != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(strNativeGetStringifiedStatisticsInfo);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.get(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.abr.abr1", "hplsto", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public ABRSwitchController(VideoLiveManager videoLiveManager, boolean z) {
        super(videoLiveManager);
        this.mHandler = nativeCreateHandler();
        this.mReportStatisticsInfoEnabled = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$handleABRStrategyDecision$2(JSONObject jSONObject, String str) {
        int iIntValue = -1;
        try {
            Object objPerformVideoLiveManagerMethod = performVideoLiveManagerMethod("handleABRSwitchPerforming", jSONObject);
            if (objPerformVideoLiveManagerMethod != null) {
                iIntValue = ((Integer) objPerformVideoLiveManagerMethod).intValue();
                return iIntValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.abr.abr1", "lam1abrstr3dec14", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return iIntValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleABRStrategyDecision$1(JSONObject jSONObject, int i, String str) {
        try {
            performVideoLiveManagerMethod("handleABRSwitchRequestRejected", Integer.valueOf(i), jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.abr.abr1", "lam1abrstr3dec12", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$handleABRStrategyDecision$0(String str, String str2, JSONObject jSONObject, String str3) {
        int iIntValue = 0;
        try {
            Object objPerformVideoLiveManagerMethod = performVideoLiveManagerMethod("handleABRSwitchPermissionRequest", str, str2, jSONObject);
            if (objPerformVideoLiveManagerMethod != null) {
                iIntValue = ((Integer) objPerformVideoLiveManagerMethod).intValue();
                return iIntValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.abr.abr1", "lam1abrstr3dec15", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return iIntValue;
    }
}
