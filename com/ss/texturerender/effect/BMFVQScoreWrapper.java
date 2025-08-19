package com.ss.texturerender.effect;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bmf_mods_api.VqscoreLiveCallbackAPI;
import com.bytedance.bmf_mods_api.VqscoreProcessCallbackAPI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.TextureRenderHelper;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.TextureRenderer;
import com.ss.texturerender.VideoSurfaceTexture;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes47.dex */
public class BMFVQScoreWrapper extends AbsEffect {
    public final int OPENCL;
    public final int OPENGL;
    public final String defaultAccessKey;
    public final int defaultConcurrencyLimit;
    public final String defaultPlatformSdkVersion;
    public int mAlgorithmType;
    public int mBackEnd;
    public String mCachePath;
    public int mConcurrencyLimit;
    public Method mDownloadMethod;
    public Method mDownlodCallbackMethod;
    public int mForwardType;
    public Method mFreeMethod;
    public Method mInitMethod;
    public boolean mInited;
    public float mProcessAverageCostTime;
    public Method mProcessCallbackMethod;
    public Method mProcessMethod;
    public Method mProcessOesMethod;
    public float mProcessSuccessFrame;
    public float mProcessSumCostTime;
    public float mProcessSumFrame;
    public long mSequenceId;
    public boolean mSupportVQSCoreAfterEffect;
    public Object mVQScoreObject;
    public Map<Long, Long> mVqscoreTimeMap;

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        return null;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        Method method;
        Object obj = this.mVQScoreObject;
        if (obj != null && (method = this.mFreeMethod) != null) {
            _invokeMethod(method, obj, new Object[0]);
        }
        this.mVQScoreObject = null;
        this.mVqscoreTimeMap = null;
        return super.release();
    }

    private void _initObjAndMethod() {
        try {
            Class<?> clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(1, "com.bytedance.bmf_mods.VqscoreLive");
            if (clzUsingPluginLoader != null) {
                Class<?> cls = Integer.TYPE;
                this.mInitMethod = clzUsingPluginLoader.getDeclaredMethod("Init", cls, cls, cls, cls, Boolean.TYPE, String.class, cls);
                this.mDownlodCallbackMethod = clzUsingPluginLoader.getDeclaredMethod("SetCallback", VqscoreLiveCallbackAPI.class);
                this.mDownloadMethod = clzUsingPluginLoader.getDeclaredMethod("DownloadModel", Context.class, Map.class);
                this.mProcessCallbackMethod = clzUsingPluginLoader.getDeclaredMethod("SetProcessCallback", VqscoreProcessCallbackAPI.class);
                Class<?> cls2 = Long.TYPE;
                this.mProcessMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessAsync", cls, cls, cls, cls2);
                this.mProcessOesMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessOesAsync", cls, cls, cls, float[].class, cls2);
                this.mFreeMethod = clzUsingPluginLoader.getDeclaredMethod("Free", new Class[0]);
                this.mVQScoreObject = clzUsingPluginLoader.newInstance();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.ef.BMFVQScoreWrapper", "_initObjAndMethod", "java/lang/Exception", ProfileManager.VERSION);
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BMFVQScore get fail:");
            sb.append(e.toString());
            TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
            this.mVQScoreObject = null;
            this.mInitMethod = null;
            this.mDownlodCallbackMethod = null;
            this.mDownloadMethod = null;
            this.mProcessCallbackMethod = null;
            this.mProcessMethod = null;
            this.mProcessOesMethod = null;
            this.mFreeMethod = null;
        }
    }

    public BMFVQScoreWrapper(int i) {
        super(i, 16);
        this.mCachePath = "";
        this.defaultConcurrencyLimit = 2;
        this.mConcurrencyLimit = -1;
        this.defaultAccessKey = "142710f02c3a11e8b42429f14557854a";
        this.defaultPlatformSdkVersion = "11.0.0";
        this.OPENCL = 2;
        this.OPENGL = 3;
        this.mVqscoreTimeMap = new ConcurrentHashMap();
        this.mBackEnd = 2;
        this.mAlgorithmType = 0;
        this.mForwardType = 1;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new BMFVQScoreWrapper");
        this.mIsSupportOes = 1;
        _initObjAndMethod();
    }

    public void downloadModel(Bundle bundle) {
        boolean z;
        if (!this.mInited && this.mVQScoreObject != null && this.mDownloadMethod != null) {
            String string = bundle.getString("access_key");
            if (TextUtils.isEmpty(string)) {
                string = "142710f02c3a11e8b42429f14557854a";
            }
            String string2 = bundle.getString("sdk_version");
            if (TextUtils.isEmpty(string2)) {
                string2 = "11.0.0";
            }
            String string3 = bundle.getString("host", "");
            if (TextUtils.isEmpty(string3)) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "vqscore host is null");
                VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                if (videoSurfaceTexture != null) {
                    videoSurfaceTexture.notifyError(19, this.mEffectType, "vqscore host is null");
                    return;
                }
                return;
            }
            this.mCachePath = bundle.getString("cache_dir", "");
            this.mConcurrencyLimit = bundle.getInt("concurrency_limit", 2);
            if (bundle.getInt("enable_post_effect") == 1) {
                z = true;
            } else {
                z = false;
            }
            this.mSupportVQSCoreAfterEffect = z;
            this.mBackEnd = bundle.getInt("vqscore_backend", 2);
            this.mAlgorithmType = bundle.getInt("vqscore_alg_type", 0);
            String string4 = bundle.getString("vqscore_download_source", "");
            this.mForwardType = bundle.getInt("vqscore_forward_type", 1);
            HashMap map = new HashMap();
            map.put("accessKey", string);
            map.put("platformSdkVersion", string2);
            map.put("host", string3);
            if (!TextUtils.isEmpty(string4)) {
                map.put("downloadSource", string4);
            }
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vqscore download params: ");
            sb.append(map);
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
            _invokeMethod(this.mDownlodCallbackMethod, this.mVQScoreObject, new VqscoreLiveCallbackAPI() { // from class: com.ss.texturerender.effect.BMFVQScoreWrapper.1
                @Override // com.bytedance.bmf_mods_api.IDownloadCallback
                public void callback(int i2) {
                    BMFVQScoreWrapper bMFVQScoreWrapper = BMFVQScoreWrapper.this;
                    int i3 = bMFVQScoreWrapper.mTexType;
                    String str2 = bMFVQScoreWrapper.LOG_TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("vqscore callback, status: ");
                    sb2.append(i2);
                    TextureRenderLog.i(i3, str2, StringBuilderCache.release(sb2));
                    if (i2 == 1) {
                        BMFVQScoreWrapper.this.mSurfaceTexture.setOption(151, -1);
                        return;
                    }
                    BMFVQScoreWrapper bMFVQScoreWrapper2 = BMFVQScoreWrapper.this;
                    TextureRenderLog.i(bMFVQScoreWrapper2.mTexType, bMFVQScoreWrapper2.LOG_TAG, "download model fail");
                    BMFVQScoreWrapper bMFVQScoreWrapper3 = BMFVQScoreWrapper.this;
                    VideoSurfaceTexture videoSurfaceTexture2 = bMFVQScoreWrapper3.mSurfaceTexture;
                    if (videoSurfaceTexture2 == null) {
                        return;
                    }
                    int i4 = bMFVQScoreWrapper3.mEffectType;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("vqscore download model fail, status: ");
                    sb3.append(i2);
                    videoSurfaceTexture2.notifyError(19, i4, StringBuilderCache.release(sb3));
                }
            });
            _invokeMethod(this.mDownloadMethod, this.mVQScoreObject, TextureRenderManager.getManager().getContext(), map);
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        int iIntValue = -1;
        if (!this.mInited && this.mVQScoreObject != null && this.mInitMethod != null && bundle != null && bundle.getInt("action") == 151) {
            Object obj_invokeMethod = _invokeMethod(this.mInitMethod, this.mVQScoreObject, Integer.valueOf(this.mAlgorithmType), Integer.valueOf(this.mBackEnd), 1, Integer.valueOf(this.mForwardType), Boolean.TRUE, this.mCachePath, Integer.valueOf(this.mConcurrencyLimit));
            if (obj_invokeMethod != null) {
                iIntValue = ((Integer) obj_invokeMethod).intValue();
            }
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vqscore init result: ");
            sb.append(iIntValue);
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
            if (iIntValue == 0) {
                this.mInited = true;
                TextureRenderer textureRenderer = this.mParentRender;
                if (textureRenderer != null) {
                    textureRenderer.setVQSCoreInitResult(true);
                }
            } else {
                VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                if (videoSurfaceTexture != null) {
                    int i2 = this.mEffectType;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("vqscore init fail, ret: ");
                    sb2.append(iIntValue);
                    videoSurfaceTexture.notifyInitError(15, i2, StringBuilderCache.release(sb2));
                    return iIntValue;
                }
            }
        }
        return iIntValue;
    }

    private Object _invokeMethod(Method method, Object obj, Object... objArr) {
        if (method != null && obj != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.ef.BMFVQScoreWrapper", "_invokeMethod", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, e.toString());
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void processVqscore(com.ss.texturerender.effect.EffectTexture r14, final com.ss.texturerender.VideoSurface.VQScoreCallback r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.BMFVQScoreWrapper.processVqscore(com.ss.texturerender.effect.EffectTexture, com.ss.texturerender.VideoSurface$VQScoreCallback, boolean):void");
    }
}
