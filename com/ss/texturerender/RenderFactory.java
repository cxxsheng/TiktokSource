package com.ss.texturerender;

import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.overlay.OverlayVideoTextureRenderer;
import java.lang.reflect.Constructor;

/* loaded from: classes46.dex */
public class RenderFactory {
    public static TextureRenderer createRender(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig, boolean z) throws NoSuchMethodException, SecurityException {
        if ((i & 4) > 0) {
            return new OverlayVideoTextureRenderer(effectConfig, i, eGLContext, eGLConfig);
        }
        if ((i & 8) > 0) {
            try {
                Class<?> clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(0, "com.ss.texturerenderpicovr.PicoVRVideoTextureRender");
                if (clzUsingPluginLoader != null) {
                    Constructor<?> constructor = clzUsingPluginLoader.getConstructor(EffectConfig.class, Integer.TYPE);
                    if (constructor != null) {
                        return (TextureRenderer) constructor.newInstance(effectConfig, Integer.valueOf(i));
                    }
                    TextureRenderLog.e(i, "PicoTextureRender", "PicoTextureCreate fail constructor is null");
                    return null;
                }
                TextureRenderLog.e(i, "PicoTextureRender", "PicoTextureCreate fail srClz is null");
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.RenderFactory", "createRender", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PicoTextureCreate fail:");
                sb.append(e.toString());
                TextureRenderLog.e(i, "PicoTextureRender", StringBuilderCache.release(sb));
                return null;
            }
        }
        return new VideoTextureRenderer(effectConfig, i, eGLContext, eGLConfig, z);
    }
}
