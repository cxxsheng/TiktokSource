package com.ss.avframework.livestreamv2.filter.bmf;

import O.O;
import android.content.Context;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.bmf_mods_api.NoiseDetectAPI;
import com.bytedance.bmf_mods_api.NoiseDetectCallbackAPI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class BmfNoiseEvaluateFilterImpl extends BmfNoiseEvaluateFilter implements NoiseDetectCallbackAPI {
    public static final String TAG = "BmfNoiseEvaluateFilterImpl";
    public int mByteNNForwardType;
    public long mFrameCountInTrigger;
    public long mFrameInterval;
    public long mFrameNum;
    public Handler mGLHandler;
    public long mLastTriggerTime;
    public NoiseDetectAPI mNoiseDetect;
    public String mProgramCache;
    public int mThreadNum;
    public long mTriggerInterval;
    public boolean mUseFp16;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callback$2() {
        release();
        onError(-9, TAG, "download model failed.", null);
    }

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfNoiseEvaluateFilter
    public synchronized void release() {
        NoiseDetectAPI noiseDetectAPI = this.mNoiseDetect;
        if (noiseDetectAPI != null) {
            try {
                noiseDetectAPI.Free();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.bmf1", "rel", "java/lang/Throwable", ProfileManager.VERSION);
                BmfNoiseEvaluateFilter.printErrorLog(TAG, "Call VideoBrightAPI.Free failed. ", th);
            }
            this.mNoiseDetect = null;
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfNoiseEvaluateFilter
    public JSONObject getStatus() throws JSONException {
        double d;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_code", this.mLastCode);
            synchronized (this) {
                if (this.mNoiseValueAvg >= 0.0f) {
                    if (this.mCostMsCount > 0) {
                        d = (this.mCostMsAccum * 1.0f) / this.mCostMsCount;
                    } else {
                        d = 0.0d;
                    }
                    jSONObject.put("avg_cost_time", d);
                    jSONObject.put("noise_value", this.mNoiseValueAvg);
                    this.mCostMsAccum = 0;
                    this.mCostMsCount = 0;
                    this.mNoiseValueAvg = -1.0f;
                    if (this.mFrameCountInTrigger >= this.mFrameNum) {
                        this.mLastCode = -12;
                    }
                }
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.bmf1", "gsta", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callback$1() {
        NoiseDetectAPI noiseDetectAPI = this.mNoiseDetect;
        if (noiseDetectAPI == null) {
            return;
        }
        try {
            int iInit = noiseDetectAPI.Init(this.mThreadNum, this.mByteNNForwardType, this.mUseFp16, this.mProgramCache);
            if (iInit != 0) {
                release();
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Call NoiseLiveAPI.Init failed: threadNum ");
                sb.append(this.mThreadNum);
                sb.append(", byteNNForwardType ");
                sb.append(this.mByteNNForwardType);
                sb.append(", mUseFp16");
                sb.append(this.mUseFp16);
                sb.append(", mProgramCache");
                sb.append(this.mProgramCache);
                onError(iInit - 200, str, StringBuilderCache.release(sb), null);
                return;
            }
            this.mLastCode = 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.bmf1", "lam64", "java/lang/Throwable", ProfileManager.VERSION);
            release();
            String str2 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Call NoiseLiveAPI.Init exception: threadNum ");
            sb2.append(this.mThreadNum);
            sb2.append(", byteNNForwardType ");
            sb2.append(this.mByteNNForwardType);
            sb2.append(", mUseFp16");
            sb2.append(this.mUseFp16);
            sb2.append(", mProgramCache");
            sb2.append(this.mProgramCache);
            onError(-6, str2, StringBuilderCache.release(sb2), th);
        }
    }

    @Override // com.bytedance.bmf_mods_api.IDownloadCallback
    public void callback(int i) {
        if (i == 1) {
            this.mGLHandler.post(new Runnable() { // from class: X.0Odh
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$callback$1();
                }
            });
        } else {
            this.mGLHandler.post(new Runnable() { // from class: X.0Odi
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$callback$2();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(JSONObject jSONObject, Context context) {
        HashMap map = new HashMap();
        try {
            map.put("accessKey", JSONObjectProtectorUtils.getString(jSONObject, "accessKey"));
            map.put("appID", JSONObjectProtectorUtils.getString(jSONObject, "appID"));
            map.put("appVersion", JSONObjectProtectorUtils.getString(jSONObject, "appVersion"));
            map.put("platformSdkVersion", JSONObjectProtectorUtils.getString(jSONObject, "platformSdkVersion"));
            map.put("deviceId", JSONObjectProtectorUtils.getString(jSONObject, "deviceId"));
            map.put("host", JSONObjectProtectorUtils.getString(jSONObject, "host"));
            map.put("sdkVersion", JSONObjectProtectorUtils.getString(jSONObject, "sdkVersion"));
            map.put("status", JSONObjectProtectorUtils.getString(jSONObject, "status"));
            this.mNoiseDetect.DownloadModel(context, map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.bmf1", "lam22", "java/lang/Exception", ProfileManager.VERSION);
            release();
            onError(-3, TAG, "get params error", e);
        }
    }

    private String parseProgramCache(Context context, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("programCache", "");
        if (context != null && strOptString.length() > 0) {
            new StringBuilder();
            String strC = O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath(), "/", strOptString);
            try {
                File file = new File(strC);
                if (file.exists() && !file.isDirectory()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                if (!file.exists()) {
                    file.mkdirs();
                }
                return strC;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.bmf1", "papro27ca", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return strOptString;
    }

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfNoiseEvaluateFilter
    public void process(int i, int i2, int i3) {
        if (this.mNoiseDetect != null && this.mLastCode != -8) {
            if (!this.mEnable) {
                this.mLastCode = -1;
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.mLastTriggerTime + this.mTriggerInterval;
            if (jCurrentTimeMillis < j && this.mFrameCountInTrigger >= this.mFrameNum) {
                return;
            }
            if (jCurrentTimeMillis >= j) {
                this.mLastTriggerTime = jCurrentTimeMillis;
                this.mFrameCountInTrigger = 0L;
                this.mNoiseValueAccum = 0.0f;
            }
            if (jCurrentTimeMillis < this.mLastTriggerTime + (this.mFrameCountInTrigger * this.mFrameInterval)) {
                return;
            }
            if (this.sb == null) {
                this.sb = new StringBuilder();
            }
            this.sb.setLength(0);
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                float fProcess = this.mNoiseDetect.Process(i, i2, i3);
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                synchronized (this) {
                    this.mCostMsAccum = (int) (this.mCostMsAccum + jCurrentTimeMillis3);
                    this.mCostMsCount++;
                    this.mFrameCountInTrigger++;
                    this.mNoiseValueAccum += fProcess;
                    long j2 = this.mFrameCountInTrigger;
                    if (j2 >= this.mFrameNum || (j2 > 0 && jCurrentTimeMillis + this.mFrameInterval >= this.mLastTriggerTime + this.mTriggerInterval)) {
                        this.mNoiseValueAvg = this.mNoiseValueAccum / this.mFrameCountInTrigger;
                    }
                }
                this.mLastCode = 0;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.bmf1", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                this.mLastCode = -11;
            }
        }
    }

    public BmfNoiseEvaluateFilterImpl(final Context context, JSONObject jSONObject, Handler handler, Handler handler2) {
        this.mProgramCache = "";
        this.mUseFp16 = true;
        if (context != null && jSONObject != null && handler != null && handler2 != null) {
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("modelDownloadParams");
            if (jSONObjectOptJSONObject == null) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Init params don't contain model downloading params: ");
                sb.append(jSONObject);
                onError(-3, str, StringBuilderCache.release(sb), null);
                return;
            }
            String[] strArr = {"accessKey", "appID", "appVersion", "platformSdkVersion", "deviceId", "host", "sdkVersion", "status"};
            int i = 0;
            do {
                String str2 = strArr[i];
                if (jSONObjectOptJSONObject.isNull(str2)) {
                    String str3 = TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("lack of param: ");
                    sb2.append(str2);
                    onError(-3, str3, StringBuilderCache.release(sb2), null);
                    return;
                }
                i++;
            } while (i < 8);
            this.mGLHandler = handler2;
            this.mThreadNum = jSONObject.optInt("threadNum");
            this.mTriggerInterval = jSONObject.optInt("triggerInterval");
            this.mFrameNum = jSONObject.optInt("frameNum");
            this.mFrameInterval = jSONObject.optInt("frameInterval");
            this.mByteNNForwardType = jSONObject.optInt("byteNNForwardType");
            this.mProgramCache = parseProgramCache(context, jSONObject);
            this.mUseFp16 = jSONObject.optBoolean("useFp16");
            int i2 = this.mThreadNum;
            if (i2 >= 1 && i2 <= 8) {
                long j = this.mTriggerInterval;
                if (j >= 1000) {
                    long j2 = this.mFrameNum;
                    if (j2 >= 1) {
                        long j3 = this.mFrameInterval;
                        if (j3 >= 5 && j > j2 * j3) {
                            try {
                                try {
                                    Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bmf_mods.NoiseDetect").getConstructor(new Class[0]).newInstance(new Object[0]);
                                    if (objNewInstance instanceof NoiseDetectAPI) {
                                        NoiseDetectAPI noiseDetectAPI = (NoiseDetectAPI) objNewInstance;
                                        this.mNoiseDetect = noiseDetectAPI;
                                        noiseDetectAPI.SetCallback(this);
                                        this.mLastCode = -8;
                                        handler.post(new Runnable() { // from class: X.0Odf
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                this.a.lambda$new$0(jSONObjectOptJSONObject, context);
                                            }
                                        });
                                        return;
                                    }
                                    String str4 = TAG;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("instance type error: ");
                                    sb3.append(objNewInstance);
                                    onError(-4, str4, StringBuilderCache.release(sb3), null);
                                    return;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.bmf1", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                                    String str5 = TAG;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("create instance failed: ");
                                    sb4.append(jSONObject);
                                    onError(-5, str5, StringBuilderCache.release(sb4), null);
                                    return;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.bmf1", "<i", "java/lang/Exception", ProfileManager.VERSION);
                                onError(-2, TAG, "reflect error. ", e);
                                return;
                            }
                        }
                    }
                }
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Params for noise evaluate rate control are illegal. They should meet these limits: 1 <= threadNum <= 8 && triggerInterval >= 1000 && frameNum > 1 && frameInterval >= 5 && triggerInterval > frameNum * frameInterval. Now they are: threadNum ");
            sb5.append(this.mThreadNum);
            sb5.append(", ");
            sb5.append("triggerInterval");
            sb5.append(" ");
            sb5.append(this.mTriggerInterval);
            sb5.append(", ");
            sb5.append("frameNum");
            sb5.append(" ");
            sb5.append(this.mFrameNum);
            sb5.append(", ");
            sb5.append("frameInterval");
            sb5.append(" ");
            sb5.append(this.mFrameInterval);
            sb5.append(".");
            onError(-3, TAG, StringBuilderCache.release(sb5), null);
            return;
        }
        String str6 = TAG;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("context ");
        sb6.append(context);
        sb6.append(", initParams ");
        sb6.append(jSONObject);
        sb6.append(", download handler ");
        sb6.append(handler);
        sb6.append(", glHandler ");
        sb6.append(handler2);
        onError(-3, str6, StringBuilderCache.release(sb6), null);
    }
}
