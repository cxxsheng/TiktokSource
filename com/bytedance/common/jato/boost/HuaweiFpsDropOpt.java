package com.bytedance.common.jato.boost;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class HuaweiFpsDropOpt {
    public static void disableHuaweiFpsStage() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.hwaps.HwApsImpl");
            Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke((Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"getDefault", null}), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                Field field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"mIsSupportApsDropEmptyFrame"});
                field.setAccessible(true);
                field.setBoolean(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, false);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.hua3", "dis4huafpsta6", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
