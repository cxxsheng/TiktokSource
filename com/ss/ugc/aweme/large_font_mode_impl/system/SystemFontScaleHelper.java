package com.ss.ugc.aweme.large_font_mode_impl.system;

import X.C0T5W;
import X.C20643715jU;
import android.content.res.Configuration;
import android.os.Build;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.device.SystemPropertiesUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.cache.ColdBootAbReader;
import com.ss.ugc.aweme.large_font_mode_impl.cache.FontUserSetting;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontHotSwitchExp;
import com.ss.ugc.aweme.large_font_mode_impl.settings.LargeFontSystemHotSwitchSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SystemFontScaleHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SystemFontScaleHelper$stableDensity$2) new Function0<Integer>() { // from class: com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontScaleHelper$stableDensity$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i;
            if (Build.VERSION.SDK_INT < 24 || (i = DisplayMetrics.DENSITY_DEVICE_STABLE) == 160) {
                try {
                    String systemProperty = SystemPropertiesUtils.getSystemProperty("ro.sf.lcd_density");
                    Intrinsics.checkNotNullExpressionValue(systemProperty, "getSystemProperty(...)");
                    i = Integer.parseInt(systemProperty);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.u.aw.lar.sys3.SystemFontScaleHelper$stableDensity$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    i = 0;
                }
            }
            return Integer.valueOf(i);
        }
    });
    public static final Keva LIZIZ = Keva.getRepo("largeFontModeRepo");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(355));
    public static Configuration LIZLLL;

    public static Configuration LIZ() {
        return (Configuration) LIZJ.getValue();
    }

    public static int LIZJ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LJI() {
        if (LIZLLL == null) {
            return false;
        }
        if (!((Boolean) LargeFontSystemHotSwitchSettings.LIZ.getValue()).booleanValue() && !LargeFontHotSwitchExp.LIZ()) {
            return false;
        }
        return true;
    }

    public static float LJ() {
        if (LJI()) {
            Configuration configuration = LIZLLL;
            if (configuration == null) {
                return 0.0f;
            }
            return configuration.fontScale;
        }
        if (LIZ() != null) {
            Configuration configurationLIZ = LIZ();
            if (configurationLIZ == null) {
                return 0.0f;
            }
            return configurationLIZ.fontScale;
        }
        C0T5W.LIZ(1, "system_font_scale", "reflect system font scale exception");
        return 0.0f;
    }

    public static float LJFF() {
        int i;
        if (LIZ() != null) {
            if (Build.VERSION.SDK_INT < 24) {
                return 0.0f;
            }
            Configuration configurationLIZ = LIZ();
            if (configurationLIZ != null) {
                i = configurationLIZ.densityDpi;
            } else {
                i = 0;
            }
            if (LIZJ() == 0) {
                return 1.0f;
            }
            return i / LIZJ();
        }
        C0T5W.LIZ(1, "system_font_scale", "reflect system view zoom exception");
        return 0.0f;
    }

    public static Configuration LIZIZ() {
        Configuration configuration = new Configuration();
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManagerNative");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getDefault", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getMethod("getConfiguration", new Class[0]), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[0]);
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2, "null cannot be cast to non-null type android.content.res.Configuration");
            configuration.updateFrom((Configuration) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2);
            return configuration;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.aw.lar.sys3.sys31", "goricon22", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static float LIZLLL() {
        float f;
        float fLJ = LJ();
        Keva keva = LIZIZ;
        keva.getFloat("mockSystemFontScale", -1.0f);
        float f2 = keva.getFloat("systemFontScale", -1.0f);
        if (fLJ < 1.05d && fLJ == 0.0f) {
            if (f2 == -1.0f) {
                C0T5W.LIZ(2, "system_font_scale", "can not getSystemFontScale");
                f = 1.0f;
            } else {
                f = f2;
            }
        } else {
            f = fLJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scaleReal:");
        sb.append(fLJ);
        sb.append(", scaleCache:");
        sb.append(f2);
        sb.append(", result:");
        sb.append(f);
        C20643715jU.LIZ(StringBuilderCache.release(sb));
        return f;
    }

    public static void LJII(boolean z) {
        float fFloatValue;
        LIZLLL = LIZIZ();
        if (LJI()) {
            Lazy lazy = SystemFontStatus.LIZ;
            SystemFontStatus.LJFF = SystemFontStatus.LIZLLL(LIZLLL());
            Lazy lazy2 = ColdBootAbReader.LIZ;
            float f = SystemFontStatus.LJFF;
            if (f > 1.3f) {
                f = 1.3f;
            }
            SystemFontStatus.LJI = f;
            if (z) {
                Keva keva = FontUserSetting.LIZ;
                FontUserSetting.LJFF(FontMode.FollowSystem);
                return;
            }
            FontMode fontMode = FontMode.FollowSystem;
            fontMode.setFontScale(SystemFontStatus.LIZIZ());
            if (LJI()) {
                fFloatValue = SystemFontStatus.LJFF;
            } else {
                fFloatValue = ((Number) SystemFontStatus.LIZLLL.getValue()).floatValue();
            }
            fontMode.setSpecialScale(fFloatValue);
        }
    }
}
