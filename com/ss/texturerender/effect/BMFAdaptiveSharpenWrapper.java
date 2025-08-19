package com.ss.texturerender.effect;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.SharpenBaseWrapper;
import com.ss.texturerender.TextureRenderHelper;
import com.ss.texturerender.TextureRenderLog;
import java.lang.reflect.Method;

/* loaded from: classes46.dex */
public class BMFAdaptiveSharpenWrapper extends SharpenBaseWrapper {
    public Method mGetOutputMethod;
    public Method mInitMethod;
    public Method mProcessMethod;
    public Method mProcessOESMethod;
    public Method mReleaseMethod;
    public Object mSharpenObject;
    public int mTexType;

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int GetAdaptiveSharpenOutput() {
        Method method;
        Object obj_invokeMethod;
        Object obj = this.mSharpenObject;
        if (obj == null || (method = this.mGetOutputMethod) == null || (obj_invokeMethod = _invokeMethod(method, obj, new Object[0])) == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public void ReleaseAdaptiveSharpen() {
        Method method;
        Object obj = this.mSharpenObject;
        if (obj != null && (method = this.mReleaseMethod) != null) {
            _invokeMethod(method, obj, new Object[0]);
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "ReleaseAdaptiveSharpen");
        }
        this.mSharpenObject = null;
    }

    public BMFAdaptiveSharpenWrapper(int i) {
        this.mTexType = i;
        TextureRenderLog.i(i, this.LOG_TAG, "new BMFAdaptiveSharpenWrapper");
        try {
            Class<?> clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(1, "com.bytedance.bmf_mods.Sharp");
            if (clzUsingPluginLoader != null) {
                Class<?> cls = Integer.TYPE;
                Class<?> cls2 = Float.TYPE;
                this.mInitMethod = clzUsingPluginLoader.getDeclaredMethod("Init", cls, cls, cls, cls, String.class, cls2, cls2, cls2, Boolean.TYPE, cls2, cls2);
                this.mProcessMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessTexture", cls, cls, cls);
                this.mProcessOESMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessOesTexture", cls, cls, cls, float[].class, float[].class, float[].class);
                this.mGetOutputMethod = clzUsingPluginLoader.getDeclaredMethod("GetResult", new Class[0]);
                this.mReleaseMethod = clzUsingPluginLoader.getDeclaredMethod("Free", new Class[0]);
                this.mSharpenObject = clzUsingPluginLoader.newInstance();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.ef.BMFAdaptiveSharpenWrapper", "<i", "java/lang/Exception", ProfileManager.VERSION);
            int i2 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AdaptiveSharpen get fail:");
            sb.append(e.toString());
            TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
            this.mSharpenObject = null;
            this.mInitMethod = null;
            this.mProcessMethod = null;
            this.mGetOutputMethod = null;
            this.mReleaseMethod = null;
        }
    }

    private Object _invokeMethod(Method method, Object obj, Object... objArr) {
        if (method != null && obj != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.ef.BMFAdaptiveSharpenWrapper", "_invokeMethod", "java/lang/Exception", ProfileManager.VERSION);
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, e.toString());
                return null;
            }
        }
        return null;
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenProcess(int i, int i2, int i3) {
        Method method;
        Object obj_invokeMethod;
        Object obj = this.mSharpenObject;
        if (obj == null || (method = this.mProcessMethod) == null || (obj_invokeMethod = _invokeMethod(method, obj, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3))) == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenOesProcess(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z) {
        Method method;
        Object obj_invokeMethod;
        Object obj = this.mSharpenObject;
        if (obj == null || (method = this.mProcessOESMethod) == null || (obj_invokeMethod = _invokeMethod(method, obj, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fArr, fArr2, fArr3)) == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int InitAdaptiveSharpen(int i, int i2, int i3, int i4, String str, float f, float f2, float f3, boolean z, float f4, float f5) {
        Object obj_invokeMethod = _invokeMethod(this.mInitMethod, this.mSharpenObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), str, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Boolean.valueOf(z), Float.valueOf(f4), Float.valueOf(f5));
        if (obj_invokeMethod == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }
}
