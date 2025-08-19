package com.minigame.merge.miniapp.business.extra.launchapp;

import X.C484670Iso;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService;
import com.bytedance.minigame.merge.appbase.service.protocol.external.entity.ExternalAppInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.external.entity.LaunchAppConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LaunchExternalAppServiceImpl extends LaunchExternalAppService {
    public final C484670Iso a;
    public boolean b;
    public boolean c;
    public final Lazy d;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final C484670Iso getMiniAppContext() {
        return this.a;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService
    public boolean hasPermission() {
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null) {
            return metaInfo.isCanLaunchApp;
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService
    public boolean canLaunchApp() {
        LaunchAppConfig launchAppConfig = getLaunchAppConfig();
        if (launchAppConfig == null || TextUtils.isEmpty(launchAppConfig.appName) || TextUtils.isEmpty(launchAppConfig.appPackage) || !hasPermission() || !isSceneValid()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService
    public LaunchAppConfig getLaunchAppConfig() {
        AppConfig appConfigCache = ((PkgSources) this.a.getService(PkgSources.class)).getAppConfigCache();
        if (appConfigCache == null) {
            return null;
        }
        appConfigCache.getLaunchApp().getAppName();
        return new LaunchAppConfig(appConfigCache.getLaunchApp().getAppName(), appConfigCache.getLaunchApp().getPackageName(), appConfigCache.getLaunchApp().getDownloadUrl());
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService
    public boolean canDownloadWhenAppNotInstall() {
        MetaInfo metaInfo;
        String str;
        GameAppInfo gameAppInfo = this.a.e;
        Intrinsics.checkNotNullExpressionValue(gameAppInfo, "miniAppContext.appInfo");
        SuffixMetaEntity suffixMetaEntity = ((SuffixMetaServiceInterface) getAppContext().getService(SuffixMetaServiceInterface.class)).get(true);
        Intrinsics.checkNotNullExpressionValue(suffixMetaEntity, "suffixMetaService.get(true)");
        SuffixMetaEntity.LaunchSceneConfig launchSceneConfig = suffixMetaEntity.n;
        if (launchSceneConfig != null) {
            if (launchSceneConfig.c.contains(gameAppInfo.getScene())) {
                this.c = true;
            } else if (!launchSceneConfig.d.contains(gameAppInfo.getScene())) {
                this.c = false;
            }
        }
        if (this.c && (metaInfo = gameAppInfo.getMetaInfo()) != null && metaInfo.isCanDownloadAppIfNotInstall) {
            LaunchAppConfig launchAppConfig = getLaunchAppConfig();
            if (launchAppConfig != null) {
                str = launchAppConfig.appDownloadUrl;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService
    public boolean isSceneValid() {
        GameAppInfo gameAppInfo = this.a.e;
        Intrinsics.checkNotNullExpressionValue(gameAppInfo, "miniAppContext.appInfo");
        SuffixMetaEntity suffixMetaEntity = ((SuffixMetaServiceInterface) getAppContext().getService(SuffixMetaServiceInterface.class)).get(true);
        Intrinsics.checkNotNullExpressionValue(suffixMetaEntity, "suffixMetaService.get(true)");
        SuffixMetaEntity.LaunchSceneConfig launchSceneConfig = suffixMetaEntity.n;
        if (launchSceneConfig != null) {
            if (launchSceneConfig.a.contains(gameAppInfo.getScene())) {
                this.b = true;
            } else if (!launchSceneConfig.b.contains(gameAppInfo.getScene())) {
                this.b = false;
            }
        }
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchExternalAppServiceImpl(C484670Iso miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.a = miniAppContext;
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS842S0100000_11(this, 367));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService
    public String generateLaunchScheme(String appParam) {
        Intrinsics.checkNotNullParameter(appParam, "appParam");
        String appId = this.a.e.getAppId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(appId);
        sb.append("://bytedance.com/bdp/launchApp?app-parameter-base64=");
        byte[] bytes = appParam.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        sb.append(Base64.encodeToString(bytes, 8));
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService
    public ExternalAppInfo getExternalAppInfo(Context context, String packageName) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        JSONObject jSONObject = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, packageName, 128);
                if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null) {
                    Bundle bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData;
                    if (bundle != null) {
                        jSONObject = new JSONObject();
                        for (String str : bundle.keySet()) {
                            jSONObject.put(str, bundle.get(str));
                        }
                    }
                    return new ExternalAppInfo(true, jSONObject);
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.ToolUtils", "getSpecifyApplicationInfo", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            AppBrandLogger.e("ToolUtils", "package not found", e);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.uti.ToolUtils", "getSpecifyApplicationInfo", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.e("ToolUtils", "catch throwable", th);
        }
        return new ExternalAppInfo(false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void launchExternalApp(com.bytedance.minigame.merge.appbase.service.protocol.external.entity.LaunchExternalAppParam r9, final com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener<com.bytedance.minigame.merge.appbase.service.protocol.external.entity.LaunchAppError> r10) {
        /*
            r8 = this;
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r8.getAppContext()
            android.app.Activity r0 = r0.getCurrentActivity()
            if (r0 != 0) goto L1d
            if (r10 == 0) goto L1c
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult$Companion r1 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult.Companion
            java.lang.String r0 = "activity is null"
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult r0 = r1.createInternalError(r0)
            r10.onCompleted(r0)
        L1c:
            return
        L1d:
            kotlin.Lazy r0 = r8.d
            java.lang.Object r4 = r0.getValue()
            com.minigame.merge.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager r4 = (com.minigame.merge.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager) r4
            X.0JRb r2 = new X.0JRb
            r2.<init>()
            r4.getClass()
            java.lang.String r0 = r9.packageName
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r7 = 0
            if (r0 == 0) goto L41
            com.minigame.merge.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy r5 = new com.minigame.merge.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.LIZ
            r5.<init>(r0, r9, r7)
        L3d:
            r5.LIZ(r2)
            return
        L41:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.LIZ
            android.app.Application r6 = r0.getApplicationContext()
            java.lang.String r5 = r9.packageName
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 1
            r1 = 30
            if (r0 < r1) goto L8e
            java.lang.String r0 = "android.permission.QUERY_ALL_PACKAGES"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r6, r0)
            if (r0 == 0) goto L87
            android.content.pm.ApplicationInfo r0 = r6.getApplicationInfo()
            int r0 = r0.targetSdkVersion
            if (r0 < r1) goto L87
            boolean r0 = X.C19819012Zl.LJ(r6, r5)
            if (r0 != 0) goto L94
            com.minigame.merge.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy r5 = new com.minigame.merge.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.LIZ
            r5.<init>(r0, r9, r7)
            com.minigame.merge.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy r1 = new com.minigame.merge.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.LIZ
            r1.<init>(r0, r9)
            java.util.concurrent.ConcurrentLinkedDeque<X.0x4Z> r0 = r5.LIZIZ
            if (r0 != 0) goto L7f
            java.util.concurrent.ConcurrentLinkedDeque r0 = new java.util.concurrent.ConcurrentLinkedDeque
            r0.<init>()
            r5.LIZIZ = r0
        L7f:
            java.util.concurrent.ConcurrentLinkedDeque<X.0x4Z> r0 = r5.LIZIZ
            if (r0 == 0) goto L3d
            r0.add(r1)
            goto L3d
        L87:
            boolean r0 = X.C19819012Zl.LJ(r6, r5)
            if (r0 == 0) goto L9c
            goto L94
        L8e:
            boolean r0 = X.C19819012Zl.LJ(r6, r5)
            if (r0 == 0) goto L9c
        L94:
            com.minigame.merge.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy r5 = new com.minigame.merge.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.LIZ
            r5.<init>(r0, r9, r3)
            goto L3d
        L9c:
            com.minigame.merge.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy r5 = new com.minigame.merge.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.LIZ
            r5.<init>(r0, r9)
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.extra.launchapp.LaunchExternalAppServiceImpl.launchExternalApp(com.bytedance.minigame.merge.appbase.service.protocol.external.entity.LaunchExternalAppParam, com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener):void");
    }
}
