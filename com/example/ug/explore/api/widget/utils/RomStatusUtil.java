package com.example.ug.explore.api.widget.utils;

import X.AbstractC1113270ey2;
import X.C0I1T;
import X.C439870H6o;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.experiment.VivoSysVersionForWidgetSettings;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes3.dex */
public final class RomStatusUtil {
    public static final RomStatusUtil LIZ = new RomStatusUtil();
    public static Long LIZIZ;
    public static Boolean LIZJ;

    public static String LIZ() {
        if (DeviceUtils.isMiui()) {
            return "xiaomi";
        }
        if (DeviceUtils.isOppo()) {
            return "oppo";
        }
        if (DeviceUtils.isVivo()) {
            return "vivo";
        }
        if (DeviceUtils.isEmui()) {
            return "huawei";
        }
        if (StringExtKt.isNotNullOrEmpty(ToolUtils.LJIILIIL())) {
            return "honor";
        }
        return "";
    }

    public static int LIZIZ() {
        MatchResult matchResultFind$default;
        String value;
        Integer intOrNull;
        C439870H6o.LIZ.getClass();
        int iIntValue = C439870H6o.LIZJ;
        if (iIntValue < -1) {
            try {
                String systemProperty = DeviceUtils.getSystemProperty("ro.miui.ui.version.name");
                if (systemProperty == null) {
                    systemProperty = "";
                }
                matchResultFind$default = Regex.find$default(new Regex("\\d+"), systemProperty, 0, 2, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.rom2.miu4", "gmiuive", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error: ");
                sb.append(e.getMessage());
                ALog.e("MiUiRomUtil", StringBuilderCache.release(sb));
            }
            if (matchResultFind$default != null && (value = matchResultFind$default.getValue()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(value)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = -1;
            }
            C439870H6o.LIZJ = iIntValue;
        }
        return iIntValue;
    }

    public static boolean LJ() {
        boolean z = false;
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return false;
        }
        Boolean bool = LIZJ;
        if (bool != null) {
            Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
            return bool.booleanValue();
        }
        try {
            Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), Uri.parse("content://com.miui.personalassistant.widget.external"), "isMiuiWidgetDetailPageSupported", null, null);
            if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call != null) {
                z = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getBoolean("isMiuiWidgetDetailPageSupported");
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZJ = Boolean.valueOf(z);
        return z;
    }

    public static boolean LJFF() {
        if (DeviceUtils.isMiui() && Build.VERSION.SDK_INT >= 26 && LIZIZ() >= 125 && AppWidgetManager.getInstance(AppContextManager.INSTANCE.getApplicationContext()).isRequestPinAppWidgetSupported()) {
            return true;
        }
        if (DeviceUtils.isVivo() && Build.VERSION.SDK_INT >= 26 && AppWidgetManager.getInstance(AppContextManager.INSTANCE.getApplicationContext()).isRequestPinAppWidgetSupported()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI() {
        /*
            boolean r0 = com.bytedance.common.utility.DeviceUtils.isEmui()
            r6 = 26
            r7 = 1
            if (r0 == 0) goto L1e
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r6) goto L1e
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            android.appwidget.AppWidgetManager r0 = android.appwidget.AppWidgetManager.getInstance(r0)
            boolean r0 = r0.isRequestPinAppWidgetSupported()
            if (r0 == 0) goto L1e
            return r7
        L1e:
            java.lang.String r0 = com.ss.android.message.util.ToolUtils.LJIILIIL()
            r5 = 0
            if (r0 == 0) goto L2b
            int r0 = r0.length()
            if (r0 != 0) goto L5f
        L2b:
            java.lang.String r1 = android.os.Build.BRAND
            java.lang.String r0 = "BRAND"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            java.lang.String r0 = r1.toLowerCase(r4)
            java.lang.String r3 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.lang.String r2 = "honor"
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 != 0) goto L5f
            java.lang.String r1 = android.os.Build.MANUFACTURER
            java.lang.String r0 = "MANUFACTURER"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = r1.toLowerCase(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 == 0) goto L74
        L5f:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r6) goto L74
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            android.appwidget.AppWidgetManager r0 = android.appwidget.AppWidgetManager.getInstance(r0)
            boolean r0 = r0.isRequestPinAppWidgetSupported()
            if (r0 == 0) goto L74
            return r7
        L74:
            boolean r0 = com.bytedance.common.utility.DeviceUtils.isOppo()
            if (r0 == 0) goto L91
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r1 < r0) goto L91
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            android.appwidget.AppWidgetManager r0 = android.appwidget.AppWidgetManager.getInstance(r0)
            boolean r0 = r0.isRequestPinAppWidgetSupported()
            if (r0 == 0) goto L91
            return r7
        L91:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ug.explore.api.widget.utils.RomStatusUtil.LJI():boolean");
    }

    public static int LIZJ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Long l = LIZIZ;
        if (l != null) {
            return (int) l.longValue();
        }
        int i = 0;
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(AppContextManager.INSTANCE.getApplicationContext().getPackageManager(), "com.bbk.launcher2", 0).versionCode;
            LIZIZ = Long.valueOf(i);
        } catch (Exception unused) {
        }
        AppWidgetKevaHelper.LIZ().getInt("vivo_system_version_string", -1);
        return i;
    }

    public static boolean LIZLLL(AppWidgetKey appWidgetKey) {
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        BaseAppWidgetAction baseAppWidgetActionLIZ = AppWidgetMappingsUtil.LIZ(appWidgetKey);
        if (baseAppWidgetActionLIZ == null || !(baseAppWidgetActionLIZ instanceof AbstractC1113270ey2)) {
            return false;
        }
        return LJ();
    }

    public final boolean isSupportPinWidget(AppWidgetKey appWidgetKey) {
        boolean z;
        Long l;
        boolean z2;
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        if (Build.VERSION.SDK_INT >= 26 && AppWidgetManager.getInstance(AppContextManager.INSTANCE.getApplicationContext()).isRequestPinAppWidgetSupported()) {
            z = true;
        } else {
            z = false;
        }
        if (LIZLLL(appWidgetKey) && z) {
            return true;
        }
        try {
        } catch (Exception unused) {
            if (0 != 0) {
            }
        }
        if (!IPadCommonServiceDelegate.INSTANCE.isPad()) {
            AppWidgetUtils.LIZ.getClass();
            AppWidgetUtils.LIZLLL().getClass();
            BaseAppWidgetAction baseAppWidgetActionLIZ = AppWidgetMappingsUtil.LIZ(appWidgetKey);
            if (baseAppWidgetActionLIZ != null && baseAppWidgetActionLIZ.LJJ()) {
                if (LIZIZ == null) {
                    LIZIZ = Long.valueOf(LIZJ(AppContextManager.INSTANCE.getApplicationContext()));
                }
                Long l2 = LIZIZ;
                if (l2 != null) {
                    long jLongValue = l2.longValue();
                    HashMap<String, Long> mapLIZ = ((C0I1T) VivoSysVersionForWidgetSettings.LIZIZ.getValue()).LIZ();
                    if (mapLIZ != null && (l = mapLIZ.get(appWidgetKey.getValue())) != null) {
                        long jLongValue2 = l.longValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("res is ");
                        if (jLongValue >= jLongValue2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        sb.append(z2);
                        sb.append(", widget ");
                        sb.append(appWidgetKey.getValue());
                        sb.append(", widgetOpenVersion is ");
                        sb.append(jLongValue2);
                        sb.append(", sysVerison is ");
                        sb.append(jLongValue);
                        CrashlyticsWrapper.log(4, "AppWidgetUtils", StringBuilderCache.release(sb));
                        if (jLongValue >= jLongValue2) {
                            if (z) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return LJI();
    }
}
