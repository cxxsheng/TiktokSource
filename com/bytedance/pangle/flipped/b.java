package com.bytedance.pangle.flipped;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class b implements c {
    @Override // com.bytedance.pangle.flipped.c
    public final void invokeHiddenApiRestrictions() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.VMRuntime");
            Method method = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"getRuntime", new Class[0]});
            method.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
            Method method2 = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"setHiddenApiExemptions", new Class[]{String[].class}});
            method2.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{new String[]{"L"}});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.flipped.b", "invokeHiddenApiRestrictions", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
