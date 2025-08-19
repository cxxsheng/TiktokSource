package com.lynx.canvas.effect;

import X.AbstractC1765700vwL;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.lynx.canvas.Krypton;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonSettingsService;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes30.dex */
public class EffectWrapper {
    public static String getInstallPath() {
        Context context = Krypton.inst().LIZJ;
        if (context == null) {
            KryptonLLog.e("EffectWrapper", "Context must not be null");
            return null;
        }
        return context.getApplicationInfo().nativeLibraryDir;
    }

    public static String getEffectInstallPath(KryptonApp kryptonApp) {
        AbstractC1765700vwL abstractC1765700vwL = (AbstractC1765700vwL) kryptonApp.LIZIZ(AbstractC1765700vwL.class);
        if (abstractC1765700vwL != null) {
            String strLIZIZ = abstractC1765700vwL.LIZIZ("effect");
            if (!strLIZIZ.isEmpty()) {
                return strLIZIZ;
            }
        }
        Context context = Krypton.inst().LIZJ;
        if (context == null) {
            KryptonLLog.e("EffectWrapper", "Context must not be null");
            return null;
        }
        return context.getApplicationInfo().nativeLibraryDir;
    }

    public static boolean onLoadEffect(KryptonApp kryptonApp) {
        AbstractC1765700vwL abstractC1765700vwL = (AbstractC1765700vwL) kryptonApp.LIZIZ(AbstractC1765700vwL.class);
        if (abstractC1765700vwL == null) {
            KryptonLLog.e("PluginLoaderWrapper", "plugin loader service not exits, default return true on sync load");
            return true;
        }
        if (abstractC1765700vwL.LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("plugin ");
            sb.append("effect");
            sb.append(" load sync success ");
            KryptonLLog.i("PluginLoaderWrapper", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public static Object getHostClassLoader(KryptonApp kryptonApp) throws NoSuchMethodException, SecurityException {
        try {
            AbstractC1765700vwL abstractC1765700vwL = (AbstractC1765700vwL) kryptonApp.LIZIZ(AbstractC1765700vwL.class);
            if (abstractC1765700vwL == null) {
                KryptonLLog.e("EffectWrapper", "getHostClassLoader loader not found");
                return DownloadableModelSupport.class.getClassLoader();
            }
            ClassLoader classLoaderLIZ = abstractC1765700vwL.LIZ();
            if (classLoaderLIZ == null) {
                KryptonLLog.e("EffectWrapper", "getHostClassLoader loader return null");
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getHostClassLoader loader return ");
            sb.append(classLoaderLIZ);
            KryptonLLog.i("EffectWrapper", StringBuilderCache.release(sb));
            Method declaredMethod = ClassLoader.class.getDeclaredMethod("findClass", String.class);
            declaredMethod.setAccessible(true);
            Class cls = (Class) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, classLoaderLIZ, new Object[]{"com.ss.android.vesdk.VEConfigCenter"});
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clazz ");
            sb2.append(cls);
            KryptonLLog.i("EffectWrapper", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("host classloader ");
            sb3.append(classLoaderLIZ);
            KryptonLLog.i("EffectWrapper", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("clazz classloader ");
            sb4.append(cls.getClassLoader());
            KryptonLLog.i("EffectWrapper", StringBuilderCache.release(sb4));
            return cls.getClassLoader();
        } catch (IllegalAccessException e) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("getHostClassLoader error ");
            sb5.append(e);
            KryptonLLog.e("EffectWrapper", StringBuilderCache.release(sb5));
            return null;
        } catch (NoSuchMethodException e2) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("getHostClassLoader error ");
            sb6.append(e2);
            KryptonLLog.e("EffectWrapper", StringBuilderCache.release(sb6));
            return null;
        } catch (InvocationTargetException e3) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("getHostClassLoader error ");
            sb7.append(e3.getTargetException());
            KryptonLLog.e("EffectWrapper", StringBuilderCache.release(sb7));
            return null;
        }
    }

    public static boolean loadEffectLibrary(KryptonApp kryptonApp) throws NoSuchMethodException, SecurityException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("java.lang.Runtime");
            Object hostClassLoader = getHostClassLoader(kryptonApp);
            if (hostClassLoader == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class);
                declaredMethod.setAccessible(true);
                String str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"libeffect.so", hostClassLoader});
                if (str != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("nativeLoad return ");
                    sb.append(str);
                    KryptonLLog.i("EffectWrapper", StringBuilderCache.release(sb));
                    return true;
                }
            } else {
                Method declaredMethod2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.BaseDexClassLoader").getDeclaredMethod("getLdLibraryPath", new Class[0]);
                declaredMethod3.setAccessible(true);
                String str2 = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"libeffect.so", hostClassLoader, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod3, hostClassLoader, new Object[0])});
                if (str2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("nativeLoad return ");
                    sb2.append(str2);
                    KryptonLLog.i("EffectWrapper", StringBuilderCache.release(sb2));
                }
            }
            return true;
        } catch (ClassNotFoundException e) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ClassNotFoundException ");
            sb3.append(e);
            KryptonLLog.e("EffectWrapper", StringBuilderCache.release(sb3));
            return false;
        } catch (IllegalAccessException e2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("IllegalAccessException ");
            sb4.append(e2);
            KryptonLLog.e("EffectWrapper", StringBuilderCache.release(sb4));
            return false;
        } catch (NoSuchMethodException e3) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("NoSuchMethodException ");
            sb5.append(e3);
            KryptonLLog.e("EffectWrapper", StringBuilderCache.release(sb5));
            return false;
        } catch (InvocationTargetException e4) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("InvocationTargetException ");
            sb6.append(e4);
            KryptonLLog.e("EffectWrapper", StringBuilderCache.release(sb6));
            return false;
        }
    }

    public static String getSettings(KryptonApp kryptonApp, String str, String str2) {
        Object objObjectValueForKey;
        KryptonSettingsService kryptonSettingsService = (KryptonSettingsService) kryptonApp.LIZIZ(KryptonSettingsService.class);
        if (kryptonSettingsService != null && (objObjectValueForKey = kryptonSettingsService.objectValueForKey(str, null)) != null) {
            if (objObjectValueForKey instanceof String) {
                return (String) objObjectValueForKey;
            }
            try {
                String json = GsonProtectorUtils.toJson(new Gson(), objObjectValueForKey);
                if (json != null) {
                    if (!json.isEmpty()) {
                        return json;
                    }
                }
            } catch (JsonParseException unused) {
            }
        }
        return str2;
    }
}
