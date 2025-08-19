package com.tt.miniapp.business.extra.launchapp;

import X.C0JRZ;
import X.C1809170x4S;
import X.C496150JRa;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.LaunchApp;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService;
import com.bytedance.bdp.appbase.service.protocol.external.entity.LaunchAppError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager;
import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapp.util.ToolUtils;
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
    public boolean mDownloadAppSceneValid;
    public boolean mLaunchAppSceneValid;
    public final Lazy mStrategyManager$delegate;
    public final MiniAppContext miniAppContext;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final MiniAppContext getMiniAppContext() {
        return this.miniAppContext;
    }

    private final LaunchAppStrategyManager getMStrategyManager() {
        return (LaunchAppStrategyManager) this.mStrategyManager$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService
    public boolean hasPermission() {
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null) {
            return metaInfo.isCanLaunchApp;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService
    public boolean canLaunchApp() {
        C496150JRa launchAppConfig = getLaunchAppConfig();
        if (launchAppConfig == null || TextUtils.isEmpty(launchAppConfig.LIZ) || TextUtils.isEmpty(launchAppConfig.LIZIZ) || !hasPermission() || !isSceneValid()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService
    public C496150JRa getLaunchAppConfig() {
        AppConfig appConfigCache = ((AbsPkgSource) this.miniAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache == null) {
            return null;
        }
        LaunchApp launchApp = appConfigCache.getLaunchApp();
        return new C496150JRa(launchApp.getAppName(), launchApp.getPackageName(), launchApp.getDownloadUrl());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService
    public void preload() {
        if (getAppContext().getAppInfo().isInnerApp()) {
            Application applicationContext = getAppContext().getApplicationContext();
            String packageName = applicationContext.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
            getExternalAppInfo(applicationContext, packageName);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService
    public boolean canDownloadWhenAppNotInstall() {
        MetaInfo metaInfo;
        String str;
        AppInfo appInfo = this.miniAppContext.getAppInfo();
        Intrinsics.checkNotNullExpressionValue(appInfo, "miniAppContext.appInfo");
        SuffixMetaEntity suffixMetaEntity = ((SuffixMetaServiceInterface) getAppContext().getService(SuffixMetaServiceInterface.class)).get(true);
        Intrinsics.checkNotNullExpressionValue(suffixMetaEntity, "suffixMetaService.get(true)");
        SuffixMetaEntity.LaunchSceneConfig launchSceneConfig = suffixMetaEntity.launchSceneConfig;
        if (launchSceneConfig != null) {
            if (launchSceneConfig.downloadAllowList.contains(appInfo.getScene())) {
                this.mDownloadAppSceneValid = true;
            } else if (!launchSceneConfig.downloadGrayList.contains(appInfo.getScene())) {
                this.mDownloadAppSceneValid = false;
            }
        }
        if (this.mDownloadAppSceneValid && (metaInfo = appInfo.getMetaInfo()) != null && metaInfo.isCanDownloadAppIfNotInstall) {
            C496150JRa launchAppConfig = getLaunchAppConfig();
            if (launchAppConfig != null) {
                str = launchAppConfig.LIZJ;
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

    @Override // com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService
    public boolean isSceneValid() {
        AppInfo appInfo = this.miniAppContext.getAppInfo();
        Intrinsics.checkNotNullExpressionValue(appInfo, "miniAppContext.appInfo");
        SuffixMetaEntity suffixMetaEntity = ((SuffixMetaServiceInterface) getAppContext().getService(SuffixMetaServiceInterface.class)).get(true);
        Intrinsics.checkNotNullExpressionValue(suffixMetaEntity, "suffixMetaService.get(true)");
        SuffixMetaEntity.LaunchSceneConfig launchSceneConfig = suffixMetaEntity.launchSceneConfig;
        if (launchSceneConfig != null) {
            if (launchSceneConfig.allowList.contains(appInfo.getScene())) {
                this.mLaunchAppSceneValid = true;
            } else if (!launchSceneConfig.grayList.contains(appInfo.getScene())) {
                this.mLaunchAppSceneValid = false;
            }
        }
        return this.mLaunchAppSceneValid;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchExternalAppServiceImpl(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.miniAppContext = miniAppContext;
        this.mStrategyManager$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS842S0100000_11(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService
    public String generateLaunchScheme(String appParam) {
        Intrinsics.checkNotNullParameter(appParam, "appParam");
        String appId = this.miniAppContext.getAppInfo().getAppId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(appId);
        sb.append("://bytedance.com/bdp/launchApp?app-parameter-base64=");
        byte[] bytes = appParam.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        sb.append(Base64.encodeToString(bytes, 8));
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService
    public void launchExternalApp(C1809170x4S param, final ExtendOperateListener<LaunchAppError> extendOperateListener) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (getAppContext().getCurrentActivity() == null) {
            if (extendOperateListener != null) {
                extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createInternalError("activity is null"));
                return;
            }
            return;
        }
        getMStrategyManager().launchApp(param, new LaunchAppStrategyManager.ResultCallback() { // from class: com.tt.miniapp.business.extra.launchapp.LaunchExternalAppServiceImpl.launchExternalApp.1

            /* renamed from: com.tt.miniapp.business.extra.launchapp.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings */
            /* loaded from: classes30.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[LaunchAppStrategyManager.ResultType.values().length];
                    try {
                        iArr[LaunchAppStrategyManager.ResultType.LAUNCH_OK.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[LaunchAppStrategyManager.ResultType.USER_CANCEL.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.tt.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[LaunchAppStrategyManager.ResultType.LAUNCH_FAIL.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.tt.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[LaunchAppStrategyManager.ResultType.NATIVE_ERROR.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.tt.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[LaunchAppStrategyManager.ResultType.NEED_UPDATE.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.tt.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[LaunchAppStrategyManager.ResultType.NOT_INSTALL.ordinal()] = 6;
                    } catch (NoSuchFieldError e6) {
                        CatcherTrace.reportThrowable(e6, "c.tt.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[LaunchAppStrategyManager.ResultType.EXCEPTION_OCCURRED.ordinal()] = 7;
                    } catch (NoSuchFieldError e7) {
                        CatcherTrace.reportThrowable(e7, "c.tt.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[LaunchAppStrategyManager.ResultType.DOWNLOAD_OK.ordinal()] = 8;
                    } catch (NoSuchFieldError e8) {
                        CatcherTrace.reportThrowable(e8, "c.tt.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[LaunchAppStrategyManager.ResultType.DOWNLOAD_FAIL.ordinal()] = 9;
                    } catch (NoSuchFieldError e9) {
                        CatcherTrace.reportThrowable(e9, "c.tt.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[LaunchAppStrategyManager.ResultType.SYSTEM_AUTH_DENY.ordinal()] = 10;
                    } catch (NoSuchFieldError e10) {
                        CatcherTrace.reportThrowable(e10, "c.tt.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.tt.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager.ResultCallback
            public void onResult(LaunchAppStrategyManager.ResultType resultType, String str) {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                switch (WhenMappings.$EnumSwitchMapping$0[resultType.ordinal()]) {
                    case 1:
                        ExtendOperateListener<LaunchAppError> extendOperateListener2 = extendOperateListener;
                        if (extendOperateListener2 != null) {
                            extendOperateListener2.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createOK());
                            break;
                        }
                        break;
                    case 2:
                        ExtendOperateListener<LaunchAppError> extendOperateListener3 = extendOperateListener;
                        if (extendOperateListener3 != null) {
                            ExtendOperateResult.Companion companion = ExtendOperateResult.Companion;
                            LaunchAppError launchAppError = LaunchAppError.USER_CANCEL;
                            if (str == null) {
                                str = "";
                            }
                            extendOperateListener3.onCompleted((ExtendOperateResult) companion.createCustomizeFail(launchAppError, str));
                            break;
                        }
                        break;
                    case 3:
                        ExtendOperateListener<LaunchAppError> extendOperateListener4 = extendOperateListener;
                        if (extendOperateListener4 != null) {
                            ExtendOperateResult.Companion companion2 = ExtendOperateResult.Companion;
                            LaunchAppError launchAppError2 = LaunchAppError.LAUNCH_FAILED;
                            if (str == null) {
                                str = "";
                            }
                            extendOperateListener4.onCompleted((ExtendOperateResult) companion2.createCustomizeFail(launchAppError2, str));
                            break;
                        }
                        break;
                    case 4:
                        ExtendOperateListener<LaunchAppError> extendOperateListener5 = extendOperateListener;
                        if (extendOperateListener5 != null) {
                            ExtendOperateResult.Companion companion3 = ExtendOperateResult.Companion;
                            if (str == null) {
                                str = "";
                            }
                            extendOperateListener5.onCompleted((ExtendOperateResult) companion3.createInternalError(str));
                            break;
                        }
                        break;
                    case 5:
                        ExtendOperateListener<LaunchAppError> extendOperateListener6 = extendOperateListener;
                        if (extendOperateListener6 != null) {
                            extendOperateListener6.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(LaunchAppError.NEED_UPDATE));
                            break;
                        }
                        break;
                    case 6:
                        ExtendOperateListener<LaunchAppError> extendOperateListener7 = extendOperateListener;
                        if (extendOperateListener7 != null) {
                            extendOperateListener7.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(LaunchAppError.NO_SUCH_APP));
                            break;
                        }
                        break;
                    case 7:
                        ExtendOperateListener<LaunchAppError> extendOperateListener8 = extendOperateListener;
                        if (extendOperateListener8 != null) {
                            ExtendOperateResult.Companion companion4 = ExtendOperateResult.Companion;
                            if (str == null) {
                                str = "";
                            }
                            extendOperateListener8.onCompleted((ExtendOperateResult) companion4.createNativeException(new Throwable(str)));
                            break;
                        }
                        break;
                }
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService
    public C0JRZ getExternalAppInfo(Context context, String packageName) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        ApplicationInfo specifyApplicationInfo = ToolUtils.getSpecifyApplicationInfo(context, packageName);
        if (specifyApplicationInfo != null) {
            Bundle bundle = specifyApplicationInfo.metaData;
            if (bundle != null) {
                jSONObject = new JSONObject();
                for (String str : bundle.keySet()) {
                    jSONObject.put(str, bundle.get(str));
                }
            } else {
                jSONObject = null;
            }
            return new C0JRZ(true, jSONObject);
        }
        return new C0JRZ(0);
    }
}
