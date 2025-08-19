package com.ss.texturerender.effect;

import X.C2304751F3e;
import X.C2304761F3f;
import X.InterfaceC2304771F3g;
import X.InterfaceC2304811F3k;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bmf_mods_lite_api.exception.BmfException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.TextureRenderHelper;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.effect.EffectTexture;
import com.xiaomi.push.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes47.dex */
public class GLAesBoostFilter extends AbsEffect {
    public final int STATUS_ERROR;
    public final int STATUS_INITIALIZED;
    public final int STATUS_RELEASED;
    public final int STATUS_RUNNING;
    public C2304761F3f mAesBoostConfig;
    public InterfaceC2304811F3k mAesBoostObject;
    public Bundle mAesBoostParamsBundle;
    public int mAlgType;
    public float mAlpha;
    public int mDownSample;
    public int mFadeInThreshold;
    public int mFrameCount;
    public int mGroupId;
    public final AtomicInteger mInitErrorCode;
    public int mInterval;
    public WeakReference<VideoSurfaceTexture> mLastSurfaceTextureRef;
    public int mMaxHeight;
    public int mMaxWidth;
    public boolean mNewVideo;
    public int mPoolSize;
    public float[] mSTMatrix;
    public final AtomicInteger mStatus;

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        if (!this.mStatus.compareAndSet(1, 0) && !this.mStatus.compareAndSet(2, 0) && !this.mStatus.compareAndSet(-1, 0)) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "released");
            return super.release();
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, BuildConfig.BUILD_TYPE);
        InterfaceC2304811F3k interfaceC2304811F3k = this.mAesBoostObject;
        if (interfaceC2304811F3k != null) {
            interfaceC2304811F3k.Free();
            this.mAesBoostObject = null;
        }
        this.mLastSurfaceTextureRef = new WeakReference<>(null);
        this.mAlgType = 0;
        this.mMaxWidth = 0;
        this.mMaxHeight = 0;
        this.mPoolSize = 0;
        this.mDownSample = 0;
        this.mAesBoostConfig = null;
        this.mInitErrorCode.set(0);
        return super.release();
    }

    private void setUseAesBoost(int i) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setOption(19, this.mEffectType, i);
        }
    }

    public GLAesBoostFilter(int i) {
        super(i, 28);
        this.mSTMatrix = new float[16];
        this.mNewVideo = true;
        this.mInterval = -1;
        this.mGroupId = -1;
        this.mAlpha = 1.0f;
        this.STATUS_ERROR = -1;
        this.STATUS_INITIALIZED = 1;
        this.STATUS_RUNNING = 2;
        this.mStatus = new AtomicInteger(0);
        this.mInitErrorCode = new AtomicInteger(0);
        this.mLastSurfaceTextureRef = new WeakReference<>(null);
        this.mAesBoostParamsBundle = null;
    }

    /* loaded from: classes46.dex */
    public static class MyAesBoostInitCallback implements InterfaceC2304771F3g {
        public final String TAG;
        public final WeakReference<GLAesBoostFilter> mFilterRef;
        public final int mTexType;

        @Override // X.InterfaceC2304771F3g
        public void onInitResult(int i) {
            int i2 = this.mTexType;
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInit status = ");
            sb.append(i);
            TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
            GLAesBoostFilter gLAesBoostFilter = this.mFilterRef.get();
            if (gLAesBoostFilter == null) {
                TextureRenderLog.w(this.mTexType, this.TAG, "onInit but no instance");
            } else if (i == 0) {
                gLAesBoostFilter.mInitErrorCode.set(0);
                gLAesBoostFilter.mStatus.compareAndSet(1, 2);
            } else {
                gLAesBoostFilter.mInitErrorCode.set(i);
                gLAesBoostFilter.mStatus.compareAndSet(1, -1);
            }
        }

        public MyAesBoostInitCallback(String str, int i, GLAesBoostFilter gLAesBoostFilter) {
            this.TAG = str;
            this.mTexType = i;
            this.mFilterRef = new WeakReference<>(gLAesBoostFilter);
        }
    }

    private boolean checkNeedReInit(Bundle bundle) {
        if (bundle == null) {
            return true;
        }
        int i = bundle.getInt("aes_boost_alg_type", 0);
        int i2 = bundle.getInt("aes_boost_max_width", 0);
        int i3 = bundle.getInt("aes_boost_max_height", 0);
        int i4 = bundle.getInt("aes_boost_pool_size", 2);
        if (this.mAlgType == i && this.mMaxWidth == i2 && this.mMaxHeight == i3 && this.mPoolSize == i4) {
            if (this.mAesBoostConfig == null) {
                return true;
            }
            if (!bundle.getString("dm_init_model_prefix", "").equals(this.mAesBoostConfig.LIZIZ)) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "modelNamePrefix changed");
                return true;
            }
            if (!Arrays.equals(this.mAesBoostConfig.LIZJ, bundle.getIntArray("dm_init_model_group_ids"))) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "groupIds changed");
                return true;
            }
            if (this.mDownSample == bundle.getInt("aes_boost_down_sample", 1)) {
                return false;
            }
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "downSample changed");
            return true;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "params changed");
        return true;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        if (!this.mStatus.compareAndSet(0, 1)) {
            if (this.mStatus.get() != -1 && !checkNeedReInit(bundle)) {
                return 0;
            }
            release();
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "reInit");
            this.mStatus.set(1);
        }
        try {
            this.mAesBoostObject = (InterfaceC2304811F3k) TextureRenderHelper.getClzUsingPluginLoader(1, "com.bytedance.bmf_mods_lite.AesBoost").getConstructor(Context.class).newInstance(TextureRenderManager.getManager().getContext());
            this.mAlgType = bundle.getInt("aes_boost_alg_type", 0);
            this.mMaxWidth = bundle.getInt("aes_boost_max_width", 0);
            this.mMaxHeight = bundle.getInt("aes_boost_max_height", 0);
            this.mPoolSize = bundle.getInt("aes_boost_pool_size", 2);
            this.mDownSample = bundle.getInt("aes_boost_down_sample", 1);
            String string = bundle.getString("aes_boost_license_module_name", "");
            String string2 = bundle.getString("aes_boost_program_cache_dir", "");
            try {
                C2304751F3e c2304751F3e = new C2304751F3e();
                String string3 = bundle.getString("dm_init_host", "");
                String string4 = bundle.getString("dm_init_accesskey", "");
                if (!TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string4)) {
                    ((HashMap) c2304751F3e.LIZ).put("host", string3);
                    ((HashMap) c2304751F3e.LIZ).put("accessKey", string4);
                }
                String string5 = bundle.getString("dm_init_model_prefix", "");
                if (!TextUtils.isEmpty(string5)) {
                    c2304751F3e.LIZIZ = string5;
                }
                int[] intArray = bundle.getIntArray("dm_init_model_group_ids");
                if (intArray != null && intArray.length >= 1) {
                    c2304751F3e.LIZJ = intArray;
                }
                String string6 = bundle.getString("dm_init_app_id", "");
                if (!TextUtils.isEmpty(string6)) {
                    ((HashMap) c2304751F3e.LIZ).put("appID", string6);
                }
                String string7 = bundle.getString("dm_init_deviceid", "");
                if (!TextUtils.isEmpty(string7)) {
                    ((HashMap) c2304751F3e.LIZ).put("deviceId", string7);
                }
                String string8 = bundle.getString("dm_init_app_ver", "");
                if (!TextUtils.isEmpty(string8)) {
                    ((HashMap) c2304751F3e.LIZ).put("appVersion", string8);
                }
                String string9 = bundle.getString("dm_init_platmsdk_ver", "");
                if (!TextUtils.isEmpty(string9)) {
                    ((HashMap) c2304751F3e.LIZ).put("platformSdkVersion", string9);
                }
                c2304751F3e.LIZLLL = this.mDownSample;
                this.mAesBoostConfig = c2304751F3e.LIZ();
                int i = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("algType = ");
                sb.append(this.mAlgType);
                sb.append(", maxWidth = ");
                sb.append(this.mMaxWidth);
                sb.append(", maxHeight = ");
                sb.append(this.mMaxHeight);
                sb.append(", poolSize = ");
                sb.append(this.mPoolSize);
                sb.append(", config = ");
                sb.append(this.mAesBoostConfig);
                TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                int iInit = this.mAesBoostObject.Init(this.mAlgType, this.mMaxWidth, this.mMaxHeight, this.mPoolSize, string, string2, this.mAesBoostConfig, new MyAesBoostInitCallback(this.LOG_TAG, this.mTexType, this));
                if (iInit < 0) {
                    setInitErrorCode(iInit, "init failed");
                    this.mStatus.set(-1);
                    return -1;
                }
                setOption(bundle);
                int i2 = this.mTexType;
                String str2 = this.LOG_TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init success = ");
                sb2.append(iInit);
                TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb2));
                return 0;
            } catch (BmfException e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.ef.GLAesBoostFilter", "in", "com/bytedance/bmf_mods_lite_api/exception/BmfException", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("build config exp = ");
                sb3.append(e);
                setInitErrorCode(6, StringBuilderCache.release(sb3));
                this.mStatus.set(-1);
                return -1;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.texturerender.ef.GLAesBoostFilter", "in", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("newInstance exp = ");
            sb4.append(e2);
            setInitErrorCode(10, StringBuilderCache.release(sb4));
            this.mAesBoostObject = null;
            this.mStatus.set(-1);
            return -1;
        }
    }

    private void setErrorCode(int i, String str) {
        if (i != 0) {
            int i2 = this.mTexType;
            String str2 = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error = ");
            sb.append(i);
            sb.append(" detail = ");
            sb.append(str);
            TextureRenderLog.e(i2, str2, StringBuilderCache.release(sb));
        }
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            if (i != 0) {
                videoSurfaceTexture.notifyError(i, this.mEffectType, str);
            } else {
                videoSurfaceTexture.setOption(126, this.mEffectType, 0);
            }
        }
    }

    private void setInitErrorCode(int i, String str) {
        if (i != 0) {
            int i2 = this.mTexType;
            String str2 = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error = ");
            sb.append(i);
            sb.append(" detail = ");
            sb.append(str);
            TextureRenderLog.e(i2, str2, StringBuilderCache.release(sb));
        }
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.notifyInitError(i, this.mEffectType, str);
        }
        this.mInitErrorCode.set(i);
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        VideoSurfaceTexture videoSurfaceTexture;
        int iProcessTextureMix;
        if (this.mSurfaceTexture == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "invalid surface texture");
            return effectTexture;
        }
        if (this.mStatus.get() != 2) {
            if (this.mStatus.get() == -1) {
                int i = this.mInitErrorCode.get();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.mSurfaceTexture);
                sb.append(" init failed");
                setErrorCode(i, StringBuilderCache.release(sb));
            }
            setUseAesBoost(0);
            return effectTexture;
        }
        VideoSurfaceTexture videoSurfaceTexture2 = this.mLastSurfaceTextureRef.get();
        int i2 = this.mTexType;
        if (i2 == 0) {
            if (videoSurfaceTexture2 == null || videoSurfaceTexture2 != this.mSurfaceTexture) {
                this.mLastSurfaceTextureRef = new WeakReference<>(this.mSurfaceTexture);
                Bundle bundleOption = this.mSurfaceTexture.getBundleOption(180);
                if (bundleOption == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.mSurfaceTexture);
                    sb2.append(" no params found");
                    setErrorCode(11, StringBuilderCache.release(sb2));
                    setUseAesBoost(0);
                    return effectTexture;
                }
                this.mInterval = bundleOption.getInt("aes_boost_interval", -1);
                this.mGroupId = bundleOption.getInt("aes_boost_group_id", -1);
                this.mFadeInThreshold = bundleOption.getInt("aes_boost_fade_in_threshold", 0);
                this.mNewVideo = true;
                this.mFrameCount = 0;
                int i3 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.mSurfaceTexture);
                sb3.append(" set interval = ");
                sb3.append(this.mInterval);
                sb3.append(", groupId = ");
                sb3.append(this.mGroupId);
                sb3.append(", fadeInThreshold = ");
                sb3.append(this.mFadeInThreshold);
                TextureRenderLog.i(i3, str, StringBuilderCache.release(sb3));
            }
        } else if (i2 == 1 && (videoSurfaceTexture = this.mSurfaceTexture) != null) {
            Bundle bundleOption2 = videoSurfaceTexture.getBundleOption(180);
            if (bundleOption2 == null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.mSurfaceTexture);
                sb4.append(" no params found");
                setErrorCode(11, StringBuilderCache.release(sb4));
                setUseAesBoost(0);
                return effectTexture;
            }
            if (this.mAesBoostParamsBundle != bundleOption2) {
                this.mInterval = bundleOption2.getInt("aes_boost_interval", -1);
                this.mGroupId = bundleOption2.getInt("aes_boost_group_id", -1);
                this.mFadeInThreshold = bundleOption2.getInt("aes_boost_fade_in_threshold", 0);
                this.mNewVideo = true;
                this.mFrameCount = 0;
                int i4 = this.mTexType;
                String str2 = this.LOG_TAG;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.mSurfaceTexture);
                sb5.append(" set interval = ");
                sb5.append(this.mInterval);
                sb5.append(", groupId = ");
                sb5.append(this.mGroupId);
                sb5.append(", fadeInThreshold = ");
                sb5.append(this.mFadeInThreshold);
                sb5.append(", newVideo = ");
                sb5.append(this.mNewVideo);
                TextureRenderLog.i(i4, str2, StringBuilderCache.release(sb5));
                this.mAesBoostParamsBundle = bundleOption2;
            }
        }
        if (this.mInterval >= 0 && this.mGroupId >= 0) {
            int width = effectTexture.getWidth();
            int height = effectTexture.getHeight();
            int texID = effectTexture.getTexID();
            int texTarget = effectTexture.getTexTarget();
            if (texTarget == 36197) {
                this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
                iProcessTextureMix = this.mAesBoostObject.ProcessOesTextureMix(texID, width, height, this.mSTMatrix, this.mNewVideo, this.mInterval, this.mGroupId);
            } else {
                iProcessTextureMix = this.mAesBoostObject.ProcessTextureMix(texID, width, height, this.mNewVideo, this.mInterval, this.mGroupId);
            }
            if (iProcessTextureMix < 0) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(this.mSurfaceTexture);
                sb6.append(" process textureMix failed texId = ");
                sb6.append(texID);
                sb6.append(", texTarget = ");
                sb6.append(texTarget);
                sb6.append(", width = ");
                sb6.append(width);
                sb6.append(", height = ");
                sb6.append(height);
                sb6.append(", maxWidth = ");
                sb6.append(this.mMaxWidth);
                sb6.append(", maxHeight = ");
                sb6.append(this.mMaxHeight);
                setErrorCode(iProcessTextureMix, StringBuilderCache.release(sb6));
                setUseAesBoost(0);
                return effectTexture;
            }
            int iGetResultTextureMix = this.mAesBoostObject.GetResultTextureMix();
            if (iGetResultTextureMix <= 0) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(this.mSurfaceTexture);
                sb7.append(" get resultMix failed");
                setErrorCode(iGetResultTextureMix, StringBuilderCache.release(sb7));
                setUseAesBoost(0);
                return effectTexture;
            }
            EffectTexture effectTexture2 = new EffectTexture((EffectTextureManager) null, iGetResultTextureMix, 1, 1, 32879, (Bundle) null);
            effectTexture2.setUsage(EffectTexture.TextureUsage.LUT_3D);
            int i5 = this.mFadeInThreshold;
            if (i5 > 0) {
                this.mAlpha = Math.min((1.0f / i5) * this.mSurfaceTexture.getFrameCountReceived(), 1.0f);
            } else {
                this.mAlpha = 1.0f;
            }
            effectTexture2.setAlpha(this.mAlpha);
            if (this.mFrameCount % 100 == 0) {
                int i6 = this.mTexType;
                String str3 = this.LOG_TAG;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(this.mSurfaceTexture);
                sb8.append(" process success texId = ");
                sb8.append(iGetResultTextureMix);
                sb8.append(", newVideo = ");
                sb8.append(this.mNewVideo);
                sb8.append(", interval = ");
                sb8.append(this.mInterval);
                sb8.append(", groupId = ");
                sb8.append(this.mGroupId);
                TextureRenderLog.i(i6, str3, StringBuilderCache.release(sb8));
            }
            this.mFrameCount++;
            this.mNewVideo = false;
            setErrorCode(0, "");
            setUseAesBoost(1);
            return effectTexture2;
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(this.mSurfaceTexture);
        sb9.append(" invalid interval = ");
        sb9.append(this.mInterval);
        sb9.append(", groupId = ");
        sb9.append(this.mGroupId);
        setErrorCode(7, StringBuilderCache.release(sb9));
        setUseAesBoost(0);
        return effectTexture;
    }
}
