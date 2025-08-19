package com.ss.avframework.livestreamv2.log;

import O.O;
import android.media.MediaCodecInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.codec.MediaCodecUtils;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.SITICalculator;
import com.ss.avframework.engine.VideoFrameStatistics;
import com.ss.avframework.livestreamv2.IPreMixControl;
import com.ss.avframework.livestreamv2.LiveStream;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.LiveStreamReport;
import com.ss.avframework.livestreamv2.TransportSendStallStatics;
import com.ss.avframework.livestreamv2.control.IVideoCapturerControl;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.FilterManager;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.utils.NumberUtils;
import com.ss.avframework.opengl.VideoColorRange;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.JsonUtils;
import com.ss.avframework.utils.Monitor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.TimeUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LiveStreamLogService implements Handler.Callback {
    public int mAudioBitrate;
    public final TransportSendStallStatics mConnectEndStatistic;
    public int mDefaultVideoBitrate;
    public boolean mEnableMotionSense;
    public boolean mEnableReportMotionSense;
    public boolean mEnableReportSiti;
    public boolean mEnableReportTdiLite;
    public boolean mEnableTdiLite;
    public long mFirstRenderTime;
    public int mFpsAdjustTimes;
    public long mInCapFps0Count;
    public long mInterval;
    public long mLastBitRate;
    public final LiveCore mLiveCore;
    public final LiveStream mLiveStream;
    public final int mLogFieldMask;
    public final Handler mLogUploadThreadHandler;
    public final ILogUploader mLogUploader;
    public int mLongerPackageDelayTimes;
    public int mMaxVideoBitrate;
    public int mMinVideoBitrate;
    public final boolean mNeedReportVideoMixerInfo;
    public long mPreFpsNon0EncFps0Count;
    public int mPublishStatus;
    public long mPushStartTime;
    public long mPushStreamCount;
    public int mPushStreamFlag;
    public int mPushStreamResultReportSecond;
    public final TransportSendStallStatics mPushStreamStatistic;
    public int mRateAdjustTimes;
    public int mRateAdjustUpTimes;
    public volatile int mRcFpsDetectFrequency;
    public int mReconnectTimes;
    public long mSendFirstVideoFrameTime;
    public long mStartTime;
    public boolean mStarted;
    public final LiveStreamReport mStaticsReport;
    public int mTextureFrameCallbackCount;
    public int mVideoHeight;
    public boolean mVideoMixDirectDisplay;
    public int mVideoWidth;
    public Handler mWorkThreadHandler;
    public String mRemoteIP = "";
    public final StringBuffer mTransportStats = new StringBuffer();
    public final StringBuffer mPushStreamStallStats = new StringBuffer();
    public final StringBuffer mPushAvoCacheInfo = new StringBuffer();
    public long mCCResult = -1;
    public long mRtmpConnectingTime = 0;
    public long mRtmpReConnectingTime = 0;
    public int mLastErrorCode = CameraPositionSearchWaitTime.DEFAULT;
    public int mErrorCount = 0;
    public int mEnableReportSenStallLog = 0;
    public long mPreBwe = 0;
    public long mPreRTT = 0;
    public double mPreLossRate = 0.0d;
    public int mNetworkQuality = -1;
    public double mRealVideoFrameRate = -1.0d;
    public final Runnable mPushStreamResultTimer = new Runnable() { // from class: X.0Ob1
        @Override // java.lang.Runnable
        public final void run() {
            this.a.pushStreamTimerWork();
        }
    };
    public int mPushStreamResultErrorCode = -1;
    public int mIsStopPushStreamManually = 0;
    public long mPushStreamResultStartTime = -1;
    public String mBusinessId = "live";
    public int mScene = -1;
    public int mIsRedirect = 0;
    public boolean mReportPublishInfo = false;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_avframework_livestreamv2_log_LiveStreamLogService_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public int getReconnectTime() {
        return this.mReconnectTimes;
    }

    public int getStatus() {
        return this.mPublishStatus;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addTextureFrameAvailable$0() {
        this.mTextureFrameCallbackCount++;
    }

    public long getPushDuration() {
        return System.currentTimeMillis() - this.mPushStartTime;
    }

    public void onRTMPConnecting() {
        this.mRtmpConnectingTime = System.currentTimeMillis();
    }

    public void onReconnect() {
        this.mReconnectTimes++;
    }

    public void removePushStreamResultTimer() {
        QmiHandler.removeCallbacks2(this.mWorkThreadHandler, this.mPushStreamResultTimer);
    }

    public void resetPushStreamResultVariable() {
        this.mPushStreamResultErrorCode = -1;
        this.mIsStopPushStreamManually = 0;
    }

    public void resetPushStreamResultVariableByServiceMix() {
        this.mPushStreamResultErrorCode = CameraPositionSearchWaitTime.DEFAULT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushStreamTimerWork() {
        reportPushStreamResult();
        resetPushStreamResultVariable();
        LiveStream liveStream = this.mLiveStream;
        if (liveStream != null) {
            liveStream.setPushStreamStart(true);
        }
    }

    public JSONObject getRateControlStatus() {
        LiveStream liveStream = this.mLiveStream;
        if (liveStream != null) {
            return liveStream.getRateControlStatus();
        }
        return null;
    }

    public void onReportFirstRender() {
        if (this.mFirstRenderTime == 0) {
            this.mFirstRenderTime = TimeUtils.currentTimeMs();
        }
    }

    public void onReportSendFirstVideoFrame() {
        if (this.mSendFirstVideoFrameTime == 0) {
            this.mSendFirstVideoFrameTime = TimeUtils.currentTimeMs();
        }
    }

    private void rateControlDetectFps() {
        if (this.mRcFpsDetectFrequency > 0) {
            this.mLiveStream.rateControlFpsDetect();
            this.mLogUploadThreadHandler.sendEmptyMessageDelayed(103, this.mRcFpsDetectFrequency * 1000);
        }
    }

    private void reportVideoMixerInfo() {
        ILayerControl layerControl;
        if (this.mReportPublishInfo) {
            LiveStream liveStream = this.mLiveStream;
            if (liveStream != null) {
                liveStream.reportInputVideoStreamLayersInfo();
            }
        } else {
            LiveCore liveCore = this.mLiveCore;
            if (liveCore != null && (layerControl = liveCore.getLayerControl()) != null) {
                layerControl.reportLayerControlLayersInfo();
            }
        }
        this.mReportPublishInfo = !this.mReportPublishInfo;
    }

    public void addTextureFrameAvailable() {
        Handler handler = this.mLogUploadThreadHandler;
        if (handler == null || !handler.post(new Runnable() { // from class: X.0Ob2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$addTextureFrameAvailable$0();
            }
        })) {
            this.mTextureFrameCallbackCount++;
        }
    }

    public void reportPushStreamResultLater() {
        this.mPushStreamResultStartTime = System.currentTimeMillis();
        this.mWorkThreadHandler.postDelayed(this.mPushStreamResultTimer, this.mPushStreamResultReportSecond * 1000);
    }

    public void reset() {
        this.mLastBitRate = 0L;
        this.mRateAdjustTimes = 0;
        this.mRateAdjustUpTimes = 0;
        this.mFpsAdjustTimes = 0;
        this.mLongerPackageDelayTimes = 0;
        this.mReconnectTimes = 0;
        this.mRtmpConnectingTime = 0L;
        this.mRtmpReConnectingTime = 0L;
        this.mLastErrorCode = CameraPositionSearchWaitTime.DEFAULT;
        this.mErrorCount = 0;
        this.mEnableReportSenStallLog = 0;
    }

    public void stopPeriodReport() {
        QmiHandler.removeMessages2(this.mLogUploadThreadHandler, 101);
        QmiHandler.removeMessages2(this.mLogUploadThreadHandler, 103);
        this.mStarted = false;
    }

    private String getAudioProfile() {
        LiveStreamBuilder liveStreamBuilder;
        LiveStream liveStream = this.mLiveStream;
        if (liveStream != null) {
            liveStreamBuilder = liveStream.getLiveStreamBuilder();
        } else {
            liveStreamBuilder = null;
        }
        if (liveStreamBuilder == null) {
            return "";
        }
        String[] strArr = {"", "LC", "HE", "HEv2"};
        int audioProfile = liveStreamBuilder.getAudioProfile();
        if (audioProfile < 0 || audioProfile > 3) {
            return "";
        }
        return strArr[audioProfile];
    }

    private void report() {
        LiveStreamReport liveStreamReport;
        LiveCore liveCore = this.mLiveCore;
        if (liveCore != null && this.mLogUploader != null && (liveStreamReport = this.mStaticsReport) != null && this.mStarted) {
            try {
                liveCore.getLiveStreamInfo(liveStreamReport);
                JSONObject jSONObjectCreateLog = createLog(this.mStaticsReport);
                if (jSONObjectCreateLog != null) {
                    this.mLogUploader.uploadLog(jSONObjectCreateLog);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.liv17", "r", "org/json/JSONException", ProfileManager.VERSION);
            }
            this.mLogUploadThreadHandler.sendEmptyMessageDelayed(101, this.mInterval);
        }
    }

    public void release() {
        try {
            QmiHandler.removeMessages2(this.mLogUploadThreadHandler, 101);
            QmiHandler.removeMessages2(this.mLogUploadThreadHandler, 102);
            QmiHandler.removeMessages2(this.mLogUploadThreadHandler, 103);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.log.liv17", "rel", "java/lang/Throwable", ProfileManager.VERSION);
        }
        reset();
    }

    public void startPeriodReport() {
        QmiHandler.removeMessages2(this.mLogUploadThreadHandler, 101);
        QmiHandler.removeMessages2(this.mLogUploadThreadHandler, 103);
        this.mStarted = true;
        if (this.mStartTime == 0) {
            this.mStartTime = TimeUtils.currentTimeMs();
        }
        this.mLogUploadThreadHandler.sendEmptyMessageDelayed(101, this.mInterval);
        if (this.mRcFpsDetectFrequency > 0) {
            this.mLogUploadThreadHandler.sendEmptyMessageDelayed(103, this.mRcFpsDetectFrequency * 1000);
        }
    }

    public enum LongField {
        message,
        adm,
        avo_cache_info,
        transport_layer_status,
        video_filter,
        url,
        video_frame_elapse,
        camera,
        rms,
        adm_status,
        adm_pts_info,
        transport_send_stall,
        push_stream_stall_status,
        roi;

        public static void PrintAllFieldMask() {
            String str;
            LongField[] longFieldArrValues = values();
            int length = longFieldArrValues.length;
            String strRelease = "All LongField's mask: ";
            boolean z = true;
            int i = 0;
            while (i < length) {
                LongField longField = longFieldArrValues[i];
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                if (z) {
                    str = "";
                } else {
                    str = ", ";
                }
                sb.append(str);
                sb.append(longField.name());
                sb.append(": ");
                sb.append(1 << longField.ordinal());
                strRelease = StringBuilderCache.release(sb);
                i++;
                z = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", all: ");
            sb2.append((1 << (longFieldArrValues[longFieldArrValues.length - 1].ordinal() + 1)) - 1);
            sb2.append(".");
            AVLog.ioi(LongField.class.getSimpleName(), StringBuilderCache.release(sb2));
        }

        public static void PrintAllMaskedField(int i) {
            String str;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mask: ");
            sb.append(i);
            sb.append(". These fields are in the mask: ");
            String strRelease = StringBuilderCache.release(sb);
            String strRelease2 = "These fields escaped the mask: ";
            boolean z = false;
            boolean z2 = false;
            for (LongField longField : values()) {
                String str2 = ", ";
                if (CheckMask(i, longField)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    if (!z) {
                        str2 = "";
                    }
                    sb2.append(str2);
                    sb2.append(longField.name());
                    strRelease = StringBuilderCache.release(sb2);
                    z = true;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    if (!z2) {
                        str2 = "";
                    }
                    sb3.append(str2);
                    sb3.append(longField.name());
                    strRelease2 = StringBuilderCache.release(sb3);
                    z2 = true;
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            String str3 = ".";
            if (z) {
                str = ".";
            } else {
                str = "none.";
            }
            sb4.append(str);
            String strRelease3 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease2);
            if (!z2) {
                str3 = "none.";
            }
            sb5.append(str3);
            String strRelease4 = StringBuilderCache.release(sb5);
            String simpleName = LongField.class.getSimpleName();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease3);
            sb6.append(" ");
            sb6.append(strRelease4);
            AVLog.ioi(simpleName, StringBuilderCache.release(sb6));
        }

        public static boolean CheckMask(int i, LongField longField) {
            if ((i & (1 << longField.ordinal())) != 0) {
                return true;
            }
            return false;
        }
    }

    public void reportPushStreamResult() {
        boolean z;
        long jNanoTime = TimeUtils.nanoTime() / 1000000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = true;
        if (this.mLiveStream != null && this.mPublishStatus == 2) {
            z = true;
        } else {
            z = false;
        }
        int i = this.mPushStreamResultErrorCode;
        if (i != 200 && !z) {
            z2 = false;
        }
        int i2 = this.mIsStopPushStreamManually;
        JSONObject jSONObjectCreateCommonLog = createCommonLog(jCurrentTimeMillis);
        if (jSONObjectCreateCommonLog != null) {
            try {
                new JSONObject().put("clockMs", jNanoTime);
                JSONObject jSONObjectPut = jSONObjectCreateCommonLog.put("event_key", "push_stream_result").put("success", z2);
                if (z) {
                    i = CameraPositionSearchWaitTime.DEFAULT;
                }
                jSONObjectPut.put("error_code", i).put("is_cancelled_manually", i2).put("is_server_mix_started", z).put("upload_interval_mill_second", jCurrentTimeMillis - this.mPushStreamResultStartTime).put("report_time_mill_second", this.mPushStreamResultReportSecond * 1000);
                ILogUploader iLogUploader = this.mLogUploader;
                if (iLogUploader != null) {
                    iLogUploader.uploadLog(jSONObjectCreateCommonLog);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.liv17", "rpusstr1res", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public void onBusinessIdChanged(String str) {
        this.mBusinessId = str;
    }

    public void onReportCCResult(long j) {
        this.mCCResult = j;
    }

    public void onSceneChanged(int i) {
        this.mScene = i;
    }

    public void setLogInterval(long j) {
        this.mInterval = j;
    }

    public void setRedirectStatus(int i) {
        this.mIsRedirect = i;
    }

    public void setReportStallLog(int i) {
        this.mEnableReportSenStallLog = i;
    }

    public void setStatus(int i) {
        this.mPublishStatus = i;
    }

    public void setStopPushStreamManually(int i) {
        this.mIsStopPushStreamManually = i;
    }

    public void setVideoMixDirectDisplay(boolean z) {
        this.mVideoMixDirectDisplay = z;
    }

    public static class LiveStreamLogFilter implements AVLog.ILogFilterInternal {
        public WeakReference<LiveStreamLogService> mLogService;

        public LiveStreamLogFilter(LiveStreamLogService liveStreamLogService) {
            setLogService(liveStreamLogService);
        }

        public void setLogService(LiveStreamLogService liveStreamLogService) {
            this.mLogService = new WeakReference<>(liveStreamLogService);
        }

        @Override // com.ss.avframework.utils.AVLog.ILogFilterInternal
        public void print(String str, String str2, String str3) {
            LiveStreamLogService liveStreamLogService = this.mLogService.get();
            if (liveStreamLogService != null) {
                liveStreamLogService.uploadAPILog(str, str2, str3);
            }
        }

        @Override // com.ss.avframework.utils.AVLog.ILogFilter
        public void print(int i, String str, String str2, Throwable th) {
            if (th != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(" Cause:");
                sb.append(Log.getStackTraceString(th));
                str2 = StringBuilderCache.release(sb);
            }
            LiveStreamLogService liveStreamLogService = this.mLogService.get();
            if (liveStreamLogService != null) {
                liveStreamLogService.uploadSDKLog(i, str, str2);
            }
        }

        @Override // com.ss.avframework.utils.AVLog.ILogFilter
        public void printJson(int i, String str, String str2, String str3, Throwable th) {
            if (th != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str3);
                sb.append(" Cause:");
                sb.append(Log.getStackTraceString(th));
                str3 = StringBuilderCache.release(sb);
            }
            LiveStreamLogService liveStreamLogService = this.mLogService.get();
            if (liveStreamLogService != null) {
                liveStreamLogService.uploadSDKLogEventJson(i, str, str2, str3);
            }
        }

        @Override // com.ss.avframework.utils.AVLog.ILogFilter
        public void print(int i, String str, String str2, String str3, Throwable th) {
            if (th != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str3);
                sb.append(" Cause:");
                sb.append(Log.getStackTraceString(th));
                str3 = StringBuilderCache.release(sb);
            }
            LiveStreamLogService liveStreamLogService = this.mLogService.get();
            if (liveStreamLogService != null) {
                liveStreamLogService.uploadSDKLogEvent(i, str, str2, str3);
            }
        }
    }

    public void setPushStreamFlag(int i) {
        this.mPushStreamFlag = i | this.mPushStreamFlag;
    }

    public void onKCPMessage(String str) {
        StringBuffer stringBuffer = this.mTransportStats;
        stringBuffer.append(str);
        stringBuffer.append("\n");
    }

    public void onOtherMessage(String str) {
        StringBuffer stringBuffer = this.mTransportStats;
        stringBuffer.append(str);
        stringBuffer.append("\n");
    }

    public void onRTMPConnecting(String str) {
        this.mRtmpConnectingTime = System.currentTimeMillis();
        this.mRemoteIP = str;
    }

    public void onRTMPMessage(String str) {
        StringBuffer stringBuffer = this.mTransportStats;
        stringBuffer.append(str);
        stringBuffer.append("\n");
    }

    public void uploadCustomizeLog(final JSONObject jSONObject) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.16
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        JsonUtils.mergeJson(jSONObjectCreateCommonLog, jSONObject);
                        LiveStreamLogService.this.mLogUploader.uploadLog(jSONObjectCreateCommonLog);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$16", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }

    public boolean com_ss_avframework_livestreamv2_log_LiveStreamLogService_fork_by_async_handleMessage(Message message) {
        int i = message.what;
        if (101 == i) {
            report();
            if (this.mNeedReportVideoMixerInfo) {
                reportVideoMixerInfo();
                return true;
            }
            return true;
        }
        if (103 != i) {
            return true;
        }
        rateControlDetectFps();
        return true;
    }

    public void onLWReconnectStart(final int i) {
        final long jNanoTime = TimeUtils.nanoTime() / 1000000;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("clockMs", jNanoTime);
                        jSONObject.put("error_code", i);
                        jSONObjectCreateCommonLog.put("event_key", "lw_reconnect_start").put("message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).put("error_code", i);
                        ILogUploader iLogUploader = LiveStreamLogService.this.mLogUploader;
                        if (iLogUploader != null) {
                            iLogUploader.uploadLog(jSONObjectCreateCommonLog);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$3", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    public void onSendPktSlow(final int i) {
        this.mLongerPackageDelayTimes++;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.17
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        jSONObjectCreateCommonLog.put("event_key", "send_package_slow").put("send_package_duration", i);
                        LiveStreamLogService.this.mLogUploader.uploadLog(jSONObjectCreateCommonLog);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$17", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }

    public void onSessionInterrupt(final boolean z) {
        final long jNanoTime = TimeUtils.nanoTime() / 1000000;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("clockMs", jNanoTime);
                        jSONObject.put("interrupt", z);
                        jSONObjectCreateCommonLog.put("event_key", "session_interrupt").put("message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        ILogUploader iLogUploader = LiveStreamLogService.this.mLogUploader;
                        if (iLogUploader != null) {
                            iLogUploader.uploadLog(jSONObjectCreateCommonLog);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$2", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    public void onRTMPConnectResult(final int i) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LiveStream liveStream = this.mLiveStream;
        if (liveStream != null) {
            LiveStreamEventTracker liveStreamEventTracker = liveStream.getLiveStreamEventTracker();
            final LiveStreamConnectResultEventSource connectResultEventSource = liveStreamEventTracker.getConnectResultEventSource();
            final LiveStreamConnectResultEventResult connectResultEventResult = liveStreamEventTracker.getConnectResultEventResult();
            if (connectResultEventSource != null && connectResultEventResult != null) {
                this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                        if (jSONObjectCreateCommonLog != null) {
                            try {
                                jSONObjectCreateCommonLog.put("event_key", "connect_result").put("scene_code", connectResultEventSource.mScene).put("connect_success", connectResultEventResult.mConnectSuccess).put("has_first_connected", i).put("retry_cnt", connectResultEventResult.mRetryCount).put("stream_retry_cnt", connectResultEventResult.mStreamRetryCount).put("rtmp_code1", connectResultEventSource.mRtmpCode1).put("rtmp_code2", connectResultEventSource.mRtmpCode2).put("rtmp_code3", connectResultEventSource.mRtmpCode3).put("rtmp_msg", connectResultEventSource.mRtmpMsg);
                                LiveStreamLogService.this.mLogUploader.uploadLog(jSONObjectCreateCommonLog);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$9", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void appendNetInfo(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        LiveStream liveStream = this.mLiveStream;
        if (liveStream == null) {
            return;
        }
        if (liveStream.isRtmPush()) {
            long int64Value = this.mLiveStream.getInt64Value(5);
            this.mPreBwe = (int) (4294967295L & int64Value);
            int i = (int) ((281470681743360L & int64Value) >> 32);
            this.mPreRTT = i;
            this.mPreLossRate = ((int64Value & (-281474976710656L)) >> 48) / 10000.0d;
            jSONObject2 = i;
        } else {
            long int64Value2 = this.mLiveStream.getInt64Value(2999);
            long int64Value3 = this.mLiveStream.getInt64Value(2001);
            long int64Value4 = this.mLiveStream.getInt64Value(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            long int64Value5 = this.mLiveStream.getInt64Value(2002);
            jSONObject2 = int64Value3;
            if (int64Value2 > 0) {
                long j = int64Value3 / int64Value2;
                this.mPreRTT = j;
                this.mPreBwe = int64Value4 / int64Value2;
                this.mPreLossRate = int64Value5 / (int64Value2 * 100);
                this.mLiveStream.clearNetInfo();
                jSONObject2 = j;
            }
        }
        long int64Value6 = this.mLiveStream.getInt64Value(3003);
        if (TextUtils.isEmpty(this.mRemoteIP)) {
            String stringValue = this.mLiveStream.getStringValue(21);
            if (!TextUtils.isEmpty(stringValue)) {
                this.mRemoteIP = stringValue;
            }
        }
        try {
            jSONObject2 = jSONObject;
            jSONObject2.put("rtt", this.mPreRTT).put("bwe", this.mPreBwe).put("loss_rate", this.mPreLossRate);
            jSONObject2.put("nqe_bwe", int64Value6);
            jSONObject3 = jSONObject2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.liv17", "apnet1i", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject3 = jSONObject2;
        }
        LiveStreamBuilder liveStreamBuilder = this.mLiveStream.getLiveStreamBuilder();
        if (liveStreamBuilder != null && liveStreamBuilder.getPushBase().networkDetectParam != null) {
            try {
                String networkDetectReport = this.mLiveStream.getNetworkDetectReport();
                if (!networkDetectReport.isEmpty()) {
                    jSONObject3.put("trace_route", networkDetectReport);
                }
                this.mLiveStream.updateDetectNetworkQuality(this.mNetworkQuality);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.av.liv2.log.liv17", "apnet1i", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    private String appendNodeOptimizedInfo(JSONObject jSONObject) throws JSONException {
        boolean zLIZIZ;
        boolean zLJFF;
        boolean zLIZ;
        String evaluatorSymbol;
        String requestId;
        Long lValueOf;
        HashMap<String, List<String>> preparedList = this.mLiveStream.getPreparedList();
        boolean zIsDnsOptHit = false;
        if (this.mLiveStream.getLiveStreamBuilder() != null && this.mLiveStream.getLiveStreamBuilder().getNodeOptParams() != null) {
            zLIZIZ = this.mLiveStream.getLiveStreamBuilder().getNodeOptParams().LIZIZ();
            zLJFF = this.mLiveStream.getLiveStreamBuilder().getNodeOptParams().LJFF();
            zLIZ = this.mLiveStream.getLiveStreamBuilder().getNodeOptParams().LIZ();
        } else {
            zLIZIZ = false;
            zLJFF = false;
            zLIZ = false;
        }
        if (this.mLiveStream.isDnsOptOpen()) {
            zIsDnsOptHit = this.mLiveStream.isDnsOptHit();
            evaluatorSymbol = this.mLiveStream.getEvaluatorSymbol();
            requestId = this.mLiveStream.getRequestId();
        } else {
            evaluatorSymbol = "";
            requestId = "";
        }
        JSONObject strategynodeOptimizerInfos = this.mLiveStream.getStrategynodeOptimizerInfos();
        long waitStrategyCallbackMs = this.mLiveStream.getWaitStrategyCallbackMs();
        try {
            JSONObject jSONObjectPut = new JSONObject().put("hit_node_optimize", zIsDnsOptHit).put("evaluator_symbol", evaluatorSymbol).put("enable_node_probe_poll", zLIZIZ).put("node_probe_ips", preparedList).put("enable_strategy_node_opt", zLJFF).put("request_id", requestId).put("strategy_node_optimizer_infos", strategynodeOptimizerInfos).put("enable_wait_strategy_callback", zLIZ);
            if (zLIZ) {
                lValueOf = Long.valueOf(waitStrategyCallbackMs);
            } else {
                lValueOf = null;
            }
            jSONObject.put("node_optimize_info", jSONObjectPut.put("wait_strategy_callback_ms", lValueOf));
            return evaluatorSymbol;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.liv17", "apnodopt8i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return evaluatorSymbol;
        }
    }

    public void appendAVCodecProfileToLog(JSONObject jSONObject) throws JSONException {
        LiveStreamBuilder liveStreamBuilder;
        LiveStream liveStream = this.mLiveStream;
        if (liveStream != null && (liveStreamBuilder = liveStream.getLiveStreamBuilder()) != null) {
            String[] strArr = {"", "h264", "bytevc1"};
            String[] strArr2 = {"", "base", "main", "high", "main", "main10"};
            String[] strArr3 = {"", "LC", "HE", "HEv2"};
            String[] strArr4 = {"", "", "", ""};
            int i = 1;
            strArr4[1] = "aacFdk";
            strArr4[2] = "aacMediaCodec";
            strArr4[3] = "aacFFmpeg";
            try {
                JSONObject jSONObjectPut = jSONObject.put("audio_codec", strArr4[liveStreamBuilder.getAudioEncoder()]).put("audio_profile", strArr3[liveStreamBuilder.getAudioProfile()]).put("video_codec", strArr[liveStreamBuilder.getVideoEncoder()]).put("video_profile", strArr2[liveStreamBuilder.getVideoProfile()]);
                if (!liveStreamBuilder.isEnableVideoEncodeAccelera()) {
                    i = 0;
                }
                jSONObjectPut.put("hardware", i);
            } catch (ArrayIndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.liv17", "apavcod1protl", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.av.liv2.log.liv17", "apavcod1protl", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    /* JADX WARN: Type inference failed for: r1v15, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject createCommonLog(long r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.log.LiveStreamLogService.createCommonLog(long):org.json.JSONObject");
    }

    private JSONObject createLog(LiveStreamReport liveStreamReport) throws JSONException {
        LiveStream liveStream;
        double precision;
        int iCheckRgb2YuvFormulaColorRange;
        Object obj;
        boolean z;
        int videoGop;
        Object string;
        Object string2;
        AudioDeviceModule adm;
        AudioDeviceModule audioDeviceModuleAddRef;
        JSONObject jSONObject;
        int i;
        JSONObject status;
        Object objCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject reportJsonStats;
        JSONObject tdiLiteStatus;
        JSONObject motionSenseStatus;
        int i2;
        JSONObject jSONObjectCreateCommonLog = createCommonLog(System.currentTimeMillis());
        if (jSONObjectCreateCommonLog == null || liveStreamReport == null || (liveStream = this.mLiveStream) == null) {
            return null;
        }
        LiveStreamBuilder liveStreamBuilder = liveStream.getLiveStreamBuilder();
        IVideoCapturerControl videoCapturerControl = this.mLiveStream.getVideoCapturerControl();
        if (liveStreamBuilder == null) {
            return null;
        }
        appendAVCodecProfileToLog(jSONObjectCreateCommonLog);
        JSONObject jSONObjectPut = jSONObjectCreateCommonLog.put("video_capture_type", liveStreamBuilder.getVideoCaptureDevice()).put("cpu", Monitor.getAppPrecentageOnCPU()).put("memory", Monitor.getAppRSSKB());
        int i3 = this.mPushStreamFlag;
        this.mPushStreamFlag = 0;
        if (videoCapturerControl == null) {
            precision = -1.0d;
        } else {
            precision = NumberUtils.setPrecision(videoCapturerControl.getInCaptureRealFps(), 2);
        }
        double precision2 = NumberUtils.setPrecision(liveStreamReport.getVideoSourceDeliverFps(), 2);
        double precision3 = NumberUtils.setPrecision(liveStreamReport.getVideoEncodeRealFps(), 2);
        if (this.mPushStartTime != 0) {
            this.mPushStreamCount++;
            if (precision == 0.0d) {
                this.mInCapFps0Count++;
            }
            if (precision2 != 0.0d && precision3 == 0.0d) {
                this.mPreFpsNon0EncFps0Count++;
            }
        }
        int videoTransportRealBps = ((int) liveStreamReport.getVideoTransportRealBps()) / 1000;
        int videoEncodeRealBps = ((int) liveStreamReport.getVideoEncodeRealBps()) / 1000;
        this.mDefaultVideoBitrate = liveStreamBuilder.getVideoBitrate() / 1000;
        this.mMinVideoBitrate = liveStreamBuilder.getVideoMinBitrate() / 1000;
        this.mMaxVideoBitrate = liveStreamBuilder.getVideoMaxBitrate() / 1000;
        this.mAudioBitrate = liveStreamBuilder.getAudioBitrate() / 1000;
        if (!liveStreamBuilder.isEnableVideoEncodeAccelera()) {
            iCheckRgb2YuvFormulaColorRange = VideoColorRange.checkRgb2YuvFormulaColorRange();
        } else {
            iCheckRgb2YuvFormulaColorRange = -1;
        }
        if (iCheckRgb2YuvFormulaColorRange == 0) {
            obj = "FullRange";
        } else if (iCheckRgb2YuvFormulaColorRange == 1) {
            obj = "VideoRange";
        } else {
            obj = "Unknown";
        }
        IPreMixControl preMixControl = this.mLiveStream.getPreMixControl();
        this.mNetworkQuality = (int) this.mLiveStream.getInt64Value(3000);
        this.mRealVideoFrameRate = NumberUtils.setPrecision(liveStreamReport.getVideoTransportRealFps(), 2);
        if (preMixControl != null && preMixControl.isEnablePreMix()) {
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("event_key", "push_stream").put("cc_result", this.mCCResult).put("flag", i3).put("audio_channel", liveStreamBuilder.getAudioChannel()).put("audio_enc_bitrate", ((int) liveStreamReport.getAudioEncodeRealBps()) / 1000).put("audio_sample", liveStreamBuilder.getAudioSampleHZ()).put("audio_capture_channel", liveStreamBuilder.getAudioCaptureChannel()).put("audio_capture_sample", liveStreamBuilder.getAudioCaptureSampleHZ()).put("drop_source_fps", NumberUtils.setPrecision(liveStreamReport.getVideoSourceDropFps(), 2)).put("drop_count", ((int) liveStreamReport.getVideoDropCount()) + ((int) liveStreamReport.getTransportDropCount())).put("transport_drop_count", (int) liveStreamReport.getTransportDropCount()).put("duration", liveStreamReport.getTransportDuration()).put("encode_fps", precision3).put("height", liveStreamBuilder.getVideoHeight());
        if (liveStreamBuilder.getVideoFps() != 0) {
            videoGop = this.mLiveStream.getVideoGop() / liveStreamBuilder.getVideoFps();
        } else {
            videoGop = 0;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("i_key_frame_max", videoGop).put("in_cap_fps", precision).put("meta_audio_bitrate", this.mAudioBitrate).put("meta_video_bitrate", this.mLiveStream.getVideoMetaBitRate() / 1000).put("max_video_bitrate", this.mMaxVideoBitrate).put("min_video_bitrate", this.mMinVideoBitrate).put("max_bitrate", this.mMaxVideoBitrate).put("min_bitrate", this.mMinVideoBitrate).put("meta_video_framerate", liveStreamBuilder.getExpectedVideoFps()).put("preview_fps", precision2).put("out_cap_fps", NumberUtils.setPrecision(liveStreamReport.getVideoSourceDeliverFps(), 2)).put("package_delay", (int) (liveStreamReport.getTransportPackageAverageDelay() + 0.5d)).put("real_bitrate", videoTransportRealBps).put("network_quality", this.mNetworkQuality).put("real_video_framerate", this.mRealVideoFrameRate).put("rtmp_buffer_time", this.mLiveStream.getInt64Value(1)).put("venc_max_cont_b", this.mLiveStream.getInt64Value(1001));
        Object string3 = "null";
        if (this.mTransportStats.length() == 0 || LongField.CheckMask(this.mLogFieldMask, LongField.transport_layer_status)) {
            string = "null";
        } else {
            string = this.mTransportStats.toString();
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("transport_layer_status", string);
        if (this.mPushStreamStallStats.length() == 0 || LongField.CheckMask(this.mLogFieldMask, LongField.push_stream_stall_status)) {
            string2 = "null";
        } else {
            string2 = this.mPushStreamStallStats.toString();
        }
        JSONObject jSONObjectPut5 = jSONObjectPut4.put("push_stream_stall_status", string2);
        if (this.mPushAvoCacheInfo.length() != 0 && !LongField.CheckMask(this.mLogFieldMask, LongField.avo_cache_info)) {
            string3 = this.mPushAvoCacheInfo.toString();
        }
        JSONObject jSONObjectPut6 = jSONObjectPut5.put("avo_cache_info", string3).put("video_capture_width", liveStreamBuilder.getVideoCaptureWidth()).put("video_capture_height", liveStreamBuilder.getVideoCaptureHeight()).put("video_capture_fps", liveStreamBuilder.getVideoCaptureFps()).put("video_enc_bitrate", videoEncodeRealBps).put("width", liveStreamBuilder.getVideoWidth()).put("transform_color_range", obj).put("iframe_psnr", liveStreamReport.getVideoEncodePSNRFromKeyFrame()).put("pframe_psnr", liveStreamReport.getVideoEncodePSNRFromNoKeyFrame()).put("psnr_list", liveStreamReport.getVideoEncodePSNRList()).put("video_qp", liveStreamReport.getVideoFrameQP()).put("transport_last_audio_dts", this.mLiveStream.getInt64Value(3)).put("transport_last_video_dts", this.mLiveStream.getInt64Value(4)).put("enable_premix", z).put("real_gop_ms", liveStreamReport.getRealVideoGopMs()).put("business_id", this.mBusinessId).put(Scene.SCENE_SERVICE, this.mScene);
        LiveCore liveCore = this.mLiveCore;
        if (liveCore != null) {
            jSONObjectPut6.put("screen_audio_level", liveCore.getScreenAudioLevel());
            if (liveStreamBuilder.getPushBase().enableScreenAudioStereoCapture) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            jSONObjectPut6.put("screen_audio_channel", i2);
        }
        this.mTextureFrameCallbackCount = 0;
        if (this.mEnableReportSenStallLog > 0 && this.mPushStreamStatistic != null && this.mConnectEndStatistic != null) {
            if (!LongField.CheckMask(this.mLogFieldMask, LongField.transport_send_stall)) {
                this.mPushStreamStatistic.getTransportSendStallLog(jSONObjectPut6);
            }
            this.mConnectEndStatistic.accumulate(this.mPushStreamStatistic);
            this.mPushStreamStatistic.reset();
        }
        if (this.mPushStartTime != 0) {
            jSONObjectPut6.put("time_diff", System.currentTimeMillis() - this.mPushStartTime);
        }
        appendNetInfo(jSONObjectPut6);
        SITICalculator sITICalculator = this.mLiveStream.getSITICalculator();
        JSONObject rateControlStatus = this.mLiveStream.getRateControlStatus();
        if (sITICalculator != null) {
            if (this.mEnableReportMotionSense && (motionSenseStatus = sITICalculator.getMotionSenseStatus()) != null && rateControlStatus != null) {
                rateControlStatus.put("motion_sense", motionSenseStatus);
            }
            if (this.mEnableMotionSense) {
                sITICalculator.setRealFps((float) this.mRealVideoFrameRate);
            }
        }
        if (sITICalculator != null) {
            if (rateControlStatus != null) {
                rateControlStatus.put("enable_report_tdi_lite", this.mEnableReportTdiLite);
            }
            if (this.mEnableReportTdiLite && (tdiLiteStatus = sITICalculator.getTdiLiteStatus()) != null && rateControlStatus != null) {
                rateControlStatus.put("tdi_lite", tdiLiteStatus);
            }
        }
        if (liveStreamBuilder.getPushBase().enableSiti) {
            JSONObject jSONObject2 = new JSONObject();
            if (sITICalculator != null) {
                jSONObject2 = sITICalculator.getSitiStatus();
            }
            if (jSONObject2 != null && rateControlStatus != null) {
                jSONObject2.put("cur_category", this.mLiveStream.getCurCplxCategory());
                jSONObject2.put("siti_strategy_ver", liveStreamBuilder.getPushBase().siti_strategy_ver);
                rateControlStatus.put("cae", jSONObject2);
            }
        }
        if (rateControlStatus != null) {
            jSONObjectPut6.put("rate_control", rateControlStatus);
            rateControlStatus.put("enable_report_tdi_lite", this.mEnableReportTdiLite);
            rateControlStatus.put("enable_report_siti", this.mEnableReportSiti);
            rateControlStatus.put("enable_report_ms", this.mEnableReportMotionSense);
        }
        JSONObject jSONObject3 = new JSONObject();
        LiveCore liveCore2 = this.mLiveCore;
        if (liveCore2 != null) {
            adm = liveCore2.getADM();
        } else {
            adm = null;
        }
        if (adm != null && !LongField.CheckMask(this.mLogFieldMask, LongField.adm)) {
            audioDeviceModuleAddRef = adm.addRef();
        } else {
            audioDeviceModuleAddRef = null;
        }
        if (audioDeviceModuleAddRef != null) {
            try {
                int option = (int) audioDeviceModuleAddRef.getOption(1);
                int option2 = (int) audioDeviceModuleAddRef.getOption(2);
                int option3 = (int) audioDeviceModuleAddRef.getOption(3);
                int audioStreamdB = liveStreamReport.getAudioStreamdB();
                int option4 = (int) audioDeviceModuleAddRef.getOption(9);
                int option5 = (int) audioDeviceModuleAddRef.getOption(8);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(option);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(option2);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(option3);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(audioStreamdB);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(option4);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(option5);
                Object objRelease = StringBuilderCache.release(sb);
                if (LongField.CheckMask(this.mLogFieldMask, LongField.rms)) {
                    objRelease = null;
                }
                jSONObjectPut6.put("rms", objRelease);
                String diagnosisResult = audioDeviceModuleAddRef.getDiagnosisResult();
                if (!diagnosisResult.isEmpty()) {
                    jSONObjectPut6.put("audio_metrics_info", String.format("{%s}", diagnosisResult));
                }
                if (LongField.CheckMask(this.mLogFieldMask, LongField.adm_status)) {
                    reportJsonStats = null;
                } else {
                    reportJsonStats = audioDeviceModuleAddRef.getReportJsonStats();
                }
                jSONObject3.put("adm_status", reportJsonStats);
                jSONObject3.put("au_ahs", audioDeviceModuleAddRef.isHeadSet());
                jSONObject3.put("enable_ear_monitoring", audioDeviceModuleAddRef.isEchoMode());
                jSONObject3.put("is_support_hardware_ear_monitoring", audioDeviceModuleAddRef.nativeIsSupportHardwareEarMonitor());
                jSONObject3.put("au_rnfe", (int) audioDeviceModuleAddRef.getOption(12));
                jSONObject3.put("au_pnfe", (int) audioDeviceModuleAddRef.getOption(13));
                jSONObject3.put("au_pe", (int) audioDeviceModuleAddRef.getOption(14));
                jSONObject3.put("au_iee", (int) audioDeviceModuleAddRef.getOption(15));
                JSONObject jSONObjectPut7 = new JSONObject().put("reset_pts_index", audioDeviceModuleAddRef.getResetPtsIndex()).put("syn_mode", liveStreamBuilder.getPushBase().timestampSynMode).put("capture_time", audioDeviceModuleAddRef.getLatestAudioPts() / 1000).put("capture_time_diff", audioDeviceModuleAddRef.getCaptureTimeDiff()).put("now_time_diff", audioDeviceModuleAddRef.getNowTimeDiff());
                if (LongField.CheckMask(this.mLogFieldMask, LongField.adm_pts_info)) {
                    jSONObjectPut7 = null;
                }
                jSONObject3.put("adm_pts_info", jSONObjectPut7);
            } finally {
                try {
                } finally {
                }
            }
        }
        int videoCaptureDevice = liveStreamBuilder.getVideoCaptureDevice();
        if ((videoCaptureDevice == 1 || videoCaptureDevice == 2) && !LongField.CheckMask(this.mLogFieldMask, LongField.camera)) {
            if (videoCapturerControl != null) {
                jSONObject = videoCapturerControl.getRealCameraStatus();
            } else {
                jSONObject = null;
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            if (liveStreamBuilder.isVECamera2API()) {
                i = 2;
            } else {
                i = 1;
            }
            jSONObject.put("expected_camera_type", i);
            jSONObject3.put("camera", jSONObject);
        }
        jSONObjectPut6.put("external_camera", liveStreamBuilder.getEnableExternalCamera());
        jSONObjectPut6.put("external_effect", liveStreamBuilder.getEnableExternalEffect());
        if (liveStreamBuilder.getEnableExternalEffect()) {
            IFilterManager videoFilterMgr = this.mLiveStream.getVideoFilterMgr();
            if (videoFilterMgr instanceof FilterManager) {
                jSONObjectPut6.put("external_effect_error", ((FilterManager) videoFilterMgr).getExternalEffectError());
            }
        }
        if (liveStreamBuilder.getVideoEncoder() == 1 && !liveStreamBuilder.isEnableVideoEncodeAccelera()) {
            jSONObject3.put("video_codec", "bytevc0");
        }
        int roiOn = liveStreamBuilder.getRoiOn();
        if (roiOn != 0 && !LongField.CheckMask(this.mLogFieldMask, LongField.roi)) {
            TEBundle roiSettings = liveStreamBuilder.getRoiSettings();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("roi_on", roiOn);
            jSONObject4.put("roi_qp", roiSettings.getInt("roi_qp"));
            jSONObject4.put("roi_bitrate_ratio", roiSettings.getDouble("roi_bitrate_ratio"));
            jSONObject3.put("roi", jSONObject4);
            roiSettings.release();
        }
        jSONObject3.put("native_live_sdk_version", MediaEngineFactory.getVersion());
        jSONObject3.put("vmdirectdisplay", this.mVideoMixDirectDisplay);
        this.mLiveStream.setSingleFrameTime(liveStreamReport.getSingleFrameTime());
        if (!LongField.CheckMask(this.mLogFieldMask, LongField.video_frame_elapse)) {
            jSONObject3.put("video_frame_elapse", liveStreamReport.getVideoFrameElapse());
            jSONObject3.put("nobuffercnt", this.mLiveStream.getFilterNoBufferCountAndClear());
            if (liveStreamBuilder.getPushBase().videoFrameElapseDisperse) {
                liveStreamReport.getVideoFrameElapseV2Disperse(jSONObjectPut6);
            } else {
                jSONObject3.put("video_frame_elapse_v2", liveStreamReport.getVideoFrameElapseV2());
            }
        }
        if (liveStreamBuilder.getPushBase().videoFrameElapseDisperse) {
            long j = this.mStartTime;
            if (j > 0) {
                long j2 = this.mSendFirstVideoFrameTime;
                if (j2 > j) {
                    jSONObjectPut6.put("start_to_send_time", j2 - j);
                }
            }
            if (videoCapturerControl != null && videoCapturerControl.getFirstFrameTime() > 0 && this.mFirstRenderTime > videoCapturerControl.getFirstFrameTime()) {
                jSONObjectPut6.put("first_push_to_render_time", this.mFirstRenderTime - videoCapturerControl.getFirstFrameTime());
            }
        }
        jSONObject3.put("cur_category", this.mLiveStream.getCurCplxCategory());
        String stringValue = this.mLiveStream.getStringValue(3400);
        if (stringValue != null) {
            jSONObject3.put("video_cplx_performance", stringValue);
        }
        IFilterManager videoFilterMgr2 = this.mLiveStream.getVideoFilterMgr();
        if (videoFilterMgr2 instanceof FilterManager) {
            status = ((FilterManager) videoFilterMgr2).getStatus();
        } else {
            status = null;
        }
        if (status != null && !LongField.CheckMask(this.mLogFieldMask, LongField.video_filter)) {
            jSONObject3.put("video_filter", status);
        }
        if (!LongField.CheckMask(this.mLogFieldMask, LongField.camera)) {
            jSONObject3.put("averageExposureTime", liveStreamReport.getCameraAverageExposureTime());
            jSONObject3.put("averageCameraFps", liveStreamReport.getCameraAvgFps());
            jSONObject3.put("cameraISOInfo", liveStreamReport.getISOInfo());
        }
        JSONObject fpsOfInputVideoStreams = this.mLiveStream.getFpsOfInputVideoStreams();
        if (fpsOfInputVideoStreams != null) {
            jSONObject3.put("stream_fps", fpsOfInputVideoStreams);
        }
        jSONObject3.put("video_codec_info", this.mLiveStream.getVideoEncoderInfo()).put("audio_codec_info", this.mLiveStream.getAudioEncoderInfo());
        if (LongField.CheckMask(this.mLogFieldMask, LongField.message)) {
            objCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        } else {
            objCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        }
        jSONObjectPut6.put("message", objCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        JSONObject jSONObjectPut8 = jSONObjectPut6.put("render_fps", (int) (liveStreamReport.getMiniGameRenderFps() + 0.5d));
        if (liveStreamBuilder.getPushBase().videoFrameDetectParams != null) {
            String videoFrameDetectResult = liveStreamReport.getVideoFrameDetectResult();
            String videoFrameDetectPerformance = liveStreamReport.getVideoFrameDetectPerformance();
            if (!videoFrameDetectResult.isEmpty()) {
                jSONObjectPut8.put("frame_detect_abnormal", videoFrameDetectResult);
            }
            if (!videoFrameDetectPerformance.isEmpty()) {
                jSONObjectPut8.put("frame_detect_performance", videoFrameDetectPerformance);
            }
        }
        this.mTransportStats.setLength(0);
        this.mPushStreamStallStats.setLength(0);
        this.mPushAvoCacheInfo.setLength(0);
        VideoFrameStatistics.reset();
        return jSONObjectPut8;
    }

    public void onReportBwAdjustTime(final int i, final long j) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.14
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                int i2;
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        JSONObject jSONObjectPut = jSONObjectCreateCommonLog.put("event_key", "bitrate_adjust_timecost");
                        if (i > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        jSONObjectPut.put("adjustment", i2).put("adjust_step", Math.abs(i)).put("adjust_time_cost", j);
                        LiveStreamLogService.this.mLogUploader.uploadLog(jSONObjectCreateCommonLog);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$14", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }

    public void onReportAvoCache(int i, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time_stamp", jCurrentTimeMillis).put("audio_count", i).put("video_count", j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.liv17", "oravo1ca", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        StringBuffer stringBuffer = this.mPushAvoCacheInfo;
        stringBuffer.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        stringBuffer.append("\n");
    }

    public void uploadVideoEncodeFpsAdjustLog(int i, int i2) {
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "Adjust videoEncodeFps");
            jSONObject.put("lastEncodeFps", i);
            jSONObject.put("newEncodeFps", i2);
            jSONObject.put("timestamp", System.currentTimeMillis());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.liv17", "upviencfpadjl", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AVLog.logKibana(4, "Adjust videoEncodeFps", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null);
            }
        });
    }

    public void onConnectEnd(final int i, final String str) {
        final int videoWidth;
        final int videoHeight;
        if (this.mPushStartTime == 0) {
            return;
        }
        final long j = this.mPushStreamCount;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mEnableReportSenStallLog > 0 && this.mRtmpReConnectingTime == 0) {
            this.mRtmpReConnectingTime = jCurrentTimeMillis;
        }
        LiveCore liveCore = this.mLiveCore;
        final boolean z = false;
        if (liveCore != null) {
            videoWidth = liveCore.getBuilder().getVideoWidth();
            videoHeight = liveCore.getBuilder().getVideoHeight();
        } else {
            videoWidth = 0;
            videoHeight = 0;
        }
        if (this.mLiveStream != null && this.mPublishStatus == 2) {
            z = true;
        }
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.18
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                int i2;
                int i3;
                long j2;
                TransportSendStallStatics transportSendStallStatics;
                TransportSendStallStatics transportSendStallStatics2;
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        JSONObject jSONObjectPut = jSONObjectCreateCommonLog.put("event_key", "connect_end").put("state", i).put("reconnect_count", LiveStreamLogService.this.mReconnectTimes).put("width", videoWidth).put("height", videoHeight);
                        if (z) {
                            i2 = CameraPositionSearchWaitTime.DEFAULT;
                        } else {
                            i2 = LiveStreamLogService.this.mLastErrorCode;
                        }
                        JSONObject jSONObjectPut2 = jSONObjectPut.put("error_code", i2);
                        if (z) {
                            i3 = 0;
                        } else {
                            i3 = LiveStreamLogService.this.mErrorCount;
                        }
                        JSONObject jSONObjectPut3 = jSONObjectPut2.put("error_count", i3).put("rate_adjust_times", LiveStreamLogService.this.mRateAdjustTimes).put("rate_adjust_up_times", LiveStreamLogService.this.mRateAdjustUpTimes);
                        LiveStreamLogService liveStreamLogService = LiveStreamLogService.this;
                        JSONObject jSONObjectPut4 = jSONObjectPut3.put("rate_adjust_down_times", liveStreamLogService.mRateAdjustTimes - liveStreamLogService.mRateAdjustUpTimes).put("fps_adjust_times", LiveStreamLogService.this.mFpsAdjustTimes).put("send_package_slow_times", LiveStreamLogService.this.mLongerPackageDelayTimes);
                        if (z) {
                            j2 = (LiveStreamLogService.this.mPushStreamResultReportSecond + 1) * 1000;
                        } else {
                            j2 = jCurrentTimeMillis - LiveStreamLogService.this.mPushStartTime;
                        }
                        JSONObject jSONObjectPut5 = jSONObjectPut4.put("push_duration", j2).put("push_stream_count", j);
                        String str2 = str;
                        if (str2 == null) {
                            str2 = "Unknown";
                        }
                        jSONObjectPut5.put("stop_reason", str2);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("omx_info", MediaCodecUtils.getOmxInfo());
                        MediaCodecInfo currentVideoCodec = MediaCodecUtils.getCurrentVideoCodec();
                        if (currentVideoCodec != null) {
                            jSONObject.put("cur_video_omx", currentVideoCodec.getName());
                        }
                        MediaCodecInfo currentAudioCodec = MediaCodecUtils.getCurrentAudioCodec();
                        if (currentAudioCodec != null) {
                            jSONObject.put("cur_audio_omx", currentAudioCodec.getName());
                        }
                        jSONObjectCreateCommonLog.put("message", jSONObject);
                        LiveStreamLogService liveStreamLogService2 = LiveStreamLogService.this;
                        if (liveStreamLogService2.mEnableReportSenStallLog > 0 && (transportSendStallStatics = liveStreamLogService2.mPushStreamStatistic) != null && (transportSendStallStatics2 = liveStreamLogService2.mConnectEndStatistic) != null) {
                            transportSendStallStatics2.accumulate(transportSendStallStatics);
                            LiveStreamLogService.this.mConnectEndStatistic.getTransportSendStallLog(jSONObjectCreateCommonLog);
                            LiveStreamLogService.this.mConnectEndStatistic.reset();
                        }
                        LiveStreamLogService.this.appendAVCodecProfileToLog(jSONObjectCreateCommonLog);
                        LiveStreamLogService.this.mLogUploader.uploadLog(jSONObjectCreateCommonLog);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$18", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    LiveStreamLogService liveStreamLogService3 = LiveStreamLogService.this;
                    liveStreamLogService3.mPushStartTime = 0L;
                    liveStreamLogService3.mLastErrorCode = CameraPositionSearchWaitTime.DEFAULT;
                    liveStreamLogService3.mErrorCount = 0;
                    liveStreamLogService3.mPushStreamCount = 0L;
                    liveStreamLogService3.mInCapFps0Count = 0L;
                    liveStreamLogService3.mPreFpsNon0EncFps0Count = 0L;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ca  */
    /* JADX WARN: Type inference failed for: r1v9, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject createCommonLog(org.json.JSONObject r16, long r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.log.LiveStreamLogService.createCommonLog(org.json.JSONObject, long):org.json.JSONObject");
    }

    public void extError(final int i, final int i2, Exception exc) {
        final String string;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (exc != null) {
            string = exc.toString();
        } else {
            string = null;
        }
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                boolean z;
                LiveStream liveStream = LiveStreamLogService.this.mLiveStream;
                if (liveStream != null && liveStream.isDnsOptOpen() && liveStream.isDnsOptHit()) {
                    z = true;
                } else {
                    z = false;
                }
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("hit_node_optimize", z);
                        jSONObjectCreateCommonLog.put("event_key", "live_ext_shutdown").put(PushMessageHelper.ERROR_TYPE, i).put("error_code", i2).put("message", jSONObject).put("msg", string);
                        LiveStreamLogService.this.mLogUploader.uploadLog(jSONObjectCreateCommonLog);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$11", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }

    public void onPushStreamFail(final int i, final int i2, final String str) {
        this.mLastErrorCode = i2;
        this.mPushStreamResultErrorCode = i2;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.15
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        jSONObjectCreateCommonLog.put("event_key", "push_stream_fail").put("message", str).put("error_code", i2).put("error_event", i);
                        LiveStreamLogService.this.mLogUploader.uploadLog(jSONObjectCreateCommonLog);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$15", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }

    public void uploadAPILog(final String str, final String str2, final String str3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        jSONObjectCreateCommonLog.put("api", str);
                        jSONObjectCreateCommonLog.put("value", str3);
                        jSONObjectCreateCommonLog.put("event_key", str2);
                        ILogUploader iLogUploader = LiveStreamLogService.this.mLogUploader;
                        if (iLogUploader != null) {
                            iLogUploader.uploadLog(jSONObjectCreateCommonLog);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$5", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    public void uploadSDKLog(final int i, final String str, final String str2) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        jSONObjectCreateCommonLog.put("api", str);
                        jSONObjectCreateCommonLog.put("tag", str);
                        jSONObjectCreateCommonLog.put("level", i);
                        jSONObjectCreateCommonLog.put("event_key", "live_sdk_log").put("message", str2);
                        ILogUploader iLogUploader = LiveStreamLogService.this.mLogUploader;
                        if (iLogUploader != null) {
                            iLogUploader.uploadLog(jSONObjectCreateCommonLog);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$6", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    public void onPushStreamStall(boolean z, int i, long j) {
        TransportSendStallStatics transportSendStallStatics;
        if (this.mEnableReportSenStallLog > 0 && (transportSendStallStatics = this.mPushStreamStatistic) != null) {
            transportSendStallStatics.setTransportSendStallParam(z, i, j);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time_stamp", jCurrentTimeMillis).put("stall_type", "send_stall").put("is_audio", z).put("stall_time", j).put("stall_reason", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.liv17", "opusstr1sta44", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        StringBuffer stringBuffer = this.mPushStreamStallStats;
        stringBuffer.append(jSONObject);
        stringBuffer.append("\n");
    }

    public void onLWReconnectEnd(final boolean z, boolean z2, final int i, final long j) {
        final long jNanoTime = TimeUtils.nanoTime() / 1000000;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                int i2;
                int i3;
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        JSONObject jSONObjectPut = jSONObjectCreateCommonLog.put("event_key", "lw_reconnect_stop");
                        if (z) {
                            i2 = 0;
                        } else {
                            i2 = i;
                        }
                        JSONObject jSONObjectPut2 = jSONObjectPut.put("error_code", i2);
                        if (z) {
                            i3 = i;
                        } else {
                            i3 = -1;
                        }
                        jSONObjectPut2.put("cost_time", i3).put("reconnect_count", j).put("clockMs", jNanoTime);
                        jSONObjectCreateCommonLog.put("message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectCreateCommonLog));
                        ILogUploader iLogUploader = LiveStreamLogService.this.mLogUploader;
                        if (iLogUploader != null) {
                            iLogUploader.uploadLog(jSONObjectCreateCommonLog);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$4", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    public void uploadSDKLogEvent(final int i, final String str, final String str2, final String str3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        jSONObjectCreateCommonLog.put("api", str);
                        jSONObjectCreateCommonLog.put("tag", str);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("level", i);
                        jSONObject.put("tag", str);
                        jSONObject.put("msg", str3);
                        jSONObjectCreateCommonLog.put("event_key", str2).put("message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        ILogUploader iLogUploader = LiveStreamLogService.this.mLogUploader;
                        if (iLogUploader != null) {
                            iLogUploader.uploadLog(jSONObjectCreateCommonLog);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$7", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    public void uploadSDKLogEventJson(final int i, final String str, final String str2, final String str3) {
        final long jNanoTime = TimeUtils.nanoTime() / 1000000;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str3)) {
                        try {
                            jSONObject = new JSONObject(str3);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.av.liv2.log.LiveStreamLogService$8", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    LiveStreamLogService.this.createCommonLog(jSONObject, jCurrentTimeMillis);
                    jSONObject.put("event_key", str2);
                    jSONObject.put("clockMs", jNanoTime);
                    jSONObject.put("level", i);
                    jSONObject.put("tag", str);
                    ILogUploader iLogUploader = LiveStreamLogService.this.mLogUploader;
                    if (iLogUploader != null) {
                        iLogUploader.uploadLog(jSONObject);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$8", "ru", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
    }

    public void onRTMPFailed(final int i, final int i2, final long j, final String str) {
        LiveCore.Builder builder;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLastErrorCode = i;
        this.mPushStreamResultErrorCode = i;
        this.mErrorCount = i2;
        if (i == 200) {
            this.mPushStartTime = jCurrentTimeMillis;
        }
        LiveCore liveCore = this.mLiveCore;
        if (liveCore != null && (builder = liveCore.getBuilder()) != null) {
            this.mDefaultVideoBitrate = builder.getVideoBitrate() / 1000;
            this.mMinVideoBitrate = builder.getVideoMinBitrate() / 1000;
            this.mMaxVideoBitrate = builder.getVideoMaxBitrate() / 1000;
            this.mAudioBitrate = builder.getAudioBitrate() / 1000;
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                boolean z;
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis2);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        JSONObject jSONObjectPut = jSONObjectCreateCommonLog.put("event_key", "connect_fail");
                        if (i == 200) {
                            z = true;
                        } else {
                            z = false;
                        }
                        jSONObjectPut.put("connect_status", z).put("error_code", i).put("error_count", i2).put("dns_parse_time", j).put("default_bitrate", LiveStreamLogService.this.mDefaultVideoBitrate).put("min_bitrate", LiveStreamLogService.this.mMinVideoBitrate).put("max_bitrate", LiveStreamLogService.this.mMaxVideoBitrate).put("audio_bitrate", LiveStreamLogService.this.mAudioBitrate).put("message", str);
                        LiveStreamLogService.this.mLogUploader.uploadLog(jSONObjectCreateCommonLog);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$10", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }

    public void onFpsAdjust(final int i, final int i2, final int i3, final int i4, final String str) {
        this.mFpsAdjustTimes++;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        jSONObjectCreateCommonLog.put("event_key", "fps_adjust").put("fps_beforeadjust", i).put("fps_afteradjust", i2).put("min_fps", i3).put("max_fps", i4).put("adjustment", str).put("adjust_step", Math.abs(i2 - i));
                        LiveStreamLogService.this.mLogUploader.uploadLog(jSONObjectCreateCommonLog);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$13", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }

    public void onRTMPEnd(final int i, final int i2, String str, final long j, final String str2) {
        final long j2;
        final JSONObject jSONObject;
        final String nodeOptRequestId;
        TransportSendStallStatics transportSendStallStatics;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLastErrorCode = i;
        this.mPushStreamResultErrorCode = i;
        this.mErrorCount = i2;
        if (i == 200) {
            this.mPushStartTime = jCurrentTimeMillis;
        }
        long j3 = this.mRtmpConnectingTime;
        if (j3 != 0) {
            j2 = jCurrentTimeMillis - j3;
        } else {
            j2 = 0;
        }
        if (this.mEnableReportSenStallLog > 0) {
            long j4 = this.mRtmpReConnectingTime;
            if (j4 > 0 && (transportSendStallStatics = this.mPushStreamStatistic) != null) {
                transportSendStallStatics.setReconnectCost(jCurrentTimeMillis - j4);
                this.mRtmpReConnectingTime = 0L;
            }
        }
        if (str != null) {
            this.mRemoteIP = str;
        }
        LiveCore.Builder builder = this.mLiveCore.getBuilder();
        this.mDefaultVideoBitrate = builder.getVideoBitrate() / 1000;
        this.mMinVideoBitrate = builder.getVideoMinBitrate() / 1000;
        this.mMaxVideoBitrate = builder.getVideoMaxBitrate() / 1000;
        this.mAudioBitrate = builder.getAudioBitrate() / 1000;
        this.mVideoWidth = builder.getVideoWidth();
        this.mVideoHeight = builder.getVideoHeight();
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (builder.getSdkParams() != null) {
            jSONObject = builder.getSdkParams();
        } else {
            jSONObject = new JSONObject();
        }
        LiveStream liveStream = this.mLiveStream;
        if (liveStream != null) {
            nodeOptRequestId = liveStream.getNodeOptRequestId();
        } else {
            nodeOptRequestId = "none";
        }
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: X.0Ob0
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.lambda$onRTMPEnd$1(jCurrentTimeMillis2, i, j2, i2, j, jSONObject, nodeOptRequestId, str2);
            }
        });
    }

    public void onBitrateAdjust(final long j, final int i, final int i2, final int i3, final String str, final String str2) {
        this.mRateAdjustTimes++;
        if (i > 0) {
            this.mRateAdjustUpTimes++;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.log.LiveStreamLogService.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                String strC;
                JSONObject jSONObjectCreateCommonLog = LiveStreamLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        JSONObject jSONObjectPut = jSONObjectCreateCommonLog.put("event_key", "bitrate_adjust").put("bitrate_beforeadjust", LiveStreamLogService.this.mLastBitRate).put("bitrate_afteradjust", j).put("min_bitrate", i2 / 1000).put("max_bitrate", i3 / 1000);
                        if (i > 0) {
                            strC = O.C("up-", str);
                        } else {
                            strC = O.C("down-", str);
                        }
                        jSONObjectPut.put("adjustment", strC).put("hybrid_rc", str2);
                        LiveStreamLogService.this.mLogUploader.uploadLog(jSONObjectCreateCommonLog);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.LiveStreamLogService$12", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                LiveStreamLogService.this.mLastBitRate = j;
            }
        });
    }

    public LiveStreamLogService(LiveStream liveStream, ILogUploader iLogUploader, long j, LiveCore liveCore, HandlerThread handlerThread, HandlerThread handlerThread2) {
        TransmitHandler transmitHandler;
        TransmitHandler transmitHandler2;
        this.mPushStreamResultReportSecond = 10;
        this.mEnableReportMotionSense = false;
        this.mEnableMotionSense = false;
        this.mEnableReportTdiLite = false;
        this.mEnableTdiLite = false;
        this.mEnableReportSiti = false;
        this.mRcFpsDetectFrequency = 0;
        this.mLiveCore = liveCore;
        if (handlerThread2 != null) {
            transmitHandler = new TransmitHandler(handlerThread2.getLooper(), this);
            QmiHandler.setName2(transmitHandler, "LiveStreamLogService_<init>");
        } else {
            transmitHandler = new TransmitHandler(this);
            QmiHandler.setName2(transmitHandler, "LiveStreamLogService_<init>");
        }
        this.mLogUploadThreadHandler = transmitHandler;
        int i = liveCore.getBuilder() != null ? liveCore.getBuilder().getPushBase().logFieldMask : 0;
        this.mLogFieldMask = i;
        LongField.PrintAllFieldMask();
        LongField.PrintAllMaskedField(i);
        if (handlerThread != null) {
            transmitHandler2 = new TransmitHandler(handlerThread.getLooper(), this);
            QmiHandler.setName2(transmitHandler2, "LiveStreamLogService_<init>");
        } else {
            transmitHandler2 = new TransmitHandler(this);
            QmiHandler.setName2(transmitHandler2, "LiveStreamLogService_<init>");
        }
        this.mWorkThreadHandler = transmitHandler2;
        this.mInterval = j <= 0 ? 5000L : j;
        this.mLiveStream = liveStream;
        this.mNeedReportVideoMixerInfo = liveCore.getBuilder().getPushBase().needReportVideoMixerInfo;
        this.mPushStreamResultReportSecond = liveCore.getBuilder().getPushBase().pushStreamResultReportSecond;
        this.mEnableReportMotionSense = liveCore.getBuilder().getPushBase().enableMotionSenseLog;
        this.mEnableMotionSense = liveCore.getBuilder().getPushBase().enableMotionSense;
        this.mEnableReportTdiLite = liveCore.getBuilder().getPushBase().enableTdiLiteLog;
        this.mEnableTdiLite = liveCore.getBuilder().getPushBase().enableTdiLite;
        this.mRcFpsDetectFrequency = liveCore.getBuilder().getPushBase().rateControlConfig.LJJIFFI();
        this.mEnableReportSiti = liveCore.getBuilder().getPushBase().enableSitiLog;
        this.mLogUploader = iLogUploader;
        this.mStaticsReport = new LiveStreamReport();
        this.mPushStreamStatistic = new TransportSendStallStatics();
        this.mConnectEndStatistic = new TransportSendStallStatics();
        AVLog.setupLogKibanaDevice(new LiveStreamLogFilter(this));
        AVLog.ILogFilter logKibanaDevice = AVLog.getLogKibanaDevice();
        if (logKibanaDevice instanceof LiveStreamLogFilter) {
            ((LiveStreamLogFilter) logKibanaDevice).setLogService(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRTMPEnd$1(long j, int i, long j2, int i2, long j3, JSONObject jSONObject, String str, String str2) throws JSONException {
        boolean z;
        JSONObject jSONObjectCreateCommonLog = createCommonLog(j);
        appendNodeOptimizedInfo(jSONObjectCreateCommonLog);
        if (jSONObjectCreateCommonLog != null) {
            try {
                JSONObject jSONObjectPut = jSONObjectCreateCommonLog.put("event_key", "connect_start");
                if (i == 200) {
                    z = true;
                } else {
                    z = false;
                }
                jSONObjectPut.put("connect_status", z).put("connect_elapse", j2).put("error_code", i).put("error_count", i2).put("dns_parse_time", j3).put("default_bitrate", this.mDefaultVideoBitrate).put("min_bitrate", this.mMinVideoBitrate).put("max_bitrate", this.mMaxVideoBitrate).put("audio_bitrate", this.mAudioBitrate).put("width", this.mVideoWidth).put("height", this.mVideoHeight).put("audio_profile", getAudioProfile()).put("sdk_params", jSONObject).put("request_id", str);
                if (!TextUtils.isEmpty(str2)) {
                    jSONObjectCreateCommonLog.put("message", str2);
                }
                this.mLogUploader.uploadLog(jSONObjectCreateCommonLog);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.log.liv17", "lamrtmpend4", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
