package com.bytedance.lynx.service.log;

import X.C1561580qd7;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.service.ILynxLogService;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxLogService implements ILynxLogService {
    public static final C1561580qd7 Companion = new Object() { // from class: X.0qd7
    };
    public static final Lazy<LynxLogService> INSTANCE$delegate = LazyKt__LazyJVMKt.lazy((LynxLogService$Companion$INSTANCE$2) new Function0<LynxLogService>() { // from class: com.bytedance.lynx.service.log.LynxLogService$Companion$INSTANCE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LynxLogService invoke() {
            return new LynxLogService();
        }
    });
    public ILynxLogService.LogOutputChannelType logOutputChannel = ILynxLogService.LogOutputChannelType.Native;

    @Override // com.lynx.tasm.service.ILynxLogService, com.lynx.tasm.service.IServiceProvider
    public final /* synthetic */ Class getServiceClass() {
        return ILynxLogService.CC.$default$getServiceClass(this);
    }

    @Override // com.lynx.tasm.service.ILynxLogService
    public void logByPlatform(int i, String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.lynx.tasm.service.ILynxLogService
    public long getDefaultWriteFunction() {
        return getALogNativeFunctionAddress("getALogSimpleWriteFuncAddr");
    }

    @Override // com.lynx.tasm.service.ILynxLogService
    public boolean isLogOutputByPlatform() {
        if (this.logOutputChannel == ILynxLogService.LogOutputChannelType.Platform) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.service.ILynxLogService
    public boolean getLogToSystemStatus() throws NoSuchFieldException, SecurityException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog");
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("sDebug");
            declaredField.setAccessible(true);
            return declaredField.getBoolean(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.se.log.LynxLogService", "getLogToSystemStatus", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ly.se.log.LynxLogService", "getLogToSystemStatus", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return false;
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ly.se.log.LynxLogService", "getLogToSystemStatus", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return false;
        }
    }

    private final long getALogNativeFunctionAddress(String str) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog").getDeclaredMethod(str, new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                return ((Long) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).longValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.se.log.LynxLogService", "getALogNativeFunctionAddress", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = new StringBuilder("The ALog ");
            sb.append(str);
            sb.append(" function was not successfully retrieved [ ");
            sb.append(e.getMessage());
            return 0L;
        }
    }

    @Override // com.lynx.tasm.service.ILynxLogService
    public void switchLogToSystem(boolean z) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog").getMethod("setDebug", Boolean.TYPE), null, new Object[]{Boolean.valueOf(z)});
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.se.log.LynxLogService", "switchLogToSystem", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ly.se.log.LynxLogService", "switchLogToSystem", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ly.se.log.LynxLogService", "switchLogToSystem", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ly.se.log.LynxLogService", "switchLogToSystem", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
    }
}
