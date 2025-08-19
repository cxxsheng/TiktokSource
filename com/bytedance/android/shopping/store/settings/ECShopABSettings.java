package com.bytedance.android.shopping.store.settings;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ECShopABSettings {
    public static final ECShopABSettings LIZ = new ECShopABSettings();
    public static final ConcurrentHashMap<String, Object> LIZIZ = new ConcurrentHashMap<>();
    public static Integer LIZJ;
    public static volatile boolean LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;
    public static final Lazy LJIIJJI;

    public static boolean LIZLLL() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    public static boolean LJFF() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static int LJIIJ() {
        return ((Number) LJI.getValue()).intValue();
    }

    public static boolean LJIIJJI() {
        return ((Boolean) LJIIJJI.getValue()).booleanValue();
    }

    public static int LJIIL() {
        return ((Number) LJIIIZ.getValue()).intValue();
    }

    public final Map<String, Object> LIZJ() {
        ConcurrentHashMap<String, Object> concurrentHashMap;
        if (LIZLLL) {
            return LIZIZ;
        }
        synchronized (this) {
            if (!LIZLLL) {
                LIZ.getClass();
                LJIILIIL();
                LIZLLL = true;
            }
            concurrentHashMap = LIZIZ;
        }
        return concurrentHashMap;
    }

    public static void LJIILIIL() throws SecurityException {
        Method[] declaredMethods = ECShopABSettings.class.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList();
        for (Method method : declaredMethods) {
            if (Modifier.isPublic(method.getModifiers())) {
                Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                Intrinsics.checkNotNullExpressionValue(declaredAnnotations, "getDeclaredAnnotations(...)");
                int length = declaredAnnotations.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        Annotation annotation = declaredAnnotations[i];
                        if (Intrinsics.areEqual(JvmClassMappingKt.getAnnotationClass(annotation), Reflection.getOrCreateKotlinClass(SettingReport.class))) {
                            if (annotation != null) {
                                Class<?>[] parameterTypes = method.getParameterTypes();
                                Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                                if (parameterTypes.length == 0) {
                                    arrayList.add(method);
                                }
                            }
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke((Method) it.next(), LIZ, new Object[0]);
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS311S0000000_14.get$arr$(426));
        LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS311S0000000_14.get$arr$(425));
        LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS311S0000000_14.get$arr$(429));
        LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS311S0000000_14.get$arr$(431));
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS311S0000000_14.get$arr$(427));
        LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS311S0000000_14.get$arr$(432));
        LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS311S0000000_14.get$arr$(428));
        LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS311S0000000_14.get$arr$(430));
    }

    @SettingReport
    public static final int LIZ() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_coupon_style", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_coupon_style", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_coupon_style", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_coupon_style", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getEC_SHOP_COUPON_STYLE", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_coupon_style", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_coupon_style", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_coupon_style", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("ec_shop_coupon_style", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    @SettingReport
    public static final int LIZIZ() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_slice_product_card", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_slice_product_card", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_slice_product_card", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_slice_product_card", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getEC_SHOP_SLICE_PRODUCT_CARD", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_slice_product_card", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_slice_product_card", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_slice_product_card", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("ec_shop_slice_product_card", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    public static final int LJ() {
        Object shopSetting;
        Object value;
        Object value2;
        Object value3;
        Object hostSettings = 1;
        if (Intrinsics.areEqual("ec_shop_adapt_font_size", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                Object hostSettings2 = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", hostSettings2, true)) == null) {
                        value3 = hostSettings2;
                    }
                    hostSettings2 = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, hostSettings2);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", hostSettings2, true)) != null) {
                        hostSettings2 = value2;
                    }
                }
                LIZJ = (Integer) hostSettings2;
            }
            hostSettings = LIZJ;
            if (hostSettings == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_adapt_font_size", Integer.class, hostSettings, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_adapt_font_size", obj, hostSettings);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_shop_adapt_font_size", Integer.class, hostSettings, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                }
                hostSettings = shopSetting;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "get5ada2fon1siz", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_adapt_font_size", hostSettings, true)) == null) {
                value = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_shop_adapt_font_size", value, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (shopSetting = iShoppingPerfOptService4.getValue("ec_shop_adapt_font_size", hostSettings, true)) != null) {
                hostSettings = shopSetting;
            }
        }
        LIZIZ.put("ec_shop_adapt_font_size", hostSettings);
        return ((Number) hostSettings).intValue();
    }

    public static final int LJI() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_big_screen_adapt", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_big_screen_adapt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_big_screen_adapt", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_big_screen_adapt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "get5big1scr6ada2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_big_screen_adapt", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_big_screen_adapt", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_big_screen_adapt", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("ec_shop_big_screen_adapt", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    public static final int LJII() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_live_header_downgrade", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_live_header_downgrade", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_live_header_downgrade", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_live_header_downgrade", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "get5liv1hea2dow13", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_live_header_downgrade", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_live_header_downgrade", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_live_header_downgrade", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("ec_shop_live_header_downgrade", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    @SettingReport
    public static final int LJIIIIZZ() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_live_tab", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_live_tab", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_live_tab", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_live_tab", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "get5liv1tab2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_live_tab", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_live_tab", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_live_tab", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("ec_shop_live_tab", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    @SettingReport
    public static final int LJIIIZ() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("shop_tab_style_by_shop_type", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("shop_tab_style_by_shop_type", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("shop_tab_style_by_shop_type", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("shop_tab_style_by_shop_type", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "get5tab2sty1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("shop_tab_style_by_shop_type", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("shop_tab_style_by_shop_type", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("shop_tab_style_by_shop_type", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("shop_tab_style_by_shop_type", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    @SettingReport
    public static final int getEC_SHOP_ACTIVITY_CHANGE() {
        Object shopSetting;
        Object value;
        Object value2;
        Object value3;
        Object hostSettings = 1;
        if (Intrinsics.areEqual("ec_shop_activity_api_change", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                Object hostSettings2 = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", hostSettings2, true)) == null) {
                        value3 = hostSettings2;
                    }
                    hostSettings2 = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, hostSettings2);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", hostSettings2, true)) != null) {
                        hostSettings2 = value2;
                    }
                }
                LIZJ = (Integer) hostSettings2;
            }
            hostSettings = LIZJ;
            if (hostSettings == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_activity_api_change", Integer.class, hostSettings, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_activity_api_change", obj, hostSettings);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_shop_activity_api_change", Integer.class, hostSettings, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                }
                hostSettings = shopSetting;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getEC_SHOP_ACTIVITY_CHANGE", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_activity_api_change", hostSettings, true)) == null) {
                value = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_shop_activity_api_change", value, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (shopSetting = iShoppingPerfOptService4.getValue("ec_shop_activity_api_change", hostSettings, true)) != null) {
                hostSettings = shopSetting;
            }
        }
        LIZIZ.put("ec_shop_activity_api_change", hostSettings);
        return ((Number) hostSettings).intValue();
    }

    @SettingReport
    public static final int getEC_SHOP_CARD_PACK() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_product_cardpack", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_product_cardpack", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_product_cardpack", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_product_cardpack", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getEC_SHOP_CARD_PACK", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_product_cardpack", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_product_cardpack", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_product_cardpack", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("ec_shop_product_cardpack", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    @SettingReport
    public static final int getEC_SHOP_CARD_PACK_FORCE_LOCAL() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_product_cardpack_force_local", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_product_cardpack_force_local", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_product_cardpack_force_local", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_product_cardpack_force_local", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getEC_SHOP_CARD_PACK_FORCE_LOCAL", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_product_cardpack_force_local", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_product_cardpack_force_local", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_product_cardpack_force_local", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("ec_shop_product_cardpack_force_local", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    @SettingReport
    public static final int getEC_SHOP_PRODUCT_BOTTOM_CARDPACK() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_product_bottom_cardpack", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_product_bottom_cardpack", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_product_bottom_cardpack", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_product_bottom_cardpack", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getEC_SHOP_PRODUCT_BOTTOM_CARDPACK", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_product_bottom_cardpack", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_product_bottom_cardpack", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_product_bottom_cardpack", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("ec_shop_product_bottom_cardpack", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    @SettingReport
    public static final int getEC_SHOP_SEARCH_BAR_UI_OPTIMIZE() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_search_bar_ui_optimize", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_search_bar_ui_optimize", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_search_bar_ui_optimize", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_search_bar_ui_optimize", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getEC_SHOP_SEARCH_BAR_UI_OPTIMIZE", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_search_bar_ui_optimize", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_search_bar_ui_optimize", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_search_bar_ui_optimize", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("ec_shop_search_bar_ui_optimize", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    @SettingReport
    public static final int getEC_SHOP_SEARCH_GUIDE_STYLE() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_search_guide_style", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_search_guide_style", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_search_guide_style", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_search_guide_style", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getEC_SHOP_SEARCH_GUIDE_STYLE", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_search_guide_style", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_search_guide_style", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_search_guide_style", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("ec_shop_search_guide_style", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    @SettingReport
    public static final int getEC_SHOP_SEARCH_HOT_WORD_SCROLL() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_search_placeholder_upgrade", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_search_placeholder_upgrade", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_search_placeholder_upgrade", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_search_placeholder_upgrade", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getEC_SHOP_SEARCH_HOT_WORD_SCROLL", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_search_placeholder_upgrade", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_search_placeholder_upgrade", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_search_placeholder_upgrade", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("ec_shop_search_placeholder_upgrade", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    @SettingReport
    public static final int getEC_SHOP_SELL_POINT_OPTIMIZE() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("shop_product_sell_point_type", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("shop_product_sell_point_type", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("shop_product_sell_point_type", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("shop_product_sell_point_type", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getsho3sel5poi2opt6", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("shop_product_sell_point_type", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("shop_product_sell_point_type", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("shop_product_sell_point_type", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("shop_product_sell_point_type", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    @SettingReport
    public static final int getEC_SHOP_SLICE_HEADER() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_slice_profile_card", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_slice_profile_card", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_slice_profile_card", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_slice_profile_card", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getEC_SHOP_SLICE_HEADER", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_slice_profile_card", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_slice_profile_card", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_slice_profile_card", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("ec_shop_slice_profile_card", shopSetting);
        return ((Number) shopSetting).intValue();
    }

    @SettingReport
    public static final int getSHOP_SWITCH_TOP_SEARCH_INFO() {
        Object value;
        Object value2;
        Object value3;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_switch_top_search_info", "ec_shop_launch_opt_common_2")) {
            if (LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                LIZJ = (Integer) shopSetting;
            }
            shopSetting = LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_switch_top_search_info", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_switch_top_search_info", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_switch_top_search_info", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "get5switop1sea1inf2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_switch_top_search_info", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_switch_top_search_info", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_switch_top_search_info", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        LIZIZ.put("ec_shop_switch_top_search_info", shopSetting);
        return ((Number) shopSetting).intValue();
    }
}
