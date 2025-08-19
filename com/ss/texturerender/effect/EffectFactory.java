package com.ss.texturerender.effect;

import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.texturerender.TextureRenderHelper;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.effect.ICEffect.ICEffectWrapper;
import com.ss.texturerender.effect.vr.GLPanorama180To360Filter;
import com.ss.texturerender.effect.vr.GLPanoramaFilter;
import com.ss.texturerender.fov.GLTileCompositeFilter;
import java.lang.reflect.Constructor;

/* loaded from: classes47.dex */
public class EffectFactory {
    public static AbsEffect createEffect(int i, int i2) throws NoSuchMethodException, SecurityException {
        boolean enableBmfOrLensAsyncInit;
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null && i == 0) {
            enableBmfOrLensAsyncInit = manager.getEnableBmfOrLensAsyncInit();
        } else {
            enableBmfOrLensAsyncInit = false;
        }
        switch (i2) {
            case 1:
                return new AdaptiveSharpenEffect(i, enableBmfOrLensAsyncInit);
            case 2:
                return new GLLutFilter(i);
            case 3:
                return new GLOesTo2DFilter(i);
            case 4:
                return new GLHDR2SDRFilter(i);
            case 5:
                if ((i & 8) > 0) {
                    try {
                        Class<?> clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(0, "com.ss.texturerenderpicovr.PicoVRVideoOCLSREffect");
                        if (clzUsingPluginLoader != null) {
                            Constructor<?> constructor = clzUsingPluginLoader.getConstructor(Integer.TYPE);
                            if (constructor != null) {
                                return (AbsEffect) constructor.newInstance(Integer.valueOf(i));
                            }
                            TextureRenderLog.e(i, "PicoTextureSREffect", "PicoTextureSREffect fail constructor is null");
                            return null;
                        }
                        TextureRenderLog.e(i, "PicoTextureSREffect", "PicoTextureSREffect fail srClz is null");
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.texturerender.ef.EffectFactory", "createEffect", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PicoTextureSREffect fail:");
                        sb.append(e.toString());
                        TextureRenderLog.e(i, "PicoTextureSREffect", StringBuilderCache.release(sb));
                        return null;
                    }
                }
                return new VideoOCLSREffect(i, enableBmfOrLensAsyncInit);
            case 6:
            case 11:
            case 13:
            case 19:
            case 20:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
            case 24:
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
            default:
                return null;
            case 7:
                return new GLDefaultFilter(i);
            case 8:
                if ((i & 8) > 0) {
                    try {
                        Class<?> clzUsingPluginLoader2 = TextureRenderHelper.getClzUsingPluginLoader(0, "com.ss.texturerenderpicovr.PicoVRVideoVREffect");
                        if (clzUsingPluginLoader2 != null) {
                            Constructor<?> constructor2 = clzUsingPluginLoader2.getConstructor(Integer.TYPE);
                            if (constructor2 != null) {
                                return (AbsEffect) constructor2.newInstance(Integer.valueOf(i));
                            }
                            TextureRenderLog.e(i, "PicoTextureVREffect", "PicoTextureVREffect fail constructor is null");
                            return null;
                        }
                        TextureRenderLog.e(i, "PicoTextureVREffect", "PicoTextureVREffect fail srClz is null");
                        return null;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.texturerender.ef.EffectFactory", "createEffect", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PicoTextureVREffect fail:");
                        sb2.append(e2.toString());
                        TextureRenderLog.e(i, "PicoTextureVREffect", StringBuilderCache.release(sb2));
                        return null;
                    }
                }
                return new GLPanoramaFilter(i);
            case 9:
                return new GLMattingFilter(i);
            case 10:
                return new GLGaussianBlurFilter(i);
            case 12:
                return new GLPanorama180To360Filter(i);
            case 14:
                return new AdaptiveGradingEffect(i);
            case 15:
                return new GLSelectiveGaussianBlurFilter3(i);
            case 16:
                return new BMFVQScoreWrapper(i);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new GLWatermarkFilter(i);
            case 18:
                return new GLTileCompositeFilter(i);
            case 21:
                return new ICEffectWrapper(i);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return new GLAutoStereoScopyFilter(i);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return new GLBlitFilter(i);
            case 26:
                return new GLBlitOESFliter(i);
            case 28:
                return new GLAesBoostFilter(i);
            case 29:
                return new GLAnimationFilter(i);
            case 30:
                return new GLBrightnessBalanceFilter(i);
        }
    }
}
