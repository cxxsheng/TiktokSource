package com.ss.android.ugc.aweme.live;

import X.ActivityC1302960jtz;
import X.C04L4;
import X.C04O0;
import X.C04Q7;
import X.C04ZY;
import X.C06AB;
import X.C071K;
import X.C0N33;
import X.C0ZUL;
import X.C0ZUU;
import X.C1005980cAz;
import X.C1089130eL6;
import X.C1131504Ny;
import X.C1136104Ps;
import X.C1136604Px;
import X.C1161304Zk;
import X.C1161404Zl;
import X.C1220930hlg;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1301940jsL;
import X.C1314670kCs;
import X.C1320800kMl;
import X.C156R;
import X.C16EX;
import X.C1EWD;
import X.C215293197g;
import X.C2266591Dgs;
import X.C2266651Dgy;
import X.C2266681Dh1;
import X.C2266711Dh4;
import X.C2266801DhD;
import X.C2266901DhN;
import X.C2266931DhQ;
import X.C2266951DhS;
import X.C2266961DhT;
import X.C2268051DjE;
import X.C276290AlU;
import X.C624702Pa;
import X.C787810Uoa;
import X.C909320Zf5;
import X.C912940Zkv;
import X.C939450aRg;
import X.C943680aYV;
import X.InterfaceC1128604Mv;
import X.InterfaceC1489005lV;
import X.InterfaceC20520815Bj;
import X.InterfaceC2266941DhR;
import X.InterfaceC278830Apa;
import X.InterfaceC282640Avj;
import X.InterfaceC714370RtQ;
import Y.AConsumerS136S0100000_49;
import Y.AConsumerS293S0200000_49;
import Y.ARunnableS180S0200000_49;
import Y.ARunnableS97S0300000_49;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.room.LiveScope;
import com.bytedance.android.livesdk.room.LiveSessionStateManager;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.LiveSessionState;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.depend.event.JumpFromOutsideLiveAdEvent;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IWidgetLiveService;
import com.bytedance.android.livesdkapi.util.IScreenRotateMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.alog.middleware.ALogService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.experiments.LiveFrameLayoutOpt;
import com.ss.android.ugc.aweme.live.experiments.LiveRelativeLayoutOpt;
import com.ss.android.ugc.aweme.live.hostbusiness.SmoothEnterCache;
import com.ss.android.ugc.aweme.live.multiprocess.LiveDaemonServiceHelper;
import com.ss.android.ugc.aweme.live.preinflate.LiveNitaViewInfo;
import com.ss.android.ugc.aweme.live.scene.activity.task.out.PublishSceneBusiness;
import com.ss.android.ugc.aweme.live.ui.LiveSimpleToast;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.search.back.SearchBackServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.VRGyroStatusExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class LivePlayActivityV2 extends ActivityC1302960jtz implements InterfaceC20520815Bj, InterfaceC1489005lV, InterfaceC1128604Mv {
    public C1161304Zk d;
    public final LiveSessionStateManager e = (LiveSessionStateManager) C1136104Ps.LIZ(LiveScope.SESSION, new C1136604Px());
    public C2266651Dgy f = null;
    public C2266901DhN g = null;
    public C04O0 h = null;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1128604Mv
    public final void hideLoading() {
        C939450aRg c939450aRg = this.f.LJIIJ;
        if (c939450aRg != null) {
            c939450aRg.LIZIZ();
        }
    }

    @Override // X.InterfaceC1128604Mv
    public final void z0() {
        C939450aRg c939450aRg;
        C2266651Dgy c2266651Dgy = this.f;
        if (c2266651Dgy != null && (c939450aRg = c2266651Dgy.LJIIJ) != null) {
            c939450aRg.LIZ();
        }
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        AssetManager assetManagerLIZIZ;
        C2266901DhN c2266901DhN = this.g;
        if (c2266901DhN != null && (assetManagerLIZIZ = C1220930hlg.LIZIZ(c2266901DhN.LIZJ)) != null) {
            return assetManagerLIZIZ;
        }
        return super.getAssets();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resourcesLIZLLL;
        C2266901DhN c2266901DhN = this.g;
        if (c2266901DhN != null && (resourcesLIZLLL = C1220930hlg.LIZLLL(c2266901DhN.LIZJ)) != null) {
            return resourcesLIZLLL;
        }
        return super.getResources();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme themeLJ;
        C2266901DhN c2266901DhN = this.g;
        if (c2266901DhN != null && (themeLJ = C1220930hlg.LJ(c2266901DhN.LIZJ)) != null) {
            return themeLJ;
        }
        return super.getTheme();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        C1161304Zk c1161304Zk = this.d;
        InterfaceC282640Avj interfaceC282640Avj = null;
        if (((C1161404Zl) c1161304Zk).LJIJJLI != null) {
            InterfaceC282640Avj interfaceC282640Avj2 = ((C1161404Zl) c1161304Zk).LJIJJLI;
            if (interfaceC282640Avj2 != null) {
                interfaceC282640Avj = interfaceC282640Avj2;
            }
            interfaceC282640Avj.getRealAction().onUserLeaveHint();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final boolean useImmerseMode() {
        if (C912940Zkv.LIZJ() != null && C912940Zkv.LIZJ().getStatusBarAdapterHelper().LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (SearchBackServiceImpl.LIZJ().LIZ(this)) {
            return;
        }
        ActivityResultCaller activityResultCaller = ((C1161404Zl) this.d).LJIJJ;
        if ((activityResultCaller instanceof C04ZY) && !((C04ZY) activityResultCaller).onBackPressed()) {
            super.onBackPressed();
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        C2266961DhT c2266961DhT;
        super.onPause();
        C2266651Dgy c2266651Dgy = this.f;
        if (c2266651Dgy != null && (c2266961DhT = c2266651Dgy.LJJI) != null) {
            C215293197g.LIZIZ.LJJJI().LJI();
            Activity activity = c2266961DhT.LIZ.LJI().LJIIJJI;
            if (activity != null) {
                C787810Uoa.LIZ(activity.hashCode());
            }
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.e.transition(LiveSessionState.SESSION_EXIT_CONTAINER);
        try {
            if (SettingsManager.getInstance().getBooleanValue("live_ImmersionBar_memory_leak_fix", true)) {
                ImmersionBar.with(this).destroy();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv195", "odes", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C1131504Ny.LIZ(this.h);
        LiveFeedMainMonitor.printFeedLog("room", "playActivity$onDestroy", "", "", "LivePlayActivity:" + hashCode(), "");
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        C2266961DhT c2266961DhT;
        Window window;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C2266651Dgy c2266651Dgy = this.f;
        if (c2266651Dgy != null && (c2266961DhT = c2266651Dgy.LJJI) != null) {
            Activity activity = c2266961DhT.LIZ.LJI().LJIIJJI;
            boolean zAreEqual = Intrinsics.areEqual(c2266961DhT.LIZ.LJI().LJIIIZ, Boolean.TRUE);
            C2266651Dgy c2266651DgyLJ = c2266961DhT.LIZ.LJ();
            Activity activity2 = c2266961DhT.LIZ.LJI().LJIIJJI;
            if (activity2 != null) {
                window = activity2.getWindow();
            } else {
                window = null;
            }
            C2266711Dh4.LIZIZ(activity, zAreEqual, c2266651DgyLJ, window);
            C215293197g.LIZIZ.LJJJI().LJFF();
            Activity activity3 = c2266961DhT.LIZ.LJI().LJIIJJI;
            if (activity3 != null) {
                C787810Uoa.LIZIZ(activity3.hashCode());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        C2266961DhT c2266961DhT;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        EventBusWrapper.register(this);
        C2266651Dgy c2266651Dgy = this.f;
        if (c2266651Dgy != null && (c2266961DhT = c2266651Dgy.LJJI) != null) {
            LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
            if (loaderUtils.isNotNullOrEmpty(c2266961DhT.LIZ.LJI().LJ) && loaderUtils.isNotNullOrEmpty(c2266961DhT.LIZ.LJI().LJFF) && Intrinsics.areEqual("bottom_bar", c2266961DhT.LIZ.LJI().LJFF)) {
                c2266961DhT.LIZ.LJ().LJIL = Long.valueOf(SystemClock.elapsedRealtime());
            }
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        C2266961DhT c2266961DhT;
        super.onStop();
        EventBusWrapper.unregister(this);
        C2266651Dgy c2266651Dgy = this.f;
        if (c2266651Dgy != null && (c2266961DhT = c2266651Dgy.LJJI) != null) {
            C1161304Zk c1161304ZkLJI = c2266961DhT.LIZ.LJI();
            C2266651Dgy c2266651DgyLJ = c2266961DhT.LIZ.LJ();
            LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
            if (loaderUtils.isNotNullOrEmpty(c1161304ZkLJI.LJ) && loaderUtils.isNotNullOrEmpty(c1161304ZkLJI.LJFF) && Intrinsics.areEqual("bottom_bar", c1161304ZkLJI.LJFF) && c2266651DgyLJ.LJIL.longValue() > 0) {
                String str = c1161304ZkLJI.LJ;
                if (str == null) {
                    str = "";
                }
                String nameValue = BottomBarName.SHOW.getNameValue();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Long enterWallTime = c2266651DgyLJ.LJIL;
                Intrinsics.checkNotNullExpressionValue(enterWallTime, "enterWallTime");
                C1320800kMl.LIZIZ(jElapsedRealtime - enterWallTime.longValue(), str, nameValue, null);
            }
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv195", "com_ss_android_ugc_aweme_live_LivePlayActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.liv195", "com_ss_android_ugc_aweme_live_LivePlayActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        C2266961DhT c2266961DhT;
        String stringExtra;
        RoomStatusEvent roomStatusEvent;
        C2266651Dgy c2266651Dgy = this.f;
        if (c2266651Dgy != null && (c2266961DhT = c2266651Dgy.LJJI) != null) {
            C1005980cAz c1005980cAz = c2266961DhT.LIZ.LJ().LJIIZILJ;
            if (c1005980cAz != null) {
                if (c1005980cAz.LIZIZ(c2266961DhT.LIZ.LJI().LJIIJJI, c2266961DhT.LIZ.LJ().LJIJ, c2266961DhT.LIZ.LJ().LJIJI)) {
                    return;
                }
            }
            Activity activity = c2266961DhT.LIZ.LJI().LJIIJJI;
            C2266651Dgy c2266651DgyLJ = c2266961DhT.LIZ.LJ();
            if (C276290AlU.LIZ(c2266961DhT.LIZ.LJI().LJIIIIZZ) && !c2266651DgyLJ.LJIILLIIL) {
                c2266651DgyLJ.LJIILLIIL = true;
                try {
                    if (C0N33.LIZLLL(activity)) {
                        return;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.sce.act.ta.e.ecs43", "dosca1exitra6", "java/lang/Throwable", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(th);
                }
            }
            if (!(ActivityStack.getTopActivity() instanceof LivePlayActivityV2)) {
                SmoothEnterCache.LIZ.getClass();
                if (SmoothEnterCache.LIZ()) {
                    C2266931DhQ c2266931DhQ = c2266961DhT.LIZ.LJ().LJFF;
                    if (c2266931DhQ != null) {
                        c2266931DhQ.LIZ();
                    }
                    Activity activity2 = c2266961DhT.LIZ.LJI().LJIIJJI;
                    if (activity2 == null) {
                        return;
                    }
                    activity2.overridePendingTransition(0, 0);
                    return;
                }
            }
            C2266591Dgs c2266591Dgs = new C2266591Dgs();
            C1161304Zk c1161304ZkLJI = c2266961DhT.LIZ.LJI();
            C2266651Dgy c2266651DgyLJ2 = c2266961DhT.LIZ.LJ();
            if (c2266651DgyLJ2.LJFF != null) {
                InterfaceC282640Avj interfaceC282640Avj = ((C1161404Zl) c1161304ZkLJI).LJIJJLI;
                if (interfaceC282640Avj == null) {
                    interfaceC282640Avj = null;
                }
                if (c2266651DgyLJ2.LJIJJLI != null && interfaceC282640Avj != null && interfaceC282640Avj.getRealAction().getCurrentFragment() != null && interfaceC282640Avj.getRealAction().getCurrentFragment().getRealAction().getCurRoom() != null) {
                    IRoom curRoom = interfaceC282640Avj.getRealAction().getCurrentFragment().getRealAction().getCurRoom();
                    InterfaceC278830Apa interfaceC278830Apa = c2266591Dgs.LIZIZ;
                    if (interfaceC278830Apa != null) {
                        interfaceC278830Apa.LIZ(curRoom.getId());
                    }
                }
            }
            C1161304Zk c1161304ZkLJI2 = c2266961DhT.LIZ.LJI();
            C2266651Dgy c2266651DgyLJ3 = c2266961DhT.LIZ.LJ();
            if (c1161304ZkLJI2.LJIIJJI != null) {
                String string = "";
                if (c2266651DgyLJ3.LIZLLL() == null) {
                    stringExtra = "";
                } else {
                    stringExtra = c2266651DgyLJ3.LIZLLL().getStringExtra("backurl");
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    Activity activity3 = c1161304ZkLJI2.LJIIJJI;
                    boolean zBooleanValue = c1161304ZkLJI2.LJIIIZ.booleanValue();
                    Bundle bundleLJFF = c1161304ZkLJI2.LJFF();
                    boolean zLIZIZ = C2266591Dgs.LIZIZ(c1161304ZkLJI2, c2266651DgyLJ3);
                    Intent intentLIZLLL = c2266651DgyLJ3.LIZLLL();
                    if (intentLIZLLL != null && (roomStatusEvent = (RoomStatusEvent) intentLIZLLL.getParcelableExtra("host_room_status_event")) != null) {
                        EventBusWrapper.post(roomStatusEvent);
                        LiveHostOuterService.LJ().LJJIJL(activity3, roomStatusEvent.d, c2266651DgyLJ3.LJIIIIZZ);
                        boolean booleanExtra = intentLIZLLL.getBooleanExtra("extra_smooth_leave", false);
                        if (zBooleanValue && booleanExtra && !zLIZIZ) {
                            if (bundleLJFF == null) {
                                throw new NullPointerException("getInt");
                            }
                            EventBusWrapper.post(new C0ZUL(roomStatusEvent.a));
                        }
                        EventBusWrapper.post(new C909320Zf5(roomStatusEvent.a));
                        long j = roomStatusEvent.a;
                        if (ABManager.getInstance().getBooleanValue(true, "enable_lynx_share_inner_player", 31744, true) && c2266651DgyLJ3.LIZLLL() != null && GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(c2266651DgyLJ3.LIZLLL(), "live_play_params") != null) {
                            Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(c2266651DgyLJ3.LIZLLL(), "live_play_params");
                            if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.containsKey("lynx_need_share_player_exit_room_config")) {
                                string = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("lynx_need_share_player_exit_room_config");
                            }
                            if (TextUtils.isEmpty(string)) {
                                C1EWD.LIZJ(4, "LynxSharePlayerHelper", "not find enter room config");
                            } else {
                                C943680aYV.LIZ(j, string);
                            }
                        }
                    }
                }
                Activity activity4 = c1161304ZkLJI2.LJIIJJI;
                if (TextUtils.isEmpty(stringExtra) && c2266651DgyLJ3.LJI != null) {
                    C04L4 c04l4 = C04L4.LIZ;
                    int iLIZLLL = c04l4.getValue().LIZLLL();
                    String str = c1161304ZkLJI2.LJFF;
                    if (iLIZLLL > 0 && c04l4.getValue().LJFF().contains(str)) {
                        C2266591Dgs.LIZJ(c2266651DgyLJ3);
                        c2266651DgyLJ3.LJFF.LIZ();
                        if (iLIZLLL == 1) {
                            c1161304ZkLJI2.LJIIJJI.overridePendingTransition(0, 0);
                            return;
                        } else {
                            if (iLIZLLL != 2) {
                                return;
                            }
                            c1161304ZkLJI2.LJIIJJI.overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                            return;
                        }
                    }
                    c2266591Dgs.LIZLLL(activity4, new ARunnableS180S0200000_49(c2266591Dgs, activity4, c2266651DgyLJ3, 3));
                    return;
                }
                boolean smoothLeaveRoom = ((PlayerShareConfig) LivePlayer.playerService().getConfig(PlayerShareConfig.class)).getSmoothLeaveRoom();
                if (c1161304ZkLJI2.LJIIJJI != null && c1161304ZkLJI2.LJIIIZ.booleanValue() && smoothLeaveRoom) {
                    View viewFindViewById = c1161304ZkLJI2.LJIIJJI.findViewById(R.id.hkp);
                    viewFindViewById.setVisibility(8);
                    c1161304ZkLJI2.LJIIJJI.getWindow().setBackgroundDrawableResource(R.color.transparent);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c1161304ZkLJI2.LJIIJJI.getWindow()).setBackgroundColor(0);
                    if (C2266591Dgs.LIZIZ(c1161304ZkLJI2, c2266651DgyLJ3)) {
                        TimonTransmit.android_view_View_post(viewFindViewById, new ARunnableS97S0300000_49(c2266591Dgs, c2266651DgyLJ3, c1161304ZkLJI2, 0));
                        return;
                    }
                }
            }
            C2266931DhQ c2266931DhQ2 = c2266961DhT.LIZ.LJ().LJFF;
            if (c2266931DhQ2 == null) {
                return;
            }
            C2266681Dh1 c2266681Dh1 = c2266961DhT.LIZ;
            boolean smoothLeaveRoom2 = ((PlayerShareConfig) LivePlayer.playerService().getConfig(PlayerShareConfig.class)).getSmoothLeaveRoom();
            c2266931DhQ2.LIZ();
            C2266591Dgs.LIZ(c2266681Dh1.LJI(), c2266681Dh1.LJ(), smoothLeaveRoom2);
        }
    }

    @Subscribe
    public void onEvent(ShareCompleteEvent shareCompleteEvent) {
        this.f.LJII.onEvent(this, shareCompleteEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.activity.IActivityResult
    public final void setActivityResultListener(ActivityResultListener activityResultListener) {
        this.f.LJIIJJI = activityResultListener;
    }

    @Override // android.view.ContextThemeWrapper
    public final void setTheme(Resources.Theme theme) {
        super.setTheme(theme);
        C2266901DhN c2266901DhN = this.g;
        if (c2266901DhN != null) {
            C1220930hlg.LJIIIZ(c2266901DhN.LIZJ);
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent(C1089130eL6 c1089130eL6) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_live_preview_show", c1089130eL6.LIZ, "com.ss.android.ugc.aweme.live.LivePlayActivityV2", "com.ss.android.ugc.aweme.live.LivePlayActivityV2", "onEvent", "(Lcom/bytedance/android/livesdkapi/depend/event/PosterPreviewShowEvent;)V", "0");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            super.onSaveInstanceState(bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv195", "osains1sta1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "live_play_params");
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null && bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getParcelable("live.intent.extra.SOURCE_POSITION") != null) {
            super.setTheme(i);
        } else {
            super.setTheme(R.style.AppTheme);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void addLayoutInflaterFactory(C1301940jsL c1301940jsL) {
        super.addLayoutInflaterFactory(c1301940jsL);
        if (((Number) LiveRelativeLayoutOpt.LIZ.getValue()).intValue() == 1) {
            c1301940jsL.LIZ(new C156R());
        }
        if (((Number) LiveFrameLayoutOpt.LIZ.getValue()).intValue() == 1) {
            c1301940jsL.LIZ(new C2266951DhS());
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (this.g != null && "layout_inflater".equals(str) && !isFinishing() && C1220930hlg.LJI(this.g.LIZJ)) {
            if (getBaseContext() != null) {
                LayoutInflater layoutInflaterLIZJ = this.g.LIZJ.LIZJ(this, "live");
                if (layoutInflaterLIZJ != null) {
                    return layoutInflaterLIZJ;
                }
            } else {
                throw new IllegalStateException("System services not available to Activities before onCreate()");
            }
        }
        return super.getSystemService(str);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            a4(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        a4(z);
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public final void setRequestedOrientation(int i) {
        IScreenRotateMonitor iScreenRotateMonitorScreenRotateMonitor;
        ILiveMiscService iLiveMiscServiceLIZJ = C912940Zkv.LIZJ();
        if (iLiveMiscServiceLIZJ != null && (iScreenRotateMonitorScreenRotateMonitor = iLiveMiscServiceLIZJ.screenRotateMonitor()) != null) {
            iScreenRotateMonitorScreenRotateMonitor.onActivityReqOrientationChanged(i);
        }
        if (Build.VERSION.SDK_INT == 26) {
            super.setRequestedOrientation(i);
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && (getClass().getSimpleName().equals("LivePlayActivity") || getClass().getSimpleName().equals("LivePlayActivityV2"))) {
            OrientationLancet.mOrientation = i;
        }
        super.setRequestedOrientation(i);
    }

    public final void a4(boolean z) {
        if (z && C912940Zkv.LIZJ() != null && C912940Zkv.LIZJ().getStatusBarAdapterHelper().LIZJ()) {
            C912940Zkv.LIZJ().getStatusBarAdapterHelper().LIZ();
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) != 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) != 6 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this) != 8) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 1024);
                C1314670kCs.LIZIZ(this);
                if (C2268051DjE.LIZ() == 0) {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
                    int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
                    C071K.LIZJ.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024 | iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility);
                    getWindow().setStatusBarColor(0);
                    return;
                }
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
                C071K.LIZJ.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 & (-1025));
                getWindow().setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
                return;
            }
            if (getWindow() == null) {
                return;
            }
            C1314670kCs.LIZ(this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 1024);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 2048);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        C2266961DhT c2266961DhT;
        InterfaceC2266941DhR statusBarAdapterHelper;
        InterfaceC2266941DhR statusBarAdapterHelper2;
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv195", "INVOKESPECIAL_com_ss_android_ugc_aweme_live_LivePlayActivityV2_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        C2266651Dgy c2266651Dgy = this.f;
        if (c2266651Dgy != null && (c2266961DhT = c2266651Dgy.LJJI) != null) {
            ILiveMiscService iLiveMiscServiceLIZJ = C912940Zkv.LIZJ();
            if (iLiveMiscServiceLIZJ != null && (statusBarAdapterHelper = iLiveMiscServiceLIZJ.getStatusBarAdapterHelper()) != null && statusBarAdapterHelper.LIZJ()) {
                ILiveMiscService iLiveMiscServiceLIZJ2 = C912940Zkv.LIZJ();
                if (iLiveMiscServiceLIZJ2 != null && (statusBarAdapterHelper2 = iLiveMiscServiceLIZJ2.getStatusBarAdapterHelper()) != null) {
                    statusBarAdapterHelper2.LIZ();
                }
                if (C0ZUU.LIZ()) {
                    ILiveMiscService iLiveMiscServiceLIZJ3 = C912940Zkv.LIZJ();
                    if (iLiveMiscServiceLIZJ3 != null && iLiveMiscServiceLIZJ3.isPadInVSFullScreen()) {
                        c2266961DhT.LIZ.LJIIIIZZ(configuration);
                        return;
                    } else {
                        c2266961DhT.LIZ.LJII();
                        return;
                    }
                }
                c2266961DhT.LIZ.LJIIIIZZ(configuration);
                return;
            }
            if (c2266961DhT.LIZ.LJ().LJI == null) {
                return;
            }
            Intrinsics.checkNotNull(configuration);
            if (configuration.orientation != 2) {
                return;
            }
            try {
                C624702Pa.LIZ(c2266961DhT, "convertFromTranslucent", new Object[0]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.sce.act.ta.com.PlayActivityContainerCallbackTask$run$1", "ocon22cha1", "java/lang/Throwable", ProfileManager.VERSION);
                ALogService.dSafely("LivePlayActivity", Log.getStackTraceString(th));
            }
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        try {
            getApplicationContext().getSystemService("connectivity");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv195", "fixmem2lea", "java/lang/Exception", ProfileManager.VERSION);
        }
        super.onCreate(bundle);
        if (getIntent() != null) {
            this.h = new C04O0();
            long longExtra = getIntent().getLongExtra("room_id", 0L);
            Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "live_play_params");
            if (bundle != null && bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null) {
                bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
            }
            C04Q7<C2266651Dgy> c04q7 = new C04Q7<C2266651Dgy>() { // from class: X.1Dh2
                @Override // X.C04Q5
                public final String LIZ() {
                    return "SessionDataConst_play_activity_common_context";
                }

                @Override // X.C04Q5
                public final boolean LIZJ() {
                    return true;
                }

                @Override // X.C04Q5
                public final LiveContext LIZIZ() {
                    return new C2266651Dgy();
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
                @Override // X.C04Q7
                public final List<C0BC0<C1161304Zk, ?>> LJI(C1161304Zk context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    ArrayList arrayList = new ArrayList();
                    C0BC0<C1161304Zk, C2266651Dgy> c0bc0 = new C0BC0<C1161304Zk, C2266651Dgy>() { // from class: X.1Dgv
                        @Override // X.InterfaceC2270431Dn4
                        public final String taskID() {
                            return "PlayActivityOnDestroyTask";
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final LiveTaskType taskType() {
                            return LiveTaskType.MAIN;
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final void run() {
                            Long lValueOf;
                            Long lValueOf2;
                            C1161304Zk c1161304ZkLJI = LJI();
                            ILiveService service = Live.getService();
                            if (service != null) {
                                Activity activity = c1161304ZkLJI.LJIIJJI;
                                if (activity != null) {
                                    int iHashCode = activity.hashCode();
                                    if (Live.getService() != null && Live.getService().getLiveGiftPlayControllerManager() != null) {
                                        Live.getService().getLiveGiftPlayControllerManager().release(iHashCode);
                                    }
                                }
                                if (c1161304ZkLJI.LJFF() != null) {
                                    Bundle bundleLJFF = LJI().LJFF();
                                    if (bundleLJFF != null) {
                                        lValueOf2 = Long.valueOf(bundleLJFF.getLong("live.intent.extra.ITEM_ID", 0L));
                                    } else {
                                        lValueOf2 = null;
                                    }
                                    service.unregisterPreRequestListener(lValueOf2);
                                }
                                if (c1161304ZkLJI.LJFF() != null) {
                                    Bundle bundleLJFF2 = LJI().LJFF();
                                    if (bundleLJFF2 != null) {
                                        lValueOf = Long.valueOf(bundleLJFF2.getLong("live.intent.extra.ITEM_ID", 0L));
                                    } else {
                                        lValueOf = null;
                                    }
                                    service.unregisterReplayPreRequestListener(lValueOf);
                                }
                                service.releaseAllPreparedReplayPlayer(c1161304ZkLJI.LJIIJJI);
                            }
                            if (LJ().LJII != null) {
                                C2266641Dgx.LIZIZ();
                            }
                            LJ();
                            CompositeDisposable compositeDisposable = LJ().LJIIIZ;
                            if (compositeDisposable != null) {
                                compositeDisposable.clear();
                            }
                            if (Intrinsics.areEqual(LJI().LJIIIZ, Boolean.TRUE)) {
                                EventBusWrapper.post(new C922000ZzX(true));
                            }
                            C787810Uoa.LJ(hashCode(), ConvertPageType.LIVE_PAGE);
                            IWidgetLiveService widgetLiveService = Live.getService().getWidgetLiveService();
                            if (widgetLiveService != null) {
                                widgetLiveService.clearWidgetCache();
                            }
                            if (C276290AlU.LIZ(c1161304ZkLJI.LJIIIIZZ)) {
                                C0N33.LIZIZ();
                            }
                            Lazy lazy = ServiceCache.LIZ;
                            IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
                            if (iFeatureService != null) {
                                iFeatureService.onLivePlayActivityDestroy(null, 0L);
                            }
                        }
                    };
                    ?? r0 = this.a;
                    if (r0 != 0) {
                        c0bc0.LJFF = r0;
                    }
                    arrayList.add(c0bc0);
                    return arrayList;
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
                /* JADX WARN: Type inference failed for: r0v3, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
                /* JADX WARN: Type inference failed for: r0v4, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
                /* JADX WARN: Type inference failed for: r0v5, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
                /* JADX WARN: Type inference failed for: r0v9, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
                @Override // X.C04Q7
                public final List<C0BC0<C1161304Zk, ?>> LJIIIIZZ(C1161304Zk context) {
                    C2266721Dh5 c2266721Dh5;
                    Intrinsics.checkNotNullParameter(context, "context");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new C0BC0<C1161304Zk, LiveContext>() { // from class: X.0Aj6
                        @Override // X.InterfaceC2270431Dn4
                        public final String taskID() {
                            return "BootSession_BootSessionCommonParamsTask";
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final LiveTaskType taskType() {
                            return LiveTaskType.BOOT;
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final void run() {
                            Bundle bundle2;
                            String string;
                            Bundle bundle3;
                            Boolean boolValueOf;
                            Bundle bundle4;
                            Bundle bundle5;
                            Bundle bundle6;
                            C1161304Zk c1161304ZkLJI = LJI();
                            Bundle bundle7 = null;
                            if (c1161304ZkLJI != null) {
                                C1161304Zk c1161304ZkLJI2 = LJI();
                                if (c1161304ZkLJI2 != null) {
                                    bundle6 = c1161304ZkLJI2.LJIIIIZZ;
                                } else {
                                    bundle6 = null;
                                }
                                c1161304ZkLJI.LJ = C2266661Dgz.LIZJ(bundle6);
                            }
                            C1161304Zk c1161304ZkLJI3 = LJI();
                            if (c1161304ZkLJI3 != null) {
                                C1161304Zk c1161304ZkLJI4 = LJI();
                                if (c1161304ZkLJI4 != null) {
                                    bundle5 = c1161304ZkLJI4.LJIIIIZZ;
                                } else {
                                    bundle5 = null;
                                }
                                c1161304ZkLJI3.LJFF = C2266661Dgz.LIZLLL(bundle5);
                            }
                            C1161304Zk c1161304ZkLJI5 = LJI();
                            if (c1161304ZkLJI5 != null) {
                                C1161304Zk c1161304ZkLJI6 = LJI();
                                if (c1161304ZkLJI6 != null && (bundle4 = c1161304ZkLJI6.LJIIIIZZ) != null) {
                                    boolValueOf = Boolean.valueOf(bundle4.getBoolean("enter_preview_smooth"));
                                } else {
                                    boolValueOf = null;
                                }
                                c1161304ZkLJI5.LJIIIZ = boolValueOf;
                            }
                            C1161304Zk c1161304ZkLJI7 = LJI();
                            if (c1161304ZkLJI7 != null && (bundle3 = c1161304ZkLJI7.LJIIIIZZ) != null) {
                                bundle3.putLong("live.intent.extra.EXTRA_ACTIVITY_ON_CREATE_TIME", System.currentTimeMillis());
                            }
                            C1161304Zk c1161304ZkLJI8 = LJI();
                            if (c1161304ZkLJI8 != null && (bundle2 = c1161304ZkLJI8.LJIIIIZZ) != null) {
                                C1161304Zk c1161304ZkLJI9 = LJI();
                                if (c1161304ZkLJI9 != null) {
                                    bundle7 = c1161304ZkLJI9.LJIIIIZZ;
                                }
                                String strRelease = "";
                                if (bundle7 == null) {
                                    string = "";
                                } else {
                                    string = bundle7.getString("extra_enter_source_uniqueid", "");
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                if (!TextUtils.isEmpty(string)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(string);
                                    sb2.append('_');
                                    strRelease = StringBuilderCache.release(sb2);
                                }
                                sb.append(strRelease);
                                sb.append("LPA-");
                                sb.append(hashCode());
                                bundle2.putString("extra_enter_source_uniqueid", StringBuilderCache.release(sb));
                            }
                        }
                    });
                    C2266681Dh1 c2266681Dh1 = new C2266681Dh1();
                    ?? r0 = this.a;
                    if (r0 != 0) {
                        c2266681Dh1.LJFF = r0;
                    }
                    arrayList.add(c2266681Dh1);
                    C0BC0<C1161304Zk, C2266651Dgy> c0bc0 = new C0BC0<C1161304Zk, C2266651Dgy>() { // from class: X.1Dgu
                        @Override // X.InterfaceC2270431Dn4
                        public final String taskID() {
                            return "PlayActivityCommonUiTask";
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final LiveTaskType taskType() {
                            return LiveTaskType.MAIN;
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final void run() {
                            Window window;
                            C2266711Dh4 c2266711Dh4 = new C2266711Dh4();
                            LJ().LJJ = C0ZRN.LIZIZ(LJI().LIZLLL, LJI().LJFF, LJI().LJ, LJI().LJIIIIZZ);
                            if (LJ().LJJ) {
                                LJI().LJIIIZ = Boolean.TRUE;
                            }
                            Activity activity = LJI().LJIIJJI;
                            boolean zAreEqual = Intrinsics.areEqual(LJI().LJIIIZ, Boolean.TRUE);
                            Bundle bundle2 = LJI().LJIIIIZZ;
                            LJ();
                            String str = LJI().LJFF;
                            if (bundle2 != null) {
                                if (!zAreEqual) {
                                    if (!bundle2.getBoolean("use_custom_animation") && (!C276290AlU.LIZ(bundle2) || !C0N33.LIZ())) {
                                        try {
                                            C624702Pa.LIZ(c2266711Dh4, "convertFromTranslucent", new Object[0]);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.sce.act.ta.ug.pla53", "seovpen1tra6", "java/lang/Throwable", ProfileManager.VERSION);
                                            CrashlyticsWrapper.logException(th);
                                        }
                                        if (!TextUtils.isEmpty(C276370Alc.LIZJ(bundle2, "live.intent.extra.PULL_SHARE_URL"))) {
                                            if (bundle2.getBoolean("enter_from_live_follow")) {
                                                activity.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                            }
                                            if (TextUtils.equals("alpha", bundle2.getString("animationType", ""))) {
                                                activity.overridePendingTransition(R.anim.__res_0x7f01029e, R.anim.__res_0x7f01029f);
                                            }
                                        } else {
                                            C04L4 c04l4 = C04L4.LIZ;
                                            int iLJ = c04l4.getValue().LJ();
                                            if (iLJ > 0 && c04l4.getValue().LJFF().contains(str)) {
                                                if (iLJ == 1) {
                                                    activity.overridePendingTransition(0, 0);
                                                } else if (iLJ == 2) {
                                                    activity.overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                                                }
                                            } else {
                                                activity.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                            }
                                        }
                                    }
                                } else {
                                    activity.overridePendingTransition(0, 0);
                                }
                            }
                            Activity activity2 = LJI().LJIIJJI;
                            boolean zAreEqual2 = Intrinsics.areEqual(LJI().LJIIIZ, Boolean.TRUE);
                            C2266651Dgy c2266651DgyLJ = LJ();
                            Activity activity3 = LJI().LJIIJJI;
                            if (activity3 != null) {
                                window = activity3.getWindow();
                            } else {
                                window = null;
                            }
                            C2266711Dh4.LIZIZ(activity2, zAreEqual2, c2266651DgyLJ, window);
                        }
                    };
                    ?? r02 = this.a;
                    if (r02 != 0) {
                        c0bc0.LJFF = r02;
                    }
                    arrayList.add(c0bc0);
                    C0BC0<C1161304Zk, C2266651Dgy> c0bc02 = new C0BC0<C1161304Zk, C2266651Dgy>() { // from class: X.1Dgt
                        @Override // X.InterfaceC2270431Dn4
                        public final String taskID() {
                            return "PlayActivityBusinessInitTask";
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final LiveTaskType taskType() {
                            return LiveTaskType.MAIN;
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final void run() {
                            boolean z;
                            String string;
                            boolean z2;
                            C1161304Zk c1161304ZkLJI = LJI();
                            C2266651Dgy c2266651DgyLJ = LJ();
                            Intent intent = c2266651DgyLJ.LIZJ;
                            if (intent != null) {
                                intent.getLongExtra("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME", 0L);
                            }
                            Bundle bundle2 = c1161304ZkLJI.LJIIIIZZ;
                            boolean z3 = true;
                            if (bundle2 != null) {
                                c2266651DgyLJ.LJI = (Rect) bundle2.getParcelable("live.intent.extra.SOURCE_POSITION");
                                Bundle bundle3 = c1161304ZkLJI.LJIIIIZZ.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
                                if (bundle3 != null && TextUtils.equals(bundle3.getString("enter_from_merge"), "push")) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                c2266651DgyLJ.LJIIIIZZ = z2;
                                if (bundle3 != null) {
                                    bundle3.getString("previous_page");
                                }
                            }
                            Activity activity = LJI().LJIIJJI;
                            Bundle bundle4 = LJI().LJIIIIZZ;
                            if (activity != null) {
                                String str = "a1128.b3295";
                                if (bundle4 != null) {
                                    if (bundle4.getInt("live.intent.extra.ITEM_TYPE", 1) == 25) {
                                        str = "a1.b736122";
                                    }
                                    string = bundle4.getString("source_btm_token");
                                    if (string == null && bundle4.containsKey("MERGE_WIDGET_ENTER_BUNDLE_BUSINESSKEY") && ((bundle4.getString("MERGE_WIDGET_ENTER_BUNDLE_BUSINESSKEY").equals("shopping_cart") || bundle4.getString("MERGE_WIDGET_ENTER_BUNDLE_BUSINESSKEY").equals("explain_card")) && bundle4.getBundle("MERGE_WIDGET_ENTER_BUNDLE") != null)) {
                                        Bundle bundle5 = bundle4.getBundle("MERGE_WIDGET_ENTER_BUNDLE").getBundle("shopping_cart");
                                        Bundle bundle6 = bundle4.getBundle("MERGE_WIDGET_ENTER_BUNDLE").getBundle("explain_card");
                                        if (bundle5 != null || (bundle5 = bundle6) != null) {
                                            string = bundle5.getString("source_btm_token");
                                        }
                                    }
                                } else {
                                    string = null;
                                }
                                BtmSDK.INSTANCE.registerBtmPageOnCreate(activity, str, string);
                            }
                            Bundle bundle7 = LJI().LJIIIIZZ;
                            if (bundle7 != null) {
                                bundle7.putString("livesdk_live_play_btm_id", "a1128.b3295.c9398");
                            }
                            C2266641Dgx c2266641Dgx = LJ().LJII;
                            if (c2266641Dgx != null) {
                                C1161304Zk c1161304ZkLJI2 = LJI();
                                Bundle bundle8 = LJI().LJIIIIZZ;
                                C2266651Dgy c2266651DgyLJ2 = LJ();
                                c2266641Dgx.LIZ = c2266651DgyLJ2;
                                c2266641Dgx.LIZIZ = c1161304ZkLJI2;
                                if (bundle8 != null && bundle8.getInt("live.intent.extra.ITEM_TYPE", 1) == 16) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c2266651DgyLJ2.LJIILJJIL = z;
                                if (bundle8 == null || bundle8.getInt("live.intent.extra.ITEM_TYPE", 1) != 25) {
                                    z3 = false;
                                }
                                c2266651DgyLJ2.LJIILL = z3;
                                if (c2266651DgyLJ2.LJIILJJIL) {
                                    bundle8.putInt("live.intent.extra.DESIRED_TOP_SPACE_HEIGHT", C2268051DjE.LIZ());
                                }
                            }
                            Lazy lazy = ServiceCache.LIZ;
                            IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
                            if (iFeatureService != null) {
                                iFeatureService.onLivePlayActivityCreate(LJI().LJIIIIZZ, LJI().LIZLLL);
                            }
                        }
                    };
                    ?? r03 = this.a;
                    if (r03 != 0) {
                        c0bc02.LJFF = r03;
                    }
                    arrayList.add(c0bc02);
                    C0BC0<C1161304Zk, C2266651Dgy> c0bc03 = new C0BC0<C1161304Zk, C2266651Dgy>() { // from class: X.1Dh0
                        @Override // X.InterfaceC2270431Dn4
                        public final String taskID() {
                            return "LivePlayActivityViewTask";
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final LiveTaskType taskType() {
                            return LiveTaskType.MAIN;
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final void run() {
                            boolean z;
                            Activity activity = LJI().LJIIJJI;
                            if (activity != null) {
                                activity.setContentView(C934250aJI.LIZ("LivePlayActivityViewTask", LiveNitaViewInfo.LIVE_ACTIVITY_LIVE_PLAY, activity));
                                C0ZRN.LIZ(LJI().LIZLLL, activity);
                                LJ().LJIJJ = (LiveSimpleToast) activity.findViewById(R.id.o98);
                                LJ().LJIJJLI = (FrameLayout) activity.findViewById(R.id.root_layout);
                                boolean zAreEqual = Intrinsics.areEqual(LJI().LJIIIZ, Boolean.TRUE);
                                C2266651Dgy c2266651DgyLJ = LJ();
                                Bundle bundle2 = LJI().LJIIIIZZ;
                                activity.getWindow().setSoftInputMode(48);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(activity.getWindow(), 128);
                                boolean z2 = true;
                                if (bundle2.getInt("live.intent.extra.ITEM_TYPE", 1) == 16) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (bundle2.getInt("live.intent.extra.ITEM_TYPE", 1) != 25) {
                                    z2 = false;
                                }
                                if (!z && !z2) {
                                    if (zAreEqual) {
                                        activity.getWindow().setBackgroundDrawableResource(R.color.transparent);
                                    }
                                } else {
                                    activity.getWindow().setBackgroundDrawableResource(R.color.ConstBGInverse);
                                    if (zAreEqual && (z || z2)) {
                                        c2266651DgyLJ.LJIJJLI.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                                    }
                                }
                                try {
                                    if (C276290AlU.LIZ(bundle2)) {
                                        C0N33.LIZJ(activity);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.sce.act.ta.ug.pla53", "pre2tra24", "java/lang/Throwable", ProfileManager.VERSION);
                                    CrashlyticsWrapper.logException(th);
                                }
                            }
                        }
                    };
                    ?? r04 = this.a;
                    if (r04 != 0) {
                        c0bc03.LJFF = r04;
                    }
                    arrayList.add(c0bc03);
                    C2266651Dgy c2266651Dgy = (C2266651Dgy) this.a;
                    C04O0 c04o0 = null;
                    if (c2266651Dgy != null) {
                        c2266721Dh5 = c2266651Dgy.LJJIFFI;
                        C2266931DhQ c2266931DhQ = c2266651Dgy.LJFF;
                        if (c2266931DhQ != null) {
                            c04o0 = c2266931DhQ.LIZ.h;
                        }
                    } else {
                        c2266721Dh5 = null;
                    }
                    arrayList.add(new C0BC0<C1161304Zk, LiveContext>(c2266721Dh5, c04o0, C2268051DjE.LIZ()) { // from class: X.1Dgw
                        public final C04O0 LJI;
                        public final C04K2 LJII;
                        public final int LJIIIIZZ = R.id.hkp;
                        public final int LJIIIZ;

                        @Override // X.InterfaceC2270431Dn4
                        public final String taskID() {
                            return "BootSessionCreateRoomFragmentTask";
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final LiveTaskType taskType() {
                            return LiveTaskType.BOOT;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
                        @Override // X.InterfaceC2270431Dn4
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                r13 = this;
                                com.bytedance.android.livesdk.room.data.LiveContext r5 = r13.LJI()
                                X.04Zk r5 = (X.C1161304Zk) r5
                                X.04O0 r1 = r13.LJI
                                if (r1 == 0) goto L12
                                java.lang.String r0 = r5.LJFF
                                r1.LIZJ = r0
                                java.lang.String r0 = r5.LJ
                                r1.LIZLLL = r0
                            L12:
                                X.04Zm r0 = r5.LJIIZILJ
                                r11 = 0
                                if (r0 == 0) goto L49
                                X.1DhD r0 = (X.C2266801DhD) r0
                                com.ss.android.ugc.aweme.live.LivePlayActivityV2 r0 = r0.LIZ
                                X.1Dgy r8 = r0.f
                                android.app.Activity r0 = r5.LJIIJJI
                                r9 = 1
                                if (r0 != 0) goto L4a
                                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                            L24:
                                boolean r0 = r0.booleanValue()
                                if (r0 != 0) goto L49
                                com.bytedance.android.livesdk.room.data.LiveContext r1 = r13.LJI()
                                boolean r0 = r1 instanceof X.C1161404Zl
                                if (r0 == 0) goto L35
                                r11 = r1
                                X.04Zl r11 = (X.C1161404Zl) r11
                            L35:
                                X.04K2 r2 = r13.LJII
                                int r1 = r13.LJIIIIZZ
                                int r0 = r13.LJIIIZ
                                boolean r0 = X.C2266661Dgz.LIZIZ(r11, r2, r1, r0)
                                X.04O0 r1 = r13.LJI
                                if (r1 == 0) goto L49
                                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                                r1.LIZIZ = r0
                            L49:
                                return
                            L4a:
                                android.os.Bundle r0 = r5.LJFF()
                                if (r0 == 0) goto Lbd
                                android.os.Bundle r1 = r5.LJFF()
                                java.lang.String r0 = "live.intent.extra.ITEM_TYPE"
                                int r1 = r1.getInt(r0, r9)
                                r0 = 25
                                if (r1 == r0) goto Lbd
                                long r3 = r5.LJI()
                                r0 = 0
                                int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                                if (r2 <= 0) goto Lbd
                                android.os.Bundle r3 = r5.LJFF()
                                java.lang.String r7 = "enable_replay"
                                java.lang.String r2 = "0"
                                java.lang.String r6 = r3.getString(r7, r2)
                                float r2 = java.lang.Float.parseFloat(r6)     // Catch: java.lang.Exception -> La5
                                int r2 = (int) r2     // Catch: java.lang.Exception -> La5
                                if (r2 != r9) goto Lbd
                                android.os.Bundle r4 = r5.LJFF()
                                X.1Dh5 r3 = r8.LJJIFFI
                                if (r4 == 0) goto La2
                                r4.putString(r7, r11)
                                com.bytedance.android.livesdkapi.service.ILiveService r2 = com.ss.android.ugc.aweme.live.Live.getService()
                                if (r2 == 0) goto La2
                                com.bytedance.android.livesdkapi.service.ILiveService r6 = com.ss.android.ugc.aweme.live.Live.getService()
                                long r7 = r5.LJI()
                                java.lang.String r2 = "live.intent.extra.EXTRA_VS_MATCH_ID"
                                long r9 = r4.getLong(r2, r0)
                                X.1DhA r12 = new X.1DhA
                                r12.<init>()
                                r6.tryGetReplayRoom(r7, r9, r11, r12)
                            La2:
                                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                                goto L24
                            La5:
                                r4 = move-exception
                                java.lang.String r3 = "java/lang/Exception"
                                java.lang.String r2 = "1"
                                java.lang.String r1 = "c.s.a.u.aw.l.sce.act.ta.vs.vss4"
                                java.lang.String r0 = "isenarep4"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                                java.lang.String r0 = "enable replay not int or float"
                                java.lang.String r2 = O.O.C(r0, r6)
                                r1 = 6
                                java.lang.String r0 = "VsSceneBusiness"
                                X.C1EWD.LIZJ(r1, r0, r2)
                            Lbd:
                                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                                goto L24
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C2266631Dgw.run():void");
                        }

                        {
                            this.LJI = c04o0;
                            this.LJII = c2266721Dh5;
                            this.LJIIIZ = i;
                        }
                    });
                    C0BC0<C1161304Zk, C2266651Dgy> c0bc04 = new C0BC0<C1161304Zk, C2266651Dgy>() { // from class: X.1Dgr
                        @Override // X.InterfaceC2270431Dn4
                        public final String taskID() {
                            return "FinishRoomInitTask";
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final LiveTaskType taskType() {
                            return LiveTaskType.MAIN;
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final void run() {
                            int iHashCode;
                            LifecycleOwner lifecycleOwner;
                            String str;
                            Iterator<C063W> it = C063V.LIZ.iterator();
                            while (it.hasNext()) {
                                it.next().LJJIJ();
                            }
                            ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(ILiveService.class);
                            if (iLiveService != null) {
                                iLiveService.getVideoFloatManager();
                            }
                            C1161304Zk c1161304ZkLJI = LJI();
                            C2266641Dgx c2266641Dgx = LJ().LJII;
                            if (c2266641Dgx != null) {
                                c2266641Dgx.LIZ(c1161304ZkLJI.LJIIJJI, c1161304ZkLJI.LJFF(), LJ());
                            }
                            Activity activity = LJI().LJIIJJI;
                            int iHashCode2 = 0;
                            if (activity != null) {
                                iHashCode = activity.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            C787810Uoa.LIZJ(iHashCode, ConvertPageType.LIVE_PAGE);
                            FragmentActivity fragmentActivity = (FragmentActivity) c1161304ZkLJI.LJIIJJI;
                            Bundle bundleLJFF = c1161304ZkLJI.LJFF();
                            String strLIZJ = C2266661Dgz.LIZJ(c1161304ZkLJI.LJFF());
                            String strLIZLLL = C2266661Dgz.LIZLLL(c1161304ZkLJI.LJFF());
                            long jLJI = c1161304ZkLJI.LJI();
                            Lazy lazy = ServiceCache.LIZ;
                            ServiceCache.LIZJ(ILiveSDKService.class, false);
                            if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService() != null) {
                                HashMap map = new HashMap();
                                map.put("enter_from_merge", strLIZJ);
                                map.put("enter_method", strLIZLLL);
                                map.put("room_id", String.valueOf(jLJI));
                                if (bundleLJFF != null) {
                                    if (bundleLJFF.getBoolean("live.intent.extra.is_game_live", false)) {
                                        str = "game_live";
                                    } else {
                                        str = "default";
                                    }
                                    map.put(Scene.SCENE_SERVICE, str);
                                }
                                ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService().startPreviewCardConditionMonitor(fragmentActivity, map);
                                ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService().startPreviewExitGuideConditionMonitor(fragmentActivity, map);
                            }
                            EventBusWrapper.post(C2267001DhX.LIZ);
                            Activity activity2 = c1161304ZkLJI.LJIIJJI;
                            if (activity2 != null) {
                                iHashCode2 = activity2.hashCode();
                            }
                            ComponentCallbacks2 componentCallbacks2 = c1161304ZkLJI.LJIIJJI;
                            if (componentCallbacks2 instanceof LifecycleOwner) {
                                lifecycleOwner = (LifecycleOwner) componentCallbacks2;
                            } else {
                                lifecycleOwner = null;
                            }
                            if (Live.getService() != null && Live.getService().getLiveGiftPlayControllerManager() != null) {
                                Live.getService().getLiveGiftPlayControllerManager().LIZIZ(iHashCode2, lifecycleOwner);
                            }
                            C2266651Dgy c2266651DgyLJ = LJ();
                            if (C912940Zkv.LIZJ() != null) {
                                c2266651DgyLJ.LJIIIZ.add(C912940Zkv.LIZJ().getRxBus().LIZIZ(JumpFromOutsideLiveAdEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49(c2266651DgyLJ, 89)));
                            }
                            C2266641Dgx c2266641Dgx2 = LJ().LJII;
                            if (c2266641Dgx2 != null) {
                                Activity activity3 = c1161304ZkLJI.LJIIJJI;
                                Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type android.app.Activity");
                                C2266651Dgy c2266651DgyLJ2 = LJ();
                                if (C912940Zkv.LIZJ() != null) {
                                    c2266651DgyLJ2.LJIIIZ.add(C912940Zkv.LIZJ().getRxBus().LIZIZ(ShareCompleteEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS293S0200000_49(c2266641Dgx2, activity3, 4)));
                                }
                            }
                        }
                    };
                    ?? r05 = this.a;
                    if (r05 != 0) {
                        c0bc04.LJFF = r05;
                    }
                    arrayList.add(c0bc04);
                    return arrayList;
                }
            };
            C04Q7<C2266901DhN> c04q72 = new C04Q7<C2266901DhN>() { // from class: X.1Dh8
                @Override // X.C04Q5
                public final LiveContext LIZIZ() {
                    return new C2266901DhN();
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
                @Override // X.C04Q7
                public final List<C0BC0<C1161304Zk, ?>> LJIIIIZZ(C1161304Zk context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    ArrayList arrayList = new ArrayList();
                    C0BC0<C1161304Zk, C2266901DhN> c0bc0 = new C0BC0<C1161304Zk, C2266901DhN>() { // from class: X.1Dh3
                        @Override // X.InterfaceC2270431Dn4
                        public final String taskID() {
                            return "TechPreloadInitTask";
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final LiveTaskType taskType() {
                            return LiveTaskType.MAIN;
                        }

                        @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
                        public final List<String> LIZLLL() {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add("BootSession_BootSessionCommonParamsTask");
                            return arrayList2;
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final void run() {
                            final Activity activity;
                            Intent intent;
                            Activity activity2;
                            final C1161304Zk c1161304ZkLJI = LJI();
                            C2266901DhN c2266901DhNLJ = LJ();
                            C1161304Zk c1161304ZkLJI2 = LJI();
                            Bundle bundle2 = null;
                            if (c1161304ZkLJI2 != null) {
                                activity = c1161304ZkLJI2.LJIIJJI;
                            } else {
                                activity = null;
                            }
                            if (c2266901DhNLJ.LIZJ == null) {
                                c2266901DhNLJ.LIZJ = C1220930hlg.LJIIJ(8, true, new InterfaceC1220940hlh() { // from class: X.1DhE
                                    @Override // X.InterfaceC1220940hlh
                                    public final Context LIZIZ() {
                                        return activity;
                                    }

                                    @Override // X.InterfaceC1220940hlh
                                    public final LayoutInflater LIZ() {
                                        return activity.getLayoutInflater();
                                    }

                                    @Override // X.InterfaceC1220940hlh
                                    public final Resources LIZJ() {
                                        C2266931DhQ c2266931DhQ = ((C2266651Dgy) c1161304ZkLJI.LIZIZ("SessionDataConst_play_activity_common_context")).LJFF;
                                        if (c2266931DhQ == null) {
                                            return null;
                                        }
                                        return super/*androidx.appcompat.app.AppCompatActivity*/.getResources();
                                    }

                                    @Override // X.InterfaceC1220940hlh
                                    public final Resources.Theme LIZLLL() {
                                        C2266931DhQ c2266931DhQ = ((C2266651Dgy) c1161304ZkLJI.LIZIZ("SessionDataConst_play_activity_common_context")).LJFF;
                                        if (c2266931DhQ == null) {
                                            return null;
                                        }
                                        return super/*android.app.Activity*/.getTheme();
                                    }
                                });
                            }
                            C1161304Zk c1161304ZkLJI3 = LJI();
                            if (c1161304ZkLJI3 != null && (activity2 = c1161304ZkLJI3.LJIIJJI) != null) {
                                intent = activity2.getIntent();
                            } else {
                                intent = null;
                            }
                            C1161304Zk c1161304ZkLJI4 = LJI();
                            if (c1161304ZkLJI4 != null) {
                                bundle2 = c1161304ZkLJI4.LJIIIIZZ;
                            }
                            String stringExtra = intent.getStringExtra("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO");
                            if (!TextUtils.isEmpty(stringExtra)) {
                                if (bundle2 != null) {
                                    bundle2.putString("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO", stringExtra);
                                } else {
                                    return;
                                }
                            } else if (bundle2 == null) {
                                return;
                            }
                            bundle2.putInt("live.intent.extra.EXTRA_VR_GYRO_STATUS", VRGyroStatusExperiment.INSTANCE.getVrGyroStatus());
                        }
                    };
                    ?? r0 = this.a;
                    if (r0 != 0) {
                        c0bc0.LJFF = r0;
                    }
                    arrayList.add(c0bc0);
                    return arrayList;
                }

                @Override // X.C04Q7
                public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (C633370Om4.LIZ.getValue().booleanValue()) {
                        int i = LiveDaemonServiceHelper.LIZ;
                        ALogger.i("LiveDaemonServiceHelper", "LiveRoomCrashRecover enter room");
                        LiveDaemonServiceHelper.LJII = true;
                        if (!LiveDaemonServiceHelper.LJIIIZ && !LiveDaemonServiceHelper.LJIIIIZZ) {
                            LiveDaemonServiceHelper.LJIIIIZZ = true;
                            QmiHandler.removeCallbacks2(LiveDaemonServiceHelper.LIZ(), (Runnable) LiveDaemonServiceHelper.LJI.getValue());
                            LiveDaemonServiceHelper.LIZ().postDelayed((Runnable) LiveDaemonServiceHelper.LJ.getValue(), 60000L);
                            return null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isBindDaemonService:");
                        sb.append(LiveDaemonServiceHelper.LJIIIZ);
                        sb.append(",isBindingDaemonService:");
                        sb.append(LiveDaemonServiceHelper.LJIIIIZZ);
                        ALogger.i("LiveDaemonServiceHelper", StringBuilderCache.release(sb));
                        return null;
                    }
                    return null;
                }

                /* JADX WARN: Type inference failed for: r0v5, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
                @Override // X.C04Q7
                public final List<C0BC0<C1161304Zk, ?>> LJI(C1161304Zk context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (C633370Om4.LIZ.getValue().booleanValue()) {
                        int i = LiveDaemonServiceHelper.LIZ;
                        ALogger.i("LiveDaemonServiceHelper", "exit room");
                        LiveDaemonServiceHelper.LJII = false;
                        LiveDaemonServiceHelper.LIZ = 0;
                        QmiHandler.removeCallbacks2(LiveDaemonServiceHelper.LIZ(), (Runnable) LiveDaemonServiceHelper.LJ.getValue());
                        QmiHandler.removeCallbacks2(LiveDaemonServiceHelper.LIZ(), (Runnable) LiveDaemonServiceHelper.LJFF.getValue());
                        LiveDaemonServiceHelper.LJIIIIZZ = false;
                        if (LiveDaemonServiceHelper.LIZIZ > 0) {
                            LiveDaemonServiceHelper.LIZ().postDelayed((Runnable) LiveDaemonServiceHelper.LJI.getValue(), Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    C0BC0<C1161304Zk, C2266901DhN> c0bc0 = new C0BC0<C1161304Zk, C2266901DhN>() { // from class: X.1Dh7
                        @Override // X.InterfaceC2270431Dn4
                        public final String taskID() {
                            return "TechPreloadInitTask";
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final LiveTaskType taskType() {
                            return LiveTaskType.MAIN;
                        }

                        @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
                        public final List<String> LIZLLL() {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add("PlayActivityOnDestroyTask");
                            return arrayList2;
                        }

                        @Override // X.InterfaceC2270431Dn4
                        public final void run() {
                            C1220930hlg.LJIIJJI(LJ().LIZJ);
                            Iterator<C063W> it = C063V.LIZ.iterator();
                            while (it.hasNext()) {
                                it.next().LJJIIJZLJL();
                            }
                        }
                    };
                    ?? r0 = this.a;
                    if (r0 != 0) {
                        c0bc0.LJFF = r0;
                    }
                    arrayList.add(c0bc0);
                    return arrayList;
                }
            };
            C1161304Zk context = this.e.getContext();
            this.d = context;
            context.LIZJ = true;
            C2266651Dgy c2266651Dgy = (C2266651Dgy) c04q7.a;
            this.f = c2266651Dgy;
            this.g = (C2266901DhN) c04q72.a;
            c2266651Dgy.LIZJ = getIntent();
            this.f.LJFF = new C2266931DhQ(this);
            ArrayList arrayList = new ArrayList();
            arrayList.add(c04q7);
            arrayList.add(c04q72);
            C1161304Zk c1161304Zk = this.d;
            c1161304Zk.LJIIIIZZ = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
            c1161304Zk.LIZLLL = longExtra;
            c1161304Zk.LJIIJJI = this;
            c1161304Zk.LJIIZILJ = new C2266801DhD(this);
            this.e.addBusinessUnit(arrayList);
            this.e.transition(LiveSessionState.SESSION_PRE_START_CREATE);
            C04O0 c04o0 = this.h;
            if (c04o0 != null) {
                c04o0.LIZ = Boolean.TRUE;
            }
            String strValueOf = String.valueOf(this.d.LIZLLL);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LivePlayActivityV2:");
            sb.append(hashCode());
            LiveFeedMainMonitor.printFeedLog("room", "playActivity$onCreate", strValueOf, "", StringBuilderCache.release(sb), "");
        }
    }

    @Subscribe
    public void onPublishStatusUpdate(C16EX c16ex) {
        InterfaceC282640Avj interfaceC282640Avj = ((C1161404Zl) this.d).LJIJJLI;
        if (interfaceC282640Avj == null) {
            interfaceC282640Avj = null;
        }
        if (Live.getService() != null) {
            int i = c16ex.LIZ;
            if (i == 2) {
                Live.getService().changePublishStatus(ILiveRecordService.PublishStatus.PUBLISH_START, 0);
                return;
            }
            if (i == 10) {
                Live.getService().changePublishStatus(ILiveRecordService.PublishStatus.PUBLISH_FINISH, 100);
                if (!TextUtils.equals("live_duet", c16ex.LJIILIIL) || LiveAdOuterService.LJIIL() == null || interfaceC282640Avj == null || interfaceC282640Avj.getRealAction().getCurrentFragment() == null || interfaceC282640Avj.getRealAction().getCurrentFragment().getRealAction().getCurRoom() == null) {
                    return;
                }
                LiveAdOuterService.LJIIL().LIZJ(interfaceC282640Avj.getRealAction().getCurrentFragment().getRealAction().getCurRoom().getId(), this);
                return;
            }
            if (i != 9) {
                return;
            }
            Live.getService().changePublishStatus(ILiveRecordService.PublishStatus.PUBLISH_FAILED, 0);
            boolean z = c16ex.LJFF;
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
            if (iExternalService == null) {
                return;
            }
            iExternalService.publishService().showUploadRecoverIfNeed(null, z, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0208  */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [X.04Zk, X.04Zl] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v30 */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNewIntent(android.content.Intent r29) {
        /*
            Method dump skipped, instructions count: 1096
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.LivePlayActivityV2.onNewIntent(android.content.Intent):void");
    }

    @Override // X.InterfaceC20520815Bj
    public final void onPublishServiceConnected(String str, Object obj) {
        PublishSceneBusiness.LIZ(str);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        Iterator<InterfaceC714370RtQ> it = this.f.LJIIL.iterator();
        while (true) {
            if (it.hasNext()) {
                InterfaceC714370RtQ next = it.next();
                if (next != null && next.onKeyDown(i, keyEvent)) {
                    break;
                }
            } else if (Live.getService() != null) {
                boolean zLIZIZ = ((C06AB) Live.getService().eventService()).LIZIZ(i, keyEvent);
                if (zLIZIZ && (i == 25 || i == 24)) {
                    return zLIZIZ;
                }
                return super.onKeyDown(i, keyEvent);
            }
        }
        return true;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper
    public final void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        super.onApplyThemeResource(theme, i, z);
        C2266901DhN c2266901DhN = this.g;
        if (c2266901DhN != null) {
            C1220930hlg.LJII(c2266901DhN.LIZJ);
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        C2266961DhT c2266961DhT;
        String stringExtra;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        C2266651Dgy c2266651Dgy = this.f;
        if (c2266651Dgy != null && (c2266961DhT = c2266651Dgy.LJJI) != null) {
            ActivityResultListener activityResultListener = c2266961DhT.LIZ.LJ().LJIIJJI;
            if (activityResultListener != null) {
                activityResultListener.onActivityResult(i, i2, intent);
            }
            if (i == 8 && i2 == 9) {
                FragmentActivity fragmentActivity = null;
                if (intent != null) {
                    stringExtra = intent.getStringExtra("live_capture_responce");
                } else {
                    stringExtra = null;
                }
                if (TextUtils.equals("publish", stringExtra)) {
                    Activity activity = c2266961DhT.LIZ.LJI().LJIIJJI;
                    if (activity instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) activity;
                    }
                    PublishSceneBusiness.LIZIZ(fragmentActivity, intent);
                } else if (TextUtils.equals("draft", stringExtra)) {
                    DmtToast.makeNeutralToast(c2266961DhT.LIZ.LJI().LJIIJJI, R.string.__res_0x7f115333).show();
                    Live.getService().changePublishStatus(ILiveRecordService.PublishStatus.SAVE_DRAFT_SUCCESS, 0);
                }
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
