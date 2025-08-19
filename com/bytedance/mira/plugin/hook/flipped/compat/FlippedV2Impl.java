package com.bytedance.mira.plugin.hook.flipped.compat;

import X.InterfaceC699002hN;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class FlippedV2Impl implements InterfaceC699002hN {
    private native Method getDeclaredMethod(Object obj, String str, Class<?>[] clsArr);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("flipped");
    }

    @Override // X.InterfaceC699002hN
    public final void invokeHiddenApiRestrictions() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.VMRuntime");
            Method declaredMethod = getDeclaredMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getRuntime", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            Method declaredMethod2 = getDeclaredMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "setHiddenApiExemptions", new Class[]{String[].class});
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(objInvoke, new String[]{"L"});
        } catch (Exception unused) {
        }
    }
}
