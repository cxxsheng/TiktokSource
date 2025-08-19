package com.bytedance.bdp.app.interactgame.biz.ui.container;

import X.C0XNL;
import X.C472670IYs;
import X.C482270Iow;
import X.C489610J1w;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.interactgame.biz.render.InteractGameView;
import com.bytedance.bdp.app.interactgame.biz.ui.container.loading.InteractLoadingView;
import com.bytedance.bdp.app.interactgame.process.ipc.host.HostProcessBridge;
import com.bytedance.bdp.app.interactgame.process.ipc.host.InteractHostProcessProvider;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.language.LanguageChangeListener;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.exit.ExitReasonEntity;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.bdpbase.core.container.IBdpAppView;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.SafeBundle;
import com.tt.miniapp.container.BaseContainerActivity;
import com.tt.miniapp.event.origin.OriginHelper;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapphost.util.TimeMeter;
import com.tt.miniapphost.util.UIUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.ALambdaS26S1110000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InnerInteractAppView extends FrameLayout implements LanguageChangeListener, IBdpAppView {
    public final InteractLoadingView a;
    public final Lazy b;
    public InteractGameView c;
    public BdpAppContext d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final TimeMeter h;
    public int i;
    public final boolean j;

    public final BdpAppContext getMAppContext() {
        return this.d;
    }

    public final boolean getMEverStopped() {
        return this.g;
    }

    public final TimeMeter getMResumeTime() {
        return this.h;
    }

    public final void LIZLLL() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 18));
    }

    public final C489610J1w getMMenuRouter() {
        return (C489610J1w) this.b.getValue();
    }

    @Override // com.bytedance.bdp.appbase.base.language.LanguageChangeListener
    public final void onLanguageChange() {
        BdpAppContext bdpAppContext = this.d;
        if (bdpAppContext != null) {
            this.a.LIZ(bdpAppContext.getAppInfo());
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.container.IBdpAppView
    public final boolean onBackPress() {
        if (this.f && getMMenuRouter().LIZJ.size() > 0) {
            return getMMenuRouter().LIZIZ();
        }
        return false;
    }

    @Override // com.bytedance.bdp.bdpbase.core.container.IBdpAppView
    public final void onPause() {
        BdpLogger.i("InnerInteractAppView", "Interact view onPause");
        LIZ("onPause");
    }

    private final Chain<InteractGameView> getGameView() {
        BdpAppContext bdpAppContext;
        if (this.j && (bdpAppContext = this.d) != null) {
            Intrinsics.checkNotNull(bdpAppContext);
            return ((InteractLaunchSchedulerService) bdpAppContext.getService(InteractLaunchSchedulerService.class)).waitSonicViewReady().map(new ALambdaS948S0100000_11(this, 65));
        }
        return Chain.Companion.simple(this.c);
    }

    public final void LIZIZ() {
        final IAppInfo appInfo;
        Activity currentActivity;
        BdpLogger.i("InnerInteractAppView", "Interact view onStart");
        LIZ("onStart");
        BdpAppContext bdpAppContext = this.d;
        final Integer numValueOf = null;
        if (bdpAppContext != null) {
            appInfo = bdpAppContext.getAppInfo();
        } else {
            appInfo = null;
        }
        BdpAppContext bdpAppContext2 = this.d;
        if (bdpAppContext2 != null && (currentActivity = bdpAppContext2.getCurrentActivity()) != null) {
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(currentActivity));
        }
        if (appInfo == null) {
            BdpLogger.e("HostProcessBridge", "onMiniAppLifeCycleChange appInfo == null");
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.0IuJ
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean a = false;
            public final /* synthetic */ String d = "";
            public final /* synthetic */ String e = "open";

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("isGame", this.a);
                    jSONObject.put("miniAppId", appInfo.getAppId());
                    jSONObject.put("miniAppIcon", appInfo.getIcon());
                    jSONObject.put("miniAppName", appInfo.getAppName());
                    jSONObject.put("miniAppType", appInfo.getType());
                    jSONObject.put("miniAppLaunchFrom", appInfo.getLaunchFrom());
                    jSONObject.put("miniAppScene", appInfo.getScene());
                    jSONObject.put("miniAppSubScene", appInfo.getSubScene());
                    jSONObject.put("shareTicket", appInfo.getShareTicket());
                    jSONObject.put("ttId", appInfo.getTtId());
                    jSONObject.put("miniAppOrientation", numValueOf);
                    jSONObject.put("miniAppStopReason", this.d);
                    if (appInfo.getSchemeInfo() != null) {
                        SchemaInfo schemeInfo = appInfo.getSchemeInfo();
                        Intrinsics.checkNotNull(schemeInfo);
                        jSONObject.put("miniAppSchema", schemeInfo.toSchema());
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.pro3.ip.hos.HostProcessBridge$onMiniAppLifeCycleChange$runnable$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("HostProcessBridge", e);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
                HostProcessBridge.LIZIZ().onMiniAppLifeCycleChange(this.e, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public final void LIZJ() {
        BdpLogger.i("InnerInteractAppView", "Interact view onStop");
        Chain<InteractGameView> gameView = getGameView();
        gameView.runOnMain();
        gameView.map(AFLambdaS424S0000000_11.get$arr$(11)).start();
        LIZ("onStop");
        this.g = true;
        final BdpAppContext bdpAppContext = this.d;
        if (bdpAppContext != null) {
            bdpAppContext.dispatchLifecycleEvent(Lifecycle.Event.ON_STOP);
            final int[] iArrEnterBackground = ((ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)).enterBackground();
            EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_exit", bdpAppContext, null, null);
            builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0IpJ
                @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                public final void lazyParams() {
                    ExitReasonEntity exitReason = ((ExitReasonService) bdpAppContext.getService(ExitReasonService.class)).getExitReason();
                    kv("exit_type", exitReason.getExitReason().getValue());
                    kv("sub_exit_type", exitReason.getSubExitReason());
                    kv("launch_type", bdpAppContext.getAppInfo().getLaunchType());
                    kv("duration", Long.valueOf(TimeMeter.stop(this.getMResumeTime())));
                    kv("enter_background_count", Integer.valueOf(iArrEnterBackground[0]));
                    kv("last_foreground_duration", Integer.valueOf(iArrEnterBackground[1]));
                    addKVJsonObject(((OriginHelper) bdpAppContext.getService(OriginHelper.class)).getOriginJson());
                }
            });
            builder.flush();
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.container.IBdpAppView
    public final void onResume() {
        String launchType;
        IAppInfo appInfo;
        BdpLogger.i("InnerInteractAppView", "Interact view onResume");
        Chain<InteractGameView> gameView = getGameView();
        gameView.runOnMain();
        gameView.map(AFLambdaS424S0000000_11.get$arr$(10)).start();
        this.h.start();
        LIZ("onResume");
        BdpAppContext bdpAppContext = this.d;
        if (bdpAppContext != null) {
            EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_enter", bdpAppContext, null, null, C482270Iow.LIZ);
            BdpAppContext bdpAppContext2 = this.d;
            if (bdpAppContext2 == null || (appInfo = bdpAppContext2.getAppInfo()) == null || (launchType = appInfo.getLaunchType()) == null) {
                launchType = "";
            }
            builder.kv("launch_type", launchType);
            builder.flush();
            ((ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)).enterForeground();
            ((ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)).resumeBackgroundOverLimitTimeStrategy();
            ((FavoriteService) bdpAppContext.getService(FavoriteService.class)).refreshFavoriteList(true);
        }
    }

    public final void setMAppContext(BdpAppContext bdpAppContext) {
        this.d = bdpAppContext;
    }

    public final void setMEverStopped(boolean z) {
        this.g = z;
    }

    public final void LJ(String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        BdpPool.runOnMain(new ALambdaS26S1110000_11(this, errMsg, true, 0));
    }

    public final void LJFF(int i) {
        if (i == this.i) {
            return;
        }
        this.i = i;
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 19));
    }

    public final void LJI(MiniAppMetaInfo meta) {
        MiniAppLaunchConfig miniAppLaunchConfigConvert;
        Intrinsics.checkNotNullParameter(meta, "meta");
        int i = !C472670IYs.LIZIZ(meta) ? 1 : 0;
        BdpAppContext bdpAppContext = this.d;
        if (bdpAppContext != null) {
            SafeBundle launchExtraBundle = ((InteractLaunchSchedulerService) bdpAppContext.getService(InteractLaunchSchedulerService.class)).getLaunchExtraBundle();
            if (launchExtraBundle != null) {
                miniAppLaunchConfigConvert = MiniAppLaunchConfig.convert(launchExtraBundle);
            } else {
                miniAppLaunchConfigConvert = null;
            }
            Activity currentActivity = bdpAppContext.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            UIUtils.setActivityOrientation(miniAppLaunchConfigConvert, currentActivity, i);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.con.InnerInteractAppView", "com_bytedance_bdp_app_interactgame_biz_ui_container_InnerInteractAppView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerInteractAppView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        InteractLoadingView interactLoadingView = new InteractLoadingView(context);
        this.a = interactLoadingView;
        ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(this, 8);
        ALambdaS895S0100000_11 aLambdaS895S0100000_112 = new ALambdaS895S0100000_11(this, 9);
        Context context2 = getContext();
        BdpTitleBar.Companion companion = BdpTitleBar.Companion;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        ALambdaS234S0300000_11 aLambdaS234S0300000_11 = new ALambdaS234S0300000_11((Function1) aLambdaS895S0100000_11, (Function1<? super View, Unit>) aLambdaS895S0100000_112, (Function1<? super View, Unit>) context2, (Context) 1);
        companion.getClass();
        BdpTitleBar bdpTitleBarLIZ = BdpTitleBar.Companion.LIZ(context2, false, aLambdaS234S0300000_11);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 17));
        this.h = new TimeMeter();
        this.j = true;
        LocaleManager.getInst().registerLangChangeListener(this);
        addView(bdpTitleBarLIZ.getRootView());
        addView(interactLoadingView, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void LIZ(final String lifecycle) {
        Activity currentActivity;
        final String appId;
        final String className;
        IAppInfo appInfo;
        BdpAppContext bdpAppContext = this.d;
        if (bdpAppContext != null && (currentActivity = bdpAppContext.getCurrentActivity()) != null) {
            BdpLogger.i("InnerInteractAppView", "notifyLifecycle:", lifecycle);
            BdpAppContext bdpAppContext2 = this.d;
            if (bdpAppContext2 == null || (appInfo = bdpAppContext2.getAppInfo()) == null || (appId = appInfo.getAppId()) == null) {
                appId = "";
            }
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            if (currentActivity instanceof BaseContainerActivity) {
                if (currentActivity.getComponentName() != null) {
                    className = currentActivity.getComponentName().getClassName();
                } else {
                    className = null;
                }
                final int iHashCode = currentActivity.hashCode();
                Runnable runnable = new Runnable() { // from class: X.0IqI
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Bundle e = null;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InteractHostProcessProvider interactHostProcessProviderLIZIZ = HostProcessBridge.LIZIZ();
                        String str = appId;
                        String str2 = lifecycle;
                        String str3 = className;
                        if (str3 == null) {
                            str3 = "";
                        }
                        int i = iHashCode;
                        Bundle bundle = this.e;
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        interactHostProcessProviderLIZIZ.notifyLifecycle(str, str2, str3, i, bundle);
                    }
                };
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.onCPU();
                builder.nonCancel();
                builder.runnable(runnable);
                builder.start();
            }
        }
    }
}
