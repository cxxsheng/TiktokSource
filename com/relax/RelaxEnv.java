package com.relax;

import X.C14RX;
import com.GlobalProxyLancet;
import com.relax.uirender.UIRenderRegistry;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes37.dex */
public class RelaxEnv {
    public boolean mIsDebugServiceAvailable;
    public boolean mRelaxDebugEnabled = true;

    private native void nativeSetRenderType(int i);

    private void initDebugService() {
        checkDebugService();
    }

    public static RelaxEnv inst() {
        return C14RX.LIZ;
    }

    public synchronized void init() {
        initDebugService();
    }

    public boolean isRelaxDebugEnabled() {
        if (this.mIsDebugServiceAvailable && this.mRelaxDebugEnabled) {
            return true;
        }
        return false;
    }

    private void checkDebugService() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.relaxdevtool.RelaxDevToolEnv");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getInstance", new Class[0]), null, new Object[0]);
            this.mIsDebugServiceAvailable = true;
            this.mRelaxDebugEnabled = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("isEnableDevTool", new Class[0]), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[0])).booleanValue();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            this.mIsDebugServiceAvailable = false;
        }
    }

    public void setRenderType(UIRenderRegistry.RenderType renderType) {
        nativeSetRenderType(renderType.ordinal());
    }
}
