package com.ss.avframework.livestreamv2.filter.bmf;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bmf_mods_api.VideoBrightAPI;
import com.bytedance.bmf_mods_api.VideoBrightCallbackAPI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.filter.bmf.BmfBrightenFilter;
import com.ss.avframework.utils.TimeUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class BmfDirectBrightenFilter extends BmfBrightenFilter implements VideoBrightCallbackAPI {
    public static final String TAG = "BmfDirectBrightenFilter";
    public VideoBrightAPI mBright;
    public volatile boolean mLastBrightenState;
    public BmfBrightenFilter.Listener mListener;

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfBrightenFilter
    public synchronized void release() {
        VideoBrightAPI videoBrightAPI = this.mBright;
        if (videoBrightAPI != null) {
            try {
                videoBrightAPI.Free();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.BmfDirectBrightenFilter", "rel", "java/lang/Throwable", ProfileManager.VERSION);
                BmfBrightenFilter.printErrorLog(TAG, "Call VideoBrightAPI.Free failed. ", th);
            }
            this.mBright = null;
        }
    }

    public BmfDirectBrightenFilter(Context context, JSONObject jSONObject, BmfBrightenFilter.Listener listener) {
        if (loadBmfSos() != 0) {
            return;
        }
        try {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bmf_mods.VideoBright").getConstructor(new Class[0]).newInstance(new Object[0]);
                if (objNewInstance instanceof VideoBrightAPI) {
                    VideoBrightAPI videoBrightAPI = (VideoBrightAPI) objNewInstance;
                    this.mBright = videoBrightAPI;
                    videoBrightAPI.SetCallback(this);
                    if (context != null && jSONObject != null) {
                        try {
                            try {
                                if (!this.mBright.Init(JSONObjectProtectorUtils.getInt(jSONObject, "init_fps"), JSONObjectProtectorUtils.getInt(jSONObject, "normal_fps"), JSONObjectProtectorUtils.getInt(jSONObject, "long_sw"), JSONObjectProtectorUtils.getInt(jSONObject, "lum_thre"))) {
                                    release();
                                    String str = TAG;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Call VideoBrightAPI.Init failed: ");
                                    sb.append(jSONObject);
                                    onError(-7, str, StringBuilderCache.release(sb), null);
                                    return;
                                }
                                this.mListener = listener;
                                return;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.BmfDirectBrightenFilter", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                                release();
                                String str2 = TAG;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Call VideoBrightAPI.Init exception: ");
                                sb2.append(jSONObject);
                                onError(-6, str2, StringBuilderCache.release(sb2), th);
                                return;
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.av.liv2.fi.bm.BmfDirectBrightenFilter", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                            release();
                            onError(-3, TAG, "Check initParams failed: " + jSONObject, th2);
                            return;
                        }
                    }
                    release();
                    String str3 = TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Param error. context: ");
                    sb3.append(context);
                    sb3.append(", initParams: ");
                    sb3.append(jSONObject);
                    onError(-3, str3, StringBuilderCache.release(sb3), null);
                    return;
                }
                String str4 = TAG;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("instance type error: ");
                sb4.append(objNewInstance);
                onError(-4, str4, StringBuilderCache.release(sb4), null);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.av.liv2.fi.bm.BmfDirectBrightenFilter", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                String str5 = TAG;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("create instance failed: ");
                sb5.append(jSONObject);
                onError(-5, str5, StringBuilderCache.release(sb5), null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfDirectBrightenFilter", "<i", "java/lang/Exception", ProfileManager.VERSION);
            onError(-2, TAG, "reflect error. ", e);
        }
    }

    @Override // com.bytedance.bmf_mods_api.VideoBrightCallbackAPI
    public void callback(int i, float f, float f2, float f3) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cost_time", f);
            jSONObject.put("bright_before", f2);
            jSONObject.put("bright_after", f3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfDirectBrightenFilter", "callback", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        BmfBrightenFilter.Listener listener = this.mListener;
        if (listener != null) {
            if (i == 2) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            listener.onEvent(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfBrightenFilter
    public int process(int i, int i2, int i3, int i4, long j) {
        boolean z;
        int i5;
        if (this.mBright == null) {
            return this.mLastCode;
        }
        if (!this.mEnable) {
            this.mLastCode = -9;
            return this.mLastCode;
        }
        if (this.sb == null) {
            this.sb = new StringBuilder();
        }
        int i6 = 0;
        this.sb.setLength(0);
        long jCurrentTimeMs = TimeUtils.currentTimeMs();
        try {
            int iProcess = this.mBright.Process(i, i2, i3, i4, j);
            long jCurrentTimeMs2 = TimeUtils.currentTimeMs() - jCurrentTimeMs;
            synchronized (this) {
                try {
                    try {
                        this.mCostMsAccum = (int) (this.mCostMsAccum + jCurrentTimeMs2);
                        z = true;
                        this.mCostMsCount++;
                    } catch (Throwable th) {
                        th = th;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.BmfDirectBrightenFilter", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                    if (jCurrentTimeMs - this.mLastReportTime >= 30000) {
                        this.mLastReportTime = jCurrentTimeMs;
                        this.sb.append("Call VideoBrightAPI.Process failed. ");
                        fillLog(i, i2, i3, i4, j, -1);
                        BmfBrightenFilter.printErrorLog(TAG, this.sb.toString(), th);
                    }
                    this.mLastCode = -11;
                    return this.mLastCode;
                }
            }
            if (iProcess != i2) {
                z = false;
            }
            if (z != this.mLastBrightenState) {
                this.mLastBrightenState = z;
            }
            if (iProcess < 0) {
                i5 = iProcess - 100;
            } else {
                i5 = 0;
            }
            if (!z) {
                if (i5 != 0) {
                    i6 = i5;
                } else {
                    i6 = -8;
                }
            }
            this.mLastCode = i6;
            return this.mLastCode;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private void fillLog(int i, int i2, int i3, int i4, long j, int i5) {
        StringBuilder sb = this.sb;
        sb.append("input: {inTex ");
        sb.append(i);
        sb.append(", outTex ");
        sb.append(i2);
        sb.append(", width ");
        sb.append(i3);
        sb.append(", height ");
        sb.append(i4);
        sb.append(", timestamp ");
        sb.append(j);
        sb.append('}');
        sb.append(". output: {realOutTex: ");
        sb.append(i5);
        sb.append("}. ");
    }
}
