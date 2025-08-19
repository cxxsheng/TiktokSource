package com.ss.android.ugc.aweme.minigame_impl.merge;

import X.C01EH;
import X.C01Z7;
import X.C0G0B;
import X.C1745370vPY;
import X.C1765930vwi;
import X.C2236801CZv;
import Y.AConsumerS135S0100000_48;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.aweme.FollowDesignateAwemeUserCallback;
import com.byted.mgl.merge.service.api.aweme.OnInvitePanelCallback;
import com.byted.mgl.merge.service.api.aweme.OnProfileCardOpenCallback;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthModel;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthPopupConfig;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionModel;
import com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpplatform.helper.BdpLogHelper;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.MiniAppImplFlavorServiceDefault;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.IServiceInstanceCreator;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp.entrance.PluginServiceWrapper;
import com.ss.android.ugc.aweme.miniapp_api.listener.ShareInfoCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.game.GetSocialGameListCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.game.SocialGameSourceType;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameUtils;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.AwemeOpenSchemaResult;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameMobClickCombinerIpcService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameTTDownloaderIpcService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMiniGameServiceInstanceCreator;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MergeMiniGameMobClickCombinerIpcServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MergeMiniGameTTDownloaderIpcServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.IMiniGameViewService;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameServiceDefaultImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.MiniGameViewServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.permission.MglServerPermissionApi;
import com.ss.android.ugc.aweme.minigame_impl.merge.permission.MglServerPermissionResp;
import com.ss.android.ugc.aweme.minigame_impl.merge.permission.QueryServerPermissionsInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.permission.SaveServerPermissionsInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.permission.view.ServerPermissionAuthDialog;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS465S0000000_51;
import kotlin.jvm.internal.ALambdaS144S1000000_51;
import kotlin.jvm.internal.ALambdaS243S1100000_51;
import kotlin.jvm.internal.ALambdaS45S1101000_51;
import kotlin.jvm.internal.ALambdaS78S0001000_51;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class MiniGameServiceDefaultImpl extends PluginServiceWrapper<IMergeMiniGameService> implements IMergeMiniGameService {
    public static volatile MiniGameServiceDefaultImpl LIZLLL;
    public IMergeMiniGameService LIZIZ;
    public boolean LIZJ = true;

    public static MiniGameServiceDefaultImpl LJI() {
        if (LIZLLL == null) {
            synchronized (MiniGameServiceDefaultImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new MiniGameServiceDefaultImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.entrance.PluginServiceWrapper
    public final Class<? extends IServiceInstanceCreator<IMergeMiniGameService>> LIZIZ() {
        return IMiniGameServiceInstanceCreator.class;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.entrance.PluginServiceWrapper
    public final BizType LJ() {
        return BizType.MINI_GAME;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final Class<?> getMiniAppProxyActivityClass() {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            return iMergeMiniGameServiceLJII.getMiniAppProxyActivityClass();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final boolean initMiniGame() {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            return iMergeMiniGameServiceLJII.initMiniGame();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void reportMicroGameLocalCache() {
        PluginServiceWrapper.LIZ(this, false, AFLambdaS465S0000000_51.get$arr$(5));
    }

    public MiniGameServiceDefaultImpl() {
        if (ProcessUtil.isMainProcess(ApplicationHolder.getApplication()) || !MiniGameNewServiceImplSwitch.LIZ()) {
            LJII(this);
        }
    }

    public static IMergeMiniGameService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMergeMiniGameService.class, false);
        if (serviceFromMap != null) {
            return (IMergeMiniGameService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final List<Behavior> getLynxBehaviors() {
        IMiniGameViewService iMiniGameViewServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniGameViewService.class, false);
        if (serviceFromMap != null) {
            iMiniGameViewServiceLIZ = (IMiniGameViewService) serviceFromMap;
        } else {
            iMiniGameViewServiceLIZ = MiniGameViewServiceImpl.LIZ();
        }
        return iMiniGameViewServiceLIZ.getLynxBehaviors();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final IMergeMiniGameMobClickCombinerIpcService getMobClickCombinerIpcService() {
        IMergeMiniGameMobClickCombinerIpcService mobClickCombinerIpcService;
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII == null || (mobClickCombinerIpcService = iMergeMiniGameServiceLJII.getMobClickCombinerIpcService()) == null) {
            return new MergeMiniGameMobClickCombinerIpcServiceProxy();
        }
        return mobClickCombinerIpcService;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final IMergeMiniGameTTDownloaderIpcService getTTDownloaderIpcService() {
        IMergeMiniGameTTDownloaderIpcService tTDownloaderIpcService;
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII == null || (tTDownloaderIpcService = iMergeMiniGameServiceLJII.getTTDownloaderIpcService()) == null) {
            return new MergeMiniGameTTDownloaderIpcServiceProxy();
        }
        return tTDownloaderIpcService;
    }

    public static void LJIIIIZZ() {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.MINI_GAME;
        miniAppPluginSelector.getClass();
        iPluginServiceCreateIPluginServicebyMonsterPlugin.preload(MiniAppPluginSelector.LIZ(bizType).LIZJ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("minigame merged plugin is loaded: ");
        sb.append(MiniAppPluginSelector.LIZ(bizType).isReady());
        BdpLogHelper.LIZ("MergeGameServiceWrapper", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void initOnMiniProcessStart() {
        if (C01Z7.LIZ()) {
            return;
        }
        if (!MiniGameNewServiceImplSwitch.LIZ()) {
            initMiniApp("child_process_create");
            return;
        }
        synchronized (this) {
            IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
            MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
            BizType bizType = BizType.MINI_GAME;
            miniAppPluginSelector.getClass();
            if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(MiniAppPluginSelector.LIZ(bizType).LIZJ())) {
                return;
            }
            if (this.LIZIZ == null) {
                try {
                    if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && C01EH.LIZ == 1) {
                        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: X.1HJo
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.getClass();
                                MiniGameServiceDefaultImpl.LJIIIIZZ();
                            }
                        });
                    } else {
                        LJIIIIZZ();
                    }
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.minigame.merge.MiniGameService").getMethod("inst", new Class[0]), null, new Object[0]);
                    Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService");
                    this.LIZIZ = (IMergeMiniGameService) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                    Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.min69", "gsersy", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("MergeGameServiceWrapper", "create MiniGameService instance catch error", th);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final BdpStartUpParam buildStartUpParam(String str) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            return iMergeMiniGameServiceLJII.buildStartUpParam(str);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final boolean checkMiniAppEnable(Context context) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            return iMergeMiniGameServiceLJII.checkMiniAppEnable(context);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final String getJsSdkVersion(Application application) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            return iMergeMiniGameServiceLJII.getJsSdkVersion(application);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void notifyFollowAwemeState(int i) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            iMergeMiniGameServiceLJII.notifyFollowAwemeState(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void tryMoveMiniAppActivityToFront(String str) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            iMergeMiniGameServiceLJII.tryMoveMiniAppActivityToFront(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void initMiniApp(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (!MiniGameNewServiceImplSwitch.LIZ()) {
            IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
            if (iMergeMiniGameServiceLJII != null) {
                iMergeMiniGameServiceLJII.initMiniApp(from);
                return;
            }
            return;
        }
        PluginServiceWrapper.LIZ(this, false, new ALambdaS144S1000000_51(from, 0));
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void preloadAppProcess(int i) {
        if (!MiniGameNewServiceImplSwitch.LIZ()) {
            IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
            if (iMergeMiniGameServiceLJII != null) {
                iMergeMiniGameServiceLJII.preloadAppProcess(i);
                return;
            }
            return;
        }
        PluginServiceWrapper.LIZ(this, false, new ALambdaS78S0001000_51(i, 0));
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void applicationOnCreate(Context context) throws InterruptedException, IOException {
        if (context == null) {
            BdpLogger.w("MergeGameServiceWrapper", "application on create: null context");
            return;
        }
        String curProcessName = ProcessUtil.getCurProcessName(context);
        if (!ProcessUtil.isMiniGameProcess(context, curProcessName) || C01Z7.LIZ()) {
            return;
        }
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.MINI_GAME;
        miniAppPluginSelector.getClass();
        if (!MiniAppPluginSelector.LIZ(bizType).isReady()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current process:");
            sb.append(curProcessName);
            sb.append(" plugin is not ready yet, kill!");
            BdpLogger.e("MergeGameServiceWrapper", StringBuilderCache.release(sb));
            ProcessUtil.killCurrentProcessActivityStack(context, curProcessName);
            ProcessUtil.killCurrentProcess(context);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void preloadMiniApp(String str) {
        if (!MiniGameNewServiceImplSwitch.LIZ()) {
            IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
            if (iMergeMiniGameServiceLJII != null) {
                iMergeMiniGameServiceLJII.preloadMiniApp(str);
                return;
            }
            IMiniGameBaseLibDepend baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend == null) {
                return;
            }
            baseLibDepend.preloadMiniApp(str);
            return;
        }
        PluginServiceWrapper.LIZ(this, false, new ALambdaS144S1000000_51(str, 1));
    }

    public static IMergeMiniGameService LJII(final MiniGameServiceDefaultImpl miniGameServiceDefaultImpl) {
        miniGameServiceDefaultImpl.getClass();
        if (!MiniGameNewServiceImplSwitch.LIZ()) {
            synchronized (miniGameServiceDefaultImpl) {
                IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
                BizType bizType = BizType.MINI_GAME;
                miniAppPluginSelector.getClass();
                if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(MiniAppPluginSelector.LIZ(bizType).LIZJ())) {
                    miniGameServiceDefaultImpl.LIZJ = MiniAppImplFlavorServiceDefault.LIZIZ().LIZ(miniGameServiceDefaultImpl.LIZJ);
                    return null;
                }
                if (miniGameServiceDefaultImpl.LIZIZ == null) {
                    try {
                        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && C01EH.LIZ == 1) {
                            ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: X.1HJn
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.getClass();
                                    MiniGameServiceDefaultImpl.LJIIIIZZ();
                                }
                            });
                        } else {
                            LJIIIIZZ();
                        }
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.minigame.merge.MiniGameService").getMethod("inst", new Class[0]), null, new Object[0]);
                        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService");
                        miniGameServiceDefaultImpl.LIZIZ = (IMergeMiniGameService) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        BdpManager inst = BdpManager.getInst();
                        miniAppPluginSelector.getClass();
                        inst.addPluginBdpRuntimeProvider(MiniAppPluginSelector.LIZ(bizType).LIZJ());
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.min69", "grea1migaser", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                return miniGameServiceDefaultImpl.LIZIZ;
            }
        }
        return miniGameServiceDefaultImpl.LIZJ(false);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void getShareInfo(String str, ShareInfoCallback shareInfoCallback) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            iMergeMiniGameServiceLJII.getShareInfo(str, shareInfoCallback);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final boolean handleTmaTest(Context context, Uri uri) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            return iMergeMiniGameServiceLJII.handleTmaTest(context, uri);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void initWebViewSuffix(ContextWrapper contextWrapper, String str) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            iMergeMiniGameServiceLJII.initWebViewSuffix(contextWrapper, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final boolean isMinAppAvailable(Context context, String str) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            return iMergeMiniGameServiceLJII.isMinAppAvailable(context, str);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void remoteMobV3(String str, JSONObject jSONObject) {
        PluginServiceWrapper.LIZ(this, false, new ALambdaS243S1100000_51(str, jSONObject, 10));
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final File getMiniGameUserDir(Context ctx, String appId) {
        File miniGameUserDir;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(appId, "appId");
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII == null || (miniGameUserDir = iMergeMiniGameServiceLJII.getMiniGameUserDir(ctx, appId)) == null) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ctx);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mgl/sandbox/user/");
            sb.append(appId);
            return new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb));
        }
        return miniGameUserDir;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void preloadMiniApp(final String str, final int i) {
        if (!MiniGameNewServiceImplSwitch.LIZ()) {
            IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
            if (iMergeMiniGameServiceLJII != null) {
                iMergeMiniGameServiceLJII.preloadMiniApp(str, i);
                return;
            }
            IMiniGameBaseLibDepend baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend == null) {
                return;
            }
            baseLibDepend.preloadMiniApp(str, i);
            return;
        }
        PluginServiceWrapper.LIZ(this, false, new Function2<IMergeMiniGameService, String, Unit>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameServiceDefaultImpl.preloadMiniApp.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(IMergeMiniGameService iMergeMiniGameService, String str2) {
                IMergeMiniGameService service = iMergeMiniGameService;
                Intrinsics.checkNotNullParameter(service, "service");
                Intrinsics.checkNotNullParameter(str2, "<unused var>");
                service.preloadMiniApp(str, i);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final boolean openMiniApp(Context context, String str, ExtraParams extraParams) {
        return openMiniApp(context, str, extraParams, (BdpAppStatusListener) null);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void followDesignateAwemeUser(Activity activity, String str, FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            iMergeMiniGameServiceLJII.followDesignateAwemeUser(activity, str, followDesignateAwemeUserCallback);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void getGameList(SocialGameSourceType socialGameSourceType, GetSocialGameListCallback getSocialGameListCallback, Map<String, Object> map) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            iMergeMiniGameServiceLJII.getGameList(socialGameSourceType, getSocialGameListCallback, map);
        } else {
            if (getSocialGameListCallback == null) {
                return;
            }
            getSocialGameListCallback.onResult(new ArrayList(), 1, "default");
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void onRequestPermissionsResult(Activity activity, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            iMergeMiniGameServiceLJII.onRequestPermissionsResult(activity, permissions, grantResults);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void reuqestAwemeGroupPermission(Activity activity, String str, BdpAwemeService.AuthResultCallBack authResultCallBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(authResultCallBack, "authResultCallBack");
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            iMergeMiniGameServiceLJII.reuqestAwemeGroupPermission(activity, str, authResultCallBack);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final boolean openMiniApp(Context context, MicroAppInfo microAppInfo, ExtraParams extraParams) {
        if (microAppInfo != null && !TextUtils.isEmpty(microAppInfo.getSchema())) {
            return openMiniApp(context, MiniGameUtils.buildSchema(microAppInfo), extraParams, (BdpAppStatusListener) null);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void preloadMiniApp(String str, int i, Map<String, String> map) {
        if (!MiniGameNewServiceImplSwitch.LIZ()) {
            IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
            if (iMergeMiniGameServiceLJII != null) {
                iMergeMiniGameServiceLJII.preloadMiniApp(str, i, map);
                return;
            }
            IMiniGameBaseLibDepend baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend == null) {
                return;
            }
            baseLibDepend.preloadMiniApp(str, i, map);
            return;
        }
        PluginServiceWrapper.LIZ(this, false, new ALambdaS45S1101000_51(str, i, map, 1));
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void openProfileCard(Activity activity, String str, String str2, OnProfileCardOpenCallback onProfileCardOpenCallback) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            iMergeMiniGameServiceLJII.openProfileCard(activity, str, str2, onProfileCardOpenCallback);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void showInvitePanel(Activity activity, HashMap<String, String> map, HashMap<String, String> map2, OnInvitePanelCallback onInvitePanelCallback) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            iMergeMiniGameServiceLJII.showInvitePanel(activity, map, map2, onInvitePanelCallback);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final boolean openMiniApp(Context context, String str, final AwemeOpenSchemaResult awemeOpenSchemaResult, ExtraParams extraParams) {
        if (awemeOpenSchemaResult != null) {
            return openMiniApp(context, str, extraParams, new AbsBdpAppStatusListener() { // from class: X.1HJi
                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final void onLaunchFinish(int i, String msg, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.onLaunchFinish(i, msg, bundle);
                    if (i == 0) {
                        awemeOpenSchemaResult.onSuccess();
                    } else {
                        awemeOpenSchemaResult.onFail(i, msg);
                    }
                }
            });
        }
        return openMiniApp(context, str, extraParams, (BdpAppStatusListener) null);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void requestServerPermissions(Collection<String> collection, String str, String str2, Function1<? super MglServerPermissionModel, Unit> function1) {
        MglServerPermissionApi.LIZ.getClass();
        C0G0B.LIZ(C2236801CZv.LIZ().queryMglServerPermissions(new QueryServerPermissionsInfo(str, collection, str2))).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 263), 51), new AConsumerS135S0100000_48((Function1) new ALambdaS919S0100000_35(function1, (Function1<? super C1765930vwi, Unit>) 145), 51));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e8  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v5, types: [long] */
    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean openMiniApp(android.content.Context r20, java.lang.String r21, com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams r22, final com.bytedance.bdp.bdpbase.core.BdpAppStatusListener r23) throws org.json.JSONException, java.lang.NumberFormatException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 1007
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameServiceDefaultImpl.openMiniApp(android.content.Context, java.lang.String, com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener):boolean");
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void logExcitingVideoAd(Context context, String str, long j, String str2, JSONObject jSONObject) {
        IMergeMiniGameService iMergeMiniGameServiceLJII = LJII(this);
        if (iMergeMiniGameServiceLJII != null) {
            iMergeMiniGameServiceLJII.logExcitingVideoAd(context, str, j, str2, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void requestSubscribeServerPermissions(Collection<MglServerPermissionAuthModel> collection, String str, String str2, String str3, final Function1<? super Boolean, Unit> function1) {
        if (collection != null) {
            MglServerPermissionApi.LIZ.getClass();
            C0G0B.LIZ(C2236801CZv.LIZ().saveMglServerPermissions(new SaveServerPermissionsInfo(str, collection, str2, str3))).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 264), 51), new AConsumerS135S0100000_48((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameServiceDefaultImpl$requestSubscribeServerPermissions$ds$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                    return Unit.INSTANCE;
                }
            }, 51));
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void showAuthorizeDialog(Activity activity, MglServerPermissionAuthPopupConfig mglServerPermissionAuthPopupConfig, String str, String str2, Map<String, Object> map, boolean z, OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener) {
        FragmentActivity fragmentActivity;
        if (mglServerPermissionAuthPopupConfig == null) {
            if (onMiniGameAuthorizeEventListener != null) {
                onMiniGameAuthorizeEventListener.onAuthorizeFail(1, "invalid dialog config");
                return;
            }
            return;
        }
        ServerPermissionAuthDialog serverPermissionAuthDialog = new ServerPermissionAuthDialog(mglServerPermissionAuthPopupConfig, str, str2, map, Boolean.valueOf(z), onMiniGameAuthorizeEventListener);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            serverPermissionAuthDialog.show(fragmentActivity.getSupportFragmentManager(), (String) null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current activity is ");
        sb.append(activity);
        BdpLogger.d("MergeGameServiceWrapper", StringBuilderCache.release(sb));
        if (onMiniGameAuthorizeEventListener == null) {
            return;
        }
        onMiniGameAuthorizeEventListener.onAuthorizeFail(2, "invalid activity");
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public final void showAuthorizeDialog(final Activity activity, Collection<String> collection, final String str, final String str2, final Map<String, Object> map, final boolean z, final OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener) {
        if (collection != null && !collection.isEmpty()) {
            MglServerPermissionApi.LIZ.getClass();
            C0G0B.LIZ(C2236801CZv.LIZ().queryMglServerPermissions(new QueryServerPermissionsInfo(str, collection, str2))).subscribe(new AConsumerS135S0100000_48((Function1) new Function1<MglServerPermissionResp<MglServerPermissionModel>, Unit>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameServiceDefaultImpl$showAuthorizeDialog$ds$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.minigame_impl.merge.permission.MglServerPermissionResp<com.byted.mgl.merge.service.api.permission.MglServerPermissionModel> r9) {
                    /*
                        r8 = this;
                        com.ss.android.ugc.aweme.minigame_impl.merge.permission.MglServerPermissionResp r9 = (com.ss.android.ugc.aweme.minigame_impl.merge.permission.MglServerPermissionResp) r9
                        int r1 = r9.getErrNo()
                        r0 = 4037013(0x3d9995, float:5.65706E-39)
                        r5 = 1
                        if (r1 != r0) goto L18
                        com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener r1 = r2
                        if (r1 == 0) goto L15
                        java.lang.String r0 = "invalid scopes"
                        r1.onAuthorizeFail(r5, r0)
                    L15:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L18:
                        int r0 = r9.getErrNo()
                        if (r0 == 0) goto L2b
                        com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener r2 = r2
                        if (r2 == 0) goto L15
                        r1 = 3
                        java.lang.String r0 = r9.getErrMsg()
                        r2.onAuthorizeFail(r1, r0)
                        goto L15
                    L2b:
                        java.lang.Object r1 = r9.getData()
                        com.byted.mgl.merge.service.api.permission.MglServerPermissionModel r1 = (com.byted.mgl.merge.service.api.permission.MglServerPermissionModel) r1
                        if (r1 != 0) goto L3e
                        com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener r2 = r2
                        if (r2 == 0) goto L15
                        r1 = 4
                        java.lang.String r0 = "query server data is null"
                        r2.onAuthorizeFail(r1, r0)
                        goto L15
                    L3e:
                        com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthPopupConfig r2 = r1.getPopupConfig()
                        boolean r0 = r1.getAuthPopup()
                        if (r0 == 0) goto L5c
                        if (r2 == 0) goto L5c
                        com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameServiceDefaultImpl r0 = r3
                        android.app.Activity r1 = r4
                        java.lang.String r3 = r5
                        java.lang.String r4 = r6
                        java.util.Map<java.lang.String, java.lang.Object> r5 = r7
                        boolean r6 = r8
                        com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener r7 = r2
                        r0.showAuthorizeDialog(r1, r2, r3, r4, r5, r6, r7)
                        goto L15
                    L5c:
                        java.util.List r0 = r1.getAuthRecords()
                        r4 = 0
                        if (r0 == 0) goto Lbd
                        java.util.ArrayList r3 = new java.util.ArrayList
                        r3.<init>()
                        java.util.Iterator r2 = r0.iterator()
                    L6c:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto L83
                        java.lang.Object r1 = r2.next()
                        r0 = r1
                        com.byted.mgl.merge.service.api.permission.MglServerPermission r0 = (com.byted.mgl.merge.service.api.permission.MglServerPermission) r0
                        java.lang.String r0 = r0.getScope()
                        if (r0 == 0) goto L6c
                        r3.add(r1)
                        goto L6c
                    L83:
                        java.util.ArrayList r6 = new java.util.ArrayList
                        r0 = 10
                        int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r0)
                        r6.<init>(r0)
                        java.util.Iterator r3 = r3.iterator()
                        r2 = 0
                    L93:
                        boolean r0 = r3.hasNext()
                        if (r0 == 0) goto Lc3
                        java.lang.Object r1 = r3.next()
                        com.byted.mgl.merge.service.api.permission.MglServerPermission r1 = (com.byted.mgl.merge.service.api.permission.MglServerPermission) r1
                        int r0 = r1.getAuthStatus()
                        if (r0 != r5) goto Lbb
                        r0 = 1
                        r2 = 1
                    La7:
                        java.lang.String r1 = r1.getScope()
                        if (r1 != 0) goto Laf
                        java.lang.String r1 = ""
                    Laf:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        r6.add(r0)
                        goto L93
                    Lbb:
                        r0 = 0
                        goto La7
                    Lbd:
                        r2 = 0
                    Lbe:
                        java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
                        goto Lc9
                    Lc3:
                        java.util.Map r1 = kotlin.collections.MapsKt.toMap(r6)
                        if (r1 == 0) goto Lbe
                    Lc9:
                        if (r2 == 0) goto Ld4
                        com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener r0 = r2
                        if (r0 == 0) goto L15
                        r0.onAuthorizeSuccess(r4, r1)
                        goto L15
                    Ld4:
                        com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener r2 = r2
                        if (r2 == 0) goto L15
                        r1 = 5
                        java.lang.String r0 = "user auth deny"
                        r2.onAuthorizeFail(r1, r0)
                        goto L15
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameServiceDefaultImpl$showAuthorizeDialog$ds$1.invoke(java.lang.Object):java.lang.Object");
                }
            }, 51), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(onMiniGameAuthorizeEventListener, 265), 51));
        } else {
            if (onMiniGameAuthorizeEventListener == null) {
                return;
            }
            onMiniGameAuthorizeEventListener.onAuthorizeFail(1, "invalid scopes");
        }
    }
}
