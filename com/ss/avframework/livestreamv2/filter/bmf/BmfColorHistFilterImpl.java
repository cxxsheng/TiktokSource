package com.ss.avframework.livestreamv2.filter.bmf;

import com.GlobalProxyLancet;
import com.bytedance.bmf_mods_api.ColorHistAPI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.avframework.livestreamv2.filter.bmf.BmfColorHistFilter;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class BmfColorHistFilterImpl extends BmfColorHistFilter {
    public static final String TAG = "BmfColorHistFilter";
    public BmfColorHistFilter.ResultCallback mCallback;
    public ColorHistAPI mColorHist;
    public int mGopCount;
    public int mGopMs;
    public volatile float mLastCostMs;
    public volatile String mLastResultStr;
    public int mMaxHeight;
    public int mMaxWidth;
    public int mPresetMs;

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfColorHistFilter
    public synchronized void release() {
        this.mCallback = null;
        ColorHistAPI colorHistAPI = this.mColorHist;
        if (colorHistAPI != null) {
            colorHistAPI.Free();
            this.mColorHist = null;
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfColorHistFilter
    public JSONObject getStatus() throws JSONException {
        if (this.mLastCode == -4) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_code", this.mLastCode);
            synchronized (this) {
                if (this.mLastResultStr != null) {
                    jSONObject.put("result", this.mLastResultStr);
                    this.mLastResultStr = null;
                    jSONObject.put("avg_cost_time", this.mLastCostMs);
                    this.mLastCostMs = 0.0f;
                }
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfColorHistFilterImpl", "gsta", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    private void reportResult(String str, long j) {
        if (this.mCallback != null) {
            try {
                this.mCallback.onResult(new JSONObject(str), j);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfColorHistFilterImpl", "rres", "org/json/JSONException", ProfileManager.VERSION);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.BmfColorHistFilterImpl", "rres", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public BmfColorHistFilterImpl(JSONObject jSONObject, BmfColorHistFilter.ResultCallback resultCallback) {
        int iOptInt;
        int iOptInt2;
        if (jSONObject == null) {
            onError(-4, TAG, "init params is null", null);
            return;
        }
        if (jSONObject.isNull("maxWidth")) {
            iOptInt = 1200;
        } else {
            iOptInt = jSONObject.optInt("maxWidth");
        }
        this.mMaxWidth = iOptInt;
        if (jSONObject.isNull("maxHeight")) {
            iOptInt2 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        } else {
            iOptInt2 = jSONObject.optInt("maxHeight");
        }
        this.mMaxHeight = iOptInt2;
        this.mGopMs = jSONObject.optInt("gopMs");
        this.mGopCount = jSONObject.optInt("gopCount");
        int iOptInt3 = jSONObject.optInt("preset");
        this.mPresetMs = iOptInt3;
        this.mCallback = resultCallback;
        if (this.mMaxWidth > 0 && this.mMaxHeight > 0) {
            if (this.mGopMs > 1000 && this.mGopCount > 0 && iOptInt3 > 0) {
                try {
                    try {
                        Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bmf_mods.ColorHist").getConstructor(new Class[0]).newInstance(new Object[0]);
                        if (objNewInstance instanceof ColorHistAPI) {
                            ColorHistAPI colorHistAPI = (ColorHistAPI) objNewInstance;
                            this.mColorHist = colorHistAPI;
                            int iInit = colorHistAPI.Init(this.mMaxWidth, this.mMaxHeight, this.mGopMs, this.mGopCount, this.mPresetMs);
                            if (iInit != 0) {
                                String str = TAG;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("ColorHist.Init returns ");
                                sb.append(iInit);
                                onError(iInit - 100, str, StringBuilderCache.release(sb), null);
                                release();
                                return;
                            }
                            this.mLastCode = 0;
                            AVLog.iow(TAG, "ColorHist.Init success.");
                            return;
                        }
                        String str2 = TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("instance type error: ");
                        sb2.append(objNewInstance);
                        onError(-5, str2, StringBuilderCache.release(sb2), null);
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.BmfColorHistFilterImpl", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                        String str3 = TAG;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("create instance failed: ");
                        sb3.append(jSONObject);
                        onError(-6, str3, StringBuilderCache.release(sb3), th);
                        release();
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfColorHistFilterImpl", "<i", "java/lang/Exception", ProfileManager.VERSION);
                    onError(-2, TAG, "reflect error. ", e);
                    return;
                }
            }
            String str4 = TAG;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("init params illegal: ");
            sb4.append(jSONObject);
            onError(-3, str4, StringBuilderCache.release(sb4), null);
            return;
        }
        String str5 = TAG;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("init params disabled the algorithm: ");
        sb5.append(jSONObject);
        onError(-4, str5, StringBuilderCache.release(sb5), null);
    }

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfColorHistFilter
    public void process(int i, boolean z, int i2, int i3, float[] fArr, long j) {
        int iProcessTexture;
        String string;
        if (this.mColorHist == null) {
            return;
        }
        int i4 = -1;
        if (!this.mEnable) {
            this.mLastCode = -1;
            return;
        }
        try {
            long jNanoTime = TimeUtils.nanoTime();
            if (z) {
                iProcessTexture = this.mColorHist.ProcessOesTexture(i, i2, i3, fArr, j);
            } else {
                iProcessTexture = this.mColorHist.ProcessTexture(i, i2, i3, j);
            }
            if (iProcessTexture == 1) {
                JsonObject jsonObjectGetResult = this.mColorHist.GetResult();
                float fNanoTime = (TimeUtils.nanoTime() - jNanoTime) / 1000000.0f;
                if (jsonObjectGetResult != null) {
                    string = jsonObjectGetResult.toString();
                } else {
                    string = null;
                }
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("color hist result: ");
                sb.append(string);
                AVLog.d(str, StringBuilderCache.release(sb));
                reportResult(string, j);
                this.mLastCode = 0;
                synchronized (this) {
                    this.mLastCostMs = fNanoTime;
                    this.mLastResultStr = string;
                }
                return;
            }
            if (iProcessTexture == 0) {
                AVLog.d(TAG, "color hist no result");
                return;
            }
            String str2 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("color hist result error: ");
            sb2.append(iProcessTexture);
            AVLog.d(str2, StringBuilderCache.release(sb2));
            if (iProcessTexture < 0) {
                i4 = 1;
            }
            this.mLastCode = (i4 * (-200)) + iProcessTexture;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfColorHistFilterImpl", "pr", "java/lang/Exception", ProfileManager.VERSION);
            this.mLastCode = -9;
        }
    }
}
