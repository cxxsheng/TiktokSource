package com.bytedance.android.window.shop.router;

import X.C0NWP;
import X.C1E78;
import X.C357840Dtj;
import X.C358950DvW;
import X.C609530Noi;
import X.C609560Nol;
import X.C609960NpP;
import X.C614830NxG;
import X.C625402Ph;
import X.InterfaceC2272631Dqc;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper;
import com.bytedance.android.ec.core.monitor.IMonitorService;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.CheckValidBeforeActivityLauncherHelperKt;
import com.bytedance.android.ec.core.vmsdk.VmSdkSetting;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.window.base.utils.taskmanager.ECWindowTaskManager;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.lifecycle.WindowPrefMonitorLifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS42S0100100_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class ECWindowRouter implements IECRouter {
    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final String schema() {
        return "goods/shop";
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean supportDeepLink() {
        return IECRouter.DefaultImpls.supportDeepLink(this);
    }

    public final void LIZ(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        ECSchemaCheckHelper eCSchemaCheckHelper = ECSchemaCheckHelper.INSTANCE;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String queryParameter = uri.getQueryParameter("enter_from");
        if (queryParameter == null) {
            queryParameter = "click_open_url";
        }
        eCSchemaCheckHelper.checkSchemaParams(string, queryParameter, "shop", CollectionsKt__CollectionsJVMKt.listOf(new ECSchemaCheckHelper.CheckParam("uid", "presence")));
        IMonitorService iMonitorService = (IMonitorService) ECSdk.INSTANCE.getService(IMonitorService.class);
        if (iMonitorService != null) {
            String string2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            IMonitorService.DefaultImpls.monitor$default(iMonitorService, context, "window_page", string2, null, VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LJIIL(), 8, null);
        }
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean open(Context context, Uri uri, boolean z) {
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels;
        float f2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
        if (WindowConstDef.LJ && f / RangesKt___RangesKt.coerceAtLeast(f2, 1.0f) < 0.7d && f > C357840Dtj.LIZIZ(390)) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = C625402Ph.LIZ();
                }
                C1E78 c1e78 = C1E78.LJIJJ;
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                c1e78.LIZIZ((Application) applicationContext);
                c1e78.LJIIL = false;
                c1e78.LJIILJJIL = true;
                c1e78.LJIIZILJ = new InterfaceC2272631Dqc() { // from class: X.0NpS
                    @Override // X.InterfaceC2272631Dqc
                    public final void LIZ(Activity activity, Object obj) {
                        String simpleName;
                        Float fValueOf;
                        Resources resourcesPluginResources;
                        DisplayMetrics displayMetrics;
                        Resources resourcesPluginResources2;
                        DisplayMetrics displayMetrics2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAdaptAfter:target=");
                        Integer numValueOf = null;
                        if (obj != null) {
                            simpleName = obj.getClass().getSimpleName();
                        } else {
                            simpleName = null;
                        }
                        sb.append(simpleName);
                        sb.append(",density=");
                        if (activity != null && (resourcesPluginResources2 = PluginResourcesKt.pluginResources(activity)) != null && (displayMetrics2 = resourcesPluginResources2.getDisplayMetrics()) != null) {
                            fValueOf = Float.valueOf(displayMetrics2.density);
                        } else {
                            fValueOf = null;
                        }
                        sb.append(fValueOf);
                        sb.append(",densityDPI=");
                        if (activity != null && (resourcesPluginResources = PluginResourcesKt.pluginResources(activity)) != null && (displayMetrics = resourcesPluginResources.getDisplayMetrics()) != null) {
                            numValueOf = Integer.valueOf(displayMetrics.densityDpi);
                        }
                        sb.append(numValueOf);
                        C614830NxG.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC2272631Dqc
                    public final void LIZIZ(Activity activity, Object obj) {
                        String simpleName;
                        Float fValueOf;
                        Resources resourcesPluginResources;
                        DisplayMetrics displayMetrics;
                        Resources resourcesPluginResources2;
                        DisplayMetrics displayMetrics2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAdaptBefore:target=");
                        Integer numValueOf = null;
                        if (obj != null) {
                            simpleName = obj.getClass().getSimpleName();
                        } else {
                            simpleName = null;
                        }
                        sb.append(simpleName);
                        sb.append(",density=");
                        if (activity != null && (resourcesPluginResources2 = PluginResourcesKt.pluginResources(activity)) != null && (displayMetrics2 = resourcesPluginResources2.getDisplayMetrics()) != null) {
                            fValueOf = Float.valueOf(displayMetrics2.density);
                        } else {
                            fValueOf = null;
                        }
                        sb.append(fValueOf);
                        sb.append(",densityDPI=");
                        if (activity != null && (resourcesPluginResources = PluginResourcesKt.pluginResources(activity)) != null && (displayMetrics = resourcesPluginResources.getDisplayMetrics()) != null) {
                            numValueOf = Integer.valueOf(displayMetrics.densityDpi);
                        }
                        sb.append(numValueOf);
                        C614830NxG.LIZ(StringBuilderCache.release(sb));
                    }
                };
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.ro.ecw5", "op", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InitProvider_init_failed,");
                sb.append(e);
                C614830NxG.LIZ(StringBuilderCache.release(sb));
            }
        }
        Map<String, String> map = C609530Noi.LIZ;
        String name = context.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C609560Nol c609560Nol = new C609560Nol(0);
        c609560Nol.LIZ.add(new WindowPrefMonitorLifecycle(name));
        if (ECSettingKeys.getEC_WINDOW_IMAGE_PRELOAD_ENABLE() == 1) {
            c609560Nol.LIZ.add(new C0NWP());
        }
        C609960NpP.LIZ.put(Long.valueOf(jCurrentTimeMillis), c609560Nol);
        C609560Nol c609560NolLIZ = C609960NpP.LIZ(jCurrentTimeMillis);
        if (c609560NolLIZ != null) {
            c609560NolLIZ.LJIILIIL();
        }
        CheckValidBeforeActivityLauncherHelperKt.tryWaitValidActivityCreated(context, z, null, new ALambdaS42S0100100_14(uri, jCurrentTimeMillis, 6), AFLambdaS311S0000000_14.get$arr$(494));
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("window_opt_vmsdk_async", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("window_opt_vmsdk_async", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("window_opt_vmsdk_async", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() == 1) {
            Lazy<ECWindowTaskManager> lazy = ECWindowTaskManager.LIZ;
            ECWindowTaskManager eCWindowTaskManagerLIZ = C358950DvW.LIZ();
            ALambdaS288S0300000_14 aLambdaS288S0300000_14 = new ALambdaS288S0300000_14(this, uri, context, 38);
            eCWindowTaskManagerLIZ.getClass();
            ECWindowTaskManager.LIZ(aLambdaS288S0300000_14);
            return true;
        }
        LIZ(context, uri);
        return true;
    }
}
