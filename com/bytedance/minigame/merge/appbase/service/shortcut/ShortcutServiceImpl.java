package com.bytedance.minigame.merge.appbase.service.shortcut;

import android.text.TextUtils;
import com.byted.mgl.merge.service.api.shortcut.BdpShortcutService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.event.IEventHostProcessBridge;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.helper.SettingsHelper;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkRequest;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.PangolinEnabledCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutEventRequester;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.minigame.merge.appbase.service.shortcut.experiment.AddShortcutExperiment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService;
import com.tt.miniapp.settings.data.MiniGameSettings;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS233S0300000_10;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class ShortcutServiceImpl extends ShortcutService {
    public final int MICRO_APK_SWITCH_OFF;
    public final int MICRO_APK_SWITCH_ON;
    public final int PANGOLIN_SWITCH_ON;
    public final String TAG;
    public final BdpAppContext context;
    public Boolean enableAd;
    public final Lazy mMicroApkManager$delegate;
    public IEventHostProcessBridge mProcessEventBridge;
    public final Lazy mShortcutManager$delegate;

    public final BdpAppContext getContext() {
        return this.context;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService
    public IEventHostProcessBridge getProcessEventBridge() {
        return this.mProcessEventBridge;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService
    public void doResumeActivity() {
        getMMicroApkManager().onActivityResumed();
    }

    private final MicroApkManager getMMicroApkManager() {
        return (MicroApkManager) this.mMicroApkManager$delegate.getValue();
    }

    public final ShortcutManager getMShortcutManager() {
        return (ShortcutManager) this.mShortcutManager$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        getMShortcutManager().release();
        getMMicroApkManager().release();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService
    public boolean isSupported() {
        String shortcutClassName;
        BdpHostInfo hostInfo = HostAppInfoUtil.getHostInfo();
        if (hostInfo != null) {
            shortcutClassName = hostInfo.getShortcutClassName();
        } else {
            shortcutClassName = null;
        }
        return !TextUtils.isEmpty(shortcutClassName);
    }

    public final void uploadInstallShortcutSuccessEvent() {
        Chain<NetResult<Unit>> chainReportAddShortcutSuccessEvent = new ShortcutEventRequester(getAppContext()).reportAddShortcutSuccessEvent();
        chainReportAddShortcutSuccessEvent.runOnIO();
        chainReportAddShortcutSuccessEvent.start();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService
    public ShortcutEntity getShortcutEntityFromContext() {
        IAppInfo appInfo = getAppContext().getAppInfo();
        ShortcutEntity.Builder builder = new ShortcutEntity.Builder();
        String appId = appInfo.getAppId();
        if (appId == null) {
            appId = "";
        }
        builder.setId(appId);
        builder.setLabel(appInfo.getAppName());
        builder.setIcon(appInfo.getIcon());
        builder.setLaunchClassName(HostAppInfoUtil.getHostInfo().getShortcutClassName());
        builder.setLaunchScheme(getLaunchScheme(appInfo));
        ShortcutEntity shortcutEntityBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(shortcutEntityBuild, "Builder().setId(appInfo.…hScheme(appInfo)).build()");
        return shortcutEntityBuild;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService
    public void setProcessEventBridge(IEventHostProcessBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.mProcessEventBridge = bridge;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService
    public boolean isMiniApkEnabled(String str) {
        if (checkSwitch(str) == this.MICRO_APK_SWITCH_ON) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService
    public void isPangolinEnabled(PangolinEnabledCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Boolean bool = this.enableAd;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            callback.onResult(bool.booleanValue());
        } else {
            this.enableAd = Boolean.FALSE;
            callback.onResult(false);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService
    public void showUpdateDialog(ApkRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (getAppContext().getCurrentActivity() == null) {
            return;
        }
        BdpPool.runOnMain(new ALambdaS535S0200000_10(this, request, 6));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.TAG = "ShortcutServiceImpl";
        this.MICRO_APK_SWITCH_ON = 1;
        this.PANGOLIN_SWITCH_ON = 2;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.mShortcutManager$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS841S0100000_10(this, 103));
        this.mMicroApkManager$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS841S0100000_10(this, 102));
    }

    private final String getLaunchScheme(IAppInfo iAppInfo) throws JSONException {
        String schema;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("launch_from", "desktop");
            jSONObject.put("location", "short_cut");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.sho72", "glausch", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e(this.TAG, e);
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        String appId = iAppInfo.getAppId();
        Intrinsics.checkNotNull(appId);
        builder.appId(appId);
        builder.host(SchemaInfo.Host.MICROGAME);
        builder.bdpLog(jSONObject);
        builder.scene(SettingsHelper.INSTANCE.getHostSettingsScene("desktop"));
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null || (schema = schemaInfoBuild.toSchema()) == null) {
            return "";
        }
        return schema;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int checkSwitch(String str) {
        int iContains;
        int i;
        int iOptInt;
        if (StringsKt__StringsJVMKt.equals$default(this.context.getAppInfo().getAppId(), str, false, 2, null) && !TextUtils.isEmpty(str)) {
            JSONObject settings = MiniGameSettings.INSTANCE.getSettings("bdp_stark_mini_apk");
            Set<String> apiWhiteList = ((SandboxAppService) this.context.getService(SandboxAppService.class)).getApiWhiteList();
            if (apiWhiteList != null) {
                boolean zContains = apiWhiteList.contains("_enableMicroApk");
                iContains = apiWhiteList.contains("_enablePangolin");
                i = zContains;
            } else {
                iContains = 0;
                i = 0;
            }
            if (settings != null) {
                JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_stark_mini_apk");
                if (settingJson == null || (iOptInt = settingJson.optInt("micro_apk_switch", -1)) == -1) {
                    iOptInt = settings.optInt("micro_apk_switch");
                }
                int i2 = iOptInt & i;
                int iOptInt2 = settings.optInt("pangolin_switch") & iContains;
                if (i2 == 1) {
                    if (iOptInt2 == 1) {
                        BdpLogger.i(this.TAG, "switch: PANGOLIN_SWITCH_ON");
                        return this.PANGOLIN_SWITCH_ON;
                    }
                    BdpLogger.i(this.TAG, "switch: MICRO_APK_SWITCH_ON");
                    return this.MICRO_APK_SWITCH_ON;
                }
            }
            BdpLogger.i(this.TAG, "switch: MICRO_APK_SWITCH_OFF");
            return this.MICRO_APK_SWITCH_OFF;
        }
        BdpLogger.i(this.TAG, "switch: MICRO_APK_SWITCH_OFF app id mismatched");
        return this.MICRO_APK_SWITCH_OFF;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService
    public void checkShortcut(final ShortcutRequest request, final ShortcutResultCallback shortcutResultCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        final ApkRequest apkRequest = new ApkRequest(request.getShortcutEntity().getId(), request.getRequestCaller());
        checkMicroApk(apkRequest, new ApkInstallStatusCallback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl.checkShortcut.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback
            public void onResult(int i) {
                boolean z;
                if (i != 9 && i != 11) {
                    final ShortcutServiceImpl shortcutServiceImpl = this;
                    ApkRequest apkRequest2 = apkRequest;
                    final ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                    final ShortcutRequest shortcutRequest = request;
                    shortcutServiceImpl.checkWidget(apkRequest2, new ApkInstallStatusCallback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl$checkShortcut$1$onResult$1
                        @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback
                        public void onResult(int i2) {
                            if (i2 == 9) {
                                ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                                if (shortcutResultCallback3 != null) {
                                    shortcutResultCallback3.onSuccess(new ShortcutResultCallback.ShortcutInfo(true, false));
                                    return;
                                }
                                return;
                            }
                            shortcutServiceImpl.getMShortcutManager().checkStatus(shortcutRequest, shortcutResultCallback2);
                        }
                    });
                    return;
                }
                ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback;
                if (shortcutResultCallback3 == null) {
                    return;
                }
                if (i == 11) {
                    z = true;
                } else {
                    z = false;
                }
                shortcutResultCallback3.onSuccess(new ShortcutResultCallback.ShortcutInfo(true, z));
            }
        });
    }

    public final void installShortcutWithMicroDownload(final ShortcutRequest request, final ShortcutResultCallback shortcutResultCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        onlyAddMicroApk(new ApkRequest(request.getShortcutEntity().getId(), request.getRequestCaller()), new ApkInstallStatusCallback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl.installShortcutWithMicroDownload.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback
            public void onResult(int i) {
                if (i != 5 && i != 9 && i != 11) {
                    BdpLogger.i(this.TAG, "download micro apk failed, add widget or shortcut");
                    request.setTriggerByMicroApk(true);
                    this.addShortcutOld(request, shortcutResultCallback);
                } else {
                    ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                    if (shortcutResultCallback2 == null) {
                        return;
                    }
                    shortcutResultCallback2.onSuccess(null);
                }
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService
    public void onlyAddMicroApk(ApkRequest request, final ApkInstallStatusCallback apkInstallStatusCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        ApkInstallStatusCallback apkInstallStatusCallback2 = new ApkInstallStatusCallback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl$onlyAddMicroApk$interceptCallback$1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback
            public void onResult(int i) {
                if (i == 5 || i == 9 || i == 11) {
                    this.this$0.uploadInstallShortcutSuccessEvent();
                }
                ApkInstallStatusCallback apkInstallStatusCallback3 = apkInstallStatusCallback;
                if (apkInstallStatusCallback3 != null) {
                    apkInstallStatusCallback3.onResult(i);
                }
            }
        };
        if (!isSupported()) {
            apkInstallStatusCallback2.onResult(8);
        } else {
            getMMicroApkManager().install(request, apkInstallStatusCallback2);
        }
    }

    public final void checkWidget(ApkRequest apkRequest, ApkInstallStatusCallback apkInstallStatusCallback) {
        BdpShortcutService bdpShortcutService = (BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class);
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        if (bdpShortcutService.isWidgetInstalled(appId)) {
            if (apkInstallStatusCallback != null) {
                apkInstallStatusCallback.onResult(9);
            }
        } else {
            if (apkInstallStatusCallback == null) {
                return;
            }
            apkInstallStatusCallback.onResult(10);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService
    public void installShortcut(final ShortcutRequest request, final ShortcutResultCallback shortcutResultCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (checkSwitch(request.getShortcutEntity().getId()) != this.MICRO_APK_SWITCH_OFF) {
            MicroDownloadConfirmService microDownloadConfirmService = (MicroDownloadConfirmService) getAppContext().getService(MicroDownloadConfirmService.class);
            if (AddShortcutExperiment.INSTANCE.isExp()) {
                onlyAddShortcut(request, shortcutResultCallback);
                return;
            } else {
                microDownloadConfirmService.checkMicroDownload("iknown", new MicroDownloadConfirmListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl.installShortcut.1
                    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.MicroDownloadConfirmListener
                    public void exit() {
                    }

                    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.MicroDownloadConfirmListener
                    public void cancel() {
                        ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                        if (shortcutResultCallback2 != null) {
                            shortcutResultCallback2.onCancel();
                        }
                    }

                    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.MicroDownloadConfirmListener
                    public void sure() {
                        ShortcutServiceImpl.this.installShortcutWithMicroDownload(request, shortcutResultCallback);
                    }
                });
                return;
            }
        }
        onlyAddShortcut(request, shortcutResultCallback);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService
    public void onlyAddShortcut(ShortcutRequest request, final ShortcutResultCallback shortcutResultCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        ShortcutResultCallback shortcutResultCallback2 = new ShortcutResultCallback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl$onlyAddShortcut$interceptCallback$1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public void onCancel() {
                ShortcutResultCallback.DefaultImpls.onCancel(this);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public void onFail(ShortcutResultCallback.ShortcutError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback;
                if (shortcutResultCallback3 != null) {
                    shortcutResultCallback3.onFail(error);
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                this.this$0.uploadInstallShortcutSuccessEvent();
                ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback;
                if (shortcutResultCallback3 != null) {
                    shortcutResultCallback3.onSuccess(shortcutInfo);
                }
            }
        };
        if (!((BdpMiniGameDependService) BdpManager.getInst().getService(BdpMiniGameDependService.class)).getForceAddShortcut() && AddShortcutExperiment.INSTANCE.isExp()) {
            addShortcutNew(request, shortcutResultCallback2);
        } else {
            addShortcutOld(request, shortcutResultCallback2);
        }
    }

    private final void addShortcutNew(ShortcutRequest shortcutRequest, ShortcutResultCallback shortcutResultCallback) {
        BdpShortcutService bdpShortcutService = (BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class);
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        if (bdpShortcutService.isWidgetInstalled(appId)) {
            if (shortcutResultCallback != null) {
                shortcutResultCallback.onSuccess(null);
            }
            if (DebugUtil.isLocalTest()) {
                ToastUtils.INSTANCE.showToast(this.context.getApplicationContext(), "local:widget已安装！", 0);
                return;
            }
            return;
        }
        BdpShortcutService bdpShortcutService2 = (BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class);
        String enterFrom = shortcutRequest.getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "request.enterFrom");
        bdpShortcutService2.checkCanShowDesktopGuide("micro_game", enterFrom, new ALambdaS233S0300000_10(this, shortcutRequest, shortcutResultCallback, 0));
    }

    public final void addShortcutOld(ShortcutRequest shortcutRequest, ShortcutResultCallback shortcutResultCallback) {
        if (!isSupported()) {
            if (shortcutResultCallback != null) {
                shortcutResultCallback.onFail(ShortcutResultCallback.ShortcutError.FEATURE_UNSUPPORTED);
                return;
            }
            return;
        }
        if (DebugUtil.isLocalTest()) {
            ToastUtils.INSTANCE.showToast(this.context.getApplicationContext(), "local:添加桌面快捷方式...", 0);
        }
        if (getMMicroApkManager().isApkInstalled(new ApkRequest(shortcutRequest.getShortcutEntity().getId(), shortcutRequest.getRequestCaller()))) {
            if (shortcutResultCallback != null) {
                shortcutResultCallback.onSuccess(null);
                return;
            }
            return;
        }
        getMShortcutManager().install(shortcutRequest, shortcutResultCallback);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService
    public void checkMicroApk(ApkRequest request, ApkInstallStatusCallback apkInstallStatusCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (isSupported()) {
            if (checkSwitch(request.getAppId()) != this.MICRO_APK_SWITCH_OFF) {
                if (!getMMicroApkManager().isApkInstalled(request)) {
                    if (apkInstallStatusCallback != null) {
                        apkInstallStatusCallback.onResult(10);
                        return;
                    }
                    return;
                }
                getMMicroApkManager().getApkAndRequestInfo(request, apkInstallStatusCallback);
                return;
            }
            if (getMMicroApkManager().isApkInstalled(request)) {
                if (apkInstallStatusCallback != null) {
                    apkInstallStatusCallback.onResult(9);
                    return;
                }
                return;
            } else {
                if (apkInstallStatusCallback != null) {
                    apkInstallStatusCallback.onResult(1);
                    return;
                }
                return;
            }
        }
        if (apkInstallStatusCallback != null) {
            apkInstallStatusCallback.onResult(8);
        }
    }
}
