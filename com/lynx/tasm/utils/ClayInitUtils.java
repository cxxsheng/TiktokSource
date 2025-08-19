package com.lynx.tasm.utils;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.ClayDelegate;
import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ILynxUIRenderer;
import com.lynx.tasm.provider.ResProvider;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes30.dex */
public class ClayInitUtils {
    public static boolean mIsClayValid;

    public static boolean isClayValid() {
        return mIsClayValid;
    }

    public static boolean initClaySo(Context context, INativeLibraryLoader iNativeLibraryLoader, ResProvider resProvider) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.loader.RenderkitLoader").getMethod("initRenderkit", Context.class, INativeLibraryLoader.class, ResProvider.class), null, new Object[]{context, iNativeLibraryLoader, resProvider});
            mIsClayValid = true;
            return true;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Reflective call RenderkitLoader.initRenderkit failed: ");
            sb.append(e);
            LLog.e("InitClay", StringBuilderCache.release(sb));
            mIsClayValid = false;
            return false;
        }
    }

    public static ClayDelegate initClayDelegateForLynxView(LynxView lynxView, Context context, ILynxUIRenderer iLynxUIRenderer, String str) {
        try {
            return (ClayDelegate) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.ClayInitiator").getDeclaredMethod("init", LynxView.class, Context.class, ILynxUIRenderer.class, String.class), null, new Object[]{lynxView, context, iLynxUIRenderer, str});
        } catch (ClassNotFoundException e) {
            LLog.e("InitClay", "Could not init renderkit view");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Fatal: init renderkit view error: ");
            sb.append(e.getCause());
            throw new RuntimeException(StringBuilderCache.release(sb));
        } catch (IllegalAccessException e2) {
            LLog.e("InitClay", "Could not init renderkit view");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Fatal: init renderkit view error: ");
            sb2.append(e2.getCause());
            throw new RuntimeException(StringBuilderCache.release(sb2));
        } catch (NoSuchMethodException e3) {
            LLog.e("InitClay", "Could not init renderkit view");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Fatal: init renderkit view error: ");
            sb3.append(e3.getCause());
            throw new RuntimeException(StringBuilderCache.release(sb3));
        } catch (InvocationTargetException e4) {
            LLog.e("InitClay", "Could not init renderkit view");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Fatal: init renderkit view error: ");
            sb4.append(e4.getCause());
            throw new RuntimeException(StringBuilderCache.release(sb4));
        }
    }
}
