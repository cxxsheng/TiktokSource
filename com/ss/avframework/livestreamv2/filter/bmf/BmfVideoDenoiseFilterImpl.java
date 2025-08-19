package com.ss.avframework.livestreamv2.filter.bmf;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bmf_mods_api.DenoiseAPI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter;
import com.ss.avframework.utils.AVLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class BmfVideoDenoiseFilterImpl extends BmfVideoDenoiseFilter {
    public static final String TAG = "BmfVideoDenoiseFilterImpl";
    public int mAlgorithmType;
    public int mBackend;
    public float mBitrateRatioGE1080p;
    public float mBitrateRatioLT1080p;
    public BmfVideoDenoiseFilter.Callback mCallback;
    public DenoiseAPI mDenoise;
    public boolean mInplaceProcess2D;
    public int mPoolSize;
    public int mReservedParam;
    public float mCurrentBitrateRatio = -1.0f;
    public int[] mStreamSize = {0, 0};
    public final int[] mCalcISOBundle = new int[4];
    public int mCameraFacing = -1;
    public int mISO = -1;

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter
    public boolean isInplaceProcess2D() {
        return this.mInplaceProcess2D;
    }

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter
    public synchronized void release() {
        this.mCallback = null;
        DenoiseAPI denoiseAPI = this.mDenoise;
        if (denoiseAPI != null) {
            denoiseAPI.Free();
            this.mDenoise = null;
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter
    public JSONObject getStatus() throws JSONException {
        int i;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfVideoDenoiseFilterImpl", "gsta", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (this.mDenoise == null) {
            if (this.mLastCode == 0) {
                return null;
            }
            return new JSONObject().put("last_code", this.mLastCode);
        }
        if (this.mLastCode == 0 && ((i = this.mMask) == 0 || i == 1)) {
            int[] iArrGetReport = this.mDenoise.GetReport();
            int i2 = this.mLastCode;
            if (iArrGetReport != null && iArrGetReport.length >= 9) {
                int i3 = iArrGetReport[0];
                if (i3 == 0) {
                    enable(false, 1);
                    i2 = -6;
                } else {
                    enable(true, 1);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("last_code", i2);
                jSONObject.put("denoise_mask", this.mMask);
                jSONObject.put("state", i3);
                jSONObject.put("ab_strategy", iArrGetReport[1]);
                jSONObject.put("strong_iso", iArrGetReport[2]);
                jSONObject.put("medium_iso", iArrGetReport[3]);
                jSONObject.put("weak_iso", iArrGetReport[4]);
                jSONObject.put("blend_weight", iArrGetReport[5]);
                jSONObject.put("iso_value", iArrGetReport[6]);
                jSONObject.put("avg_cost_time", iArrGetReport[8]);
                jSONObject.put("bitrate_ratio", this.mCurrentBitrateRatio);
                jSONObject.put("alg_type", this.mAlgorithmType);
                jSONObject.put("backend", this.mBackend);
                jSONObject.put("pool_size", this.mPoolSize);
                jSONObject.put("reserved_param", this.mReservedParam);
                return jSONObject;
            }
            return null;
        }
        return new JSONObject().put("last_code", this.mLastCode).put("denoise_mask", this.mMask);
    }

    private int calcISO(boolean z) {
        int i;
        int cameraISO;
        if (z) {
            Arrays.fill(this.mCalcISOBundle, 0);
        }
        int[] iArr = this.mCalcISOBundle;
        int i2 = iArr[0];
        if (i2 <= 0) {
            i = 1;
        } else {
            i = 100;
        }
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = i3 + 1;
        iArr[1] = i6;
        if (i6 >= i) {
            iArr[1] = 0;
            BmfVideoDenoiseFilter.Callback callback = this.mCallback;
            if (callback != null) {
                cameraISO = callback.getCameraISO();
                if (cameraISO > 0) {
                    int[] iArr2 = this.mCalcISOBundle;
                    int i7 = i4 + 1;
                    iArr2[2] = i7;
                    int i8 = i5 + cameraISO;
                    iArr2[3] = i8;
                    if (i7 >= 15) {
                        i2 = i8 / i7;
                        iArr2[0] = i2;
                        iArr2[2] = 0;
                        iArr2[3] = 0;
                    }
                }
            } else {
                cameraISO = -2;
            }
            this.mCalcISOBundle[0] = cameraISO;
            return cameraISO;
        }
        if (i2 == 0) {
            return 75;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void notifyBitrateRatioChange(boolean r8) {
        /*
            r7 = this;
            com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter$Callback r3 = r7.mCallback
            if (r3 != 0) goto L5
            return
        L5:
            int[] r6 = r3.getPushStreamSize()
            r5 = 1
            r4 = 0
            if (r6 == 0) goto L27
            int r1 = r6.length
            r0 = 2
            if (r1 < r0) goto L27
            r1 = r6[r4]
            int[] r2 = r7.mStreamSize
            r0 = r2[r4]
            if (r1 != r0) goto L1f
            r1 = r6[r5]
            r0 = r2[r5]
            if (r1 == r0) goto L27
        L1f:
            r7.mStreamSize = r6
            r0 = 1
        L22:
            if (r8 != 0) goto L29
            if (r0 != 0) goto L29
            return
        L27:
            r0 = 0
            goto L22
        L29:
            boolean r0 = r7.enable()
            if (r0 == 0) goto L4a
            int[] r2 = r7.mStreamSize
            r0 = r2[r4]
            r1 = 1080(0x438, float:1.513E-42)
            if (r0 < r1) goto L45
            r0 = r2[r5]
            if (r0 < r1) goto L45
            float r0 = r7.mBitrateRatioGE1080p
            r7.mCurrentBitrateRatio = r0
        L3f:
            float r0 = r7.mCurrentBitrateRatio
            r3.onBitrateRatioChange(r0)
            return
        L45:
            float r0 = r7.mBitrateRatioLT1080p
            r7.mCurrentBitrateRatio = r0
            goto L3f
        L4a:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r7.mCurrentBitrateRatio = r0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilterImpl.notifyBitrateRatioChange(boolean):void");
    }

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter
    public void updateParams(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        boolean z;
        boolean z2 = false;
        if (!jSONObject.isNull("enable")) {
            boolean zEnable = enable();
            if ((this.mMask & 8) == 0) {
                z = true;
            } else {
                z = false;
            }
            if (jSONObject.optBoolean("enable", z)) {
                this.mMask &= -9;
            } else {
                this.mMask |= 8;
            }
            if (zEnable != enable()) {
                z2 = true;
            }
        }
        if (!jSONObject.isNull("bitrateRatios") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("bitrateRatios")) != null) {
            this.mBitrateRatioGE1080p = (float) jSONObjectOptJSONObject.optDouble("ge1080p", this.mBitrateRatioGE1080p);
            this.mBitrateRatioLT1080p = (float) jSONObjectOptJSONObject.optDouble("lt1080p", this.mBitrateRatioLT1080p);
        } else if (!z2) {
            return;
        }
        notifyBitrateRatioChange(true);
    }

    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter
    public void enable(boolean z, int i) {
        boolean z2;
        int i2 = this.mMask;
        boolean zEnable = enable();
        super.enable(z, i);
        if (i2 != i || zEnable != enable()) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video denoise mask changed from ");
            sb.append(i2);
            sb.append(" to ");
            sb.append(this.mMask);
            AVLog.iow(str, StringBuilderCache.release(sb));
        }
        if (zEnable != enable()) {
            z2 = true;
        } else {
            z2 = false;
        }
        notifyBitrateRatioChange(z2);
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
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfVideoDenoiseFilterImpl", "papro27ca", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return strOptString;
    }

    public BmfVideoDenoiseFilterImpl(Context context, JSONObject jSONObject, BmfVideoDenoiseFilter.Callback callback) {
        int iMax;
        boolean z;
        int iInit;
        this.mBitrateRatioGE1080p = -1.0f;
        this.mBitrateRatioLT1080p = -1.0f;
        this.mBackend = 2;
        this.mPoolSize = 3;
        this.mInplaceProcess2D = true;
        if (jSONObject == null) {
            onError(-3, TAG, "init params is null", null);
            return;
        }
        int iOptInt = jSONObject.optInt("maxWidth", 1200);
        int iOptInt2 = jSONObject.optInt("maxHeight", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        if (jSONObject.optBoolean("landscape")) {
            iMax = Math.max(iOptInt, iOptInt2);
            iOptInt2 = Math.min(iOptInt, iOptInt2);
        } else {
            iMax = iOptInt;
        }
        int iOptInt3 = jSONObject.optInt("abStrategyV2", 0);
        if (iMax > 0 && iOptInt2 > 0 && iOptInt3 > 0) {
            this.mInplaceProcess2D = jSONObject.optBoolean("inplaceProcess2D", true);
            if (!jSONObject.isNull("algorithmType")) {
                this.mAlgorithmType = jSONObject.optInt("algorithmType", 0);
                this.mBackend = jSONObject.optInt("backend", 2);
                this.mPoolSize = jSONObject.optInt("poolSize", 3);
                this.mReservedParam = jSONObject.optInt("reservedParam", !this.mInplaceProcess2D ? 1 : 0);
                z = true;
            } else {
                z = false;
            }
            int iOptInt4 = jSONObject.optInt("windowType", 1);
            boolean zOptBoolean = jSONObject.optBoolean("useFp16", true);
            int iOptInt5 = jSONObject.optInt("weakISO", 75);
            int iOptInt6 = jSONObject.optInt("mediumISO", 800);
            int iOptInt7 = jSONObject.optInt("strongISO", 1500);
            String programCache = parseProgramCache(context, jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bitrateRatios");
            if (jSONObjectOptJSONObject != null) {
                this.mBitrateRatioGE1080p = (float) jSONObjectOptJSONObject.optDouble("ge1080p", -1.0d);
                this.mBitrateRatioLT1080p = (float) jSONObjectOptJSONObject.optDouble("lt1080p", -1.0d);
            }
            try {
                try {
                    Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bmf_mods.Denoise").getConstructor(new Class[0]).newInstance(new Object[0]);
                    if (objNewInstance instanceof DenoiseAPI) {
                        DenoiseAPI denoiseAPI = (DenoiseAPI) objNewInstance;
                        this.mDenoise = denoiseAPI;
                        if (!z) {
                            iInit = denoiseAPI.Init(iMax, iOptInt2, iOptInt4, zOptBoolean, programCache, iOptInt3, iOptInt7, iOptInt6, iOptInt5);
                        } else {
                            iInit = denoiseAPI.Init(this.mAlgorithmType, this.mBackend, this.mPoolSize, iMax, iOptInt2, iOptInt4, zOptBoolean, programCache, iOptInt3, iOptInt7, iOptInt6, iOptInt5, this.mReservedParam);
                        }
                        if (iInit != 0) {
                            String str = TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Denoise.Init returns ");
                            sb.append(iInit);
                            onError(-7, str, StringBuilderCache.release(sb), null);
                            release();
                            return;
                        }
                        this.mLastCode = 0;
                        AVLog.iow(TAG, "Denoise.Init success.");
                        this.mCallback = callback;
                        notifyBitrateRatioChange(true);
                        return;
                    }
                    String str2 = TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("instance type error: ");
                    sb2.append(objNewInstance);
                    onError(-4, str2, StringBuilderCache.release(sb2), null);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.BmfVideoDenoiseFilterImpl", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    String str3 = TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("create instance failed: ");
                    sb3.append(jSONObject);
                    onError(-5, str3, StringBuilderCache.release(sb3), th);
                    release();
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfVideoDenoiseFilterImpl", "<i", "java/lang/Exception", ProfileManager.VERSION);
                onError(-2, TAG, "reflect error. ", e);
                return;
            }
        }
        String str4 = TAG;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Params for color hist are illegal: ");
        sb4.append(jSONObject);
        onError(-3, str4, StringBuilderCache.release(sb4), null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x010e, code lost:
    
        if (r3 == r30[0]) goto L46;
     */
    @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int process(int r25, boolean r26, int r27, int r28, float[] r29, int[] r30) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilterImpl.process(int, boolean, int, int, float[], int[]):int");
    }
}
