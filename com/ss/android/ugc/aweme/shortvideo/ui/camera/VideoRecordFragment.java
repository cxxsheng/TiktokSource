package com.ss.android.ugc.aweme.shortvideo.ui.camera;

import X.AbstractActivityC706820RhF;
import X.C0R12;
import X.C0RZ7;
import X.C0RZS;
import X.C1338160kol;
import X.C1339120kqJ;
import X.C1383480lzr;
import X.C1G59;
import X.C2268221DjV;
import X.C2273771DsS;
import X.C2273791DsU;
import X.C2274581Dtl;
import X.C2317371Fga;
import X.C512070Jvu;
import X.C690170QvU;
import X.C702060RYz;
import X.C706770RhA;
import X.C788130Up6;
import X.HandlerC276560Alv;
import X.InterfaceC1853410yDo;
import X.InterfaceC2274211DtA;
import X.InterfaceC2274241DtD;
import X.InterfaceC2274321DtL;
import X.InterfaceC2274331DtM;
import X.InterfaceC2274341DtN;
import X.InterfaceC2274351DtO;
import X.InterfaceC2274361DtP;
import X.InterfaceC2274371DtQ;
import X.InterfaceC2274381DtR;
import X.InterfaceC2274391DtS;
import X.InterfaceC2274401DtT;
import X.InterfaceC2274411DtU;
import X.InterfaceC2274421DtV;
import X.InterfaceC2274431DtW;
import X.InterfaceC694480R5v;
import X.InterfaceC694490R5w;
import X.InterfaceC765020Tsv;
import X.ViewTreeObserverOnDrawListenerC2274501Dtd;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ReportFragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.ability.IRecordFragmentAbility;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalUtilService;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.services.recording.IVideoRecordDataCallback;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordFragment;
import com.ss.android.ugc.aweme.simkit.SimKitService;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class VideoRecordFragment extends CommonPageFragment implements InterfaceC1853410yDo, InterfaceC694490R5w, InterfaceC2274241DtD, IVideoRecordDataCallback {
    public static final C2274581Dtl Companion = new Object() { // from class: X.1Dtl
    };
    public Boolean currentNotResumeMain;
    public View currentView;
    public Intent inIntent;
    public boolean initialized;
    public boolean isShowing;
    public int naviHeightNow;
    public Bundle savedInstanceState;
    public VideoRecordScene videoRecordScene;
    public boolean viewCreated;
    public final Lazy handler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 433));
    public final Lazy activityDelegate$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(158));
    public final Lazy logicDelegate$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(BalanceExecutionNormalLow.ID));
    public final Lazy lifecycleDispatcher$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(159));
    public final Lazy recordFragmentAbility$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 620));
    public final ViewTreeObserverOnDrawListenerC2274501Dtd animationOnDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: X.1Dtd
        public boolean a;

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            if (this.a) {
                return;
            }
            this.a = true;
            VideoRecordFragment videoRecordFragment = this.b;
            View view = videoRecordFragment.currentView;
            if (view != null) {
                videoRecordFragment.realStartEnterAnimation(view);
            }
            if (this.b.getView() == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "VideoRecordFragment$animationOnDrawListener$1_onDraw");
                final VideoRecordFragment videoRecordFragment2 = this.b;
                transmitHandler.post(new Runnable() { // from class: X.1Dtg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        videoRecordFragment2.removeOnDrawListener(this);
                    }
                });
                return;
            }
            HandlerC276560Alv handler = this.b.getHandler();
            final VideoRecordFragment videoRecordFragment3 = this.b;
            handler.post(new Runnable() { // from class: X.1Dth
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    videoRecordFragment3.removeOnDrawListener(this);
                }
            });
        }
    };
    public final View.OnLayoutChangeListener mOnLayoutListener = new View.OnLayoutChangeListener() { // from class: X.1Dte
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            boolean z;
            int i9 = i3 - i;
            int i10 = i7 - i5;
            if (i9 != i10) {
                z = true;
            } else {
                z = false;
            }
            if (i4 == i8 && !z) {
                return;
            }
            int iLJFF = C706770RhA.LJFF(this.a.requireContext());
            VideoRecordFragment videoRecordFragment = this.a;
            if (videoRecordFragment.naviHeightNow != iLJFF || z) {
                videoRecordFragment.naviHeightNow = iLJFF;
                AVScreenAdaptPresenter.LIZ.LJFF(iLJFF);
                this.a.modifyUIDependOnPlan();
            }
            if (i9 != i10) {
                this.a.modifyScreenWidth();
            }
        }
    };
    public final Lazy exitAnimationTimeout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 219));
    public boolean isFirstOnResume = true;
    public boolean isFirstOnStart = true;

    private final void modifyUIForAllPlans(int i, int i2) {
    }

    @Override // X.InterfaceC2274341DtN
    public boolean dispatchTouchEvent(MotionEvent ev, InterfaceC2274341DtN interfaceC2274341DtN) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/ui/camera/VideoRecordFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VideoRecordFragment";
    }

    @Override // X.InterfaceC1853410yDo
    public String getTetrisPageName() {
        return "page_record";
    }

    public final void modifyScreenWidth() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_shortvideo_ui_camera_VideoRecordFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC2274211DtA
    public void onActivityResult(int i, int i2, Intent intent, InterfaceC2274211DtA interfaceC2274211DtA, Object obj) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_shortvideo_ui_camera_VideoRecordFragment_fork_by_sceneContext_onActivityResult(i, i2, intent, interfaceC2274211DtA, obj);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC2274381DtR
    public void onNewIntent(Intent intent, InterfaceC2274381DtR interfaceC2274381DtR) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.InterfaceC2274401DtT
    public boolean onTouchEvent(MotionEvent ev, InterfaceC2274401DtT interfaceC2274401DtT) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return false;
    }

    @Override // X.InterfaceC2274431DtW
    public void onTrimMemory(int i, InterfaceC2274431DtW interfaceC2274431DtW) {
    }

    public final boolean isShowingFragment() {
        return this.isShowing;
    }

    private final void modifyDisplayView() {
        getLogicDelegate().Mi();
    }

    @Override // X.InterfaceC694490R5w
    /* renamed from: getActivityDelegate, reason: collision with other method in class */
    public InterfaceC2274241DtD mo975getActivityDelegate() {
        return getActivityDelegate();
    }

    @Override // X.InterfaceC694490R5w
    /* renamed from: getLogicDelegate, reason: collision with other method in class */
    public InterfaceC694480R5v mo976getLogicDelegate() {
        return getLogicDelegate();
    }

    public final void modifyUIDependOnPlan() {
        modifyDisplayView();
        modifyTopAndBottomUI();
    }

    private final ActivityCallbackRegisterLogicComponent getActivityDelegate() {
        return (ActivityCallbackRegisterLogicComponent) this.activityDelegate$delegate.getValue();
    }

    private final C2273771DsS getLifecycleDispatcher() {
        return (C2273771DsS) this.lifecycleDispatcher$delegate.getValue();
    }

    private final RecordLogicCallbackComponent getLogicDelegate() {
        return (RecordLogicCallbackComponent) this.logicDelegate$delegate.getValue();
    }

    public final Runnable getExitAnimationTimeout() {
        return (Runnable) this.exitAnimationTimeout$delegate.getValue();
    }

    public final HandlerC276560Alv getHandler() {
        return (HandlerC276560Alv) this.handler$delegate.getValue();
    }

    public final IRecordFragmentAbility getRecordFragmentAbility() {
        return (IRecordFragmentAbility) this.recordFragmentAbility$delegate.getValue();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onStop() {
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "onStop: ");
        super.onStop();
        C2317371Fga.LJJIJIIJIL = false;
    }

    private final void initDataPreparedCallback() {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initDataPreparedCallback with fragment:");
        sb.append(this);
        C1G59.LJIILJJIL(c1339120kqJ, "VideoRecordFragment", StringBuilderCache.release(sb));
        C702060RYz.LIZLLL = new C0RZ7() { // from class: X.1Dtb
            @Override // X.C0RZ7
            public final void LIZ(Activity activity) {
                FragmentActivity fragmentActivity;
                C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "DataPreparedCallback onCanceled: ");
                IRecordFragmentAbility recordFragmentAbility = this.LIZ.getRecordFragmentAbility();
                if (recordFragmentAbility != null) {
                    recordFragmentAbility.JF0(true);
                    recordFragmentAbility.updateMainRootViewPagerVisibility(true);
                }
                VideoRecordFragment videoRecordFragment = this.LIZ;
                videoRecordFragment.isShowing = false;
                if (activity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activity;
                } else {
                    fragmentActivity = null;
                }
                videoRecordFragment.realRemoveFragment(fragmentActivity, false);
            }

            @Override // X.C0RZ7
            public final void LIZIZ(Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DataPreparedCallback onPrepared: isShowing:");
                sb2.append(this.LIZ.isShowing);
                C1G59.LJIILJJIL(c1339120kqJ2, "VideoRecordFragment", StringBuilderCache.release(sb2));
                VideoRecordFragment videoRecordFragment = this.LIZ;
                if (!videoRecordFragment.isShowing) {
                    videoRecordFragment.initWithData(intent);
                }
            }
        };
    }

    private final void checkFlashMobBottomSheetOnShow() {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        String qualifiedName = C1338160kol.LIZIZ.LIZLLL().getQualifiedName();
        if (qualifiedName != null && (activity = getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(qualifiedName)) != null) {
            checkFlashMobBottomSheet(null, fragmentFindFragmentByTag);
        }
    }

    private final boolean isRecordingActivityOnTop() {
        String name;
        Class mainActivityClass;
        Activity[] activityStack = ActivityStack.getActivityStack();
        if (activityStack != null) {
            for (Activity activity : activityStack) {
                if (activity != null) {
                    IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
                    if (iMainServiceCreateIMainServicebyMonsterPlugin != null && (mainActivityClass = iMainServiceCreateIMainServicebyMonsterPlugin.getMainActivityClass()) != null) {
                        name = mainActivityClass.getName();
                    } else {
                        name = null;
                    }
                    if (TextUtils.equals(name, activity.getClass().getName())) {
                        return true;
                    }
                    if (!(activity instanceof AbstractActivityC706820RhF)) {
                        return false;
                    }
                }
            }
        }
        return false;
    }

    private final void modifyTopAndBottomUI() {
        switch (AVScreenAdaptPresenter.LIZ.LJIIIZ()) {
            case 1:
            case 4:
                modifyTopUI(true);
                modifyBottomUI(true);
                break;
            case 2:
            case 5:
                modifyTopUI(false);
                modifyBottomUI(true);
                break;
            case 3:
            case 6:
                modifyTopUI(true);
                modifyBottomUI(false);
                break;
            default:
                modifyTopUI(false);
                modifyBottomUI(false);
                break;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        C0RZS c0rzsLJIILLIIL;
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "onDestroy: ");
        C2317371Fga.LJI(false);
        super.onDestroy();
        C690170QvU.LIZIZ(null);
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null) {
            c0rzsLJIILLIIL.setActivityLogicDelegate(null);
        }
        View view = getView();
        if (view != null) {
            view.removeOnLayoutChangeListener(this.mOnLayoutListener);
        }
        this.inIntent = null;
        this.currentNotResumeMain = null;
        C702060RYz.LIZLLL = null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        ScrollableViewPager viewPager;
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "onPause: ");
        super.onPause();
        C2317371Fga.LJJIJIIJIL = false;
        View view = getView();
        if (view != null) {
            view.setImportantForAccessibility(4);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C788130Up6.LIZ.getClass();
            IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, activity);
            if (iScrollSwitchAbility != null && (viewPager = iScrollSwitchAbility.getViewPager()) != null) {
                viewPager.setImportantForAccessibility(1);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.1Dtd] */
    public VideoRecordFragment() {
        initDataPreparedCallback();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public void onStart() {
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "onStart: ");
        if (FixCameraPerformanceStatistic.LIZ()) {
            PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
            perfStepMonitor.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(297));
            perfStepMonitor.path("creative_tools_pref_path_effect_record_first_frame", AFLambdaS371S0000000_16.get$arr$(298));
            perfStepMonitor.path("creative_tools_pref_path_music_record_first_frame", AFLambdaS371S0000000_16.get$arr$(299));
        }
        super.onStart();
        if (this.isFirstOnStart) {
            this.isFirstOnStart = false;
            modifyUIForAllPlans(C706770RhA.LJIILIIL(requireContext()), AVScreenAdaptPresenter.LIZ.LJIILJJIL(null));
        }
    }

    private final void changeFragment() {
        ViewGroup viewGroup;
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        C1G59.LJIILJJIL(c1339120kqJ, "VideoRecordFragment", "changeFragment: ");
        VideoRecordScene videoRecordScene = this.videoRecordScene;
        C2273791DsU c2273791DsU = null;
        if (videoRecordScene == null) {
            C1G59.LJIILJJIL(c1339120kqJ, "VideoRecordFragment", "changeFragment scene is null");
            CreativeMonitorExperiment.LIZLLL(null, 1, "changeFragment scene is null");
            return;
        }
        if (this.initialized) {
            C1G59.LJIILJJIL(c1339120kqJ, "VideoRecordFragment", "changeFragment already initialized");
            CreativeMonitorExperiment.LIZLLL(null, 1, "changeFragment already initialized");
            return;
        }
        this.isShowing = true;
        View view = getView();
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            C2273771DsS lifecycleDispatcher = getLifecycleDispatcher();
            Bundle bundle = this.savedInstanceState;
            ALambdaS880S0100000_49 aLambdaS880S0100000_49 = new ALambdaS880S0100000_49(this, 218);
            lifecycleDispatcher.getClass();
            if (!lifecycleDispatcher.a) {
                lifecycleDispatcher.l = bundle;
                lifecycleDispatcher.k = videoRecordScene;
                lifecycleDispatcher.f4752m = aLambdaS880S0100000_49;
                if (viewGroup instanceof C2273791DsU) {
                    c2273791DsU = (C2273791DsU) viewGroup;
                }
                lifecycleDispatcher.j = c2273791DsU;
                lifecycleDispatcher.LIZ();
                getLifecycle().addObserver(lifecycleDispatcher);
                lifecycleDispatcher.a = true;
            }
            SimKitService.INSTANCE().getConfig().getCommonConfig().getSuperResolutionStrategy().releaseTextureRender();
            C2317371Fga.LJJIJIIJIL = true;
            C2317371Fga.LJI(true);
            this.initialized = true;
            showEnterAnimation(viewGroup);
            return;
        }
        C1G59.LJIILJJIL(c1339120kqJ, "VideoRecordFragment", "changeFragment root null");
        CreativeMonitorExperiment.LIZLLL(null, 1, "changeFragment root null");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        ScrollableViewPager viewPager;
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "onResume: ");
        if (FixCameraPerformanceStatistic.LIZ()) {
            PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
            perfStepMonitor.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(294));
            perfStepMonitor.path("creative_tools_pref_path_effect_record_first_frame", AFLambdaS371S0000000_16.get$arr$(295));
            perfStepMonitor.path("creative_tools_pref_path_music_record_first_frame", AFLambdaS371S0000000_16.get$arr$(296));
        }
        super.onResume();
        C2317371Fga.LJJIJIIJIL = true;
        if (this.isFirstOnResume) {
            this.isFirstOnResume = false;
            int iLJFF = C706770RhA.LJFF(requireContext());
            this.naviHeightNow = iLJFF;
            AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
            if (iLJFF != aVScreenAdaptPresenter.LJIIIIZZ()) {
                aVScreenAdaptPresenter.LJFF(this.naviHeightNow);
            }
            modifyUIDependOnPlan();
            enableMonitorLayoutChange(true);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C788130Up6.LIZ.getClass();
            IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, activity);
            if (iScrollSwitchAbility != null && (viewPager = iScrollSwitchAbility.getViewPager()) != null) {
                viewPager.setImportantForAccessibility(4);
            }
        }
        View view = getView();
        if (view != null) {
            view.setImportantForAccessibility(1);
        }
        View view2 = getView();
        if (view2 != null) {
            view2.performAccessibilityAction(64, null);
        }
    }

    private final void modifyTopUI(boolean z) {
        getLogicDelegate().Di(z);
    }

    @Override // X.InterfaceC1853410yDo
    public Fragment getFragmentByName(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return null;
    }

    @Override // X.InterfaceC2274421DtV
    public boolean onBackPressed(InterfaceC2274421DtV interfaceC2274421DtV) {
        finish(this);
        return true;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        getActivityDelegate().onConfigurationChanged(newConfig, this);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        getActivityDelegate().onSaveInstanceState(outState, this);
    }

    private final void enableMonitorLayoutChange(boolean z) {
        if (z) {
            View view = getView();
            if (view != null) {
                view.addOnLayoutChangeListener(this.mOnLayoutListener);
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 == null) {
            return;
        }
        view2.removeOnLayoutChangeListener(this.mOnLayoutListener);
    }

    private final void modifyBottomUI(boolean z) {
        if (SlideSlipBottomStickerExperiment.LIZ()) {
            getLogicDelegate().Ci(true, false);
        } else {
            getLogicDelegate().Ci(z, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IVideoRecordDataCallback
    public void initWithData(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.inIntent = intent;
        this.videoRecordScene = new VideoRecordScene(getActivityDelegate(), getLogicDelegate(), intent, this);
        if (this.viewCreated) {
            changeFragment();
        }
    }

    @Override // X.InterfaceC2274411DtU
    public void onEnterAnimationComplete(InterfaceC2274411DtU interfaceC2274411DtU) {
        getLifecycleDispatcher().LJFF(true);
        checkFlashMobBottomSheetOnShow();
        getHandler().postDelayed(new Runnable() { // from class: X.1Dtk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IRecordFragmentAbility recordFragmentAbility = this.a.getRecordFragmentAbility();
                if (recordFragmentAbility != null) {
                    recordFragmentAbility.mu0();
                }
            }
        }, 300L);
    }

    private final void enterAnimationEnd(View view) {
        if (getView() == null || isRemoving() || isDetached() || isDestroyed() || !isAdded() || checkFragmentVisibility(view)) {
            return;
        }
        view.setVisibility(0);
        view.clearAnimation();
        IRecordFragmentAbility recordFragmentAbility = getRecordFragmentAbility();
        if (recordFragmentAbility != null) {
            recordFragmentAbility.JF0(false);
            recordFragmentAbility.updateMainRootViewPagerVisibility(false);
        }
        getActivityDelegate().onEnterAnimationComplete(this);
    }

    private final void showEnterAnimation(final View view) {
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "showEnterAnimation: ");
        view.setVisibility(0);
        this.currentView = view;
        realStartEnterAnimation(view);
        getHandler().postDelayed(new Runnable() { // from class: X.1Dtc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IExternalUtilService utilService;
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    VideoRecordFragment videoRecordFragment = this.a;
                    View view2 = view;
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                    if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (utilService = iIMServiceCreateIIMServicebyMonsterPlugin.getUtilService()) != null && utilService.isInChatRoot(activity)) {
                        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "checkFragmentVisibility but covered by im fragment");
                        videoRecordFragment.removeRecordFragment(view2, "VideoRecordFragment checkFragmentVisibility but covered by im fragment");
                    }
                }
            }
        }, 500L);
    }

    @Override // X.C0R12
    public void finish(C0R12 c0r12) {
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "finish: ");
        C2317371Fga.LJJIJIIJIL = false;
        C2317371Fga.LJI(false);
        IRecordFragmentAbility recordFragmentAbility = getRecordFragmentAbility();
        if (recordFragmentAbility != null) {
            recordFragmentAbility.JF0(true);
            recordFragmentAbility.updateMainRootViewPagerVisibility(true);
        }
        this.isShowing = false;
        View view = getView();
        if (view != null) {
            showExitAnimation(view, false);
        } else {
            realRemoveFragment(getActivity(), false);
        }
    }

    public final void removeOnDrawListener(ViewTreeObserver.OnDrawListener onDrawListener) {
        View view;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        View view2 = this.currentView;
        if (view2 != null && (viewTreeObserver2 = view2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver2, onDrawListener);
        }
        if (this.currentView == null && (view = getView()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver, onDrawListener);
        }
        View view3 = this.currentView;
        if (view3 != null) {
            checkFragmentVisibility(view3);
        }
        this.currentView = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if (r1.b4 == true) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean checkFragmentVisibility(android.view.View r7) {
        /*
            r6 = this;
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            java.lang.String r3 = "VideoRecordFragment"
            r4 = 0
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L25
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            if (r0 == 0) goto L42
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            if (r0 == 0) goto L42
            androidx.lifecycle.Lifecycle$State r1 = r0.getCurrentState()
            if (r1 == 0) goto L42
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.RESUMED
            boolean r0 = r1.isAtLeast(r0)
            if (r0 != r2) goto L42
        L25:
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            if (r0 == 0) goto L2f
            androidx.fragment.app.FragmentManager r4 = r0.getSupportFragmentManager()
        L2f:
            boolean r0 = r6.checkOtherFragment(r4)
            if (r0 == 0) goto L6d
            X.0kqJ r1 = X.C1339120kqJ.LIZIZ
            java.lang.String r0 = "checkFragmentVisibility but covered by other fragment"
            X.C1G59.LJIILJJIL(r1, r3, r0)
            java.lang.String r0 = "VideoRecordFragment checkFragmentVisibility but covered by other fragment"
            r6.removeRecordFragment(r7, r0)
            return r2
        L42:
            boolean r0 = r6.isRecordingActivityOnTop()
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordLogicCallbackComponent r0 = r6.getLogicDelegate()
            kotlin.Lazy r0 = r0.d
            java.lang.Object r1 = r0.getValue()
            X.0Qw7 r1 = (X.InterfaceC690560Qw7) r1
            boolean r0 = r1 instanceof X.C703880RcV
            if (r0 == 0) goto L25
            X.0RcV r1 = (X.C703880RcV) r1
            if (r1 == 0) goto L25
            boolean r0 = r1.b4
            if (r0 != r2) goto L25
        L60:
            X.0kqJ r1 = X.C1339120kqJ.LIZIZ
            java.lang.String r0 = "checkFragmentVisibility but activity not resumed"
            X.C1G59.LJIILJJIL(r1, r3, r0)
            java.lang.String r0 = "VideoRecordFragment checkFragmentVisibility but activity not resumed"
            r6.removeRecordFragment(r7, r0)
            return r2
        L6d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordFragment.checkFragmentVisibility(android.view.View):boolean");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C0RZS c0rzsLJIILLIIL;
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "onCreate: ");
        if (FixCameraPerformanceStatistic.LIZ()) {
            PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
            perfStepMonitor.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(289));
            perfStepMonitor.path("creative_tools_pref_path_effect_record_first_frame", AFLambdaS371S0000000_16.get$arr$(290));
            perfStepMonitor.pathStart("creative_tools_pref_path_album_icon_first_frame", AFLambdaS371S0000000_16.get$arr$(291));
            perfStepMonitor.path("creative_tools_pref_path_effect_icon_first_frame", AFLambdaS371S0000000_16.get$arr$(292));
            perfStepMonitor.path("creative_tools_pref_path_music_record_first_frame", AFLambdaS371S0000000_16.get$arr$(293));
        }
        super.onCreate(bundle);
        this.savedInstanceState = bundle;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (c0rzsLJIILLIIL = interfaceC765020TsvLIZ.LJIILLIIL()) != null) {
            c0rzsLJIILLIIL.setActivityLogicDelegate(this);
        }
        getLogicDelegate().M.observeForever(new C512070Jvu(new ALambdaS933S0100000_49(this, 239)));
        C690170QvU.LIZIZ(null);
    }

    public final void realStartEnterAnimation(View view) {
        if (getView() != null && !isRemoving() && !isDetached() && !isDestroyed() && isAdded()) {
            if (checkFragmentVisibility(view)) {
                return;
            }
            view.setVisibility(0);
            C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "realStartEnterAnimation");
            view.clearAnimation();
            view.setVisibility(0);
            IRecordFragmentAbility recordFragmentAbility = getRecordFragmentAbility();
            if (recordFragmentAbility != null) {
                recordFragmentAbility.JF0(false);
                recordFragmentAbility.updateMainRootViewPagerVisibility(false);
            }
            getActivityDelegate().onEnterAnimationComplete(this);
            return;
        }
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "realStartEnterAnimation not ready");
        CreativeMonitorExperiment.LIZLLL(null, 1, "realStartEnterAnimation not ready");
    }

    private final boolean checkOtherFragment(FragmentManager fragmentManager) {
        List<Fragment> fragments;
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
        IExternalUtilService utilService;
        FragmentActivity activity = getActivity();
        if (activity != null && (iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) != null && (utilService = iIMServiceCreateIIMServicebyMonsterPlugin.getUtilService()) != null && utilService.isInChatRoot(activity)) {
            return true;
        }
        Class<?> mainRootFragmentClass = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainRootFragmentClass();
        ICommentService iCommentService = (ICommentService) ServiceManager.get().getService(ICommentService.class);
        if (fragmentManager != null && (fragments = fragmentManager.getFragments()) != null) {
            for (Fragment fragment : fragments) {
                if (fragment.isAdded() && !fragment.isDetached() && !fragment.isHidden() && !fragment.isRemoving() && fragment.isVisible() && !(fragment instanceof VideoRecordFragment)) {
                    if (iCommentService != null) {
                        Intrinsics.checkNotNull(fragment);
                        if (iCommentService.isCommentListPageFragment(fragment)) {
                            Intrinsics.checkNotNull(fragment);
                            if (!iCommentService.isCommentListPageFragmentShowing(fragment)) {
                                continue;
                            }
                        }
                    }
                    if (!IPadMultiScreenDelegate.INSTANCE.isMultiSplitScreenOpen(getActivity()) && !mainRootFragmentClass.isAssignableFrom(fragment.getClass()) && !(fragment instanceof ReportFragment)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.ui.IOnKeyEvent
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return getActivityDelegate().onKeyDown(i, keyEvent, this);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.ui.IOnKeyEvent
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return getActivityDelegate().onKeyLongPress(i, keyEvent, this);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.ui.IOnKeyEvent
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return getActivityDelegate().onKeyUp(i, keyEvent, this);
    }

    private final void checkFlashMobBottomSheet(FragmentManager fragmentManager, Fragment fragment) {
        DialogFragment dialogFragment;
        if ((fragment instanceof AbsFlashMobDetailBottomSheet) && (dialogFragment = (DialogFragment) fragment) != null && dialogFragment.isAdded() && !dialogFragment.isRemoving()) {
            dialogFragment.dismissAllowingStateLoss();
        }
    }

    public final void exitAnimationEnd(View view, boolean z) {
        view.clearAnimation();
        view.setVisibility(8);
        this.currentNotResumeMain = null;
        realRemoveFragment(getActivity(), z);
    }

    @Override // X.InterfaceC2274331DtM
    public void onConfigurationChanged(Configuration newConfig, InterfaceC2274331DtM interfaceC2274331DtM) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
    }

    @Override // X.InterfaceC2274391DtS
    public void onSaveInstanceState(Bundle outState, InterfaceC2274391DtS interfaceC2274391DtS) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "onViewCreated: ");
        changeFragment();
        this.viewCreated = true;
    }

    public final void removeRecordFragment(View view, String str) {
        if (view != null) {
            view.setVisibility(8);
            view.clearAnimation();
        }
        IRecordFragmentAbility recordFragmentAbility = getRecordFragmentAbility();
        if (recordFragmentAbility != null) {
            recordFragmentAbility.JF0(true);
            recordFragmentAbility.updateMainRootViewPagerVisibility(true);
        }
        realRemoveFragment(getActivity(), false);
        CreativeMonitorExperiment.LIZLLL(null, 1, str);
    }

    public final void realRemoveFragment(final FragmentActivity fragmentActivity, final boolean z) {
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "realRemoveFragment");
        getLifecycleDispatcher().LJFF(false);
        C2317371Fga.LJJIJIIJIL = false;
        C2317371Fga.LJI(false);
        if (fragmentActivity != null) {
            MapModeKtxKt.runOnUiThread(fragmentActivity, 0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordFragment.realRemoveFragment.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (VideoRecordFragment.this.getRecordFragmentAbility() == null) {
                        C788130Up6 c788130Up6 = C788130Up6.LIZ;
                        FragmentActivity fragmentActivity2 = fragmentActivity;
                        c788130Up6.getClass();
                        IRecordFragmentAbility iRecordFragmentAbility = (IRecordFragmentAbility) C788130Up6.LJFF(IRecordFragmentAbility.class, fragmentActivity2);
                        if (iRecordFragmentAbility != null) {
                            iRecordFragmentAbility.removeRecordFragment(z);
                        }
                    } else {
                        IRecordFragmentAbility recordFragmentAbility = VideoRecordFragment.this.getRecordFragmentAbility();
                        if (recordFragmentAbility != null) {
                            recordFragmentAbility.removeRecordFragment(z);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (getView() != null) {
            getHandler().post(new Runnable() { // from class: X.1Dti
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IRecordFragmentAbility recordFragmentAbility = this.a.getRecordFragmentAbility();
                    if (recordFragmentAbility != null) {
                        recordFragmentAbility.removeRecordFragment(z);
                    }
                }
            });
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        C788130Up6.LIZ.getClass();
        IRecordFragmentAbility iRecordFragmentAbility = (IRecordFragmentAbility) C788130Up6.LJFF(IRecordFragmentAbility.class, activity);
        if (iRecordFragmentAbility == null) {
            return;
        }
        iRecordFragmentAbility.removeRecordFragment(z);
    }

    public final void showExitAnimation(final View view, final boolean z) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showExitAnimation durationConfig:");
        sb.append(300L);
        C1G59.LJIILJJIL(c1339120kqJ, "VideoRecordFragment", StringBuilderCache.release(sb));
        this.currentNotResumeMain = Boolean.valueOf(z);
        getHandler().postDelayed(getExitAnimationTimeout(), 2 * 300);
        view.setVisibility(0);
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setInterpolator(new C1383480lzr());
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1Dtf
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                QmiHandler.removeCallbacks2(this.a.getHandler(), this.a.getExitAnimationTimeout());
                this.a.exitAnimationEnd(view, z);
            }
        });
        view.startAnimation(translateAnimation);
    }

    @Override // X.InterfaceC2274351DtO
    public boolean onKeyDown(int i, KeyEvent keyEvent, InterfaceC2274351DtO interfaceC2274351DtO) {
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.InterfaceC2274361DtP
    public boolean onKeyLongPress(int i, KeyEvent keyEvent, InterfaceC2274361DtP interfaceC2274361DtP) {
        return super.onKeyLongPress(i, keyEvent);
    }

    @Override // X.InterfaceC2274371DtQ
    public boolean onKeyUp(int i, KeyEvent keyEvent, InterfaceC2274371DtQ interfaceC2274371DtQ) {
        return super.onKeyUp(i, keyEvent);
    }

    public void com_ss_android_ugc_aweme_shortvideo_ui_camera_VideoRecordFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        getActivityDelegate().onActivityResult(i, i2, intent, this, null);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "VideoRecordFragment", "onCreateView: ");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2273791DsU c2273791DsU = new C2273791DsU(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2273791DsU, new ViewGroup.LayoutParams(-1, -1));
        c2273791DsU.setKeepScreenOn(true);
        getLifecycleDispatcher().f = false;
        return c2273791DsU;
    }

    @Override // X.InterfaceC2274321DtL
    public void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults, InterfaceC2274321DtL interfaceC2274321DtL) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(i, permissions, grantResults);
    }

    public void com_ss_android_ugc_aweme_shortvideo_ui_camera_VideoRecordFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent, InterfaceC2274211DtA interfaceC2274211DtA, Object obj) {
        super.onActivityResult(i, i2, intent);
    }
}
