package com.bytedance.lynx.webview.util.flipped;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class ModifiedFlipped {
    public static native Field getDeclaredField(Object obj, String str);

    public static native Method getDeclaredMethod(Object obj, String str, Class<?>[] clsArr);

    public static native long getLibraryHandleAddress(String str);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("TTWebViewSdkFlipped");
    }

    public static Field LIZ() throws SecurityException {
        Field declaredField = null;
        try {
            declaredField = getDeclaredField(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.webkit.WebViewFactory"), "sProviderLock");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.flipped.ModifiedFlipped", "gfie", "java/lang/Exception", ProfileManager.VERSION);
            return declaredField;
        }
    }

    public static Method LIZIZ(Class[] clsArr) throws SecurityException {
        Method declaredMethod = null;
        try {
            declaredMethod = getDeclaredMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.webkit.WebViewFactory"), "getProviderClass", clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.flipped.ModifiedFlipped", "gmet", "java/lang/Exception", ProfileManager.VERSION);
            return declaredMethod;
        }
    }
}
