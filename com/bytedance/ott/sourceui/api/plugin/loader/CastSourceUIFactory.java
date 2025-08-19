package com.bytedance.ott.sourceui.api.plugin.loader;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes.dex */
public final class CastSourceUIFactory {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final CastSourceUIFactory INSTANCE;
    public static final Lazy useNewPluginController$delegate;

    public final boolean getUseNewPluginController() {
        Lazy lazy = useNewPluginController$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CastSourceUIFactory.class), "useNewPluginController", "getUseNewPluginController()Z");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        INSTANCE = new CastSourceUIFactory();
        useNewPluginController$delegate = LazyKt__LazyJVMKt.lazy((CastSourceUIFactory$useNewPluginController$2) new Function0<Boolean>() { // from class: com.bytedance.ott.sourceui.api.plugin.loader.CastSourceUIFactory$useNewPluginController$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z = false;
                try {
                    Object obj = null;
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.deviceregister.DeviceRegisterManager").getDeclaredMethod("getDeviceId", new Class[0]), null, new Object[0]);
                    if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String) {
                        obj = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                    }
                    String str = (String) obj;
                    if (str != null && str.length() > 3) {
                        String strSubstring = str.substring(str.length() - 3);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strSubstring);
                        if (intOrNull != null) {
                            if (intOrNull.intValue() <= 0) {
                                z = true;
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.plu.loa.CastSourceUIFactory$useNewPluginController$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
                return Boolean.valueOf(z);
            }
        });
    }

    public final ICastSourceUIController createSourceUIController() {
        if (!getUseNewPluginController()) {
            return new CastSourceUIPluginController();
        }
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(ICastSourceUIController.class.getClassLoader(), new Class[]{ICastSourceUIController.class}, new CastSourceUIControllerProxy());
        if (!(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance instanceof ICastSourceUIController)) {
            objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = null;
        }
        ICastSourceUIController iCastSourceUIController = (ICastSourceUIController) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController;
        }
        throw new RuntimeException("CastSourceUIFactory，createSourceUIController failed!castSourceUIController=null");
    }
}
