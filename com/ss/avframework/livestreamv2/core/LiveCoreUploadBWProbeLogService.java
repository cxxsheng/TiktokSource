package com.ss.avframework.livestreamv2.core;

import O.O;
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
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.log.ILogUploader;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LiveCoreUploadBWProbeLogService implements Handler.Callback {
    public AtomicInteger mFixBWProbeNanoTimeAnrType;
    public final LiveCoreUploadBWProbe mLiveCoreUploadBWProbe;
    public final Handler mLogUploadThreadHandler;
    public final ILogUploader mLogUploader;

    public boolean com_ss_avframework_livestreamv2_core_LiveCoreUploadBWProbeLogService_fork_by_async_handleMessage(Message message) {
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_avframework_livestreamv2_core_LiveCoreUploadBWProbeLogService_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public static class LiveStreamLogFilter implements AVLog.ILogFilterInternal {
        public WeakReference<LiveCoreUploadBWProbeLogService> mLogService;

        public LiveStreamLogFilter(LiveCoreUploadBWProbeLogService liveCoreUploadBWProbeLogService) {
            setLogService(liveCoreUploadBWProbeLogService);
        }

        public void setLogService(LiveCoreUploadBWProbeLogService liveCoreUploadBWProbeLogService) {
            this.mLogService = new WeakReference<>(liveCoreUploadBWProbeLogService);
        }

        @Override // com.ss.avframework.utils.AVLog.ILogFilterInternal
        public void print(String str, String str2, String str3) {
            LiveCoreUploadBWProbeLogService liveCoreUploadBWProbeLogService = this.mLogService.get();
            if (liveCoreUploadBWProbeLogService != null) {
                liveCoreUploadBWProbeLogService.uploadAPILog(str, str2, str3);
            }
        }

        @Override // com.ss.avframework.utils.AVLog.ILogFilter
        public void print(int i, String str, String str2, Throwable th) {
            print(i, str, null, str2, th);
        }

        @Override // com.ss.avframework.utils.AVLog.ILogFilter
        public void print(int i, String str, String str2, String str3, Throwable th) {
            LiveCoreUploadBWProbeLogService liveCoreUploadBWProbeLogService = this.mLogService.get();
            if (liveCoreUploadBWProbeLogService != null) {
                liveCoreUploadBWProbeLogService.uploadSDKLogEvent(i, str, str2, str3);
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
            LiveCoreUploadBWProbeLogService liveCoreUploadBWProbeLogService = this.mLogService.get();
            if (liveCoreUploadBWProbeLogService != null) {
                liveCoreUploadBWProbeLogService.uploadSDKLogEventJson(i, str, str2, str3);
            }
        }
    }

    public void setFixBWProbeNanoTimeAnrType(int i) {
        this.mFixBWProbeNanoTimeAnrType.set(i);
    }

    public JSONObject createCommonLog(long j) throws JSONException {
        String strC;
        LiveCoreUploadBWProbe liveCoreUploadBWProbe = this.mLiveCoreUploadBWProbe;
        if (liveCoreUploadBWProbe == null) {
            return new JSONObject();
        }
        String liveStreamUrl = liveCoreUploadBWProbe.getLiveStreamUrl();
        String rtmpTcUrl = this.mLiveCoreUploadBWProbe.getRtmpTcUrl();
        if (!TextUtils.isEmpty(rtmpTcUrl)) {
            try {
                new StringBuilder();
                strC = O.C(rtmpTcUrl, liveStreamUrl.substring(liveStreamUrl.lastIndexOf(47) + 1));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbeLogService", "ccoml", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            strC = liveStreamUrl;
        }
        try {
            JSONObject jSONObjectPut = new JSONObject().put("product_line", "live").put("timestamp", j).put("mode", "push");
            String str = this.mLiveCoreUploadBWProbe.mProjectKey;
            if (str == null) {
                str = "";
            }
            return jSONObjectPut.put("project_key", str).put("url", strC).put("publish_url", liveStreamUrl).put("bw_probe_quic_load_succ", this.mLiveCoreUploadBWProbe.getQuicFlag()).put("live_stream_session_id", this.mLiveCoreUploadBWProbe.getStreamUniqueId());
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.av.liv2.co.LiveCoreUploadBWProbeLogService", "ccoml", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public JSONObject createCommonLog(JSONObject jSONObject, long j) throws JSONException {
        String strC;
        if (jSONObject != null) {
            LiveCoreUploadBWProbe liveCoreUploadBWProbe = this.mLiveCoreUploadBWProbe;
            if (liveCoreUploadBWProbe == null) {
                return new JSONObject();
            }
            String liveStreamUrl = liveCoreUploadBWProbe.getLiveStreamUrl();
            String rtmpTcUrl = this.mLiveCoreUploadBWProbe.getRtmpTcUrl();
            if (!TextUtils.isEmpty(rtmpTcUrl)) {
                try {
                    new StringBuilder();
                    strC = O.C(rtmpTcUrl, liveStreamUrl.substring(liveStreamUrl.lastIndexOf(47) + 1));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbeLogService", "ccoml", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                strC = liveStreamUrl;
            }
            try {
                JSONObject jSONObjectPut = jSONObject.put("product_line", "live").put("timestamp", j).put("mode", "push").put("live_sdk_version", this.mLiveCoreUploadBWProbe.getVersion());
                String str = this.mLiveCoreUploadBWProbe.mProjectKey;
                if (str == null) {
                    str = "";
                }
                return jSONObjectPut.put("project_key", str).put("url", strC).put("publish_url", liveStreamUrl).put("bw_probe_quic_load_succ", this.mLiveCoreUploadBWProbe.getQuicFlag()).put("live_stream_session_id", this.mLiveCoreUploadBWProbe.getStreamUniqueId());
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.av.liv2.co.LiveCoreUploadBWProbeLogService", "ccoml", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return null;
            }
        }
        return createCommonLog(j);
    }

    public void uploadAPILog(final String str, final String str2, final String str3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbeLogService.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObjectCreateCommonLog = LiveCoreUploadBWProbeLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        jSONObjectCreateCommonLog.put("api", str);
                        jSONObjectCreateCommonLog.put("value", str3);
                        jSONObjectCreateCommonLog.put("event_key", str2);
                        ILogUploader iLogUploader = LiveCoreUploadBWProbeLogService.this.mLogUploader;
                        if (iLogUploader != null) {
                            iLogUploader.uploadLog(jSONObjectCreateCommonLog);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbeLogService$3", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    public LiveCoreUploadBWProbeLogService(LiveCoreUploadBWProbe liveCoreUploadBWProbe, HandlerThread handlerThread, ILogUploader iLogUploader) {
        TransmitHandler transmitHandler;
        this.mLiveCoreUploadBWProbe = liveCoreUploadBWProbe;
        this.mLogUploader = iLogUploader;
        if (handlerThread != null) {
            transmitHandler = new TransmitHandler(handlerThread.getLooper(), this);
            QmiHandler.setName2(transmitHandler, "LiveCoreUploadBWProbeLogService_<init>");
        } else {
            transmitHandler = new TransmitHandler(this);
            QmiHandler.setName2(transmitHandler, "LiveCoreUploadBWProbeLogService_<init>");
        }
        this.mLogUploadThreadHandler = transmitHandler;
        if (!AVLog.isLogKibanaDeviceSet()) {
            AVLog.setupLogKibanaDevice(new LiveStreamLogFilter(this));
        }
        AVLog.ILogFilter logKibanaDevice = AVLog.getLogKibanaDevice();
        if (logKibanaDevice instanceof LiveStreamLogFilter) {
            ((LiveStreamLogFilter) logKibanaDevice).setLogService(this);
        }
        this.mFixBWProbeNanoTimeAnrType = new AtomicInteger(2);
    }

    public void uploadSDKLogEvent(final int i, final String str, final String str2, final String str3) {
        if (this.mFixBWProbeNanoTimeAnrType.get() == 0) {
            TimeUtils.nanoTime();
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbeLogService.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObjectCreateCommonLog = LiveCoreUploadBWProbeLogService.this.createCommonLog(jCurrentTimeMillis);
                if (jSONObjectCreateCommonLog != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (LiveCoreUploadBWProbeLogService.this.mFixBWProbeNanoTimeAnrType.get() == 1) {
                            jSONObject.put("clockMs", TimeUtils.nanoTime() / 1000000);
                        }
                        jSONObject.put("level", i);
                        jSONObject.put("tag", str);
                        jSONObject.put("msg", str3);
                        jSONObjectCreateCommonLog.put("event_key", str2).put("message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        ILogUploader iLogUploader = LiveCoreUploadBWProbeLogService.this.mLogUploader;
                        if (iLogUploader != null) {
                            iLogUploader.uploadLog(jSONObjectCreateCommonLog);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbeLogService$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    public void uploadSDKLogEventJson(final int i, final String str, final String str2, final String str3) {
        final long jNanoTime = TimeUtils.nanoTime() / 1000000;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mLogUploadThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbeLogService.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str3)) {
                        try {
                            jSONObject = new JSONObject(str3);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.av.liv2.co.LiveCoreUploadBWProbeLogService$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    LiveCoreUploadBWProbeLogService.this.createCommonLog(jSONObject, jCurrentTimeMillis);
                    jSONObject.put("event_key", str2);
                    jSONObject.put("clockMs", jNanoTime);
                    jSONObject.put("level", i);
                    jSONObject.put("tag", str);
                    ILogUploader iLogUploader = LiveCoreUploadBWProbeLogService.this.mLogUploader;
                    if (iLogUploader != null) {
                        iLogUploader.uploadLog(jSONObject);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbeLogService$2", "ru", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
    }
}
