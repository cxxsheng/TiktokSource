package com.ss.android.ugc.aweme.pad_impl.fold.utils;

import X.C109X;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class FoldIdentifyUtils {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("pad_identify", 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(241));
    public static volatile Boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static final ReentrantLock LJ;
    public static final Condition LJFF;
    public static long LJI;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        LJ = reentrantLock;
        LJFF = reentrantLock.newCondition();
    }

    public static boolean LIZJ() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.FtDeviceInfo");
            return Intrinsics.areEqual("foldable", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getDeviceType", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.fol1.ut.fol3", "isvivofol1dev", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean LIZLLL() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getInt", String.class, Integer.TYPE), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"persist.sys.muiltdisplay_type", 0});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Int");
            if (((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue() != 2) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.fol1.ut.fol3", "isxifol1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean LIZ() {
        boolean zBooleanValue = false;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.oplus.content.OplusFeatureConfigManager");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("hasFeature", String.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getInstance", new Class[0]), null, new Object[0]), new Object[]{"oplus.hardware.type.fold"});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Boolean) {
                zBooleanValue = ((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue();
                return zBooleanValue;
            }
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.fol1.ut.fol3", "isoppofol1dev", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get oppo fold properties error, msg: ");
            sb.append(e.getMessage());
            C109X.LIZIZ("FoldIdentifyUtils", StringBuilderCache.release(sb));
            return zBooleanValue;
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pad.fol1.ut.fol3", "isoppofol1dev", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get oppo fold properties error, msg: ");
            sb2.append(e2.getMessage());
            C109X.LIZIZ("FoldIdentifyUtils", StringBuilderCache.release(sb2));
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pad.fol1.ut.fol3", "isoppofol1dev", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("get oppo fold properties error, msg: ");
            sb3.append(e3.getMessage());
            C109X.LIZIZ("FoldIdentifyUtils", StringBuilderCache.release(sb3));
            return zBooleanValue;
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pad.fol1.ut.fol3", "isoppofol1dev", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("get oppo fold properties error, msg: ");
            sb4.append(e4.getMessage());
            C109X.LIZIZ("FoldIdentifyUtils", StringBuilderCache.release(sb4));
            return zBooleanValue;
        }
        return zBooleanValue;
    }

    public static boolean LIZIZ() throws NoSuchMethodException, SecurityException {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        String string = "c.s.a.u.aw.pad.fol1.ut.fol3";
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.samsung.android.feature.SemFloatingFeature");
            Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getInstance", new Class[0]);
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
            Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getString", String.class);
            Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2, new Object[]{"SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD"});
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, string, "gsam3fea", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get ss fold device error:");
            sb.append(e.getMessage());
            C109X.LIZIZ("FoldIdentifyUtils", StringBuilderCache.release(sb));
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, string, "gsam3fea", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get ss fold device error:");
            sb2.append(e2.getMessage());
            C109X.LIZIZ("FoldIdentifyUtils", StringBuilderCache.release(sb2));
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, string, "gsam3fea", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("get ss fold device error:");
            sb3.append(e3.getMessage());
            C109X.LIZIZ("FoldIdentifyUtils", StringBuilderCache.release(sb3));
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, string, "gsam3fea", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("get ss fold device error:");
            sb4.append(e4.getMessage());
            C109X.LIZIZ("FoldIdentifyUtils", StringBuilderCache.release(sb4));
        }
        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
            string = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.toString();
            if (string == null) {
                string = "";
            }
        } else {
            string = "";
        }
        if (string.length() == 0) {
            string = "unknown";
        }
        return Intrinsics.areEqual(string, "TRUE");
    }
}
