package com.bytedance.pangle.flipped;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class FlippedV2Impl implements c {
    private native Method getDeclaredMethod(Object obj, String str, Class<?>[] clsArr);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("pangleflipped");
    }

    @Override // com.bytedance.pangle.flipped.c
    public void invokeHiddenApiRestrictions() throws SecurityException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.VMRuntime");
            Method declaredMethod = getDeclaredMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getRuntime", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            Method declaredMethod2 = getDeclaredMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "setHiddenApiExemptions", new Class[]{String[].class});
            declaredMethod2.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{new String[]{"L"}});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.flipped.FlippedV2Impl", "invokeHiddenApiRestrictions", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
