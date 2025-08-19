package com.ss.texturerender;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.lang.reflect.Method;

/* loaded from: classes46.dex */
public class AdaptiveGradingWrapper {
    public final String LOG_TAG;
    public Object mAdaptiveGradingObject;
    public float[] mBrightnessThreshold;
    public String mCacheFile;
    public float[] mContrastThreshold;
    public Method mFreeMethod;
    public Method mInitMethod;
    public int mMaxHeight;
    public int mMaxInitRetryCount;
    public int mMaxWidth;
    public Method mProcessMethod;
    public Method mProcessOesMethod;
    public float[] mSaturationThreshold;
    public int mTexType;

    public void free() {
        _invokeMethod(this.mFreeMethod, this.mAdaptiveGradingObject, new Object[0]);
        this.mAdaptiveGradingObject = null;
        this.mInitMethod = null;
        this.mFreeMethod = null;
        this.mProcessMethod = null;
    }

    private void _initObjAndMethod() {
        try {
            Class<?> clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(1, "com.bytedance.bmf_mods.AdaptiveGrading");
            if (clzUsingPluginLoader != null) {
                Class<?> cls = Integer.TYPE;
                this.mInitMethod = clzUsingPluginLoader.getDeclaredMethod("Init", cls, cls, String.class, float[].class, float[].class, float[].class);
                Class<?> cls2 = Float.TYPE;
                Class<?> cls3 = Boolean.TYPE;
                this.mProcessMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessTexture", cls, cls, cls, cls2, cls2, cls2, cls2, cls2, cls2, cls3);
                this.mProcessOesMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessOesTexture", cls, cls, cls, float[].class, cls2, cls2, cls2, cls2, cls2, cls2, cls3);
                this.mFreeMethod = clzUsingPluginLoader.getDeclaredMethod("Free", new Class[0]);
                this.mAdaptiveGradingObject = clzUsingPluginLoader.newInstance();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.AdaptiveGradingWrapper", "_initObjAndMethod", "java/lang/Exception", ProfileManager.VERSION);
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoOCLSR get fail:");
            sb.append(e.toString());
            TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
            this.mAdaptiveGradingObject = null;
            this.mInitMethod = null;
            this.mFreeMethod = null;
            this.mProcessMethod = null;
        }
    }

    public AdaptiveGradingWrapper(int i) {
        this.mTexType = -1;
        String logTag = TextureRenderLog.getLogTag(this);
        this.LOG_TAG = logTag;
        this.mTexType = i;
        TextureRenderLog.i(i, logTag, "new AdaptiveGradingWrapper");
    }

    private Object _invokeMethod(Method method, Object obj, Object... objArr) {
        if (method != null && obj != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.AdaptiveGradingWrapper", "_invokeMethod", "java/lang/Exception", ProfileManager.VERSION);
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, e.toString());
                return null;
            }
        }
        return null;
    }

    public boolean init(int i, int i2, String str, float[] fArr, float[] fArr2, float[] fArr3) {
        if (this.mAdaptiveGradingObject == null || this.mInitMethod == null) {
            _initObjAndMethod();
        }
        if (i <= 0) {
            i = 1440;
        }
        this.mMaxWidth = i;
        if (i2 <= 0) {
            i2 = OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        this.mMaxHeight = i2;
        this.mCacheFile = str;
        this.mBrightnessThreshold = fArr;
        this.mContrastThreshold = fArr2;
        this.mSaturationThreshold = fArr3;
        Object obj_invokeMethod = _invokeMethod(this.mInitMethod, this.mAdaptiveGradingObject, Integer.valueOf(i), Integer.valueOf(this.mMaxHeight), str, fArr, fArr2, fArr3);
        if (obj_invokeMethod != null && (obj_invokeMethod instanceof Integer) && ((Integer) obj_invokeMethod).intValue() >= 0) {
            return true;
        }
        int i3 = this.mTexType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdaptiveGrading init error:");
        sb.append(obj_invokeMethod);
        TextureRenderLog.i(i3, "AdaptiveGrading", StringBuilderCache.release(sb));
        free();
        return false;
    }

    public int process(int i, int i2, int i3, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        Object obj = this.mAdaptiveGradingObject;
        if (obj != null && this.mInitMethod != null) {
            if (i >= 0 && i2 > 0 && i3 > 0) {
                Object obj_invokeMethod = _invokeMethod(this.mProcessMethod, obj, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5), Float.valueOf(f6), Boolean.valueOf(z));
                if (obj_invokeMethod != null && (obj_invokeMethod instanceof Integer)) {
                    Integer num = (Integer) obj_invokeMethod;
                    if (num.intValue() >= 0) {
                        return num.intValue();
                    }
                    return i;
                }
                return i;
            }
            TextureRenderLog.i(this.mTexType, "AdaptiveGrading", "AdaptiveGrading width height = 0");
            return i;
        }
        TextureRenderLog.i(this.mTexType, "AdaptiveGrading", "AdaptiveGrading mInitMethod null");
        return i;
    }

    public int processOES(int i, int i2, int i3, float[] fArr, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        Object obj = this.mAdaptiveGradingObject;
        if (obj != null && this.mInitMethod != null) {
            if (i >= 0 && i2 > 0 && i3 > 0) {
                Object obj_invokeMethod = _invokeMethod(this.mProcessOesMethod, obj, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fArr, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5), Float.valueOf(f6), Boolean.valueOf(z));
                if (obj_invokeMethod != null && (obj_invokeMethod instanceof Integer)) {
                    Integer num = (Integer) obj_invokeMethod;
                    if (num.intValue() >= 0) {
                        return num.intValue();
                    }
                }
                return i;
            }
            TextureRenderLog.i(this.mTexType, "AdaptiveGrading", "AdaptiveGrading oes width height = 0");
            return i;
        }
        TextureRenderLog.i(this.mTexType, "AdaptiveGrading", "AdaptiveGrading oes mInitMethod null");
        return i;
    }
}
