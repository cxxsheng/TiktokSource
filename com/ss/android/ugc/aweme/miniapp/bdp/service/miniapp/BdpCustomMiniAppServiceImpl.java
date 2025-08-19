package com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp;

import X.InterfaceC20643615jT;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpResult;
import com.bytedance.bdp.app.miniapp.bdpservice.IClipManager;
import com.bytedance.bdp.app.miniapp.bdpservice.StartModeConfig;
import com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl;
import com.bytedance.bdp.app.miniapp.lynx.module.RenderBulletModule;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.service.plug.commerce.adcommerce.module.AdCommerceModule;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.bridge_checker.BridgeChecker;
import com.bytedance.ruler.bridge_checker.model.BridgeCallContext;
import com.ss.android.ugc.aweme.GameCenterServiceImpl;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.ParentalPlatformServiceImpl;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.miniapp.bdp.service.share.VideoShareHelper;
import com.ss.android.ugc.aweme.miniapp.hostmethod.AddFriendsMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.AddMicroAppAnchorMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.ChangeRelateStateMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.CheckContactsPermissionMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.FlavorBdpHostMethodManager;
import com.ss.android.ugc.aweme.miniapp.hostmethod.GamePromoteAutoDownloadMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.GamePromoteReserveMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.GetApStorageMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.HideToolbarHomeButtonMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.HtsApiParamMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.ImGetSkinModeMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.ImSendImMessageMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.IsSideBarPageInMainMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.JoinGroupMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.OpenLiveRecordMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.RemoveApStorageMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.RequestContactsPermissionMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.SendGameInvitationMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.SetApStorageMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.ShowOpenAuthHalfMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.ShowVideoListMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.ShowVideoMethod;
import com.ss.android.ugc.aweme.miniapp.hostmethod.open.AuthImMessageMethod;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IConstantDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpLoginOrOutListener;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.services.MiniappLauncherServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.tt.miniapp.MiniAppNew;
import com.tt.miniapp.business.media.cut.AbsClipManager;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.ad.module.AdModule;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.option.share.ShareInfoModel;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpCustomMiniAppServiceImpl extends BdpMiniAppServiceImpl {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(437));
    public final List<IAppbrandDisablePageHandler> b;

    static {
        new Companion(0);
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean showReenterDialog(BdpAppContext bdpAppContext, Activity activity, String appId, Runnable runnable) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(appId, "appId");
        return false;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.BdpCustomMiniAppServiceImpl$getClipManager$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432571 extends AbsClipManager {
        @Override // com.tt.miniapp.business.media.cut.AbsClipManager
        public final boolean isClipAbilityEnable() {
            return true;
        }

        @Override // com.tt.miniapp.business.media.cut.AbsClipManager
        public final AbsClipManager.ClipTask getClipTask() {
            return new AbsClipManager.ClipTask() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.BdpCustomMiniAppServiceImpl$getClipManager$1$getClipTask$1
                @Override // com.tt.miniapp.business.media.cut.AbsClipManager.ClipTask
                public final void cancelClip() {
                    ThreadUtil.runNotOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.BdpCustomMiniAppServiceImpl$getClipManager$1$getClipTask$1$cancelClip$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).cancelCutsame();
                        }
                    });
                }
            };
        }

        @Override // com.tt.miniapp.business.media.cut.AbsClipManager
        public final AbsClipManager.ClipTask silentClip(Activity activity, String templateId, List<String> materialFilePathList, ShareInfoModel shareInfoModel, AbsClipManager.ClipCallback clipCallback, BdpShareCallback shareCallback) throws JSONException {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(templateId, "templateId");
            Intrinsics.checkNotNullParameter(materialFilePathList, "materialFilePathList");
            Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
            Intrinsics.checkNotNullParameter(clipCallback, "clipCallback");
            Intrinsics.checkNotNullParameter(shareCallback, "shareCallback");
            AbsClipManager.ClipTask clipTask = new AbsClipManager.ClipTask() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.BdpCustomMiniAppServiceImpl$getClipManager$1$silentClip$clipTask$1
                @Override // com.tt.miniapp.business.media.cut.AbsClipManager.ClipTask
                public final void cancelClip() {
                    ThreadUtil.runNotOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.BdpCustomMiniAppServiceImpl$getClipManager$1$silentClip$clipTask$1$cancelClip$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).cancelCutsame();
                        }
                    });
                }
            };
            VideoShareHelper.LIZ.LIZIZ(activity, templateId, materialFilePathList, shareInfoModel, clipCallback, shareCallback);
            return clipTask;
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final void adaptHostWindowResume() {
        ThreadUtil.runNotOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.BdpCustomMiniAppServiceImpl.adaptHostWindowResume.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).closeFloatWindow();
            }
        });
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final IClipManager getClipManager() {
        return new C2432571();
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final List<String> getJsbCheckBlockList() {
        return BridgeChecker.getValidateBridgeList(BridgeCallContext.ContainerType.MiniApp);
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final List<String> getJsbCheckWhiteList() {
        return BridgeChecker.getFreeBridgeList(BridgeCallContext.ContainerType.MiniApp);
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final BdpMiniAppService.LoadSoError getLoadSoError() {
        MiniAppSoLoader.INSTANCE.getClass();
        return MiniAppSoLoader.LIZ;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final void pauseFeedPlayerAndCancelPlayTiming() {
        ThreadUtil.runNotOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.BdpCustomMiniAppServiceImpl.pauseFeedPlayerAndCancelPlayTiming.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).pauseFeedPlayerAndCancelPlayTiming();
            }
        });
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final AbsClipManager getClipManager() {
        return new C2432571();
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final List<AppBaseModule> getExpandAppBaseModuleList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AdModule());
        arrayList.add(new AdCommerceModule());
        arrayList.add(new RenderBulletModule());
        return arrayList;
    }

    public BdpCustomMiniAppServiceImpl() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new LiveAdDisablePageHandler());
        arrayList.add(new AdDisablePageHandler());
        arrayList.add(new CommonDisablePageHandler());
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final StartModeConfig getStartModeConfig(SchemaInfo schemaInfo) {
        JSONObject bdpLog;
        JSONObject settingJson;
        if (schemaInfo != null && (bdpLog = schemaInfo.getBdpLog()) != null) {
            String strOptString = bdpLog.optString("entrance_form");
            String strOptString2 = bdpLog.optString("enter_from_merge");
            if (TextUtils.equals(strOptString, "share") && TextUtils.equals(strOptString2, "share_alert") && (settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_share_cold_launch_mode_config")) != null && settingJson.optInt("force_host_process") > 0 && !MiniAppLaunchInfoPool.getAppXProcessMonitor().getBdpIpc().isConnected() && !ProcessManager.isAppXProcessExist()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("outside share cold launch, force host process, appId = ");
                sb.append(schemaInfo.getAppId());
                BdpLogger.i("BdpCustomMiniAppServiceImpl", StringBuilderCache.release(sb));
                StartModeConfig startModeConfig = (StartModeConfig) this.a.getValue();
                startModeConfig.processMode = "host";
                return startModeConfig;
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final void initMiniApp(BdpMiniAppService.InitCompleteListener initCompleteListener) throws IOException {
        super.initMiniApp(initCompleteListener);
        MiniAppInitHelper.LIZ.getClass();
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (!ProcessUtils.isMainProcess(hostApplication) && !ProcessUtils.isMiniAppProcess()) {
            return;
        }
        MiniAppSoLoader miniAppSoLoader = MiniAppSoLoader.INSTANCE;
        Intrinsics.checkNotNull(hostApplication);
        miniAppSoLoader.initSoLoader(hostApplication);
        MiniAppRtcSoInitHelper.INSTANCE.tryInitRtcSo();
        BdpLogger.i("MiniAppInitHelper", "registerHostMethod start");
        BdpHostMethodManager.getInstance().registerHostMethod(new AddFriendsMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new ShowVideoMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new ShowVideoListMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new CheckContactsPermissionMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new RequestContactsPermissionMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new OpenLiveRecordMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new ImSendImMessageMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new ImGetSkinModeMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new ChangeRelateStateMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new ShowOpenAuthHalfMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new SendGameInvitationMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new JoinGroupMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new HtsApiParamMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new AddMicroAppAnchorMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new HideToolbarHomeButtonMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new GamePromoteReserveMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new GamePromoteAutoDownloadMethod());
        FlavorBdpHostMethodManager.INSTANCE.registerHostMethod();
        ParentalPlatformServiceImpl.LIZ().registerMiniAppMethod(hostApplication);
        GameCenterServiceImpl.LIZIZ().registerMiniAppMethod(hostApplication);
        BdpHostMethodManager.getInstance().registerHostMethod(new AuthImMessageMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new GetApStorageMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new SetApStorageMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new RemoveApStorageMethod());
        BdpHostMethodManager.getInstance().registerHostMethod(new IsSideBarPageInMainMethod());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerHostMethod finish, method include : ");
        sb.append(BdpHostMethodManager.getInstance().getHostMethod());
        BdpLogger.i("MiniAppInitHelper", StringBuilderCache.release(sb));
        if (!ProcessUtils.isMainProcess(hostApplication) && hostApplication != null) {
            hostApplication.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppInitHelper$registerActivityLifecycleCallbacks$1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    ThreadUtil.runNotOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppInitHelper$registerActivityLifecycleCallbacks$1$onActivityPaused$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).onCloseMicroApp();
                        }
                    });
                }
            });
        }
        if (ProcessUtils.isMainProcess(hostApplication)) {
            final IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend != null) {
                baseLibDepend.registerLoginOrOutListener(new MpLoginOrOutListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppInitHelper$registerAccountRefreshListener$1$1
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpLoginOrOutListener
                    public final void onAccountResult(boolean z, boolean z2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onAccountResult: success = ");
                        sb2.append(z2);
                        sb2.append(", logoutOrSwitchAccount = ");
                        sb2.append(z);
                        BdpLogger.i("MiniAppInitHelper", StringBuilderCache.release(sb2));
                        if (z2 && z) {
                            try {
                                baseLibDepend.callInBackground(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppInitHelper$registerAccountRefreshListener$1$1.1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MiniAppNew.Companion.finishAll();
                                    }
                                });
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.m.MiniAppInitHelper$registerAccountRefreshListener$1$1", "oacc1res", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("MiniAppInitHelper", e.getStackTrace());
                            }
                        }
                    }
                });
            }
            ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(ComplianceServiceProvider.teenModeService(), new TeenModeStatusListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppInitHelper$registerTeenModeStatusListener$1
                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onReceiveServerStatus(boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onTeenModeStatusChange(boolean z) {
                    if (z) {
                        try {
                            IBaseLibDepend baseLibDepend2 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
                            if (baseLibDepend2 != null) {
                                baseLibDepend2.callInBackground(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppInitHelper$registerTeenModeStatusListener$1$onTeenModeStatusChange$1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MiniAppNew.Companion.finishAll();
                                    }
                                });
                            }
                            MiniAppService.inst().getMonitorDepend().onEventV3("teen_micro_app_kill", new JSONObject());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.m.MiniAppInitHelper$registerTeenModeStatusListener$1", "onTeenModeStatusChange", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("MiniAppInitHelper", e.getStackTrace());
                        }
                    }
                }
            }, false, 2, null);
            LargeFontModeService.LIZ().registerFontModeChangeListener(new InterfaceC20643615jT() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppInitHelper$registerFontModeChangeListener$1
                @Override // X.InterfaceC20643615jT
                public final void LIZ(FontMode lastFontMode, FontMode newFontMode, boolean z) {
                    Intrinsics.checkNotNullParameter(lastFontMode, "lastFontMode");
                    Intrinsics.checkNotNullParameter(newFontMode, "newFontMode");
                    if (lastFontMode.getModeLevel() != newFontMode.getModeLevel() || z) {
                        try {
                            IBaseLibDepend baseLibDepend2 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
                            if (baseLibDepend2 != null) {
                                baseLibDepend2.callInBackground(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.MiniAppInitHelper$registerFontModeChangeListener$1.1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MiniAppNew.Companion.finishAll();
                                    }
                                });
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.m.MiniAppInitHelper$registerFontModeChangeListener$1", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("MiniAppInitHelper", e.getStackTrace());
                        }
                    }
                }
            });
        } else if (ProcessUtils.isMiniAppProcess()) {
            MiniAppService.inst().getBaseLibDepend().initTaskManager();
            MiniAppService.inst().getBaseLibDepend().initALog(hostApplication);
            MiniappLauncherServiceImpl.createMiniappLauncherServicebyMonsterPlugin(false).initFresco(hostApplication);
            IBaseLibDepend baseLibDepend2 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend2 != null) {
                baseLibDepend2.enableStartUpApiWhiteList(false);
                baseLibDepend2.initAlertDialog();
                baseLibDepend2.initJsBridge2();
                String curProcessName = ProcessUtils.getCurProcessName(hostApplication);
                Intrinsics.checkNotNull(curProcessName);
                if (!StringsKt__StringsKt.contains$default((CharSequence) curProcessName, (CharSequence) ":miniapp200", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) curProcessName, (CharSequence) ":miniapp201", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) curProcessName, (CharSequence) ":miniapp202", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) curProcessName, (CharSequence) ":miniapp203", false, 2, (Object) null)) {
                    MiniAppVersionHelper miniAppVersionHelper = MiniAppVersionHelper.INSTANCE;
                    baseLibDepend2.initMiniAppNpth(hostApplication, miniAppVersionHelper.getMiniAppSdkVersion(), miniAppVersionHelper.getBaseEventParam(hostApplication));
                } else {
                    baseLibDepend2.initUCNpth(hostApplication, 110, MiniAppVersionHelper.INSTANCE.getBaseEventParam(hostApplication));
                }
            }
            hostApplication.registerActivityLifecycleCallbacks(ActivityStack.lifecycleCallbacks);
        }
        if (initCompleteListener == null) {
            return;
        }
        initCompleteListener.onComplete();
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean reportAppStartUpInfoForSafeCheck(String str, String str2) {
        if (str != null && str2 != null) {
            BridgeChecker.preMatchByAppId(str, str2, BridgeCallContext.ContainerType.MiniApp);
        }
        return super.reportAppStartUpInfoForSafeCheck(str, str2);
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final File getMiniGameUserDir(Context ctx, String appId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(appId, "appId");
        IConstantDepend constantDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getConstantDepend();
        if (constantDepend != null) {
            return constantDepend.getMiniGameUserDir(ctx, appId);
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final void showLiveWindowView(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(str);
        if (schemaInfo != null && schemaInfo.getJsonObjectCustomField("live_info") != null && ProcessUtil.isMainProcess(activity)) {
            BdpPool.runOnMain(new ALambdaS547S0200000_22(activity, schemaInfo, 186));
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final BdpResult<Boolean> checkJsbInvoke(String str, String str2, String str3) {
        if (str != null && str2 != null && !BridgeChecker.checkBridgeCallable(new BridgeCallContext(str2, BridgeCallContext.ContainerType.MiniApp, null, null, null, str, str3))) {
            BdpResult<Boolean> bdpResultFail = BdpResult.fail(-1, "interrupted by jsb check");
            Intrinsics.checkNotNullExpressionValue(bdpResultFail, "fail(...)");
            return bdpResultFail;
        }
        BdpResult<Boolean> bdpResultCheckJsbInvoke = super.checkJsbInvoke(str, str2, str3);
        Intrinsics.checkNotNullExpressionValue(bdpResultCheckJsbInvoke, "checkJsbInvoke(...)");
        return bdpResultCheckJsbInvoke;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final void dismissLiveWindowView(Activity activity, String str, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(str);
        if (schemaInfo != null && schemaInfo.getJsonObjectCustomField("live_info") != null && ProcessUtil.isMainProcess(activity)) {
            ((ILiveVideoFloatWindowService) ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class)).stopShowFloat();
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl, com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean handleAppDisablePage(BdpAppContext bdpAppContext, Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            IAppbrandDisablePageHandler iAppbrandDisablePageHandler = (IAppbrandDisablePageHandler) it.next();
            if (iAppbrandDisablePageHandler.canHandle(str)) {
                return iAppbrandDisablePageHandler.LIZ(bdpAppContext, context, str);
            }
        }
        return super.handleAppDisablePage(bdpAppContext, context, str);
    }
}
