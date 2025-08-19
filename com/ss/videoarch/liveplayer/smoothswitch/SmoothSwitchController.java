package com.ss.videoarch.liveplayer.smoothswitch;

import X.C434770GuW;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SmoothSwitchController extends C434770GuW {
    public long mHandler;
    public boolean mReportStatisticsInfoEnabled;
    public int mSessionInitialBitrate;

    public interface SwitchFailedHandler {
        void with(String str, int i);
    }

    public interface SwitchFinished {
        void with(String str, String str2);
    }

    public interface SwitchPerforming {
        void apply(long j, int i, String str, String str2);
    }

    public interface SwitchSucceededHandler {
        void with(String str);
    }

    private native long nativeCreateHandler();

    private native int nativeGetCurrentBitrate(long j);

    private native long nativeGetLatestFinishedSwitchFinishedTimestamp(long j);

    private native String nativeGetStringifiedStatisticsInfo(long j);

    private native int nativeGetTargetBitrate(long j);

    private native void nativeHandleSwitchPerformed(long j, String str, SwitchFinished switchFinished, SwitchSucceededHandler switchSucceededHandler, SwitchFailedHandler switchFailedHandler);

    private native void nativePerformSwitch(long j, int i, int i2, String str, int i3, String str2, String str3, boolean z, SwitchPerforming switchPerforming);

    private native void nativeRelease(long j);

    private native void nativeRemoveAllSwitches(long j);

    public synchronized void release() {
        nativeRelease(this.mHandler);
        this.mHandler = 0L;
    }

    public synchronized int getCurrentBitrate() {
        long j = this.mHandler;
        if (j == 0) {
            return this.mSessionInitialBitrate;
        }
        int iNativeGetCurrentBitrate = nativeGetCurrentBitrate(j);
        if (iNativeGetCurrentBitrate <= 0) {
            return this.mSessionInitialBitrate;
        }
        return iNativeGetCurrentBitrate;
    }

    public synchronized long getLatestFinishedSwitchFinishedTimestamp() {
        long j = this.mHandler;
        if (j == 0) {
            return -1L;
        }
        return nativeGetLatestFinishedSwitchFinishedTimestamp(j);
    }

    public synchronized int getTargetBitrate() {
        long j = this.mHandler;
        if (j == 0) {
            return -1;
        }
        return nativeGetTargetBitrate(j);
    }

    public void removeAllSwitches() {
        synchronized (this) {
            long j = this.mHandler;
            if (j != 0) {
                nativeRemoveAllSwitches(j);
            }
        }
        VideoLiveManager videoLiveManager = videoLiveManager();
        if (videoLiveManager != null) {
            videoLiveManager.setLongOption(210, 0L);
        }
    }

    public void initSession(int i) {
        this.mSessionInitialBitrate = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleSwitchPerformedIfNeeded$2(String str) {
        try {
            performVideoLiveManagerMethod("handleCurrentTemplateDidChange", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.smo.smo1", "lam1swper10ifnee4", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void handleSwitchPerformedIfNeeded(String str) {
        if (str != null && !str.isEmpty()) {
            SwitchFinished switchFinished = new SwitchFinished() { // from class: X.0Gu1
                @Override // com.ss.videoarch.liveplayer.smoothswitch.SmoothSwitchController.SwitchFinished
                public final void with(String str2, String str3) {
                    this.LIZ.lambda$handleSwitchPerformedIfNeeded$1(str2, str3);
                }
            };
            SwitchSucceededHandler switchSucceededHandler = new SwitchSucceededHandler() { // from class: X.0Gu2
                @Override // com.ss.videoarch.liveplayer.smoothswitch.SmoothSwitchController.SwitchSucceededHandler
                public final void with(String str2) {
                    this.LIZ.lambda$handleSwitchPerformedIfNeeded$2(str2);
                }
            };
            SwitchFailedHandler switchFailedHandler = new SwitchFailedHandler() { // from class: X.0Gu3
                @Override // com.ss.videoarch.liveplayer.smoothswitch.SmoothSwitchController.SwitchFailedHandler
                public final void with(String str2, int i) {
                    this.LIZ.lambda$handleSwitchPerformedIfNeeded$3(str2, i);
                }
            };
            synchronized (this) {
                long j = this.mHandler;
                if (j == 0) {
                    return;
                }
                nativeHandleSwitchPerformed(j, str, switchFinished, switchSucceededHandler, switchFailedHandler);
            }
        }
    }

    public synchronized void handlePlayStop(JSONObject jSONObject) {
        long j = this.mHandler;
        if (j == 0) {
            return;
        }
        String strNativeGetStringifiedStatisticsInfo = nativeGetStringifiedStatisticsInfo(j);
        if (strNativeGetStringifiedStatisticsInfo != null && this.mReportStatisticsInfoEnabled) {
            try {
                JSONObject jSONObject2 = new JSONObject(strNativeGetStringifiedStatisticsInfo);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.get(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.smo.smo1", "hplsto", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public SmoothSwitchController(VideoLiveManager videoLiveManager, boolean z) {
        super(videoLiveManager);
        this.mSessionInitialBitrate = -1;
        this.mHandler = nativeCreateHandler();
        this.mReportStatisticsInfoEnabled = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleSwitchPerformedIfNeeded$1(String str, String str2) {
        try {
            performVideoLiveManagerMethod("handleSmoothSwitchPerformed", str, new JSONObject(str2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.smo.smo1", "lam1swper10ifnee5", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleSwitchPerformedIfNeeded$3(String str, int i) {
        try {
            performVideoLiveManagerMethod("handleSmoothSwitchFailed", str, Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.smo.smo1", "lam1swper10ifnee3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public int performSwitch(int i, int i2, final String str, int i3, String str2, final String str3, boolean z) {
        final AtomicInteger atomicInteger = new AtomicInteger(-1);
        SwitchPerforming switchPerforming = new SwitchPerforming() { // from class: X.0Gtv
            @Override // com.ss.videoarch.liveplayer.smoothswitch.SmoothSwitchController.SwitchPerforming
            public final void apply(long j, int i4, String str4, String str5) {
                this.LIZ.lambda$performSwitch$0(str, str3, atomicInteger, j, i4, str4, str5);
            }
        };
        synchronized (this) {
            long j = this.mHandler;
            if (j == 0) {
                return atomicInteger.get();
            }
            nativePerformSwitch(j, i, i2, str, i3, str2, str3, z, switchPerforming);
            return atomicInteger.get();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performSwitch$0(String str, String str2, AtomicInteger atomicInteger, long j, int i, String str3, String str4) {
        VideoLiveManager videoLiveManager = videoLiveManager();
        videoLiveManager.setLongOption(210, (i << 32) | j);
        videoLiveManager.setStringOption(209, str4);
        String str5 = String.format("seq=%d", Long.valueOf(j));
        String str6 = String.format("abr=%s", str);
        for (String str7 : str2.split("&")) {
            if (str7.length() > 4 && str7.startsWith("abr=")) {
                str6 = str7;
            }
        }
        videoLiveManager.setStringOption(216, String.format("%s&%s", str6, str5));
        atomicInteger.set((int) j);
    }
}
