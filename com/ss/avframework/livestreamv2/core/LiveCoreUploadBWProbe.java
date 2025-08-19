package com.ss.avframework.livestreamv2.core;

import O.O;
import X.C0OYR;
import X.C0OYZ;
import X.C0OZE;
import X.C0OZF;
import X.C0OZP;
import X.C631470Oj0;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.livestreamv2.LiveStream;
import com.ss.avframework.livestreamv2.log.ILogUploader;
import com.ss.avframework.livestreamv2.utils.NumberInit;
import com.ss.avframework.livestreamv2.utils.UrlUtils;
import com.ss.avframework.transport.RTMPUploadBWProbe;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.LibraryLoader;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.TransportContextUtils;
import com.ss.optimizer.live.sdk.dns.IDns;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LiveCoreUploadBWProbe {
    public Context mContext;
    public IDns mDns;
    public RTMPUploadBWProbe.Listener mListener;
    public ILogMonitor mLogMonitor;
    public ILogUploader mLogUploader;
    public HashMap<String, String> mOptUrlMap;
    public RTMPUploadBWProbe mRtmpUploadBWProbe;
    public JSONObject mSdkParams;
    public String mStreamUuid;
    public String mUri;
    public long mUrlPriority;
    public SafeHandlerThread mWorkThread;
    public final Handler mWorkThreadHandler;
    public String streamID;
    public final C0OZF mSdkSetting = new C0OZF();
    public boolean mEnableSendLogInfo = false;
    public boolean mFixNativeCrash = false;
    public boolean mEnableNeptuneSessionId = true;
    public int mNodeOptTimeCost = -1;
    public TEBundle mUploadBWTestOpt = new TEBundle();
    public TEBundle mTransportOpt = new TEBundle();
    public String mPushUrlPrefix = "";
    public int mRtmpPort = -1;
    public int mQuicFlag = -1;
    public boolean mDnsOptOpen = false;
    public boolean mDnsOptHit = false;
    public boolean mStrategyDnsOptOpen = false;
    public String mEvaluatorSymbol = "";
    public JSONObject mEvaluatorSymbolMap = null;
    public String mRequestId = "none";
    public final String mInvalidOptUrl = "INVALID_URL";
    public JSONObject mStrategynodeOptimizerInfos = null;
    public HashMap<String, List<String>> mPreparedIpList = null;
    public int mNodeIndex = 0;
    public boolean mStartInternalTimer = true;
    public LiveCoreUploadBWProbeLogService mLiveCoreUploadBWProbeLogService = null;
    public String mProjectKey = null;
    public JSONObject mNodeOptimizeInfo = new JSONObject();

    public interface ILogMonitor {
        void onLogMonitor(String str, JSONObject jSONObject);
    }

    public String getVersion() {
        return "19.3.0.6";
    }

    static {
        MediaEngineFactory.loadLibrary();
    }

    public int getQuicFlag() {
        return this.mQuicFlag;
    }

    private C0OYZ getNodeOptParams() {
        return this.mSdkSetting.nodeOpt;
    }

    public C0OYR getBWProbeQuicParams() {
        return this.mSdkSetting.mUploadBWProbeParams.quicParams;
    }

    public C0OZP getPushBase() {
        return this.mSdkSetting.mPushBase;
    }

    public C0OZE getUploadBWTestParams() {
        return this.mSdkSetting.mUploadBWProbeParams;
    }

    public void updateUrlPriority() {
        this.mUrlPriority = System.currentTimeMillis();
    }

    private String getSessionID() {
        return this.mSdkSetting.commonParams.LIZIZ();
    }

    public void stopBWTest() {
        AVLog.logKibana(4, "LiveCoreUploadBWProbe", "stopBWTest()", null);
        if (this.mFixNativeCrash) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbe.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RTMPUploadBWProbe rTMPUploadBWProbe = LiveCoreUploadBWProbe.this.mRtmpUploadBWProbe;
                    if (rTMPUploadBWProbe != null) {
                        rTMPUploadBWProbe.stopBWTest();
                    }
                }
            });
            return;
        }
        RTMPUploadBWProbe rTMPUploadBWProbe = this.mRtmpUploadBWProbe;
        if (rTMPUploadBWProbe == null) {
            return;
        }
        rTMPUploadBWProbe.stopBWTest();
    }

    private boolean isUsingOptimizedUrl() {
        HashMap<String, String> map;
        String str = this.mUri;
        if (!TextUtils.isEmpty(str) && this.mDnsOptOpen && this.mDnsOptHit && (map = this.mOptUrlMap) != null && map.containsKey(str)) {
            String str2 = this.mOptUrlMap.get(str);
            if (!TextUtils.isEmpty(str2) && !str2.equals("INVALID_URL")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public String getRtmpTcUrl() {
        if (isUsingOptimizedUrl()) {
            String str = this.mUri;
            try {
                return str.substring(0, str.lastIndexOf(47) + 1);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.co.LiveCoreUploadBWProbe", "grtmtcur", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }
        return null;
    }

    public String getStreamId() {
        if (!TextUtils.isEmpty(this.streamID)) {
            return this.streamID;
        }
        if (this.mEnableNeptuneSessionId) {
            if (!TextUtils.isEmpty(getSessionID())) {
                this.streamID = getSessionID();
            }
        } else {
            this.streamID = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        }
        return this.streamID;
    }

    public String getStreamUniqueId() {
        if (!TextUtils.isEmpty(this.mStreamUuid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mStreamUuid);
            sb.append(".");
            sb.append(this.mUrlPriority);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public String getLiveStreamUrl() {
        HashMap<String, String> map;
        String str = this.mUri;
        if (!TextUtils.isEmpty(str) && this.mDnsOptOpen && this.mDnsOptHit && (map = this.mOptUrlMap) != null && map.containsKey(str)) {
            String str2 = this.mOptUrlMap.get(str);
            if (!TextUtils.isEmpty(str2) && !str2.equals("INVALID_URL")) {
                str = str2;
            }
        }
        String disPatchedUrl = getDisPatchedUrl(str);
        if (!TextUtils.isEmpty(disPatchedUrl)) {
            long j = this.mUrlPriority;
            if (j != 0) {
                disPatchedUrl = UrlUtils.AddParam(disPatchedUrl, "pri", String.valueOf(j));
            }
        }
        if (!TextUtils.isEmpty(disPatchedUrl) && !TextUtils.isEmpty(getStreamUniqueId())) {
            return UrlUtils.AddParam(disPatchedUrl, "_session_id", getStreamUniqueId());
        }
        return disPatchedUrl;
    }

    public void release() {
        Looper looper;
        Thread looperThread;
        AVLog.logKibana(4, "LiveCoreUploadBWProbe", "release()", null);
        this.mContext = null;
        if (this.mRtmpUploadBWProbe != null) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbe.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LiveCoreUploadBWProbe.this.mRtmpUploadBWProbe.release();
                }
            });
        }
        final Object obj = new Object();
        final boolean[] zArr = {true};
        synchronized (obj) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbe.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    synchronized (obj) {
                        zArr[0] = false;
                        obj.notifyAll();
                    }
                }
            });
            try {
                obj.wait(500L);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbe", "rel", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
            if (zArr[0] && (looper = this.mWorkThreadHandler.getLooper()) != null && (looperThread = ThreadMethodProxy.getLooperThread(looper)) != null) {
                LiveStream.dumpJavaThreadStackIfNeed(looperThread, "LiveCoreUploadBWProbe");
            }
        }
        SafeHandlerThread safeHandlerThread = this.mWorkThread;
        if (safeHandlerThread != null) {
            SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThread);
            this.mWorkThread = null;
        }
        if (this.mListener != null) {
            this.mListener = null;
        }
    }

    public void setUrlParams() {
        String liveStreamUrl = getLiveStreamUrl();
        String rtmpTcUrl = getRtmpTcUrl();
        if (!TextUtils.isEmpty(rtmpTcUrl)) {
            this.mTransportOpt.setString("rtmp_tc_url", rtmpTcUrl);
            try {
                new StringBuilder();
                liveStreamUrl = O.C(rtmpTcUrl, liveStreamUrl.substring(liveStreamUrl.lastIndexOf(47) + 1));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbe", "seurp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.mUploadBWTestOpt.setString("real_url", liveStreamUrl);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void parseUrlPrefixAndPort() {
        String str;
        String str2 = this.mSdkSetting.mUploadBWProbeParams.SuggestProtocol;
        if (str2 != null && !str2.equals("")) {
            str = this.mSdkSetting.mUploadBWProbeParams.SuggestProtocol;
            AVLog.logKibana(4, "LiveCoreUploadBWProbe", "SuggestProtocol from UploadBWProbeParams", null);
        } else {
            str = this.mSdkSetting.suggestProtocol;
            AVLog.logKibana(4, "LiveCoreUploadBWProbe", "SuggestProtocol from PushBase", null);
        }
        Map<String, Integer> map = this.mSdkSetting.rtmpPorts;
        if (map != null) {
            str.getClass();
            switch (str.hashCode()) {
                case 106008:
                    if (str.equals("kcp")) {
                        this.mPushUrlPrefix = "rtmpk://";
                        if (map.containsKey("kcp")) {
                            this.mRtmpPort = map.get("kcp").intValue();
                            break;
                        }
                    }
                    break;
                case 114657:
                    if (str.equals("tcp")) {
                        this.mPushUrlPrefix = "rtmp://";
                        if (map.containsKey("tcp")) {
                            this.mRtmpPort = map.get("tcp").intValue();
                            break;
                        }
                    }
                    break;
                case 114939:
                    if (str.equals("tls")) {
                        this.mPushUrlPrefix = "rtmps://";
                        if (map.containsKey("tls")) {
                            this.mRtmpPort = map.get("tls").intValue();
                            break;
                        }
                    }
                    break;
                case 3482174:
                    if (str.equals("quic")) {
                        this.mPushUrlPrefix = "rtmpq://";
                        if (map.containsKey("quic")) {
                            this.mRtmpPort = map.get("quic").intValue();
                            break;
                        }
                    }
                    break;
            }
        }
    }

    public void getOptimizedUrl() {
        HashMap<String, String> map;
        String str;
        String str2 = this.mUri;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        boolean zIsNodeOptDisabled = isNodeOptDisabled(str2);
        if ((this.mDns == null && !this.mStrategyDnsOptOpen) || zIsNodeOptDisabled) {
            StringBuilder sb = new StringBuilder("Dns optimize disabled: mDns ");
            sb.append(this.mDns);
            sb.append(", mStrategyDnsOptOpen ");
            sb.append(this.mStrategyDnsOptOpen);
            sb.append(", protocol ");
            if (zIsNodeOptDisabled) {
                str = "unsupported.";
            } else {
                str = "supported.";
            }
            sb.append(str);
            AVLog.iow("LiveCoreUploadBWProbe", sb.toString());
            this.mDnsOptOpen = false;
        }
        if (this.mDnsOptOpen && (map = this.mOptUrlMap) != null && map.containsKey(str2) && this.mOptUrlMap.get(str2).equals("INVALID_URL")) {
            this.mDnsOptOpen = false;
            AVLog.iow("LiveCoreUploadBWProbe", "Dns optimize disabled: the optimized url is unreachable.");
        }
        this.mDnsOptHit = false;
        this.mEvaluatorSymbol = "";
        if (this.mDnsOptOpen && this.mOptUrlMap != null) {
            try {
                String[] optUrlAndEvaluateSymbol = getOptUrlAndEvaluateSymbol(this.mDns, str2);
                if (optUrlAndEvaluateSymbol != null && optUrlAndEvaluateSymbol.length == 2 && !TextUtils.isEmpty(optUrlAndEvaluateSymbol[0])) {
                    this.mOptUrlMap.put(str2, optUrlAndEvaluateSymbol[0]);
                    this.mDnsOptHit = true;
                    String str3 = optUrlAndEvaluateSymbol[1];
                    this.mEvaluatorSymbol = str3;
                    if (TextUtils.isEmpty(str3)) {
                        this.mEvaluatorSymbol = "sdk_previous_dns";
                    }
                    AVLog.ioi("LiveCoreUploadBWProbe", "Dns optimize enabled and hit: optimized url " + optUrlAndEvaluateSymbol[0] + ", evaluate symbol " + optUrlAndEvaluateSymbol[1] + ".");
                    return;
                }
                AVLog.iow("LiveCoreUploadBWProbe", "Dns optimize enabled but missed.");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbe", "gopt8ur", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    private void parseParams() {
        TEBundle tEBundle;
        TEBundle tEBundle2 = new TEBundle();
        TEBundle tEBundle3 = new TEBundle();
        C0OZE uploadBWTestParams = getUploadBWTestParams();
        C0OYR bWProbeQuicParams = getBWProbeQuicParams();
        C0OZP pushBase = getPushBase();
        boolean z = true;
        if (this.mTransportOpt != null && (tEBundle = this.mUploadBWTestOpt) != null) {
            this.mEnableSendLogInfo = uploadBWTestParams.enalbeSendLogInfo;
            this.mFixNativeCrash = uploadBWTestParams.fixNativeCrash;
            this.mEnableNeptuneSessionId = uploadBWTestParams.enableNeptuneSessionId;
            tEBundle.setInt("upload_bw_test_time", uploadBWTestParams.bWTestTime);
            this.mUploadBWTestOpt.setInt("upload_bw_test_time_ms", uploadBWTestParams.bWTestTimeMS);
            this.mUploadBWTestOpt.setInt("packet_send_valid_time_ms", uploadBWTestParams.packetSendValidTimeMS);
            this.mUploadBWTestOpt.setInt("packet_send_valid_time_hybrid_thresh_ms", uploadBWTestParams.packetSendValidTimeHybridThreshMS);
            this.mUploadBWTestOpt.setInt("packet_send_valid_time_prober_thresh_ms", uploadBWTestParams.packetSendValidTimeProberThreshMS);
            this.mUploadBWTestOpt.setInt("upload_bw_probe_log_interval", uploadBWTestParams.logInterval);
            this.mUploadBWTestOpt.setInt("bottom_line_540p", uploadBWTestParams.bottomLine540p);
            this.mUploadBWTestOpt.setInt("bottom_line_720p", uploadBWTestParams.bottomLine720p);
            this.mUploadBWTestOpt.setInt("bottom_line_540p_bwe", uploadBWTestParams.BottomLine540pBwe);
            this.mUploadBWTestOpt.setInt("bottom_line_720p_bwe", uploadBWTestParams.BottomLine720pBwe);
            this.mUploadBWTestOpt.setInt("upload_bw_probe_bottom_level", uploadBWTestParams.BWProbeBottomLevel);
            this.mUploadBWTestOpt.setInt("upload_bw_probe_aim_level", uploadBWTestParams.BWProbeAimLevel);
            this.mUploadBWTestOpt.setString("upload_bw_probe_suggest_protocol", uploadBWTestParams.SuggestProtocol);
            this.mUploadBWTestOpt.setInt("upload_bw_probe_result_strategy", uploadBWTestParams.ResultStrategy);
            this.mUploadBWTestOpt.setInt("upload_bw_probe_result_strategy_passive", uploadBWTestParams.ResultStrategyPassive);
            this.mUploadBWTestOpt.setInt("upload_bw_probe_ewma_half_life", uploadBWTestParams.EwmaHalfLife);
            this.mUploadBWTestOpt.setDouble("upload_bw_probe_ewma_estimate", uploadBWTestParams.EwmaEstimate);
            this.mUploadBWTestOpt.setDouble("upload_bw_probe_ewma_weight", uploadBWTestParams.EwmaWeight);
            this.mUploadBWTestOpt.setDouble("upload_bw_probe_first_order_filter_param", uploadBWTestParams.FirstOrderFilterParam);
            this.mUploadBWTestOpt.setDouble("upload_bw_probe_confidence_param", uploadBWTestParams.ConfidenceParam);
            this.mUploadBWTestOpt.setDouble("upload_bw_probe_filtered_max_param", uploadBWTestParams.FilteredMaxParam);
            this.mUploadBWTestOpt.setInt("upload_bw_probe_useful_sample_count", uploadBWTestParams.UsefulThreshCount);
            this.mUploadBWTestOpt.setInt("upload_bw_probe_remove_count_top", uploadBWTestParams.RemoveCountTop);
            this.mUploadBWTestOpt.setInt("upload_bw_probe_remove_count_down", uploadBWTestParams.RemoveCountDown);
            this.mUploadBWTestOpt.setBool("upload_bw_probe_enable_high_rtt_opt", uploadBWTestParams.EnableHighRttOpt);
            this.mUploadBWTestOpt.setInt("upload_bw_probe_high_rtt_threshold_ms", uploadBWTestParams.HighRttThresholdMS);
            this.mUploadBWTestOpt.setDouble("upload_bw_probe_high_rtt_ratio", uploadBWTestParams.HighRttRatio);
            this.mUploadBWTestOpt.setBool("upload_bw_probe_enable_high_bw_opt", uploadBWTestParams.EnableHighBwOpt);
            this.mUploadBWTestOpt.setInt("upload_bw_probe_high_bw_threshold_kbps", uploadBWTestParams.HighBwThresholdKbps);
            this.mUploadBWTestOpt.setBool("upload_bw_probe_enable_short_probe_opt", uploadBWTestParams.EnableShortProbeOpt);
            this.mUploadBWTestOpt.setInt("upload_bw_probe_log_interval_ms", uploadBWTestParams.logIntervalMS);
            this.mUploadBWTestOpt.setInt("upload_bw_probe_report_bbr_info", uploadBWTestParams.ReportBbrInfo);
            this.mUploadBWTestOpt.setBool("FixDuplicateRegisterError", uploadBWTestParams.fixDuplicateRegisterError);
            this.mUploadBWTestOpt.setInt("pre_push_stream_threshold", uploadBWTestParams.prePushStreamThreshold);
            this.mUploadBWTestOpt.setDouble("pre_push_stream_drop_frame_range", uploadBWTestParams.prePushStreamDropFrameRange);
            this.mUploadBWTestOpt.setInt("pre_push_stream_fps", pushBase.fps);
            this.mUploadBWTestOpt.setInt("pre_push_stream_bitrate", pushBase.defaultBitrate);
            this.mTransportOpt.setLong("rtmp_init_video_bitrate", uploadBWTestParams.defaultBitrate);
            this.mTransportOpt.setLong("rtmp_max_video_bitrate", uploadBWTestParams.maxBitrate);
            this.mTransportOpt.setLong("rtmp_min_video_bitrate", uploadBWTestParams.minBitrate);
            this.mTransportOpt.setString("video_type", uploadBWTestParams.vCodec);
            this.mTransportOpt.setBool("video_enable_accelera", uploadBWTestParams.useHardwareEncode);
            this.mTransportOpt.setString("liveio_settings", pushBase.liveioSettings);
            try {
                this.mTransportOpt.setBool("disableAVSyncCheckOpt", JSONObjectProtectorUtils.getJSONObject(this.mSdkParams, "PushBase").optBoolean("disableAVSyncCheckOpt", false));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbe", "pap", "java/lang/Exception", ProfileManager.VERSION);
                this.mTransportOpt.setBool("disableAVSyncCheckOpt", true);
            }
            tEBundle2.setInt("open_timeout", uploadBWTestParams.openTimeOut);
            tEBundle2.setInt("drop_video_frame_threshold_B", uploadBWTestParams.dropVideoFrameThresholdB);
            tEBundle2.setInt("enable_refactor_report_net_info", 1);
            tEBundle2.setInt("log_interval_ms", uploadBWTestParams.logIntervalMS);
            tEBundle2.setInt("fix_speed_probe_anr", uploadBWTestParams.fixTransportInvoke);
            this.mTransportOpt.setBundle("rtmp_cache_cfg", tEBundle2);
            if (NumberInit.isDefined(Integer.valueOf(bWProbeQuicParams.LJIJ()))) {
                tEBundle3.setInt("init_cwnd", bWProbeQuicParams.LJIJ());
            }
            if (NumberInit.isDefined(Integer.valueOf(bWProbeQuicParams.LJJIIZI()))) {
                tEBundle3.setInt("quic_version", bWProbeQuicParams.LJJIIZI());
            }
            if (NumberInit.isDefined(Integer.valueOf(bWProbeQuicParams.LJIJJ()))) {
                tEBundle3.setInt("init_quic_type", bWProbeQuicParams.LJIJJ());
            }
            if (NumberInit.isDefined(Integer.valueOf(bWProbeQuicParams.LJ()))) {
                tEBundle3.setInt("congestion_type", bWProbeQuicParams.LJ());
            }
            if (NumberInit.isDefined(Integer.valueOf(bWProbeQuicParams.LJIILIIL()))) {
                tEBundle3.setInt("enable_bbrinfo_report", bWProbeQuicParams.LJIILIIL());
            }
            if (this.mContext != null && NumberInit.isDefined(Integer.valueOf(bWProbeQuicParams.LJIIL()))) {
                new StringBuilder();
                tEBundle3.setString("scfg_address", O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.mContext.getApplicationContext()).getAbsolutePath(), File.separator, "pushstream.scfg"));
            }
            JSONObject jSONObjectLJJIIJZLJL = bWProbeQuicParams.LJJIIJZLJL();
            if (jSONObjectLJJIIJZLJL != null) {
                tEBundle3.setString("quic_config_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIIJZLJL));
            }
            JSONObject jSONObjectLIZJ = bWProbeQuicParams.LIZJ();
            if (jSONObjectLIZJ != null) {
                tEBundle3.setString("bw_probe_opt_cfg", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ));
            }
            JSONObject jSONObjectLJJIIZ = bWProbeQuicParams.LJJIIZ();
            if (jSONObjectLJJIIZ != null) {
                tEBundle3.setString("quic_engine_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIIZ));
            }
            this.mTransportOpt.setBundle("quic_params", tEBundle3);
        }
        LiveCoreUploadBWProbeLogService liveCoreUploadBWProbeLogService = this.mLiveCoreUploadBWProbeLogService;
        if (liveCoreUploadBWProbeLogService != null) {
            liveCoreUploadBWProbeLogService.setFixBWProbeNanoTimeAnrType(uploadBWTestParams.fixBWProbeNanoTimeAnrType);
        }
        C0OYZ nodeOptParams = getNodeOptParams();
        if (nodeOptParams != null) {
            boolean zLJFF = nodeOptParams.LJFF();
            this.mStrategyDnsOptOpen = zLJFF;
            if (zLJFF && this.mOptUrlMap == null) {
                this.mOptUrlMap = new HashMap<>();
                AVLog.ioe("LiveCoreUploadBWProbe", "dostart mOptUrlMap is not null");
            }
        }
        if (this.mDns == null && !this.mStrategyDnsOptOpen) {
            z = false;
        }
        this.mDnsOptOpen = z;
        this.mDnsOptHit = false;
        this.mEvaluatorSymbol = "";
    }

    public void setProjectKey(String str) {
        this.mProjectKey = str;
    }

    public void setStreamUniqueIdentifier(String str) {
        this.mStreamUuid = str;
    }

    private void SendLogInfo(String str) {
        RTMPUploadBWProbe rTMPUploadBWProbe = this.mRtmpUploadBWProbe;
        if (rTMPUploadBWProbe != null) {
            rTMPUploadBWProbe.SendLogInfo(str);
        }
    }

    public int startBWTest(String str) {
        return startBWTest(str, true, "empty", "empty");
    }

    public void setContext(Context context) {
        Context applicationContext;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        this.mContext = applicationContext;
        TransportContextUtils.initContext(applicationContext);
    }

    private String getDisPatchedUrl(String str) {
        if (isRtsUrl(str)) {
            return str;
        }
        String str2 = this.mPushUrlPrefix;
        int i = this.mRtmpPort;
        if (str2.length() > 0 && i > 0) {
            String urlPrefixAndPort = setUrlPrefixAndPort(str2, i, str);
            if (tryLoadQuicLibrary(urlPrefixAndPort)) {
                return urlPrefixAndPort;
            }
        }
        return str;
    }

    private boolean isRtsUrl(String str) {
        String[] strArrSplit;
        if (str == null || (strArrSplit = str.split("\\?")) == null || strArrSplit.length < 1) {
            return false;
        }
        return strArrSplit[0].contains(".sdp");
    }

    public void setLogMonitor(ILogMonitor iLogMonitor) {
        this.mLogMonitor = iLogMonitor;
        this.mLogUploader = new ILogUploader() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbe.1
            @Override // com.ss.avframework.livestreamv2.log.ILogUploader
            public void uploadLog(JSONObject jSONObject) {
                LiveCoreUploadBWProbe.this.mLogMonitor.onLogMonitor("live_client_monitor_log", jSONObject);
            }
        };
        ILogUploader iLogUploader = this.mLogUploader;
        if (this.mLiveCoreUploadBWProbeLogService == null && iLogUploader != null) {
            this.mLiveCoreUploadBWProbeLogService = new LiveCoreUploadBWProbeLogService(this, null, iLogUploader);
        }
    }

    private void bWProbeFailUploadResult(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bwProbeState", 2);
            jSONObject.put("bwProbeFailReason_", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbe", "bWProbeFailUploadResult", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AVLog.logKibanaEventJson(4, "LiveCoreUploadBWProbe", "bw_probe", true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null);
    }

    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    private boolean tryLoadQuicLibrary(String str) {
        ?? r1;
        if (!str.startsWith("rtmpq")) {
            return false;
        }
        try {
            if (LibraryLoader.loadLibrary("vcbasekit") && LibraryLoader.loadLibrary("ttquic")) {
                r1 = 1;
                AVLog.ioi("LiveCoreUploadBWProbe", "ttquic lib is load success");
            } else {
                r1 = 0;
                AVLog.ioi("LiveCoreUploadBWProbe", "ttquic lib is load fail");
            }
            this.mQuicFlag = r1;
            return r1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.co.LiveCoreUploadBWProbe", "trloqui5lib", "java/lang/Throwable", ProfileManager.VERSION);
            this.mQuicFlag = 0;
            AVLog.ioi("LiveCoreUploadBWProbe", "ttquic lib is load failed，change to nomal tcp");
            return false;
        }
    }

    public void setDns(final IDns iDns) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" setDns(), dns: ");
        sb.append(iDns);
        AVLog.logKibana(4, "LiveCoreUploadBWProbe", StringBuilderCache.release(sb), null);
        Handler handler = this.mWorkThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbe.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    LiveCoreUploadBWProbe liveCoreUploadBWProbe = LiveCoreUploadBWProbe.this;
                    IDns iDns2 = iDns;
                    liveCoreUploadBWProbe.mDns = iDns2;
                    if (iDns2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    liveCoreUploadBWProbe.mDnsOptOpen = z;
                    liveCoreUploadBWProbe.mOptUrlMap = new HashMap<>();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("execute setDns, mDnsOptOpen ");
                    sb2.append(LiveCoreUploadBWProbe.this.mDnsOptOpen);
                    AVLog.logKibana(5, "LiveCoreUploadBWProbe", StringBuilderCache.release(sb2), null);
                }
            });
        }
    }

    public void setupSdkParams(String str) {
        AVLog.logKibana(4, "LiveCoreUploadBWProbe", O.C("setupSdkParams(), sdkParams: ", str), null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            C631470Oj0.LIZ(jSONObject, C0OZF.class, this.mSdkSetting);
            this.mSdkParams = jSONObject;
            parseParams();
            parseUrlPrefixAndPort();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbe", "set3sdp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            AVLog.logKibana(6, "TinyJson", "parse sdkParams json failed", e);
        }
    }

    public int startPrePushStream(String str) {
        if (TextUtils.isEmpty(str)) {
            RTMPUploadBWProbe.Listener listener = this.mListener;
            if (listener != null) {
                listener.onMessage(2, -2, 0L, null);
            }
            return -1;
        }
        if (isRtsUrl(str)) {
            RTMPUploadBWProbe.Listener listener2 = this.mListener;
            if (listener2 != null) {
                listener2.onMessage(2, -3, 0L, null);
            }
            return -1;
        }
        return startBWTestInternal(str, 2, "empty", "empty");
    }

    public LiveCoreUploadBWProbe(RTMPUploadBWProbe.Listener listener) {
        this.mListener = null;
        this.mListener = listener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCoreUploadBWProbe.<init>: listener ");
        sb.append(listener);
        AVLog.ioi("LiveCoreUploadBWProbe", StringBuilderCache.release(sb));
        SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread("LSUploadBWProbeThread");
        this.mWorkThread = safeHandlerThreadLockThread;
        ThreadMethodProxy.start(safeHandlerThreadLockThread);
        this.mWorkThreadHandler = this.mWorkThread.getHandler();
    }

    private boolean isNodeOptDisabled(String str) {
        C0OYZ nodeOptParams = getNodeOptParams();
        if (nodeOptParams == null) {
            return false;
        }
        String str2 = this.mPushUrlPrefix;
        if (str2.length() > 0 && this.mRtmpPort > 0) {
            str = str2;
        }
        if ((!str.startsWith("rtmp://") || !NumberInit.isDefined(Integer.valueOf(nodeOptParams.LIZJ())) || nodeOptParams.LIZJ() != 0) && ((!str.startsWith("rtmps://") || !NumberInit.isDefined(Integer.valueOf(nodeOptParams.LJ())) || nodeOptParams.LJ() != 0) && (!str.startsWith("rtmpq://") || !NumberInit.isDefined(Integer.valueOf(nodeOptParams.LIZLLL())) || nodeOptParams.LIZLLL() != 0))) {
            return false;
        }
        return true;
    }

    public void appendNodeOptimizedInfo(long j) throws JSONException {
        int iLJI;
        boolean zLIZIZ;
        boolean zLJFF;
        String str;
        String str2;
        boolean z;
        int i;
        HashMap<String, List<String>> map = this.mPreparedIpList;
        if (getNodeOptParams() != null) {
            zLIZIZ = getNodeOptParams().LIZIZ();
            zLJFF = getNodeOptParams().LJFF();
            iLJI = getNodeOptParams().LJI();
        } else {
            iLJI = -1;
            zLIZIZ = false;
            zLJFF = false;
        }
        if (!this.mDnsOptOpen) {
            str = "";
            str2 = "";
            z = false;
        } else {
            z = this.mDnsOptHit;
            str = this.mEvaluatorSymbol;
            str2 = this.mRequestId;
        }
        JSONObject jSONObject = this.mStrategynodeOptimizerInfos;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("node_optimize_info", new JSONObject().put("hit_node_optimize", z).put("evaluator_symbol", str).put("enable_node_probe_poll", zLIZIZ).put("node_probe_ips", map).put("enable_strategy_node_opt", zLJFF).put("request_id", str2).put("strategy_node_optimizer_infos", jSONObject));
            if (this.mEnableSendLogInfo) {
                if (str2.equals("")) {
                    str2 = "a";
                }
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObjectPut = this.mNodeOptimizeInfo.put("hit_node_optimize", z).put("enable_node_probe_poll", zLIZIZ).put("request_id", str2);
                if (zLJFF) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObjectPut.put("strategy", i).put("timeout_ms", iLJI).put("timecost_ms", (int) (System.currentTimeMillis() - j));
                jSONObject3.put("quic_load_succ", getQuicFlag());
                jSONObject3.put("node_optimize_info", this.mNodeOptimizeInfo);
                SendLogInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbe", "apnodopt8i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AVLog.logKibana(4, "LiveCoreUploadBWProbe", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), null);
    }

    public int startBWTest(String str, boolean z) {
        return startBWTest(str, z, "empty", "empty");
    }

    private String getNodeOptResultFromStrategySDK(String str, String str2) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        String strOptString = null;
        this.mStrategynodeOptimizerInfos = null;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("host", str);
            jSONObject.put("stream_session_vv_id", getLiveStreamUrl());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbe", "gnodoptresfstr3sdk", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        getNodeOptParams();
        JSONObject jSONObject2 = (JSONObject) LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(1, 13, null, jSONObject);
        this.mStrategynodeOptimizerInfos = jSONObject2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get strategy node optimizer infos: ");
        sb.append(jSONObject2);
        AVLog.ioi("LiveCoreUploadBWProbe", StringBuilderCache.release(sb));
        if (jSONObject2 != null) {
            if (jSONObject2.has("Ip")) {
                strOptString = jSONObject2.optString("Ip");
            }
            if (jSONObject2.has("RemoteResult") && this.mPreparedIpList != null && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("RemoteResult")) != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i));
                }
                this.mPreparedIpList.put(str2, arrayList);
            }
            if (jSONObject2.has("RequestId")) {
                this.mRequestId = jSONObject2.optString("RequestId");
            }
            if (jSONObject2.has("EvaluatorSymbol")) {
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("EvaluatorSymbol");
                this.mEvaluatorSymbolMap = jSONObjectOptJSONObject;
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(strOptString)) {
                    this.mEvaluatorSymbol = this.mEvaluatorSymbolMap.optString(strOptString);
                }
            }
        }
        return strOptString;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b A[LOOP:0: B:6:0x001b->B:20:0x003b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0044 A[EDGE_INSN: B:97:0x0044->B:24:0x0044 BREAK  A[LOOP:0: B:6:0x001b->B:20:0x003b], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String[] getOptUrlAndEvaluateSymbol(com.ss.optimizer.live.sdk.dns.IDns r18, java.lang.String r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbe.getOptUrlAndEvaluateSymbol(com.ss.optimizer.live.sdk.dns.IDns, java.lang.String):java.lang.String[]");
    }

    private String setUrlPrefixAndPort(String str, int i, String str2) {
        String strSubstring;
        int iIndexOf = str2.indexOf("://");
        if (iIndexOf > 0) {
            str2 = str2.substring(iIndexOf + 3);
        }
        int iIndexOf2 = str2.indexOf("/", 0);
        int iIndexOf3 = str2.indexOf(Constants.COLON_SEPARATOR, 0);
        if (iIndexOf2 > 0) {
            if (iIndexOf3 <= 0) {
                iIndexOf3 = iIndexOf2;
            }
            String strSubstring2 = str2.substring(0, iIndexOf3);
            strSubstring = str2.substring(iIndexOf2);
            str2 = strSubstring2;
        } else {
            strSubstring = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(i);
        sb.append(strSubstring);
        return StringBuilderCache.release(sb);
    }

    public int startBWTest(String str, boolean z, String str2, String str3) {
        this.mStartInternalTimer = z;
        return startBWTestInternal(str, 1, str2, str3);
    }

    public int startBWTestInternal(final String str, final int i, final String str2, final String str3) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startBWTest(), url : ");
        sb.append(str);
        AVLog.logKibana(4, "LiveCoreUploadBWProbe", StringBuilderCache.release(sb), null);
        if (str != null && !TextUtils.isEmpty(str)) {
            if (isRtsUrl(str)) {
                if (this.mListener != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(MiPushCommandMessage.KEY_REASON, 205);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCoreUploadBWProbe", "stbwtesint1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    this.mListener.onMessage(2, 0, 0L, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    bWProbeFailUploadResult(205);
                }
                return -1;
            }
            if (this.mSdkParams == null) {
                if (this.mListener != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put(MiPushCommandMessage.KEY_REASON, 209);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.av.liv2.co.LiveCoreUploadBWProbe", "stbwtesint1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    this.mListener.onMessage(2, 0, 0L, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    bWProbeFailUploadResult(209);
                }
                return -1;
            }
            if (!this.mFixNativeCrash) {
                if (this.mListener != null) {
                    this.mRtmpUploadBWProbe = new RTMPUploadBWProbe(getPushBase().rtmpLockOpt, getUploadBWTestParams().enableTransportMutex, this.mListener);
                }
                if (this.mRtmpUploadBWProbe == null) {
                    return -1;
                }
            }
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbe.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    LiveCoreUploadBWProbe liveCoreUploadBWProbe = LiveCoreUploadBWProbe.this;
                    if (liveCoreUploadBWProbe.mRtmpUploadBWProbe == null && liveCoreUploadBWProbe.mFixNativeCrash && liveCoreUploadBWProbe.mListener != null) {
                        liveCoreUploadBWProbe.mRtmpUploadBWProbe = new RTMPUploadBWProbe(liveCoreUploadBWProbe.getPushBase().rtmpLockOpt, LiveCoreUploadBWProbe.this.getUploadBWTestParams().enableTransportMutex, LiveCoreUploadBWProbe.this.mListener);
                    }
                    LiveCoreUploadBWProbe liveCoreUploadBWProbe2 = LiveCoreUploadBWProbe.this;
                    if (liveCoreUploadBWProbe2.mRtmpUploadBWProbe != null) {
                        liveCoreUploadBWProbe2.mUri = str;
                        liveCoreUploadBWProbe2.setStreamUniqueIdentifier(liveCoreUploadBWProbe2.getStreamId());
                        LiveCoreUploadBWProbe.this.updateUrlPriority();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        LiveCoreUploadBWProbe.this.getOptimizedUrl();
                        LiveCoreUploadBWProbe.this.appendNodeOptimizedInfo(jCurrentTimeMillis);
                        LiveCoreUploadBWProbe.this.setUrlParams();
                        LiveCoreUploadBWProbe liveCoreUploadBWProbe3 = LiveCoreUploadBWProbe.this;
                        JSONObject jSONObject3 = liveCoreUploadBWProbe3.mSdkParams;
                        if (jSONObject3 != null) {
                            liveCoreUploadBWProbe3.mRtmpUploadBWProbe.setParameter(liveCoreUploadBWProbe3.mUploadBWTestOpt, liveCoreUploadBWProbe3.mTransportOpt, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("setParameter mUploadBWTestOpt: ");
                            sb2.append(LiveCoreUploadBWProbe.this.mUploadBWTestOpt.toString());
                            sb2.append(" , mTransportOpt: ");
                            sb2.append(LiveCoreUploadBWProbe.this.mTransportOpt.toString());
                            sb2.append(" , mSdkParams : ");
                            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LiveCoreUploadBWProbe.this.mSdkParams));
                            AVLog.logKibana(4, "LiveCoreUploadBWProbe", StringBuilderCache.release(sb2), null);
                        }
                        String liveStreamUrl = LiveCoreUploadBWProbe.this.getLiveStreamUrl();
                        int i2 = i;
                        if (i2 != 1) {
                            if (i2 == 2) {
                                LiveCoreUploadBWProbe.this.mRtmpUploadBWProbe.startPrePushStream(liveStreamUrl);
                            }
                        } else {
                            LiveCoreUploadBWProbe liveCoreUploadBWProbe4 = LiveCoreUploadBWProbe.this;
                            liveCoreUploadBWProbe4.mRtmpUploadBWProbe.startBWTest(liveStreamUrl, liveCoreUploadBWProbe4.mStartInternalTimer, str2, str3);
                        }
                    }
                }
            });
            return 0;
        }
        if (this.mListener != null) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put(MiPushCommandMessage.KEY_REASON, 204);
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.av.liv2.co.LiveCoreUploadBWProbe", "stbwtesint1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
            this.mListener.onMessage(2, 0, 0L, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            bWProbeFailUploadResult(204);
        }
        return -1;
    }
}
