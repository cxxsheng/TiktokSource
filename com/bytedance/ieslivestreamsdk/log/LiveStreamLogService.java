package com.bytedance.ieslivestreamsdk.log;

import X.C0OZI;
import X.C626420Oar;
import Y.ARunnableS351S0100000_15;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ieslivestreamsdk.legacy.LiveStreamKit;
import com.bytedance.ieslivestreamsdk.pipeline.IESLiveBasePipeline;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.LiveStreamReport;
import com.ss.avframework.livestreamv2.TransportSendStallStatics;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.log.ILogUploader;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThread;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class LiveStreamLogService implements Handler.Callback {
    public final int C;
    public final int E;
    public volatile int F;
    public final LiveCore.Builder K;
    public final C0OZI L;
    public final LiveStreamKit M;
    public final TransmitHandler a;
    public IESLiveBasePipeline b;
    public int c;
    public final TransmitHandler e;
    public final LiveStreamReport f;
    public final long g;
    public final ILogUploader h;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7838t;
    public long u;
    public long z;
    public final Map<String, VeLivePipeNode> d = new HashMap();
    public long i = 0;
    public String j = "";
    public int k = 0;
    public int l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f7837m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public final StringBuffer q = new StringBuffer();
    public final StringBuffer r = new StringBuffer();
    public final StringBuffer s = new StringBuffer();
    public final long v = -1;
    public long w = 0;
    public int x = CameraPositionSearchWaitTime.DEFAULT;
    public int y = 0;
    public final int A = -1;
    public double B = -1.0d;
    public final ARunnableS351S0100000_15 D = new ARunnableS351S0100000_15(this, 16);
    public int G = -1;
    public long H = -1;
    public final String I = "live";

    /* renamed from: J, reason: collision with root package name */
    public final int f7836J = -1;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZIZ(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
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

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        LiveCore.Builder builder = this.K;
        if (builder != null) {
            String[] strArr = {"", "h264", "bytevc1"};
            String[] strArr2 = {"", "base", "main", "high", "main", "main10"};
            String[] strArr3 = {"", "LC", "HE", "HEv2"};
            String[] strArr4 = {"", "", "", ""};
            int i = 1;
            strArr4[1] = "aacFdk";
            strArr4[2] = "aacMediaCodec";
            strArr4[3] = "aacFFmpeg";
            try {
                JSONObject jSONObjectPut = jSONObject.put("audio_codec", strArr4[builder.getAudioEncoder()]).put("audio_profile", strArr3[builder.getAudioProfile()]).put("video_codec", strArr[builder.getVideoEncoder()]).put("video_profile", strArr2[builder.getVideoProfile()]);
                if (!builder.isEnableVideoEncodeAccelera()) {
                    i = 0;
                }
                jSONObjectPut.put("hardware", i);
            } catch (ArrayIndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.log.liv17", "apavcod1protl", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ieslivestreamsdk.log.liv17", "apavcod1protl", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZIZ(Message message) throws JSONException {
        LiveStreamReport liveStreamReport;
        int i = message.what;
        if (101 == i) {
            if (this.L != null && this.h != null && (liveStreamReport = this.f) != null && this.f7838t) {
                try {
                    JSONObject jSONObjectLJ = LJ(liveStreamReport);
                    if (jSONObjectLJ != null) {
                        this.h.uploadLog(jSONObjectLJ);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.log.liv17", "r", "org/json/JSONException", ProfileManager.VERSION);
                }
                this.a.sendEmptyMessageDelayed(101, this.g);
                return;
            }
            return;
        }
        if (103 == i) {
            if (this.F > 0) {
                this.a.sendEmptyMessageDelayed(103, this.F * 1000);
                return;
            }
            return;
        }
        if (104 == i) {
            this.c++;
            for (Map.Entry entry : ((HashMap) this.d).entrySet()) {
                onEvent((String) entry.getKey(), ((VeLivePipeNode) entry.getValue()).nodeLogInfo());
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("livesdk_pipeline_count_num", this.c);
                jSONObject.put("livesdk_pipeline_nodes", this.b.LIZ());
                IESLiveBasePipeline iESLiveBasePipeline = this.b;
                jSONObject.put("livesdk_pipeline_queue", iESLiveBasePipeline.nativeGetAllPipelineNodesName(iESLiveBasePipeline.LIZIZ));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ieslivestreamsdk.log.liv17", "sendPipelineSummaryLogInfo", "java/lang/Exception", ProfileManager.VERSION);
            }
            onEvent("livesdk_pipeline_summary", jSONObject);
            this.e.sendEmptyMessageDelayed(104, 5000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LIZJ(long r13) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ieslivestreamsdk.log.LiveStreamLogService.LIZJ(long):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0468  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJ(com.ss.avframework.livestreamv2.LiveStreamReport r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ieslivestreamsdk.log.LiveStreamLogService.LJ(com.ss.avframework.livestreamv2.LiveStreamReport):org.json.JSONObject");
    }

    public void onEvent(String str, Map<String, String> map) {
        onEvent(str, new JSONObject(map));
    }

    public void onEvent(final String str, final JSONObject jSONObject) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.a.post(new Runnable() { // from class: X.0Oax
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObjectLIZLLL = this.d.LIZLLL(jSONObject, jCurrentTimeMillis);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObjectLIZLLL, "com.bytedance.ieslivestreamsdk.log.LiveStreamLogService", "com.bytedance.ieslivestreamsdk.log.LiveStreamLogService$16", "run", "()V", "0");
                if (this.d.h != null) {
                    try {
                        jSONObjectLIZLLL.put("event_key", str);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.log.LiveStreamLogService$16", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    this.d.h.uploadLog(jSONObjectLIZLLL);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LIZLLL(org.json.JSONObject r13, long r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ieslivestreamsdk.log.LiveStreamLogService.LIZLLL(org.json.JSONObject, long):org.json.JSONObject");
    }

    public LiveStreamLogService(LiveStreamKit liveStreamKit, LiveCore.Builder builder, C0OZI c0ozi, ILogUploader iLogUploader, SafeHandlerThread safeHandlerThread, SafeHandlerThread safeHandlerThread2) {
        TransmitHandler transmitHandler;
        TransmitHandler transmitHandler2;
        this.E = 10;
        this.F = 0;
        this.K = builder;
        this.M = liveStreamKit;
        this.L = c0ozi;
        c0ozi.LJ = this;
        if (safeHandlerThread2 != null) {
            transmitHandler = new TransmitHandler(safeHandlerThread2.getLooper(), this);
        } else {
            transmitHandler = new TransmitHandler(this);
        }
        QmiHandler.setName2(transmitHandler, "LiveStreamLogService_<init>");
        this.a = transmitHandler;
        int i = builder != null ? builder.getPushBase().logFieldMask : 0;
        this.C = i;
        LongField.PrintAllFieldMask();
        LongField.PrintAllMaskedField(i);
        if (safeHandlerThread != null) {
            transmitHandler2 = new TransmitHandler(safeHandlerThread.getLooper(), this);
        } else {
            transmitHandler2 = new TransmitHandler(this);
        }
        QmiHandler.setName2(transmitHandler2, "LiveStreamLogService_<init>");
        this.e = transmitHandler2;
        this.g = 5000L;
        builder.getPushBase();
        this.E = builder.getPushBase().pushStreamResultReportSecond;
        builder.getPushBase();
        builder.getPushBase();
        builder.getPushBase();
        builder.getPushBase();
        this.F = builder.getPushBase().rateControlConfig.LJJIFFI();
        builder.getPushBase();
        this.h = iLogUploader;
        this.f = new LiveStreamReport();
        new TransportSendStallStatics();
        new TransportSendStallStatics();
        AVLog.setupLogKibanaDevice(new C626420Oar(this));
        AVLog.ILogFilter logKibanaDevice = AVLog.getLogKibanaDevice();
        if (logKibanaDevice instanceof C626420Oar) {
            C626420Oar c626420Oar = (C626420Oar) logKibanaDevice;
            c626420Oar.getClass();
            c626420Oar.LIZ = new WeakReference<>(this);
        }
    }
}
