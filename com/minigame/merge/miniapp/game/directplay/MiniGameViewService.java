package com.minigame.merge.miniapp.game.directplay;

import X.ActivityC489520J1n;
import X.C484670Iso;
import X.C484710Iss;
import X.InterfaceC489530J1o;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.core.container.IBdpAppView;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.minigame.merge.miniapp.ad.GameAdManagerService;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.keyboarddetect.KeyBoardHeightService;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameViewService extends ContextService<C484670Iso> {
    public static final C484710Iss Companion = new Object() { // from class: X.0Iss
    };
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public boolean d;
    public boolean e;

    public final boolean getHasBoundActivity() {
        return this.d;
    }

    public final boolean isCurrentXScreen() {
        return this.e;
    }

    public final class BdpAppViewImpl implements IBdpAppView {
        public final MiniGameActivityProxyHelper a;

        @Override // com.bytedance.bdp.bdpbase.core.container.IBdpAppView
        public final boolean onBackPress() {
            return true;
        }

        @Override // com.bytedance.bdp.bdpbase.core.container.IBdpAppView
        public final void onPause() {
            BdpPool.runOnMainQuickly(new ALambdaS842S0100000_11(this, 404));
        }

        @Override // com.bytedance.bdp.bdpbase.core.container.IBdpAppView
        public final void onResume() {
            BdpPool.runOnMainQuickly(new ALambdaS842S0100000_11(this, 405));
        }

        public BdpAppViewImpl(MiniGameViewService miniGameViewService) {
            if (miniGameViewService.getMiniGameActivityProxy() instanceof InterfaceC489530J1o) {
                MiniGameActivityProxyHelper miniGameActivityProxy = miniGameViewService.getMiniGameActivityProxy();
                Intrinsics.checkNotNull(miniGameActivityProxy, "null cannot be cast to non-null type com.minigame.merge.miniapphost.IActivityProxy");
                this.a = miniGameActivityProxy;
            }
        }
    }

    public final MiniGameActivityProxyHelper getMiniGameActivityProxy() {
        return (MiniGameActivityProxyHelper) this.c.getValue();
    }

    public final MiniGameView getMiniGameView() {
        return (MiniGameView) this.a.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        getAppContext().getLog().i("MiniGameViewService", "#onDestroy");
        getMiniGameActivityProxy().contextDestroy();
        ((BdpTitleBarService) getAppContext().getService(BdpTitleBarService.class)).setAbsGameTitleBar(null);
        MiniGameActivityProxyHelper miniGameActivityProxy = getMiniGameActivityProxy();
        if ((miniGameActivityProxy instanceof InterfaceC489530J1o) && miniGameActivityProxy != null) {
            miniGameActivityProxy.onDestroy();
        }
        unBindActivity();
        UIUtils.removeParentView(getMiniGameView());
    }

    public final void unBindActivity() {
        ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).setCurrentActivity(null);
        ((KeyBoardHeightService) getAppContext().getService(KeyBoardHeightService.class)).unBind();
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).onDestroyActivity();
        getMiniGameActivityProxy().bindCurActivity(null);
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).destroyLiveWindowView();
        String appId = getAppContext().e.getAppId();
        if (appId == null) {
            appId = "";
        }
        LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(appId);
        if (launchInfoLJIIIIZZ != null) {
            launchInfoLJIIIIZZ.bindActivity(null);
        }
    }

    public final void setCurrentXScreen(boolean z) {
        this.e = z;
    }

    public final boolean dispatchBdpContextDestroy(boolean z) {
        this.e = false;
        if (getAppContext().getCurrentActivity() == null || !z) {
            return false;
        }
        return true;
    }

    public final boolean useActivityProxyHelper(boolean z) {
        if (!z && !((BdpMiniGameDependService) BdpManager.getInst().getService(BdpMiniGameDependService.class)).useIntegrateActivityProxy()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameViewService(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 408));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 406));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 407));
    }

    public final void bindActivity(FragmentActivity activity) {
        ActivityC489520J1n activityC489520J1n;
        ActivityC489520J1n activityC489520J1n2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#bindActivity activity=");
        sb.append(activity);
        log.i("MiniGameViewService", StringBuilderCache.release(sb));
        this.d = true;
        FragmentActivity currentActivity = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getCurrentActivity();
        if (currentActivity != null && !currentActivity.isFinishing()) {
            if ((currentActivity instanceof ActivityC489520J1n) && (activityC489520J1n = (ActivityC489520J1n) currentActivity) != null && !activityC489520J1n.isInHostStack() && (activity instanceof ActivityC489520J1n) && (activityC489520J1n2 = (ActivityC489520J1n) activity) != null && activityC489520J1n2.isInHostStack()) {
                currentActivity.finishAndRemoveTask();
            } else {
                currentActivity.finish();
            }
        }
        if (!(activity instanceof ActivityC489520J1n)) {
            ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).setCurrentActivity(activity);
        }
        getMiniGameActivityProxy().bindCurActivity(activity);
    }

    public final MiniGameView addMiniGameViewToContainer(BdpAppContainer container, ViewGroup.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(lp, "lp");
        ViewParent parent = getMiniGameView().getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, getMiniGameView());
        }
        container.setBdpAppView((BdpAppViewImpl) this.b.getValue(), false);
        container.getAppRootView().addView(getMiniGameView(), lp);
        return getMiniGameView();
    }

    public final void startLaunch(SchemaInfo schemaEntity, LaunchData launchData, String from) {
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        Intrinsics.checkNotNullParameter(from, "from");
        ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).startLaunch(schemaEntity, launchData, from);
        getMiniGameActivityProxy().startLaunch(schemaEntity, launchData);
    }

    public final void onNewIntent(SchemaInfo schemaInfo, LaunchData launchData, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onNewIntent schema=");
        sb.append(schemaInfo);
        BdpLogger.i("MiniGameViewService", StringBuilderCache.release(sb));
        ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZ();
        BdpPool.executeQuickly(new ALambdaS536S0200000_11(this, activity, 86));
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).onCreateActivity();
        if (((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).restartOnNewIntent(schemaInfo, launchData)) {
            ((JscCoreService) getAppContext().getService(JscCoreService.class)).sendHotAppLaunchTask().start();
            getMiniGameView().LJ();
            FragmentActivity currentActivity = getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                getMiniGameActivityProxy().onNewActivity(currentActivity);
            }
        }
    }
}
