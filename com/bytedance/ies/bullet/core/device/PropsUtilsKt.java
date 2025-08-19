package com.bytedance.ies.bullet.core.device;

import X.C1224980hsD;
import X.C1226520huh;
import X.C1534950pwA;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PropsUtilsKt {
    public static final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>();

    public static final String LIZIZ() {
        String model = BulletDeviceUtils.INSTANCE.getModel();
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        if (model == null) {
            return BRAND;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) model, (CharSequence) BRAND, false, 2, (Object) null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(BRAND);
            sb.append(' ');
            sb.append(model);
            return StringBuilderCache.release(sb);
        }
        return model;
    }

    public static final boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) systemService).getDeviceConfigurationInfo();
            Intrinsics.checkNotNullExpressionValue(deviceConfigurationInfo, "am.getDeviceConfigurationInfo()");
            if (deviceConfigurationInfo.reqGlEsVersion < 196608) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.co.dev.pro62", "chgles30sup", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static final Map<String, Object> getContainerProps(Context context) {
        int height;
        int width;
        DisplayMetrics displayMetrics;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (IConditionCallKt.enableAnnieXPadGPContainerMigration() || context == null) {
            return null;
        }
        Activity activityLIZ = C1226520huh.LIZ(context);
        if (activityLIZ != null && (window = activityLIZ.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            width = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth();
            height = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight();
            if (width <= 0 || height <= 0) {
            }
            BulletDeviceUtils.INSTANCE.getClass();
            return MapsKt__MapsKt.mapOf(TuplesKt.to("containerWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, width))), TuplesKt.to("containerHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, height))));
        }
        height = 0;
        width = 0;
        Resources resources = context.getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            width = displayMetrics.widthPixels;
            height = displayMetrics.heightPixels;
        }
        BulletDeviceUtils.INSTANCE.getClass();
        return MapsKt__MapsKt.mapOf(TuplesKt.to("containerWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, width))), TuplesKt.to("containerHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, height))));
    }

    public static final void LIZJ(Context context) {
        ConcurrentHashMap<String, Object> concurrentHashMap = LIZ;
        if (concurrentHashMap.isEmpty()) {
            if (context != null || (context = BulletEnv.Companion.getInstance().getApplication()) != null) {
                boolean zLIZ = LIZ(context);
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getDeviceProps: isGLES3Support=");
                sb.append(zLIZ);
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
                concurrentHashMap.put("deviceModel", bulletDeviceUtils.getModel());
                concurrentHashMap.put("os", "android");
                Object RELEASE = Build.VERSION.RELEASE;
                Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                concurrentHashMap.put("osVersion", RELEASE);
                concurrentHashMap.put("language", BulletDeviceUtils.LJ());
                Object BRAND = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                concurrentHashMap.put("deviceBrand", BRAND);
                concurrentHashMap.put("glesVer", Integer.valueOf(BulletDeviceUtils.LIZLLL(context)));
                concurrentHashMap.put("is32", Integer.valueOf(bulletDeviceUtils.is32() ? 1 : 0));
                concurrentHashMap.put("density", Float.valueOf(BulletDeviceUtils.LIZIZ(context)));
                concurrentHashMap.put("isAccessable", Integer.valueOf(BulletDeviceUtils.LJIIIIZZ(context) ? 1 : 0));
                concurrentHashMap.put("deviceType", Build.MODEL);
                concurrentHashMap.put("isGLES3Support", Boolean.valueOf(zLIZ));
                concurrentHashMap.put("slardarModel", LIZIZ());
                concurrentHashMap.put("isFoldableDevice", Integer.valueOf(AnnieXRuntime.LIZIZ().LJ() ? 1 : 0));
                if (AnnieXRuntime.LIZIZ().LJ()) {
                    String strLIZLLL = AnnieXRuntime.LIZIZ().LIZLLL();
                    if (strLIZLLL.length() > 0) {
                        concurrentHashMap.put("screenFoldType", strLIZLLL);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[Catch: all -> 0x0085, TryCatch #4 {all -> 0x0085, blocks: (B:16:0x003a, B:18:0x003e, B:21:0x0062, B:22:0x0063), top: B:84:0x003a }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.Object> getPageCommonProps(android.content.Context r16) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.core.device.PropsUtilsKt.getPageCommonProps(android.content.Context):java.util.Map");
    }

    public static final Map<String, Object> getPageCommonProps(Context context, boolean z) {
        if (!z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(getPageCommonProps(context));
            linkedHashMap.remove("safeAreaHeight");
            return linkedHashMap;
        }
        return getPageCommonProps(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v78, types: [com.bytedance.ies.bullet.service.base.IMonitorReportService] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.bytedance.ies.bullet.service.base.ReportInfo] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r5v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    public static final Map<String, Object> getDeviceProps(KitType kitType, Context context, BulletContext bulletContext) {
        ?? enableGlobalPropsCacheOptimize;
        boolean enableRemoveDouyinScreenInfoParams;
        Map<String, Object> map;
        JSONObject jSONObject;
        C1224980hsD uriIdentifier;
        String bid;
        int iPx2dip;
        int iPx2dip2;
        BulletSettings bulletSettingsProvideBulletSettings;
        BulletSettings bulletSettingsProvideBulletSettings2;
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        if (context == null) {
            return null;
        }
        BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
        float f = context.getResources().getDisplayMetrics().density;
        bulletDeviceUtils.getClass();
        BulletDeviceUtils.LIZJ = f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        ISettingService iSettingService = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings2 = iSettingService.provideBulletSettings()) != null) {
            enableGlobalPropsCacheOptimize = bulletSettingsProvideBulletSettings2.getEnableGlobalPropsCacheOptimize();
        } else {
            enableGlobalPropsCacheOptimize = 0;
        }
        ISettingService iSettingService2 = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService2 != null && (bulletSettingsProvideBulletSettings = iSettingService2.provideBulletSettings()) != null) {
            enableRemoveDouyinScreenInfoParams = bulletSettingsProvideBulletSettings.getEnableRemoveDouyinScreenInfoParams();
        } else {
            enableRemoveDouyinScreenInfoParams = false;
        }
        if (enableGlobalPropsCacheOptimize != 0) {
            ConcurrentHashMap<String, Object> concurrentHashMap = LIZ;
            if (concurrentHashMap.isEmpty()) {
                LIZJ(null);
            }
            Pair pairLJFF = BulletDeviceUtils.LJFF(context);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(concurrentHashMap);
            if (enableRemoveDouyinScreenInfoParams && pairLJFF != null) {
                linkedHashMap.put("screenWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, ((Number) pairLJFF.getFirst()).intValue())));
                linkedHashMap.put("screenHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, ((Number) pairLJFF.getSecond()).intValue())));
                if (AnnieXRuntime.LIZIZ().LJ() || AnnieXRuntime.LIZIZ().LJFF()) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("screenWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, ((Number) pairLJFF.getFirst()).intValue())));
                    linkedHashMap2.put("screenHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, ((Number) pairLJFF.getSecond()).intValue())));
                    if (C1534950pwA.LIZ != null) {
                        iPx2dip = com.bytedance.common.utility.UIUtils.px2dip(context, r0.intValue());
                    } else {
                        iPx2dip = context.getResources().getConfiguration().screenWidthDp;
                    }
                    linkedHashMap2.put("contentWidth", Integer.valueOf(iPx2dip));
                    if (C1534950pwA.LIZIZ != null) {
                        iPx2dip2 = com.bytedance.common.utility.UIUtils.px2dip(context, r0.intValue());
                    } else {
                        iPx2dip2 = context.getResources().getConfiguration().screenHeightDp;
                    }
                    linkedHashMap2.put("contentHeight", Integer.valueOf(iPx2dip2));
                    linkedHashMap.put("windowSize", linkedHashMap2);
                }
                HybridLogger.INSTANCE.i("getDeviceProps", "screeninfo, screenwidth: " + BulletDeviceUtils.LJIIIZ(context, ((Number) pairLJFF.getFirst()).intValue()) + "screenheight: " + BulletDeviceUtils.LJIIIZ(context, ((Number) pairLJFF.getSecond()).intValue()), null, null);
            } else {
                linkedHashMap.put("screenWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, bulletDeviceUtils.getScreenWidth(context))));
                linkedHashMap.put("screenHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, bulletDeviceUtils.getScreenHeight(context))));
            }
            linkedHashMap.put("statusBarHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, bulletDeviceUtils.LJII(context))));
            map = linkedHashMap;
        } else {
            boolean zLIZ = LIZ(context);
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDeviceProps: isGLES3Support=");
            sb.append(zLIZ);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
            String RELEASE = Build.VERSION.RELEASE;
            Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
            String BRAND = Build.BRAND;
            Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
            Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("screenWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, bulletDeviceUtils.getScreenWidth(context)))), TuplesKt.to("screenHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, bulletDeviceUtils.getScreenHeight(context)))), TuplesKt.to("statusBarHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, bulletDeviceUtils.LJII(context)))), TuplesKt.to("deviceModel", bulletDeviceUtils.getModel()), TuplesKt.to("os", "android"), TuplesKt.to("osVersion", RELEASE), TuplesKt.to("language", BulletDeviceUtils.LJ()), TuplesKt.to("deviceBrand", BRAND), TuplesKt.to("glesVer", Integer.valueOf(BulletDeviceUtils.LIZLLL(context))), TuplesKt.to("is32", Integer.valueOf(bulletDeviceUtils.is32() ? 1 : 0)), TuplesKt.to("density", Float.valueOf(BulletDeviceUtils.LIZIZ(context))), TuplesKt.to("isAccessable", Integer.valueOf(BulletDeviceUtils.LJIIIIZZ(context) ? 1 : 0)), TuplesKt.to("deviceType", Build.MODEL), TuplesKt.to("isGLES3Support", Boolean.valueOf(zLIZ)), TuplesKt.to("slardarModel", LIZIZ()), TuplesKt.to("isFoldableDevice", Integer.valueOf(AnnieXRuntime.LIZIZ().LJ() ? 1 : 0)));
            map = mapMutableMapOf;
            if (AnnieXRuntime.LIZIZ().LJ()) {
                String strLIZLLL = AnnieXRuntime.LIZIZ().LIZLLL();
                map = mapMutableMapOf;
                if (strLIZLLL.length() > 0) {
                    mapMutableMapOf.put("screenFoldType", strLIZLLL);
                    map = mapMutableMapOf;
                }
            }
        }
        if ((AnnieXRuntime.LIZIZ().LJ() || AnnieXRuntime.LIZIZ().LJFF()) && (C1534950pwA.LIZ != null || C1534950pwA.LIZIZ != null)) {
            jSONObject = 0;
            C1534950pwA.LIZ = null;
            C1534950pwA.LIZIZ = null;
        } else {
            jSONObject = 0;
        }
        BulletDeviceUtils.LIZIZ = false;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ?? reportInfo = new ReportInfo("bullet_global_props_cost", jSONObject, jSONObject, jSONObject, jSONObject, Boolean.FALSE, jSONObject, jSONObject);
        if (bulletContext != null) {
            uriIdentifier = bulletContext.getUriIdentifier();
        } else {
            uriIdentifier = jSONObject;
        }
        reportInfo.setPageIdentifier(uriIdentifier);
        ?? jSONObject2 = new JSONObject();
        jSONObject2.put("device_props_cost", Math.max(0L, jCurrentTimeMillis2 - jCurrentTimeMillis));
        jSONObject2.put("global_props_cache_optimize", enableGlobalPropsCacheOptimize);
        reportInfo.setMetrics(jSONObject2);
        IServiceCenter iServiceCenterInstance = companion.instance();
        if (bulletContext == null || (bid = bulletContext.getBid()) == null) {
            bid = "default_bid";
        }
        ?? r0 = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
        if (r0 != 0) {
            r0.report(reportInfo);
        }
        if (!TypeIntrinsics.isMutableMap(map)) {
            return jSONObject;
        }
        return map;
    }
}
