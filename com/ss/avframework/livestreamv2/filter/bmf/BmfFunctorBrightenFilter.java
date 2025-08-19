package com.ss.avframework.livestreamv2.filter.bmf;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.avframework.livestreamv2.filter.bmf.BmfBrightenFilter;
import com.ss.avframework.livestreamv2.filter.bmf.BmfSdkWrapper;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class BmfFunctorBrightenFilter extends BmfBrightenFilter {
    public static final String TAG = "BmfFunctorBrightenFilter";
    public volatile boolean mLastBrightenState;
    public BmfBrightenFilter.Listener mListener;
    public BmfSdkWrapper.ModuleFunctor mSrFunc;

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfBrightenFilter
    public synchronized void release() {
        try {
            BmfSdkWrapper.ModuleFunctor moduleFunctor = this.mSrFunc;
            if (moduleFunctor != null) {
                moduleFunctor.free();
                this.mSrFunc = null;
            }
        } finally {
        }
    }

    public BmfFunctorBrightenFilter(Context context, JSONObject jSONObject, BmfBrightenFilter.Listener listener) {
        String str = TAG;
        AVLog.iow(str, "load bright module");
        if (loadBmfSos() != 0) {
            return;
        }
        if (context != null && jSONObject != null) {
            try {
                JSONObjectProtectorUtils.getInt(jSONObject, "init_fps");
                JSONObjectProtectorUtils.getInt(jSONObject, "normal_fps");
                JSONObjectProtectorUtils.getInt(jSONObject, "long_sw");
                JSONObjectProtectorUtils.getInt(jSONObject, "lum_thre");
                try {
                    try {
                        this.mSrFunc = BmfSdkWrapper.ModuleFunctor.newInstance(BmfSdkWrapper.ModuleInfo.newInstance("Brighten_Module", "c++", "libbmf_hydra.so", ""), (JsonObject) new JsonParser().parse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                        this.mListener = listener;
                        AVLog.iow(str, "load bright module success");
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.BmfFunctorBrightenFilter", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                        BmfSdkWrapper.ModuleFunctor moduleFunctor = this.mSrFunc;
                        if (moduleFunctor != null) {
                            try {
                                moduleFunctor.free();
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.av.liv2.fi.bm.BmfFunctorBrightenFilter", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            this.mSrFunc = null;
                        }
                        onError(-5, TAG, "Create ModuleFunctor failed.", th);
                        return;
                    }
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.av.liv2.fi.bm.BmfFunctorBrightenFilter", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    BmfBrightenFilter.printErrorLog(TAG, "Create ModuleInfo failed.", th3);
                    if (th3 == BmfSdkWrapper.bmfInvalidException) {
                        this.mLastCode = -2;
                        return;
                    } else {
                        this.mLastCode = -4;
                        return;
                    }
                }
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.av.liv2.fi.bm.BmfFunctorBrightenFilter", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Check initParams failed: ");
                sb.append(jSONObject);
                onError(-3, str2, StringBuilderCache.release(sb), th4);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Param error. context: ");
        sb2.append(context);
        sb2.append(", initParams: ");
        sb2.append(jSONObject);
        onError(-3, str, StringBuilderCache.release(sb2), null);
    }

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfBrightenFilter
    public int process(int i, int i2, int i3, int i4, long j) {
        JsonObject jsonObjectCall;
        boolean z;
        int i5;
        if (this.mSrFunc == null) {
            return this.mLastCode;
        }
        if (!this.mEnable) {
            this.mLastCode = -9;
            return this.mLastCode;
        }
        JsonObject jsonObject = new JsonObject();
        try {
            jsonObject.addProperty("input_texture", Integer.valueOf(i));
            jsonObject.addProperty("output_texture", Integer.valueOf(i2));
            jsonObject.addProperty("width", Integer.valueOf(i3));
            jsonObject.addProperty("height", Integer.valueOf(i4));
            jsonObject.addProperty("timestamp", Long.valueOf(j));
            if (this.sb == null) {
                this.sb = new StringBuilder();
            }
            int i6 = 0;
            this.sb.setLength(0);
            long jCurrentTimeMs = TimeUtils.currentTimeMs();
            try {
                jsonObjectCall = this.mSrFunc.call(jsonObject);
                try {
                    long jCurrentTimeMs2 = TimeUtils.currentTimeMs() - jCurrentTimeMs;
                    synchronized (this) {
                        this.mCostMsAccum = (int) (this.mCostMsAccum + jCurrentTimeMs2);
                        this.mCostMsCount++;
                    }
                    if (jsonObjectCall != null && jsonObjectCall.has("output_texture")) {
                        if (jsonObjectCall.getAsJsonPrimitive("output_texture").getAsInt() == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != this.mLastBrightenState) {
                            BmfBrightenFilter.Listener listener = this.mListener;
                            if (listener != null) {
                                if (z) {
                                    i5 = 1;
                                } else {
                                    i5 = 0;
                                }
                                listener.onEvent(1, i5, null, null);
                            }
                            this.mLastBrightenState = z;
                        }
                        if (!z) {
                            i6 = -8;
                        }
                        this.mLastCode = i6;
                        return this.mLastCode;
                    }
                    if (jCurrentTimeMs - this.mLastReportTime >= 30000) {
                        this.mLastReportTime = jCurrentTimeMs;
                        StringBuilder sb = this.sb;
                        sb.append("output error: ");
                        sb.append(jsonObjectCall);
                        BmfBrightenFilter.printErrorLog(TAG, this.sb.toString(), null);
                    }
                    this.mLastCode = -100;
                    return this.mLastCode;
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.BmfFunctorBrightenFilter", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                    if (jCurrentTimeMs - this.mLastReportTime >= 30000) {
                        this.mLastReportTime = jCurrentTimeMs;
                        StringBuilder sb2 = this.sb;
                        sb2.append("Call bright module failed. input: ");
                        sb2.append(jsonObject);
                        sb2.append(". output: ");
                        sb2.append(jsonObjectCall);
                        BmfBrightenFilter.printErrorLog(TAG, this.sb.toString(), th);
                    }
                    this.mLastCode = -11;
                    return this.mLastCode;
                }
            } catch (Throwable th2) {
                th = th2;
                jsonObjectCall = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfFunctorBrightenFilter", "pr", "java/lang/Exception", ProfileManager.VERSION);
            this.mLastCode = -10;
            return this.mLastCode;
        }
    }
}
