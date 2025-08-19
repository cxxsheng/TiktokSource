package com.ss.android.ugc.aweme.setting;

import O.O;
import X.C02TC;
import X.C624002Ot;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import androidx.appcompat.app.AppCompatDelegate;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.apm.util.ReflectException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.decoupling.service.PluginResourcesAdaptAdaptServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class TiktokSkinHelper {
    public static boolean autoSwitchWhenRestart = true;
    public static int sDayNightMode = -1;
    public static boolean sFixInit = false;
    public static boolean sIsNightModeHookOpen = true;
    public static boolean sIsSupportApplicationNightModeFinished;

    public interface PluginResourcesAdaptService {
        Resources getRealResources(Resources resources);

        void supportAssetManager(AssetManager assetManager);
    }

    public static void toast(String str) {
    }

    public static int currentLocalSkin() {
        if (autoSwitchWhenRestart) {
            return !isNightMode() ? 1 : 0;
        }
        return getDayNightMode();
    }

    public static String currentSkinName() {
        if (isNightMode()) {
            return "dark";
        }
        return "light";
    }

    public static void goToDayMode() {
        sDayNightMode = 1;
        Keva.getRepo("setting").storeInt("appSkin", 1);
    }

    public static void goToFollowSystem() {
        sDayNightMode = -2;
        Keva.getRepo("setting").storeInt("appSkin", -2);
    }

    public static void goToFollowTime() {
        sDayNightMode = -4;
        Keva.getRepo("setting").storeInt("appSkin", -4);
    }

    public static void goToFollowTwilight() {
        sDayNightMode = -3;
        Keva.getRepo("setting").storeInt("appSkin", -3);
    }

    public static void goToNightMode() {
        sDayNightMode = 0;
        Keva.getRepo("setting").storeInt("appSkin", 0);
    }

    public static /* synthetic */ Boolean lambda$supportResourcesManagerConfiguration$1() {
        if (SkinTaskHubbleAb.INSTANCE.getEnable()) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    public static boolean isNightMode() {
        int defaultNightMode = AppCompatDelegate.getDefaultNightMode();
        if (defaultNightMode == 2) {
            return true;
        }
        if (defaultNightMode != 1 && getDayNightMode() == 0) {
            return true;
        }
        return false;
    }

    public static boolean skinUnSet() {
        if (Keva.getRepo("setting").getInt("appSkin", -1) == -1) {
            return true;
        }
        return false;
    }

    public static boolean systemNightMode() {
        if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().uiMode & 48) == 32) {
            return true;
        }
        return false;
    }

    public static int currentSetting() {
        int i = Keva.getRepo("setting").getInt("appSkin", -1);
        ThemeSwitchShow themeSwitchShow = ThemeSwitchShow.INSTANCE;
        if (themeSwitchShow.isShow()) {
            if (i == -1) {
                return themeSwitchShow.defaultSetting();
            }
            return i;
        }
        return DouyinDayNightSwitch.INSTANCE.getDayNightMode();
    }

    public static void flushAppCompat() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.appcompat.widget.AppCompatDrawableManager").getDeclaredMethod(FetchV3Method.METHOD_GET, new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.appcompat.widget.AppCompatDrawableManager").getDeclaredField("mDrawableCaches");
            declaredField.setAccessible(true);
            ((WeakHashMap) declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)).clear();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.tik", "fluappcom12", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static int getDayNightMode() {
        if (sDayNightMode == -1) {
            int i = Keva.getRepo("setting").getInt("appSkin", -1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get local skin setting: ");
            sb.append(i);
            CrashlyticsWrapper.log(4, "ATheme_TiktokSkinHelper", StringBuilderCache.release(sb));
            ThemeSwitchShow themeSwitchShow = ThemeSwitchShow.INSTANCE;
            if (themeSwitchShow.isShow()) {
                int iDefaultSetting = themeSwitchShow.defaultSetting();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("is show local: ");
                sb2.append(i);
                sb2.append(" default: ");
                sb2.append(iDefaultSetting);
                CrashlyticsWrapper.log(4, "ATheme_TiktokSkinHelper", StringBuilderCache.release(sb2));
                if (i == -1) {
                    i = iDefaultSetting;
                }
                sDayNightMode = i;
            } else {
                sDayNightMode = DouyinDayNightSwitch.INSTANCE.getDayNightMode();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("force ab ");
                sb3.append(sDayNightMode);
                CrashlyticsWrapper.log(4, "ATheme_TiktokSkinHelper", StringBuilderCache.release(sb3));
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("get final night mode: ");
            sb4.append(sDayNightMode);
            CrashlyticsWrapper.log(4, "ATheme_TiktokSkinHelper", StringBuilderCache.release(sb4));
        }
        int i2 = sDayNightMode;
        if (i2 == -2) {
            return !systemNightMode() ? 1 : 0;
        }
        if (i2 == -3) {
            return !TwilightManager.getInstance().isNight() ? 1 : 0;
        }
        if (i2 == -4) {
            return !ThemeTimeManager.INSTANCE.isNight() ? 1 : 0;
        }
        return i2;
    }

    public static void supportResourcesManagerConfiguration() {
        int i;
        int defaultNightMode = AppCompatDelegate.getDefaultNightMode();
        if (!sIsSupportApplicationNightModeFinished) {
            CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", "supportResourcesManagerConfiguration: init not finished.");
            return;
        }
        if (((Boolean) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0XMX
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TiktokSkinHelper.lambda$supportResourcesManagerConfiguration$2((CallScope) obj);
            }
        })).booleanValue()) {
            CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", "supportResourcesManagerConfiguration: not on dy");
            return;
        }
        if (defaultNightMode != 2) {
            if (defaultNightMode == 1) {
                i = 16;
            } else {
                CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", "supportResourcesManagerConfiguration: no need.");
                return;
            }
        } else {
            i = 32;
        }
        try {
            try {
                Configuration configuration = (Configuration) new C624002Ot((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ResourcesManager")).LIZIZ("getInstance", new Object[0]).LIZIZ("getConfiguration", new Object[0]).LIZ;
                CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", O.C("supportResourcesManagerConfiguration: start, now = ", Integer.toHexString(configuration.uiMode)));
                Configuration configuration2 = new Configuration(configuration);
                configuration2.uiMode = (configuration.uiMode & (-49)) | i;
                applyToAllResources(configuration2);
                CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", O.C("supportResourcesManagerConfiguration: success, now = ", Integer.toHexString(configuration.uiMode)));
                toast("ResourcesManager替换成功1");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.ReflectionUtils", "fona", "java/lang/Exception", ProfileManager.VERSION);
                throw new ReflectException(e);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.tik", "supres8mancon22", "java/lang/Exception", ProfileManager.VERSION);
            supportResourcesManagerConfiguration2(i);
            CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", "supportResourcesManagerConfiguration: failed");
            CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", O.C("supportResourcesManagerConfiguration: ", e2.getLocalizedMessage()));
            toast("ResourcesManager替换失败1");
        }
    }

    public static void initSkinConfig(Context context) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        initSkinConfig(context, false);
    }

    public static void clean(Resources resources) {
        Resources realResources = PluginResourcesAdaptAdaptServiceImpl.LIZIZ().getRealResources(resources);
        ResourcesCacheCleaner resourcesCacheCleaner = ResourcesCacheCleaner.INSTANCE;
        resourcesCacheCleaner.clean(realResources);
        if (realResources != resources) {
            resourcesCacheCleaner.clean(resources);
        }
    }

    public static void flush(Resources resources) {
        Resources realResources = PluginResourcesAdaptAdaptServiceImpl.LIZIZ().getRealResources(resources);
        ResourcesFlusherExt.flush(realResources);
        if (realResources != resources) {
            ResourcesFlusherExt.flush(resources);
        }
    }

    public static /* synthetic */ CallResult lambda$supportResourcesManagerConfiguration$2(CallScope callScope) {
        callScope.on(2, new Function0() { // from class: X.0XMY
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.FALSE;
            }
        });
        return callScope.onDefault(new Function0() { // from class: X.0XMZ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TiktokSkinHelper.lambda$supportResourcesManagerConfiguration$1();
            }
        });
    }

    public static void supportApplicationNightMode(Context context) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        Resources resources = context.getResources();
        if (sFixInit) {
            sIsSupportApplicationNightModeFinished = true;
            supportResourceNightMode(resources);
        } else {
            supportResourceNightMode(resources);
            sIsSupportApplicationNightModeFinished = true;
        }
        System.currentTimeMillis();
        supportResourcesManagerConfiguration();
        System.currentTimeMillis();
    }

    public static void supportResourceNightMode(Resources resources) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        try {
            supportResourceNightMode(resources, false);
        } catch (ArrayIndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.tik", "supres2nigmod1", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
            CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", e.getLocalizedMessage());
        }
    }

    public static boolean handleConfigChange(Context context) {
        try {
            if ((context.getPackageManager().getActivityInfo(new ComponentName(context, context.getClass()), 0).configChanges & 512) == 0) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.tik", "hconcha", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isNightMode(Context context) {
        if (context instanceof AmeActivity) {
            int localCurrentSkin = ((AmeActivity) context).getLocalCurrentSkin();
            if (localCurrentSkin != 1) {
                if (localCurrentSkin == 0) {
                    return true;
                }
            } else {
                return false;
            }
        }
        return isNightMode();
    }

    public static void supportResUpdateConfig(Configuration configuration) {
        int i = configuration.uiMode & 48;
        if (sIsSupportApplicationNightModeFinished && AppCompatDelegate.getDefaultNightMode() == 2 && i != 32) {
            HashMap map = new HashMap();
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                map.put("current_page", topActivity.getClass().getSimpleName());
            }
            String stackTraceString = Log.getStackTraceString(new Exception("only for monitoring"));
            map.put("stackTrace", stackTraceString);
            TerminalMonitor.monitorStatusRate("douyin_show_error_day", 2, new JSONObject(map));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal Configuration for Resources \n");
            sb.append(stackTraceString);
            CrashlyticsWrapper.log(6, "ATheme_TiktokSkinHelper", StringBuilderCache.release(sb));
        }
    }

    public static void applyToAllResources(Configuration configuration) throws IllegalAccessException, IllegalArgumentException {
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                Object objLIZLLL = new C624002Ot(C02TC.LIZ()).LIZLLL("mConfigurationController");
                Configuration configuration2 = (Configuration) new C624002Ot(objLIZLLL).LIZLLL("mPendingConfiguration");
                if (configuration2 != null) {
                    configuration2.uiMode = configuration.uiMode;
                }
                Configuration configuration3 = (Configuration) new C624002Ot(objLIZLLL).LIZLLL("mCompatConfiguration");
                if (configuration3 != null) {
                    configuration3.uiMode = configuration.uiMode;
                }
                Configuration configuration4 = (Configuration) new C624002Ot(objLIZLLL).LIZLLL("mConfiguration");
                if (configuration4 != null) {
                    configuration4.uiMode = configuration.uiMode;
                }
            }
            Object obj = 0;
            try {
                Field fieldLIZJ = new C624002Ot(configuration).LIZJ("seq");
                if (obj instanceof C624002Ot) {
                    obj = ((C624002Ot) obj).LIZ;
                }
                fieldLIZJ.set(configuration, obj);
                new C624002Ot(C02TC.LIZ()).LIZIZ("applyConfigurationToResources", configuration);
                CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", "applyToAllResources success");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.ReflectionUtils", "se", "java/lang/Exception", ProfileManager.VERSION);
                throw new ReflectException(e);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.tik", "app1talres8", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyToAllResources failed : ");
            sb.append(e2.getLocalizedMessage());
            CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", StringBuilderCache.release(sb));
        }
    }

    public static void supportResourcesManagerConfiguration2(int i) {
        try {
            try {
                Configuration configuration = (Configuration) new C624002Ot((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ResourcesManager")).LIZIZ("getInstance", new Object[0]).LIZLLL("mResConfiguration");
                CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", O.C("supportResourcesManagerConfiguration2: start, now = ", Integer.toHexString(configuration.uiMode)));
                Configuration configuration2 = new Configuration(configuration);
                configuration2.uiMode = i | (configuration.uiMode & (-49));
                applyToAllResources(configuration2);
                CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", O.C("supportResourcesManagerConfiguration2: success, now = ", Integer.toHexString(configuration.uiMode)));
                toast("ResourcesManager替换成功2");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.ReflectionUtils", "fona", "java/lang/Exception", ProfileManager.VERSION);
                throw new ReflectException(e);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.tik", "supres8mancon78", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", "supportResourcesManagerConfiguration2: failed");
            CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", O.C("supportResourcesManagerConfiguration2: ", e2.getLocalizedMessage()));
            toast("ResourcesManager替换失败2");
        }
    }

    public static void initSkinConfig(Context context, boolean z) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        sFixInit = z;
        if (!isNightMode()) {
            AppCompatDelegate.setDefaultNightMode(1);
        } else {
            AppCompatDelegate.setDefaultNightMode(2);
        }
        if (context != null) {
            supportApplicationNightMode(context);
        }
        sIsSupportApplicationNightModeFinished = true;
    }

    public static int needUpdateSkin(Context context, int i) {
        int i2;
        int i3;
        int i4;
        if (i != -1) {
            int dayNightMode = getDayNightMode();
            int i5 = !isNightMode() ? 1 : 0;
            boolean z = autoSwitchWhenRestart;
            if (!z ? !(i != dayNightMode || dayNightMode != i5) : i == i5) {
                return 0;
            }
            if (!z && ((i3 = sDayNightMode) == -2 || i3 == -3 || i3 == -4)) {
                if (dayNightMode == 1) {
                    i4 = 1;
                } else {
                    i4 = 2;
                }
                AppCompatDelegate.setDefaultNightMode(i4);
            }
            int i6 = context.getResources().getConfiguration().uiMode & 48;
            if (AppCompatDelegate.getDefaultNightMode() == 2) {
                i2 = 32;
            } else {
                i2 = 16;
            }
            if (i6 != i2) {
                if (handleConfigChange(context)) {
                    return -1;
                }
                return 0;
            }
            if (handleConfigChange(context)) {
                return -1;
            }
            return 1;
        }
        throw new IllegalStateException("skin undefined");
    }

    public static void supportResourceNightMode(Resources resources, boolean z) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        int i;
        int defaultNightMode = AppCompatDelegate.getDefaultNightMode();
        if (sIsSupportApplicationNightModeFinished && sIsNightModeHookOpen && resources != null) {
            if (defaultNightMode == 2 || defaultNightMode == 1) {
                Configuration configuration = resources.getConfiguration();
                int i2 = configuration.uiMode;
                int i3 = i2 & 48;
                if (defaultNightMode == 2) {
                    i = 32;
                } else {
                    i = 16;
                }
                if (i3 != i || z) {
                    configuration.uiMode = (i2 & (-49)) | i;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("supportResourceNightMode success. currentNightMode = ");
                    sb.append(i3);
                    sb.append(", expectedMode = ");
                    sb.append(i);
                    sb.append("force = ");
                    sb.append(z);
                    CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("supportResourceNightMode success. res = ");
                    sb2.append(resources);
                    sb2.append(", assets=");
                    sb2.append(resources.getAssets());
                    CrashlyticsWrapper.log("ATheme_TiktokSkinHelper", StringBuilderCache.release(sb2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, configuration, null);
                    flush(resources);
                    flushAppCompat();
                }
            }
        }
    }
}
