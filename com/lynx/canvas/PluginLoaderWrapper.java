package com.lynx.canvas;

import X.AbstractC1765700vwL;
import X.AbstractC1765730vwO;
import X.AbstractC1765740vwP;
import X.C1765710vwM;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;

/* loaded from: classes30.dex */
public class PluginLoaderWrapper {
    public static native void nativeOnFinishCallback(long j, String str, boolean z, String str2, String str3);

    public static boolean loadModuleService(KryptonApp kryptonApp, String str) {
        if (KryptonAudioModule.moduleName().equals(str)) {
            KryptonAudioModule kryptonAudioModule = (KryptonAudioModule) kryptonApp.getModule(KryptonAudioModule.class);
            if (kryptonAudioModule != null) {
                return kryptonAudioModule.loadAudioModule();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no audio module found for ");
            sb.append(str);
            KryptonLLog.w("PluginLoaderWrapper", StringBuilderCache.release(sb));
            return false;
        }
        if (AbstractC1765730vwO.moduleName().equals(str)) {
            AbstractC1765730vwO abstractC1765730vwO = (AbstractC1765730vwO) kryptonApp.getModule(AbstractC1765730vwO.class);
            if (abstractC1765730vwO != null) {
                return abstractC1765730vwO.load(null);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("no rtc module found for ");
            sb2.append(str);
            KryptonLLog.w("PluginLoaderWrapper", StringBuilderCache.release(sb2));
            return false;
        }
        if (AbstractC1765740vwP.moduleName().equals(str)) {
            AbstractC1765740vwP abstractC1765740vwP = (AbstractC1765740vwP) kryptonApp.getModule(AbstractC1765740vwP.class);
            if (abstractC1765740vwP != null) {
                return abstractC1765740vwP.load(null);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("no ve-camera module found for ");
            sb3.append(str);
            KryptonLLog.w("PluginLoaderWrapper", StringBuilderCache.release(sb3));
            return false;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("no module for ");
        sb4.append(str);
        KryptonLLog.w("PluginLoaderWrapper", StringBuilderCache.release(sb4));
        return false;
    }

    public static boolean LIZ(KryptonApp kryptonApp, String str, String str2) {
        KryptonAudioModule kryptonAudioModule;
        if (AbstractC1765730vwO.moduleName().equals(str)) {
            AbstractC1765730vwO abstractC1765730vwO = (AbstractC1765730vwO) kryptonApp.getModule(AbstractC1765730vwO.class);
            if (abstractC1765730vwO != null) {
                return abstractC1765730vwO.load(str2);
            }
        } else if (KryptonAudioModule.moduleName().equals(str) && (kryptonAudioModule = (KryptonAudioModule) kryptonApp.getModule(KryptonAudioModule.class)) != null && (!kryptonAudioModule.loadAudioModule() || !kryptonAudioModule.loadAudioEffectModule(str2))) {
            return false;
        }
        return true;
    }

    public static void preloadPlugin(KryptonApp kryptonApp, long j, String str) {
        String str2;
        AbstractC1765700vwL abstractC1765700vwL = (AbstractC1765700vwL) kryptonApp.LIZIZ(AbstractC1765700vwL.class);
        if (abstractC1765700vwL == null) {
            boolean zLIZ = LIZ(kryptonApp, str, null);
            if (zLIZ) {
                str2 = "plugin loader service not exits, default return success";
            } else {
                str2 = "post load plugin failed";
            }
            KryptonLLog.w("PluginLoaderWrapper", str2);
            nativeOnFinishCallback(j, str, zLIZ, str2, "");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loading plugin ");
        sb.append(str);
        sb.append(" async ...");
        KryptonLLog.i("PluginLoaderWrapper", StringBuilderCache.release(sb));
        abstractC1765700vwL.LIZJ(str, new C1765710vwM(j, str, new WeakReference(kryptonApp), abstractC1765700vwL));
    }
}
