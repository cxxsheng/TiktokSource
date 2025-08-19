package com.ss.avframework.livestreamv2.utils;

import android.os.Handler;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bmf_mods_api.MotionSenseAPI;
import com.bytedance.bmf_mods_api.SitiAPI;
import com.bytedance.bmf_mods_api.TdiLiteStrategyAPI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class BmfSITICalculator {
    public boolean enableMotionSense;
    public boolean enableSitiLog;
    public boolean enableTdiLite;
    public Handler mGLHandler;
    public MotionSenseAPI mMotionSense;
    public volatile float mMotionSenseInitTime;
    public volatile int mMotionSenseLastCode;
    public int mMotionSenseLogState;
    public volatile boolean mMotionSenseProcessMustStop;
    public volatile float mMotionSenseProcessTime;
    public volatile float mMotionSenseResult;
    public volatile float mRealFps;
    public SitiAPI mSiti;
    public boolean mSitiEnableDownSampling;
    public TdiLiteStrategyAPI mTdiLite;
    public volatile int mTdiLiteLastCode;
    public volatile boolean mTdiLiteProcessMustStop;
    public final String TAG = "BmfSITICalculator";
    public volatile int mframesCountsCalcSiti = 25;
    public int mSitiInitResult = -1;
    public int mMotionSenseInitResult = -1;
    public volatile double[] mSi = new double[9];
    public volatile double[] mTi = new double[18];
    public float[] mSitiDownSamplingRatioList = new float[4];
    public int[] mTdiLiteRecommendFps = new int[5];
    public float mSitiDownSamplingRatio = 1.0f;
    public volatile int mRealWidth = OpenOptimizeTakePhotoMaxW.OPTION_W;
    public volatile int mRealHeight = OpenOptimizeTakePhotoMaxH.OPTION_H;
    public int mTdiLiteInitResult = -1;
    public volatile int mTdiLiteResultIndex = -1;
    public volatile int mTdiLiteResultWidth = -1;
    public volatile int mTdiLiteResultHeight = -1;
    public volatile int mTdiLiteResultMotionLevel = -1;
    public volatile int mTdiLiteResultCategory = -1;
    public volatile float mTdiLiteResultScore = -1.0f;

    public int getTargetMinFps() {
        if (this.mTdiLiteResultCategory >= 0) {
            int i = this.mTdiLiteResultCategory;
            int[] iArr = this.mTdiLiteRecommendFps;
            if (i <= iArr.length - 1 && iArr[this.mTdiLiteResultCategory] > 0 && this.mTdiLiteRecommendFps[this.mTdiLiteResultCategory] <= 60) {
                return this.mTdiLiteRecommendFps[this.mTdiLiteResultCategory];
            }
            return 15;
        }
        return 15;
    }

    public synchronized void release() {
        SitiAPI sitiAPI = this.mSiti;
        if (sitiAPI != null) {
            sitiAPI.Free();
            this.mSiti = null;
        }
        MotionSenseAPI motionSenseAPI = this.mMotionSense;
        if (motionSenseAPI != null) {
            motionSenseAPI.Free();
            this.mMotionSense = null;
        }
        TdiLiteStrategyAPI tdiLiteStrategyAPI = this.mTdiLite;
        if (tdiLiteStrategyAPI != null) {
            tdiLiteStrategyAPI.Free();
            this.mTdiLite = null;
        }
    }

    public JSONObject getMotionSenseStatus() throws JSONException {
        if (this.enableMotionSense && this.mSi.length >= 9 && this.mTi.length >= 9) {
            JSONObject jSONObject = new JSONObject();
            String str = String.format("[%f, %f, %f, %f]", Double.valueOf(this.mSi[0]), Double.valueOf(this.mSi[3]), Double.valueOf(this.mSi[5]), Double.valueOf(this.mSi[8]));
            String str2 = String.format("[%f, %f, %f, %f, %f]", Double.valueOf(this.mTi[0]), Double.valueOf(this.mTi[3]), Double.valueOf(this.mTi[5]), Double.valueOf(this.mTi[6]), Double.valueOf(this.mTi[8]));
            try {
                jSONObject.put("lase_code", this.mMotionSenseLastCode);
                jSONObject.put("result", this.mMotionSenseResult);
                jSONObject.put("init_time", this.mMotionSenseInitTime);
                jSONObject.put("process_time", this.mMotionSenseProcessTime);
                jSONObject.put("real_fps", NumberUtils.setPrecision(this.mRealFps, 2));
                jSONObject.put("enable", this.enableMotionSense);
                jSONObject.put("log_state", this.mMotionSenseLogState);
                jSONObject.put("frame_num", this.mframesCountsCalcSiti);
                jSONObject.put("si", str);
                jSONObject.put("ti", str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.BmfSITICalculator", "getMotionSenseStatus", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
        }
        return null;
    }

    public JSONObject getTdiLiteStatus() throws JSONException {
        if (this.enableTdiLite) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("lase_code", this.mTdiLiteLastCode);
                jSONObject.put("init_result", this.mTdiLiteInitResult);
                jSONObject.put("input_width", this.mRealWidth);
                jSONObject.put("input_height", this.mRealHeight);
                jSONObject.put("enable_down_sampling", this.mSitiEnableDownSampling);
                jSONObject.put("down_sampling_ratio", this.mSitiDownSamplingRatio);
                jSONObject.put("enable", this.enableTdiLite);
                jSONObject.put("result_index", this.mTdiLiteResultIndex);
                jSONObject.put("result_width", this.mTdiLiteResultWidth);
                jSONObject.put("result_height", this.mTdiLiteResultHeight);
                jSONObject.put("result_motion_level", this.mTdiLiteResultMotionLevel);
                jSONObject.put("result_category", this.mTdiLiteResultCategory);
                jSONObject.put("result_score", this.mTdiLiteResultScore);
                jSONObject.put("enable", this.enableTdiLite);
                jSONObject.put("frame_num", this.mframesCountsCalcSiti);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.BmfSITICalculator", "getTdiLiteStatus", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
        }
        return null;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00b0 -> B:35:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00bb -> B:35:0x00c1). Please report as a decompilation issue!!! */
    public BmfSITICalculator() {
        try {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bmf_mods.Siti").getConstructor(new Class[0]).newInstance(new Object[0]);
                if (objNewInstance instanceof SitiAPI) {
                    this.mSiti = (SitiAPI) objNewInstance;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.ut.BmfSITICalculator", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                AVLog.ioe("BmfSITICalculator", "create SITI instance error");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.BmfSITICalculator", "<i", "java/lang/Exception", ProfileManager.VERSION);
            AVLog.ioe("BmfSITICalculator", "get SITI class error");
        }
        try {
            try {
                Object objNewInstance2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bmf_mods.MotionSense").getConstructor(new Class[0]).newInstance(new Object[0]);
                if (objNewInstance2 instanceof MotionSenseAPI) {
                    this.mMotionSense = (MotionSenseAPI) objNewInstance2;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MotionSense instance type error: ");
                    sb.append(objNewInstance2);
                    onError(-3, "BmfSITICalculator", StringBuilderCache.release(sb), null);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.av.liv2.ut.BmfSITICalculator", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                onError(-4, "BmfSITICalculator", "create MotionSenseAPI instance error", null);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.av.liv2.ut.BmfSITICalculator", "<i", "java/lang/Exception", ProfileManager.VERSION);
            onError(-2, "BmfSITICalculator", "get MotionSenseAPI class reflect error", e2);
        }
        try {
            try {
                Object objNewInstance3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bmf_mods.TdiLiteStrategy").getConstructor(new Class[0]).newInstance(new Object[0]);
                if (objNewInstance3 instanceof TdiLiteStrategyAPI) {
                    this.mTdiLite = (TdiLiteStrategyAPI) objNewInstance3;
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TdiLiteStrategy instance type error: ");
                sb2.append(objNewInstance3);
                onTdiError(-5, "BmfSITICalculator", StringBuilderCache.release(sb2), null);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.av.liv2.ut.BmfSITICalculator", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                onTdiError(-6, "BmfSITICalculator", "create TdiLiteStrategyAPI instance error", null);
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.av.liv2.ut.BmfSITICalculator", "<i", "java/lang/Exception", ProfileManager.VERSION);
            onTdiError(-2, "BmfSITICalculator", "get MotionSenseAPI class reflect error", e3);
        }
    }

    public JSONObject getSitiStatus() throws JSONException {
        if (this.enableSitiLog && this.mSi.length >= 9 && this.mTi.length >= 18) {
            JSONObject jSONObject = new JSONObject();
            String str = String.format("[%f, %f, %f, %f, %f, %f, %f, %f, %f]", Double.valueOf(this.mSi[0]), Double.valueOf(this.mSi[1]), Double.valueOf(this.mSi[2]), Double.valueOf(this.mSi[3]), Double.valueOf(this.mSi[4]), Double.valueOf(this.mSi[5]), Double.valueOf(this.mSi[6]), Double.valueOf(this.mSi[7]), Double.valueOf(this.mSi[8]));
            String str2 = String.format("[%f, %f, %f, %f, %f, %f, %f, %f, %f, %f, %f, %f, %f, %f, %f, %f, %f, %f]", Double.valueOf(this.mTi[0]), Double.valueOf(this.mTi[1]), Double.valueOf(this.mTi[2]), Double.valueOf(this.mTi[3]), Double.valueOf(this.mTi[4]), Double.valueOf(this.mTi[5]), Double.valueOf(this.mTi[6]), Double.valueOf(this.mTi[7]), Double.valueOf(this.mTi[8]), Double.valueOf(this.mTi[9]), Double.valueOf(this.mTi[10]), Double.valueOf(this.mTi[11]), Double.valueOf(this.mTi[12]), Double.valueOf(this.mTi[13]), Double.valueOf(this.mTi[14]), Double.valueOf(this.mTi[15]), Double.valueOf(this.mTi[16]), Double.valueOf(this.mTi[17]));
            try {
                jSONObject.put("enable_down_sampling", this.mSitiEnableDownSampling);
                jSONObject.put("down_sampling_ratio", this.mSitiDownSamplingRatio);
                jSONObject.put("si", str);
                jSONObject.put("ti", str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.BmfSITICalculator", "getSitiStatus", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
        }
        return null;
    }

    public void setRealFps(float f) {
        this.mRealFps = f;
    }

    public void Init(TEBundle tEBundle) {
        final String string;
        final String string2;
        final String string3;
        int i;
        final int i2;
        final int i3;
        final int i4;
        final int i5;
        final int i6;
        final int i7;
        final int i8;
        final int i9;
        final int i10;
        final int i11;
        final int i12;
        final int i13;
        final int i14;
        final int i15;
        if (this.mGLHandler == null) {
            this.mGLHandler = GLThreadManager.getMainGlHandle();
        }
        final String string4 = "";
        final int i16 = 1088;
        final int i17 = 1920;
        final String string5 = "0.05|0.75|0.85|0.01|0.02|0.0015|0.014|0.02|0.33|0.35|0.5|0.007|0.01|0.00039|0.05|0.125|5|5|5|5|5|5|5|5";
        String string6 = "15|20|25";
        String string7 = "0.5|0.667|0.889|1";
        if (tEBundle == null) {
            string = "";
            string2 = "";
            string3 = "";
            i16 = 1088;
            i = 0;
            i2 = 11;
            i3 = 0;
            i4 = 1;
            i5 = 1;
            i6 = 3;
            i7 = 10;
            i8 = 1;
            i9 = 0;
            i10 = 11;
            i11 = 0;
            i12 = 2;
            i13 = 0;
            i14 = 0;
            i17 = 1920;
            i15 = 3;
        } else {
            if (tEBundle.contains("algo_type")) {
                i2 = tEBundle.getInt("algo_type");
            } else {
                i2 = 11;
            }
            if (tEBundle.contains("backend")) {
                i15 = tEBundle.getInt("backend");
            } else {
                i15 = 3;
            }
            if (tEBundle.contains("pool_size")) {
                i6 = tEBundle.getInt("pool_size");
            } else {
                i6 = 3;
            }
            if (tEBundle.contains("max_width")) {
                i16 = tEBundle.getInt("max_width");
            }
            if (tEBundle.contains("max_height")) {
                i17 = tEBundle.getInt("max_height");
            }
            if (!tEBundle.contains("program_cache")) {
                string = "";
            } else {
                string = tEBundle.getString("program_cache");
            }
            if (tEBundle.contains("data_process_type")) {
                i3 = tEBundle.getInt("data_process_type");
            } else {
                i3 = 0;
            }
            if (tEBundle.contains("thread_count")) {
                i4 = tEBundle.getInt("thread_count");
            } else {
                i4 = 1;
            }
            if (tEBundle.contains("frames_counts_calc_siti")) {
                this.mframesCountsCalcSiti = tEBundle.getInt("frames_counts_calc_siti");
            }
            if (tEBundle.contains("siti_flag")) {
                i5 = tEBundle.getInt("siti_flag");
            } else {
                i5 = 1;
            }
            if (tEBundle.contains("enable_siti_log")) {
                this.enableSitiLog = tEBundle.getBool("enable_siti_log");
            }
            if (tEBundle.contains("enable_motion_sense")) {
                this.enableMotionSense = tEBundle.getBool("enable_motion_sense");
            }
            if (tEBundle.contains("enable_tdi_lite")) {
                this.enableTdiLite = tEBundle.getBool("enable_tdi_lite");
            }
            if (tEBundle.contains("motion_sense_algo_type")) {
                i7 = tEBundle.getInt("motion_sense_algo_type");
            } else {
                i7 = 10;
            }
            if (tEBundle.contains("motion_sense_num_threads")) {
                i8 = tEBundle.getInt("motion_sense_num_threads");
            } else {
                i8 = 1;
            }
            if (tEBundle.contains("motion_sense_bytenn_forward_type")) {
                i9 = tEBundle.getInt("motion_sense_bytenn_forward_type");
            } else {
                i9 = 0;
            }
            if (!tEBundle.contains("motion_sense_model_path")) {
                string2 = "";
            } else {
                string2 = tEBundle.getString("motion_sense_model_path");
            }
            if (tEBundle.contains("motion_sense_log_state")) {
                i = tEBundle.getInt("motion_sense_log_state");
            } else {
                i = 0;
            }
            if (tEBundle.contains("motion_sense_reserved_param")) {
                i13 = tEBundle.getInt("motion_sense_reserved_param");
            } else {
                i13 = 0;
            }
            if (tEBundle.contains("video_width")) {
                this.mRealWidth = tEBundle.getInt("video_width");
            }
            if (tEBundle.contains("video_height")) {
                this.mRealHeight = tEBundle.getInt("video_height");
            }
            if (tEBundle.contains("tdi_lite_recommend_fps")) {
                string6 = tEBundle.getString("tdi_lite_recommend_fps");
            }
            if (tEBundle.contains("tdi_lite_algo_type")) {
                i10 = tEBundle.getInt("tdi_lite_algo_type");
            } else {
                i10 = 11;
            }
            if (tEBundle.contains("tdi_lite_bytenn_forward_type")) {
                i11 = tEBundle.getInt("tdi_lite_bytenn_forward_type");
            } else {
                i11 = 0;
            }
            if (tEBundle.contains("tdi_lite_fps_strategy_id")) {
                i12 = tEBundle.getInt("tdi_lite_fps_strategy_id");
            } else {
                i12 = 2;
            }
            if (tEBundle.contains("tdi_lite_str_params_threshold")) {
                string5 = tEBundle.getString("tdi_lite_str_params_threshold");
            }
            if (!tEBundle.contains("tdi_lite_model_path")) {
                string3 = "";
            } else {
                string3 = tEBundle.getString("tdi_lite_model_path");
            }
            if (tEBundle.contains("tdi_lite_model_name")) {
                string4 = tEBundle.getString("tdi_lite_model_name");
            }
            if (tEBundle.contains("tdi_lite_reserved_param")) {
                i14 = tEBundle.getInt("tdi_lite_reserved_param");
            } else {
                i14 = 0;
            }
            if (tEBundle.contains("feature_down_sampling")) {
                this.mSitiEnableDownSampling = tEBundle.getBool("feature_down_sampling");
            }
            if (tEBundle.contains("feature_down_sampling_ratio")) {
                string7 = tEBundle.getString("feature_down_sampling_ratio");
            }
        }
        this.mMotionSenseLogState = i;
        String[] strArrSplit = string6.split("\\|");
        int[] iArr = this.mTdiLiteRecommendFps;
        if (iArr != null && strArrSplit != null && iArr.length >= strArrSplit.length) {
            for (int i18 = 0; i18 < strArrSplit.length; i18++) {
                this.mTdiLiteRecommendFps[i18] = Integer.parseInt(strArrSplit[i18]);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("i : ");
                sb.append(i18);
                sb.append(" mTdiLiteRecommendFps ");
                sb.append(this.mTdiLiteRecommendFps[i18]);
                AVLog.logKibana(4, "BmfSITICalculator", StringBuilderCache.release(sb), null);
            }
        }
        String[] strArrSplit2 = string7.split("\\|");
        float[] fArr = this.mSitiDownSamplingRatioList;
        if (fArr != null && strArrSplit2 != null && fArr.length == strArrSplit2.length) {
            for (int i19 = 0; i19 < strArrSplit2.length; i19++) {
                this.mSitiDownSamplingRatioList[i19] = Float.parseFloat(strArrSplit2[i19]);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("i : ");
                sb2.append(i19);
                sb2.append(" mSitiDownSamplingRatio: ");
                sb2.append(this.mSitiDownSamplingRatioList[i19]);
                AVLog.ioe("BmfSITICalculator", StringBuilderCache.release(sb2));
            }
        }
        this.mGLHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.utils.BmfSITICalculator.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                TdiLiteStrategyAPI tdiLiteStrategyAPI;
                BmfSITICalculator bmfSITICalculator = BmfSITICalculator.this;
                SitiAPI sitiAPI = bmfSITICalculator.mSiti;
                if (sitiAPI != null) {
                    bmfSITICalculator.mSitiInitResult = sitiAPI.Init(string, i2, i3, i4, 0, i5, i15, i6, i16, i17);
                    if (BmfSITICalculator.this.mSitiInitResult != 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("bmf siti init error. ret:");
                        sb3.append(BmfSITICalculator.this.mSitiInitResult);
                        AVLog.ioe("BmfSITICalculator", StringBuilderCache.release(sb3));
                    }
                }
                BmfSITICalculator bmfSITICalculator2 = BmfSITICalculator.this;
                if (bmfSITICalculator2.enableMotionSense) {
                    MotionSenseAPI motionSenseAPI = bmfSITICalculator2.mMotionSense;
                    if (motionSenseAPI != null) {
                        bmfSITICalculator2.mMotionSenseInitResult = motionSenseAPI.Init(i7, 0, i8, i9, string2, bmfSITICalculator2.mMotionSenseLogState, i13);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("bmf MotionSense init! algo_type: ");
                        sb4.append(i7);
                        sb4.append(" , num_threads: ");
                        sb4.append(i8);
                        sb4.append(" , bytenn_forward_type: ");
                        sb4.append(i9);
                        sb4.append(" ,model_path :");
                        sb4.append(string2);
                        sb4.append(" , log_state: ");
                        sb4.append(BmfSITICalculator.this.mMotionSenseLogState);
                        sb4.append(" , reserved_param :");
                        sb4.append(i13);
                        AVLog.logKibana(4, "BmfSITICalculator", StringBuilderCache.release(sb4), null);
                        BmfSITICalculator bmfSITICalculator3 = BmfSITICalculator.this;
                        int i20 = bmfSITICalculator3.mMotionSenseInitResult;
                        if (i20 != 0) {
                            bmfSITICalculator3.onError(i20, "BmfSITICalculator", "Call MotionSenseAPI.Init failed", null);
                        }
                    }
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("bmf MotionSense not init! enableMotionSense: ");
                    sb5.append(BmfSITICalculator.this.enableMotionSense);
                    AVLog.logKibana(4, "BmfSITICalculator", StringBuilderCache.release(sb5), null);
                }
                BmfSITICalculator bmfSITICalculator4 = BmfSITICalculator.this;
                if (bmfSITICalculator4.enableTdiLite && (tdiLiteStrategyAPI = bmfSITICalculator4.mTdiLite) != null) {
                    bmfSITICalculator4.mTdiLiteInitResult = tdiLiteStrategyAPI.Init(i10, i11, -1, i12, string5, string3, string4, i14);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("bmf TdiLite init! algo_type: ");
                    sb6.append(i10);
                    sb6.append(" , bytenn_forward_type: ");
                    sb6.append(i11);
                    sb6.append(" , fps_strategy_id :");
                    sb6.append(i12);
                    sb6.append(" , str_params_threshold :");
                    sb6.append(string5);
                    sb6.append(" ,model_path :");
                    sb6.append(string2);
                    sb6.append(" , model_name: ");
                    sb6.append(string4);
                    sb6.append(" , reserved_param :");
                    sb6.append(i14);
                    AVLog.logKibana(4, "BmfSITICalculator", StringBuilderCache.release(sb6), null);
                    BmfSITICalculator bmfSITICalculator5 = BmfSITICalculator.this;
                    int i21 = bmfSITICalculator5.mTdiLiteInitResult;
                    if (i21 != 0) {
                        bmfSITICalculator5.onTdiError(i21, "BmfSITICalculator", "Call TdiLiteStrategyAPI.Init failed", null);
                    }
                }
            }
        });
    }

    public void getSITIFeatures(final double[] dArr, final double[] dArr2) {
        ThreadUtils.invokeAtFrontUninterruptibly(this.mGLHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.utils.BmfSITICalculator.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SitiAPI sitiAPI = BmfSITICalculator.this.mSiti;
                if (sitiAPI != null) {
                    sitiAPI.GetResult(dArr, dArr2);
                    BmfSITICalculator bmfSITICalculator = BmfSITICalculator.this;
                    if ((bmfSITICalculator.enableMotionSense || bmfSITICalculator.enableTdiLite || bmfSITICalculator.enableSitiLog) && bmfSITICalculator.mframesCountsCalcSiti > 0) {
                        if (dArr.length == 18) {
                            int i = 0;
                            do {
                                BmfSITICalculator.this.mSi[i] = dArr[i];
                                i++;
                            } while (i <= 8);
                        }
                        float[] fArr = new float[BmfSITICalculator.this.mframesCountsCalcSiti];
                        if (dArr2.length == 18) {
                            int i2 = 0;
                            do {
                                BmfSITICalculator.this.mTi[i2] = dArr2[i2];
                                i2++;
                            } while (i2 <= 17);
                            fArr[0] = (float) dArr2[5];
                        }
                        BmfSITICalculator bmfSITICalculator2 = BmfSITICalculator.this;
                        if (bmfSITICalculator2.enableMotionSense && bmfSITICalculator2.mMotionSense != null && bmfSITICalculator2.mMotionSenseInitResult == 0 && !bmfSITICalculator2.mMotionSenseProcessMustStop) {
                            BmfSITICalculator bmfSITICalculator3 = BmfSITICalculator.this;
                            int iProcess = bmfSITICalculator3.mMotionSense.Process(bmfSITICalculator3.mRealFps, BmfSITICalculator.this.mframesCountsCalcSiti, fArr, null, null, null, true, false);
                            if (iProcess == 0) {
                                float[] fArrGetResult = BmfSITICalculator.this.mMotionSense.GetResult();
                                if (fArrGetResult.length == 13) {
                                    BmfSITICalculator.this.mMotionSenseResult = fArrGetResult[0];
                                    BmfSITICalculator.this.mMotionSenseInitTime = fArrGetResult[11];
                                    BmfSITICalculator.this.mMotionSenseProcessTime = fArrGetResult[12];
                                }
                            } else {
                                BmfSITICalculator.this.onError(iProcess, "BmfSITICalculator", "Call MotionSenseAPI.Process failed", null);
                            }
                        }
                        BmfSITICalculator bmfSITICalculator4 = BmfSITICalculator.this;
                        if (bmfSITICalculator4.enableTdiLite && bmfSITICalculator4.mTdiLite != null && bmfSITICalculator4.mTdiLiteInitResult == 0 && !bmfSITICalculator4.mTdiLiteProcessMustStop) {
                            BmfSITICalculator bmfSITICalculator5 = BmfSITICalculator.this;
                            int iProcess2 = bmfSITICalculator5.mTdiLite.Process(dArr, dArr2, null, null, bmfSITICalculator5.mRealWidth, BmfSITICalculator.this.mRealHeight);
                            if (iProcess2 == 0) {
                                float[] fArr2 = new float[6];
                                BmfSITICalculator.this.mTdiLite.GetResult(fArr2);
                                BmfSITICalculator.this.mTdiLiteResultIndex = (int) fArr2[0];
                                BmfSITICalculator.this.mTdiLiteResultWidth = (int) fArr2[1];
                                BmfSITICalculator.this.mTdiLiteResultHeight = (int) fArr2[2];
                                BmfSITICalculator.this.mTdiLiteResultMotionLevel = (int) fArr2[3];
                                BmfSITICalculator.this.mTdiLiteResultCategory = (int) fArr2[4];
                                BmfSITICalculator.this.mTdiLiteResultScore = fArr2[5];
                                return;
                            }
                            BmfSITICalculator.this.onTdiError(iProcess2, "BmfSITICalculator", "Call TdiLiteStrategyAPI.Process failed", null);
                        }
                    }
                }
            }
        });
    }

    private int getGearIndex(int i, int i2) {
        int iMin = Math.min(i, i2);
        if (iMin >= 1080) {
            return 0;
        }
        if (iMin >= 720) {
            return 1;
        }
        if (iMin >= 540) {
            return 2;
        }
        return 3;
    }

    public void process(final VideoFrame videoFrame, final boolean z) {
        ThreadUtils.invokeAtFrontUninterruptibly(this.mGLHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.utils.BmfSITICalculator.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                VideoFrame.Buffer buffer = videoFrame.getBuffer();
                if (buffer instanceof TextureBufferImpl) {
                    BmfSITICalculator bmfSITICalculator = BmfSITICalculator.this;
                    if (bmfSITICalculator.mSiti != null && bmfSITICalculator.mSitiInitResult == 0) {
                        bmfSITICalculator.mRealWidth = buffer.getWidth();
                        BmfSITICalculator.this.mRealHeight = buffer.getHeight();
                        BmfSITICalculator.this.processInternal(((TextureBufferImpl) buffer).getTextureId(), BmfSITICalculator.this.mRealWidth, BmfSITICalculator.this.mRealHeight, z);
                    }
                }
            }
        });
    }

    public static void printErrorLog(String str, String str2, Throwable th) {
        if (th != null) {
            if (th instanceof InvocationTargetException) {
                th = ((InvocationTargetException) th).getTargetException();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(" stack: ");
            sb.append(Log.getStackTraceString(th));
            str2 = StringBuilderCache.release(sb);
        }
        AVLog.logKibana(4, str, str2, null);
    }

    public void onError(int i, String str, String str2, Throwable th) {
        this.mMotionSenseLastCode = i;
        this.mMotionSenseProcessMustStop = true;
        printErrorLog(str, str2, th);
    }

    public void onTdiError(int i, String str, String str2, Throwable th) {
        this.mTdiLiteLastCode = i;
        this.mTdiLiteProcessMustStop = true;
        printErrorLog(str, str2, th);
    }

    public void process(final int i, final int i2, final int i3, final boolean z) {
        ThreadUtils.invokeAtFrontUninterruptibly(this.mGLHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.utils.BmfSITICalculator.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BmfSITICalculator bmfSITICalculator = BmfSITICalculator.this;
                if (bmfSITICalculator.mSiti != null && bmfSITICalculator.mSitiInitResult == 0) {
                    bmfSITICalculator.mRealWidth = i2;
                    BmfSITICalculator.this.mRealHeight = i3;
                    BmfSITICalculator bmfSITICalculator2 = BmfSITICalculator.this;
                    bmfSITICalculator2.processInternal(i, bmfSITICalculator2.mRealWidth, BmfSITICalculator.this.mRealHeight, z);
                }
            }
        });
    }

    public int processInternal(int i, int i2, int i3, boolean z) {
        if (this.mSiti != null && this.mSitiInitResult == 0) {
            if (this.mSitiEnableDownSampling) {
                float f = this.mSitiDownSamplingRatioList[getGearIndex(i2, i3)];
                this.mSitiDownSamplingRatio = f;
                if (f > 0.0f && f <= 1.0f) {
                    i2 = (int) (i2 * f);
                    i3 = (int) (i3 * f);
                }
            }
            return this.mSiti.ProcessTexture(i, i2, i3, z);
        }
        return -1;
    }
}
