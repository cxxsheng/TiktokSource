package com.bytedance.bdp.app.miniapp.basebundle;

import android.app.ActivityManager;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.util.ChannelUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnisusBaseBundleManagerImpl extends UnisusBaseBundleManager {
    public static final Lazy<JSONObject> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(49));
    public static final int LIZIZ = 1;
    public static final int LIZJ = 1;

    public static List LIZ(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(307691030);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final String builtInAnnieVersion(Context context) {
        return "03760000";
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final String builtInAnnieVersionV2(Context context) {
        return "03820000";
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final boolean useBaseBundleV2() {
        return true;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final boolean useBaseBundleV2Preset(Context context) {
        return true;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final int builtInVersionV2(Context context) {
        return Integer.parseInt("03770007");
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final int builtInVersion(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return Integer.parseInt("03730004");
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final JSONObject getSettingsConfig(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return MiniAppSettingsHelper.getSettings(key);
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final boolean canUseDebugZipFile(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        MiniAppBaseBundleManager.INSTANCE.getClass();
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final String debugZipDir(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        MiniAppBaseBundleManager.INSTANCE.getClass();
        String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(ctx), "basebundle").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "MiniAppBaseBundleManager…gZipDir(ctx).absolutePath");
        return absolutePath;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final String debugZipPath(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        MiniAppBaseBundleManager.INSTANCE.getClass();
        String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(ctx), "basebundle/bundle.zip").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "MiniAppBaseBundleManager…ZipFile(ctx).absolutePath");
        return absolutePath;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final Map<String, Integer> builtInBizVersionMap(Context context) {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("bizApp", Integer.valueOf(Integer.parseInt("01000017"))), TuplesKt.to("bizGame", Integer.valueOf(Integer.parseInt("01000003"))));
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final JSONObject getHostSettingsConfig(String str) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_basebundle_experiment_ab");
        if (settingJson == null) {
            return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("normal_host_jssdk_ab");
        }
        return settingJson;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final void clearDeprecatedDirs(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        MiniAppBaseBundleManager.INSTANCE.getClass();
        IOUtils.delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ctx), "appbrand/base_bundle"));
        IOUtils.delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ctx), "appbrand/base_bundle_pending_delete"));
        IOUtils.delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ctx), "appbrand/__dev__"));
        IOUtils.delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ctx), "bdp/basebundle/tmp"));
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager
    public final void tryClearV1BaseBundle(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject sdkConfig = MiniAppCloudSync.getSdkConfig("bdp_basebundle_config");
        if (sdkConfig != null && sdkConfig.optBoolean("enable_remove_old_folder")) {
            String[] markFileList = nativeGetMarkFileList();
            try {
                Object systemService = context.getSystemService("activity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                List listLIZ = LIZ((ActivityManager) systemService);
                Intrinsics.checkNotNullExpressionValue(listLIZ, "activityManager.runningAppProcesses");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                Iterator it = listLIZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((ActivityManager.RunningAppProcessInfo) it.next()).pid));
                }
                Intrinsics.checkNotNullExpressionValue(markFileList, "markFileList");
                for (String markFileName : markFileList) {
                    Intrinsics.checkNotNullExpressionValue(markFileName, "markFileName");
                    if (arrayList.contains(Integer.valueOf(Integer.parseInt(StringsKt__StringsKt.substringAfter$default(markFileName, '_', (String) null, 2, (Object) null))))) {
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bas3.UnisusBaseBundleManagerImpl", "tryClearV1BaseBundle", "java/lang/Exception", ProfileManager.VERSION);
            }
            BdpLogger.i("UnisusBaseBundleManager", "clear V1 dir");
            IOUtils.delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "unisus/basebundle"));
        }
    }
}
