package com.bytedance.caijing.sdk.infra.base.impl.bpea;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;

/* loaded from: classes14.dex */
public final class EzPermissionUtils {
    public static final Companion LIZ = new Companion(0);

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }

        public static void LIZ(Activity activity, String[] strArr, TokenCert tokenCert, InvocationHandler invocationHandler) throws NoSuchMethodException, SecurityException {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.ezpermission.EzPermission");
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder");
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.ezpermission.core.PermissionResultListener");
                Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("with", Activity.class, Cert.class);
                Method declaredMethod2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getDeclaredMethod("permissions", new List[]{ArraysKt___ArraysKt.toList(strArr)}.getClass());
                Method declaredMethod3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getDeclaredMethod("request", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3);
                Constructor declaredConstructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, declaredConstructor.newInstance(new Object[0]), new Object[]{activity, tokenCert}), new Object[]{new List[]{ArraysKt___ArraysKt.toList(strArr)}}), new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3.getClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3}, invocationHandler)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.bp.ezp1", "inv1reper4", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
