package com.ss.android.ugc.aweme.lancet.mira.opt;

import X.C363101Mk;
import X.C709202j1;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ab.RegisterDexThreadPrioAB;
import com.ss.android.ugc.aweme.experiment.RegisterDexOptAB;
import com.ss.android.ugc.aweme.experiment.RegisterDexOptV2AB;
import com.ss.android.ugc.aweme.experiment.RegisterDexOptV3AB;
import com.ss.android.ugc.aweme.lancet.mira.opt.RegisterDexFileOptLancet;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import java.util.concurrent.Callable;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class RegisterDexFileOptLancet {

    public static final class PreloadClassRunnable implements Callable<Void> {
        public final ApplicationInfo applicationInfo;
        public final ClassLoader classLoader;

        @Override // java.util.concurrent.Callable
        public Void call() {
            RegisterDexFileOptLancet.tryMakeDexCache(this.applicationInfo, this.classLoader);
            return null;
        }

        public PreloadClassRunnable(ApplicationInfo applicationInfo, ClassLoader classLoader) {
            this.applicationInfo = applicationInfo;
            this.classLoader = classLoader;
        }
    }

    public static /* synthetic */ Void lambda$registerOptV2$0(String str, ClassLoader classLoader) {
        C709202j1.LIZ(classLoader, str);
        return null;
    }

    public static void registerDexFile(String str, ClassLoader classLoader) {
        if (C363101Mk.LIZ.contains(str)) {
            return;
        }
        int i = RegisterDexOptAB.LIZ;
        if (RegisterDexOptAB.LIZ != 0) {
            Origin.callVoid();
        }
        registerDexOptV1(OldPluginService.createIPluginServicebyMonsterPlugin(false).getApplicationInfo(str, 0), classLoader);
        registerOptV2(str, classLoader);
    }

    public static void registerDexOptV1(ApplicationInfo applicationInfo, ClassLoader classLoader) {
        int i = RegisterDexOptAB.LIZ;
        if (RegisterDexOptAB.LIZ != 0) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper() && ((Boolean) RegisterDexOptAB.LIZIZ.getValue()).booleanValue()) {
                Task.callInBackground(new PreloadClassRunnable(applicationInfo, classLoader));
            } else {
                tryMakeDexCache(applicationInfo, classLoader);
            }
        }
    }

    public static void registerOptV2(final String str, final ClassLoader classLoader) {
        int i = RegisterDexOptV2AB.LIZ;
        if (((Boolean) RegisterDexOptV2AB.LIZJ.getValue()).booleanValue()) {
            C709202j1.LIZ(classLoader, str);
        } else {
            if (!((Boolean) RegisterDexOptV2AB.LIZIZ.getValue()).booleanValue()) {
                return;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                Task.callInBackground(new Callable() { // from class: X.0HsM
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return RegisterDexFileOptLancet.lambda$registerOptV2$0(str, classLoader);
                    }
                });
            } else {
                C709202j1.LIZ(classLoader, str);
            }
        }
    }

    public static void tryMakeDexCache(ApplicationInfo applicationInfo, ClassLoader classLoader) {
        if (applicationInfo != null) {
            try {
                if (!TextUtils.isEmpty(applicationInfo.className)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, applicationInfo.className);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.mir.op.reg14", "trmakdexca", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("RegisterDexFileOptLance", "createPluginClassLoader() called with: applicationInfo = " + applicationInfo);
            }
        }
    }

    public static synchronized boolean launchPluginApp(String str, ComponentInfo componentInfo) {
        boolean z;
        ApplicationInfo applicationInfo;
        boolean zBooleanValue;
        int iIntValue;
        int iMyTid = Process.myTid();
        RegisterDexOptV3AB registerDexOptV3AB = RegisterDexOptV3AB.LIZ;
        boolean z2 = true;
        if (((Boolean) RegisterDexOptV3AB.LIZJ.getValue()).booleanValue() || (((Boolean) RegisterDexOptV3AB.LIZLLL.getValue()).booleanValue() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper())) {
            JatoXL.bindBigCore(iMyTid);
            z = true;
        } else {
            z = false;
        }
        if (((Boolean) RegisterDexOptV3AB.LJFF.getValue()).booleanValue()) {
            JatoXL.tryCpuBoost(RegisterDexOptV3AB.LIZIZ());
        }
        if (((Boolean) RegisterDexOptV3AB.LJII.getValue()).booleanValue()) {
            JatoXL.requestBlockGc(RegisterDexOptV3AB.LIZ());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launchPluginApp() called with: packageName = [");
        sb.append(str);
        sb.append("], componentInfo.applicationInfo = [");
        if (componentInfo == null) {
            applicationInfo = null;
        } else {
            applicationInfo = componentInfo.applicationInfo;
        }
        sb.append(applicationInfo);
        sb.append("] ");
        sb.append(registerDexOptV3AB.toString());
        StringBuilderCache.release(sb);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper() && ((Boolean) RegisterDexThreadPrioAB.LIZIZ.getValue()).booleanValue() && (iIntValue = ((Number) RegisterDexThreadPrioAB.LIZ.getValue()).intValue()) < Process.getThreadPriority(0)) {
            JatoXL.setPriority(iIntValue);
        } else {
            z2 = false;
        }
        zBooleanValue = ((Boolean) Origin.call()).booleanValue();
        if (z2) {
            JatoXL.resetPriority();
        }
        if (z) {
            JatoXL.resetCoreBind(iMyTid);
        }
        return zBooleanValue;
    }
}
