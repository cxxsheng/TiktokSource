package com.ss.android.ugc.aweme.shortvideo.ui.scan;

import X.AbstractC2274651Dts;
import X.AbstractC694000R3z;
import X.C0R12;
import X.C0R40;
import X.C0R7M;
import X.C0RAV;
import X.C0RB5;
import X.C0RB7;
import X.C0RBK;
import X.C0RIB;
import X.C0RIE;
import X.C0RII;
import X.C0RK6;
import X.C0RRW;
import X.C0RXU;
import X.C1278880jH9;
import X.C1496380ovx;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2301971Ewq;
import X.C2311791FUg;
import X.C2317371Fga;
import X.C429650GmG;
import X.C512220Jw9;
import X.C677990Qbq;
import X.C679200Qdn;
import X.C687690QrU;
import X.C690140QvR;
import X.C690170QvU;
import X.C690190QvW;
import X.C690300Qvh;
import X.C692300Qyv;
import X.C692320Qyx;
import X.C694510R5y;
import X.C697600RHv;
import X.C697720RIh;
import X.C700720RTv;
import X.C701330RWe;
import X.C701690RXo;
import X.C703930Rca;
import X.C704300RdB;
import X.C756900Tfp;
import X.InterfaceC2274241DtD;
import X.InterfaceC429690GmK;
import X.InterfaceC429730GmO;
import X.InterfaceC429750GmQ;
import X.InterfaceC515450K3g;
import X.InterfaceC687550QrG;
import X.InterfaceC690160QvT;
import X.InterfaceC690560Qw7;
import X.InterfaceC694490R5w;
import X.InterfaceC697740RIj;
import X.InterfaceC699050RNk;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.basefunction.view.CKCameraView;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.PAGE;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.config.FlavorConfig;
import com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.ShortVideoTaskDummyServiceImpl;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionHelper;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.property.RecordVideoSizeManager;
import com.ss.android.ugc.aweme.property.ToolPerformanceRecordPowerStatistic;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraAlbum;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewCameraEnable;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.config.RecordLegoExecutionStrategy;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.AudioFocusManager;
import com.ss.android.ugc.aweme.shortvideo.ui.scan.VideoScanScene;
import com.ss.android.ugc.aweme.shortvideo.ui.task.PreloadMediaDataTask;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.shortvideo.util.AVRecordPowerMonitor;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.vesdk.runtime.VEMem;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class VideoScanScene extends AbstractC2274651Dts implements InterfaceC429730GmO, C0RIB, InterfaceC429750GmQ, InterfaceC697740RIj, InterfaceC429690GmK, C0RIE, C0RII {
    public final ActivityCallbackRegisterLogicComponent a;
    public final ScanLogicCallbackComponent b;
    public Intent c;
    public final InterfaceC694490R5w d;
    public C0RBK e;
    public InterfaceC690560Qw7 f;
    public ObjectContainer g;
    public ShortVideoContext h;
    public final Lazy i;
    public FrameLayout j;
    public FrameLayout k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f12625m;
    public boolean n;
    public int o;
    public boolean p;
    public boolean q;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // X.C0RIE
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return false;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    @Override // X.InterfaceC429750GmQ
    public final void onFinish() {
        C690170QvU.LIZJ();
    }

    @Override // X.C0RII
    public final void onEnterAnimationComplete() {
        List<InterfaceC690160QvT> list = C690140QvR.LIZ;
        C690140QvR.LIZJ(ScheduleType.ACTIVITY_ENTER_ANIMATION_END);
    }

    public final InterfaceC687550QrG LLJJJ() {
        if (SearchVisionScanNewCameraEnable.INSTANCE.getEnable()) {
            return this.e;
        }
        return this.f;
    }

    public final void LLJJIJIL() {
        InterfaceC2274241DtD interfaceC2274241DtDMo975getActivityDelegate = this.d.mo975getActivityDelegate();
        InterfaceC694490R5w interfaceC694490R5w = this.d;
        Intrinsics.checkNotNull(interfaceC694490R5w, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.switchable.api.delegate.IActivityFinishDelegate");
        interfaceC2274241DtDMo975getActivityDelegate.finish((C0R12) interfaceC694490R5w);
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        super.onStart();
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "VideoScanScene#onStart");
        }
    }

    public final void LLJJIJIIJIL() {
        if (requireActivity().isFinishing()) {
            return;
        }
        C0RB5.LIZ(this.f12625m);
        FlavorConfig flavorConfig = FlavorConfig.INSTANCE;
        flavorConfig.ensureFlavorSet();
        if (flavorConfig.getFlavor() == 1) {
            C2268221DjV.LIZ().getBridgeService().getClass();
            IShortVideoTaskService iShortVideoTaskServiceLIZ = ShortVideoTaskDummyServiceImpl.LIZ();
            if (iShortVideoTaskServiceLIZ != null) {
                iShortVideoTaskServiceLIZ.completeStartRecorderTask();
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        C697600RHv.LIZ = false;
        VEMem.getInstance().uploadVirtualMemSize(1);
        InterfaceC687550QrG interfaceC687550QrGLLJJJ = LLJJJ();
        if (interfaceC687550QrGLLJJJ != null) {
            interfaceC687550QrGLLJJJ.Kt0(false);
        }
        if (ToolPerformanceRecordPowerStatistic.LIZ()) {
            boolean z = AVRecordPowerMonitor.LIZ;
            AVRecordPowerMonitor.LJFF(requireSceneContext(), "scan");
        }
        AVPerformanceMonitor.LJIL("tool_record");
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        if (ToolPerformanceRecordPowerStatistic.LIZ()) {
            boolean z = AVRecordPowerMonitor.LIZ;
            AVRecordPowerMonitor.LIZLLL(requireSceneContext(), "scan");
        }
        if (RecordLegoExecutionStrategy.LIZ()) {
            PageExecutionHelper.INSTANCE.toggle(PageExecutionType.ACTIVITY_PAGE_CHANGE);
            ToolsLogUtil.i(C0RK6.LIZIZ, "PageExecution", "exit record page end degrade");
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        if (!this.q) {
            RuntimeBehaviorManager.LIZJ = false;
            RuntimeBehaviorManager.LIZLLL = false;
            RuntimeBehaviorManager.LJ = false;
            AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
            AVPerformanceMonitor.LJIIJJI("scan");
            HashMap<String, Object> map = C697720RIh.LIZ.get(1);
            if (map != null) {
                map.clear();
            }
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction largeTransaction = LargeTransaction.LIZ;
                Context contextRequireSceneContext = requireSceneContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
                largeTransaction.getClass();
                LargeTransaction.LIZ(contextRequireSceneContext);
            }
            ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishService().startCacheTask();
            C690170QvU.LIZIZ(new C690190QvW("scan"));
            this.q = true;
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        InterfaceC687550QrG interfaceC687550QrG;
        super.onResume();
        if (C692320Qyx.LIZ()) {
            LLJJIJIL();
            return;
        }
        C0RK6 c0rk6 = C0RK6.LIZIZ;
        C1G59.LIZLLL(c0rk6, "VideoScanScene", " => onResume start");
        C697600RHv.LIZ = true;
        C1G59.LIZLLL(c0rk6, "VideoScanScene", " => onResume end");
        CreativePermissionManager.LJJIIJ();
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "VideoScanScene#onResumeStart");
            C677990Qbq.LJI(this.h, "tool_record");
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService().clearUploadFrameResult();
            if (ToolPerformanceRecordPowerStatistic.LIZ()) {
                boolean z = AVRecordPowerMonitor.LIZ;
                AVRecordPowerMonitor.LIZ(requireSceneContext(), "scan", null);
            }
        }
        VEMem.getInstance().uploadVirtualMemSize(0);
        InterfaceC687550QrG interfaceC687550QrGLLJJJ = LLJJJ();
        if (interfaceC687550QrGLLJJJ != null) {
            interfaceC687550QrGLLJJJ.Kt0(false);
        }
        if (this.p && this.h != null) {
            ObjectContainer objectContainer = this.g;
            if (objectContainer != null && (interfaceC687550QrG = (InterfaceC687550QrG) objectContainer.LJIILIIL(null, C0RBK.class)) != null) {
                interfaceC687550QrG.CO0(C1496380ovx.LIZ("bpea-camera_tools_record_im_onresume_open"), true);
            }
            this.p = false;
        }
    }

    @Override // X.InterfaceC697740RIj
    public final void onTrimMemory(int i) {
        if (C679200Qdn.LIZIZ) {
            C2317371Fga.LIZJ.getClass();
            C1278880jH9.LIZ();
        }
    }

    @Override // X.InterfaceC429690GmK
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        int i = this.o;
        int i2 = newConfig.screenWidthDp;
        if (i != i2) {
            this.o = i2;
            AVScreenAdaptPresenter.LIZ.LIZJ(576, 1024, this.l);
        }
        C1G59.LJIILJJIL(C0RK6.LIZIZ, "VideoScanScene", "updateDeviceRotation: onConfigurationChanged");
        if (SearchVisionScanNewCameraEnable.INSTANCE.getEnable()) {
            C0RBK c0rbk = this.e;
            if (c0rbk != null) {
                c0rbk.z3();
                return;
            }
            return;
        }
        InterfaceC690560Qw7 interfaceC690560Qw7 = this.f;
        if (interfaceC690560Qw7 == null) {
            return;
        }
        interfaceC690560Qw7.z3();
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.remove("android:fragments");
        Bundle bundle = outState.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        if (bundle != null) {
            bundle.remove("android:support:fragments");
        }
        FlavorConfig flavorConfig = FlavorConfig.INSTANCE;
        flavorConfig.ensureFlavorSet();
        if (flavorConfig.getFlavor() == 0) {
            outState.putParcelable("save_state_short_video_context", this.h);
        }
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Context contextRequireSceneContext = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            largeTransaction.getClass();
            LargeTransaction.LJIIL(contextRequireSceneContext, outState);
        }
    }

    public final void LLJJJIL(Bundle bundle) {
        ShortVideoContext shortVideoContext;
        ShortVideoContext shortVideoContext2;
        String shootWay;
        boolean z;
        RecordPresetResource recordPresetResource;
        EditReportModel editReportModel;
        String str = null;
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("save_state_short_video_context");
            if (parcelable instanceof ShortVideoContext) {
                shortVideoContext2 = (ShortVideoContext) parcelable;
            } else {
                shortVideoContext2 = null;
            }
            this.h = shortVideoContext2;
            if (shortVideoContext2 != null && shortVideoContext2.getEditReportModel() != null) {
                String str2 = RecordVideoSizeManager.LIZ;
                ShortVideoContext shortVideoContext3 = this.h;
                if (shortVideoContext3 != null && (editReportModel = shortVideoContext3.getEditReportModel()) != null) {
                    shootWay = editReportModel.getShootWay();
                } else {
                    shootWay = null;
                }
                RecordVideoSizeManager.LIZ = shootWay;
                ShortVideoContext shortVideoContext4 = this.h;
                if (shortVideoContext4 != null && (recordPresetResource = shortVideoContext4.L1) != null && recordPresetResource.containsEffect()) {
                    z = true;
                } else {
                    z = false;
                }
                RecordVideoSizeManager.LIZIZ = z;
            }
            this.b.i.setValue(Unit.INSTANCE);
            this.p = true;
        }
        if (this.h == null) {
            if ((C2268221DjV.LIZ() == null || C2268221DjV.LIZIZ() == null) && C2317371Fga.LJJIII == null) {
                C1G59.LJI(C0RK6.LIZIZ, "AVEnv still not initialized after try to re-init");
            }
            C2268221DjV.LIZ().LJJJJLL().initVESDK();
            this.b.i.setValue(Unit.INSTANCE);
            try {
                this.h = C0RXU.LIZIZ(this.c);
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sca.VideoScanScene", "ind", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                this.h = new ShortVideoContext(new CameraComponentModel(0, new InterfaceC699050RNk() { // from class: X.0RHt
                    @Override // X.InterfaceC699050RNk
                    public final boolean LIZ() {
                        if (RecordMicrophoneOpt.LIZ() && C701590RXe.LIZ) {
                            return true;
                        }
                        return false;
                    }
                }));
            }
        }
        ShortVideoContext shortVideoContext5 = this.h;
        if (shortVideoContext5 != null) {
            str = shortVideoContext5.F;
        }
        if (TextUtils.isEmpty(str) && (shortVideoContext = this.h) != null) {
            shortVideoContext.LJJJJZI(UUID.randomUUID().toString());
        }
        C701330RWe.LJIJ(this.h);
    }

    @Override // X.InterfaceC429730GmO
    public final void onNewIntent(Intent intent) {
        InterfaceC687550QrG interfaceC687550QrGLLJJJ;
        Intrinsics.checkNotNullParameter(intent, "intent");
        C0RK6 c0rk6 = C0RK6.LIZIZ;
        C1G59.LIZLLL(c0rk6, "VideoScanScene", "onNewIntent");
        Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(activity, intent, null);
        }
        if (intent.getBooleanExtra("extra_recreate_record_activity", false)) {
            if (intent.getBooleanExtra("is_duet_sing", false)) {
                C700720RTv.LIZJ();
                C700720RTv.LJIIIZ = false;
            }
            LLJJIJIL();
            intent.putExtra("extra_recreate_record_activity", false);
            C756900Tfp.LIZ().LJIILL(activity, intent);
            return;
        }
        if (intent.getBooleanExtra("extra_recreate_record_activity_for_lightning", false)) {
            LLJJIJIL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            return;
        }
        if (intent.getBooleanExtra("recreate_record_and_clear", false)) {
            C1G59.LIZJ(c0rk6, "ScanNewActivity isClear");
            if (!ToolVideoRecordFragment.LIZ()) {
                activity.setIntent(intent);
            }
            this.c = intent;
            Bundle extras = intent.getExtras();
            if (extras != null) {
                setArguments(extras);
            }
            int intExtra = intent.getIntExtra("translation_type", 0);
            if (intExtra != 3) {
                if (intExtra != 9) {
                    if (intExtra != 5) {
                        if (intExtra != 6) {
                            if (intExtra == 7) {
                                C0RRW.LIZIZ(7, requireActivity());
                            }
                        } else {
                            C0RRW.LIZIZ(6, requireActivity());
                        }
                    } else {
                        C0RRW.LIZIZ(5, requireActivity());
                    }
                } else {
                    C0RRW.LIZIZ(9, requireActivity());
                }
            } else {
                C0RRW.LIZIZ(3, requireActivity());
            }
            if (LLJJJ() != null && (interfaceC687550QrGLLJJJ = LLJJJ()) != null) {
                interfaceC687550QrGLLJJJ.nw(RecordingSpeed.NORMAL);
            }
            LLJJJIL(null);
            LLJJIJIIJIL();
            return;
        }
        if (this.h != null) {
            return;
        }
        LLJJJIL(null);
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C0RBK c0rbk;
        InterfaceC690560Qw7 interfaceC690560Qw7;
        View viewG;
        EnableMode enable;
        C703930Rca c703930RcaOf1;
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraAlbum album;
        C694510R5y c694510R5yDx;
        ICaptureSessionProtoService iCaptureSessionProtoServiceL0;
        String str;
        MutableLiveData mutableLiveDataPY0;
        C692300Qyv c692300QyvCN;
        CKCameraView view;
        C703930Rca c703930RcaOf12;
        C0RAV ckCameraViewLikeFunction;
        SurfaceView surfaceView;
        super.onActivityCreated(bundle);
        C0RK6 c0rk6 = C0RK6.LIZIZ;
        C1G59.LIZLLL(c0rk6, "VideoScanScene", " => onCreate start");
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "VideoScanScene#onActivityCreated");
        }
        AVPerformanceMonitor.a.LJFF("scan");
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Context contextRequireSceneContext = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            largeTransaction.LJ(contextRequireSceneContext, this.c, bundle);
        }
        LLJJJIL(bundle);
        C2317371Fga.LIZLLL(true);
        if (!RecordComponentsPerfExperiment.LIZ()) {
            C0RB7.LIZ = true;
            AVPerformance.a.step("av_video_record_init", "ScanNewActivity#bindComponentsStart");
        } else {
            C0RB7.LIZ = true;
        }
        C690300Qvh.LIZIZ(this, AFLambdaS371S0000000_16.get$arr$(320));
        C2274291DtI.LIZIZ(this, false, new ALambdaS489S0200000_16(this, C2311791FUg.LIZJ(null, new C0R7M(), AFLambdaS464S0000000_50.get$arr$(12)), 262), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS900S0100000_16(this, 744));
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "ScanNewActivity#bindComponentsEnd");
        }
        ObjectContainer objectContainerLJFF = AlsDSLKt.LIZLLL(this).LJFF();
        this.g = objectContainerLJFF;
        if (objectContainerLJFF != null) {
            c0rbk = (C0RBK) objectContainerLJFF.LJIILIIL(null, C0RBK.class);
        } else {
            c0rbk = null;
        }
        this.e = c0rbk;
        ObjectContainer objectContainer = this.g;
        if (objectContainer != null) {
            interfaceC690560Qw7 = (InterfaceC690560Qw7) objectContainer.LJIILIIL(null, InterfaceC690560Qw7.class);
        } else {
            interfaceC690560Qw7 = null;
        }
        this.f = interfaceC690560Qw7;
        InterfaceC687550QrG interfaceC687550QrGLLJJJ = LLJJJ();
        if (interfaceC687550QrGLLJJJ != null) {
            viewG = interfaceC687550QrGLLJJJ.G();
        } else {
            viewG = null;
        }
        this.l = viewG;
        if ((this.d instanceof Fragment) && (viewG instanceof SurfaceView) && (surfaceView = (SurfaceView) viewG) != null) {
            surfaceView.setZOrderMediaOverlay(true);
        }
        FrameLayout frameLayout = this.k;
        if (frameLayout != null) {
            InterfaceC687550QrG interfaceC687550QrGLLJJJ2 = LLJJJ();
            if (interfaceC687550QrGLLJJJ2 != null && (c703930RcaOf12 = interfaceC687550QrGLLJJJ2.Of1()) != null && (ckCameraViewLikeFunction = c703930RcaOf12.getCkCameraViewLikeFunction()) != null) {
                view = ckCameraViewLikeFunction.getView();
            } else {
                view = null;
            }
            frameLayout.addView(view);
        }
        ((Handler) this.i.getValue()).postDelayed(new Runnable() { // from class: X.0RHo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoScanScene videoScanScene = this.a;
                if (videoScanScene.n) {
                    videoScanScene.n = false;
                    C1G59.LIZLLL(C0RK6.LIZIZ, "VideoScanScene", " => addFragment by postDelay");
                    this.a.LLJJIJIIJIL();
                }
            }
        }, 2000L);
        InterfaceC687550QrG interfaceC687550QrGLLJJJ3 = LLJJJ();
        if (interfaceC687550QrGLLJJJ3 != null && (c692300QyvCN = interfaceC687550QrGLLJJJ3.CN()) != null) {
            c692300QyvCN.observe(this, new AObjectS286S0100000_16(this, 301));
        }
        InterfaceC687550QrG interfaceC687550QrGLLJJJ4 = LLJJJ();
        if (interfaceC687550QrGLLJJJ4 != null && (mutableLiveDataPY0 = interfaceC687550QrGLLJJJ4.PY0()) != null) {
            mutableLiveDataPY0.observe(this, new C512220Jw9(new ALambdaS900S0100000_16(this, 745)));
        }
        InterfaceC687550QrG interfaceC687550QrGLLJJJ5 = LLJJJ();
        if (interfaceC687550QrGLLJJJ5 != null && (iCaptureSessionProtoServiceL0 = interfaceC687550QrGLLJJJ5.l0()) != null) {
            ShortVideoContext shortVideoContext = this.h;
            if (shortVideoContext == null || (str = shortVideoContext.F) == null) {
                str = "";
            }
            iCaptureSessionProtoServiceL0.setControllerCallback(new C2301971Ewq(str, shortVideoContext));
        }
        InterfaceC687550QrG interfaceC687550QrGLLJJJ6 = LLJJJ();
        if (interfaceC687550QrGLLJJJ6 != null && (c694510R5yDx = interfaceC687550QrGLLJJJ6.Dx()) != null) {
            c694510R5yDx.observe(this, new AObjectS286S0100000_16(this, 302));
        }
        ((Handler) this.i.getValue()).post(new Runnable() { // from class: X.0RB4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Point pointLg;
                ICaptureSessionProtoService iCaptureSessionProtoServiceL02;
                VideoScanScene videoScanScene = this.a;
                videoScanScene.getClass();
                IEffectController effectController = null;
                C707560RiR c707560RiR = new C707560RiR(videoScanScene.requireSceneContext(), videoScanScene, null, videoScanScene.f12625m);
                InterfaceC687550QrG interfaceC687550QrGLLJJJ7 = videoScanScene.LLJJJ();
                if (interfaceC687550QrGLLJJJ7 != null && (pointLg = interfaceC687550QrGLLJJJ7.lg()) != null) {
                    InterfaceC687550QrG interfaceC687550QrGLLJJJ8 = videoScanScene.LLJJJ();
                    if (interfaceC687550QrGLLJJJ8 != null && (iCaptureSessionProtoServiceL02 = interfaceC687550QrGLLJJJ8.l0()) != null) {
                        effectController = iCaptureSessionProtoServiceL02.getEffectController();
                    }
                    C706150RgA c706150RgA = new C706150RgA(effectController);
                    int i = pointLg.x;
                    int i2 = pointLg.y;
                    if (i != 0 && i2 != 0) {
                        c706150RgA.i = i;
                        c706150RgA.j = i2;
                    }
                    c707560RiR.LJIILJJIL(1, c706150RgA);
                }
            }
        });
        AVExternalServiceImpl.LIZ().legacyService().legacyEffectSDKService().generalParam().setNetWorkInfoCallback();
        C2317371Fga.LIZJ.getClass();
        Feed0VVManagerUtils.LIZLLL(PAGE.valueOf("SHOOT"));
        Lifecycle lifecycle = getLifecycle();
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity host = (FragmentActivity) activityRequireActivity;
        Intrinsics.checkNotNullParameter(host, "host");
        lifecycle.addObserver(new AudioFocusManager(host));
        C1G59.LIZLLL(c0rk6, "VideoScanScene", " => onCreate end");
        RuntimeBehaviorManager.LIZJ = true;
        RuntimeBehaviorManager.LIZLLL = true;
        RuntimeBehaviorManager.LJ = true;
        ShortVideoContext shortVideoContext2 = this.h;
        if (shortVideoContext2 != null && (creation = shortVideoContext2.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (album = feature.getAlbum()) != null) {
            enable = album.getEnable();
        } else {
            enable = null;
        }
        if (enable != EnableMode.ENABLEMOEE_FORCE_CLOSE) {
            Activity activityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNull(activityRequireActivity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            RecordTaskManager.LIZIZ(new PreloadMediaDataTask(this, this, (FragmentActivity) activityRequireActivity2, System.currentTimeMillis(), this.h));
        }
        InterfaceC515450K3g interfaceC515450K3gLJJLIIIIJ = C2268221DjV.LIZ().LJJLIIIIJ();
        Activity activityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity3, "requireActivity(...)");
        Lifecycle lifecycle2 = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
        RecordTaskManager.LIZIZ(interfaceC515450K3gLJJLIIIIJ.LJI(activityRequireActivity3, lifecycle2));
        InterfaceC687550QrG interfaceC687550QrGLLJJJ7 = LLJJJ();
        if (interfaceC687550QrGLLJJJ7 != null && (c703930RcaOf1 = interfaceC687550QrGLLJJJ7.Of1()) != null) {
            AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
            c703930RcaOf1.setScreenAdapterMarginForUI(aVScreenAdaptPresenter.LIZLLL(), aVScreenAdaptPresenter.LIZ());
        }
        InterfaceC687550QrG interfaceC687550QrGLLJJJ8 = LLJJJ();
        if (interfaceC687550QrGLLJJJ8 != null) {
            interfaceC687550QrGLLJJJ8.xk0();
        }
        CreativePermissionManager.LJJIIJ();
        LLJJIJIIJIL();
        this.n = false;
        C701690RXo.LJ().LJIIIIZZ = null;
        this.b.f.observe(this, new C512220Jw9(new ALambdaS900S0100000_16(this, 746)));
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "VideoScanScene#onActivityCreated");
        }
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.C0RIB
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        Activity activity = getActivity();
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            Map<String, String> map = CreativePermissionManager.LIZ;
            CreativeSecurityMonitorUtils.LIZJ(1, "request_permission_result", "");
            C2268221DjV.LIZ().LIZIZ().onRequestPermissionsResult(fragmentActivity, i, permissions, grantResults);
        }
        ((Handler) this.i.getValue()).postDelayed(new Runnable() { // from class: X.0RHs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activity2;
                Activity activity3 = this.a.getActivity();
                if ((activity3 != null && activity3.isFinishing()) || (activity2 = this.a.getActivity()) == null) {
                    return;
                }
                activity2.isDestroyed();
            }
        }, 300L);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Application application;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        Activity activity = getActivity();
        if (activity != null && (application = activity.getApplication()) != null) {
            C704300RdB.LIZIZ = application;
        }
        int i = 0;
        if (ToolsPreloadConfig.LIZIZ(true, false) && C687690QrU.LIZJ()) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C687690QrU.LIZIZ(R.layout.__res_0x7f0d01a1, activityRequireActivity);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d01a1, container, false);
        }
        if (getResources().getConfiguration() != null) {
            i = getResources().getConfiguration().screenWidthDp;
        }
        this.o = i;
        this.j = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.root);
        this.k = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oio);
        this.f12625m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oct);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public VideoScanScene(ActivityCallbackRegisterLogicComponent activityCallbackRegisterApi, ScanLogicCallbackComponent scanLogic, Intent intent, InterfaceC694490R5w activityDelegate) {
        Intrinsics.checkNotNullParameter(activityCallbackRegisterApi, "activityCallbackRegisterApi");
        Intrinsics.checkNotNullParameter(scanLogic, "scanLogic");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(activityDelegate, "activityDelegate");
        this.a = activityCallbackRegisterApi;
        this.b = scanLogic;
        this.c = intent;
        this.d = activityDelegate;
        activityCallbackRegisterApi.xo().LIZIZ(this);
        ((C429650GmG) activityCallbackRegisterApi.i.getValue()).LIZIZ(this);
        activityCallbackRegisterApi.O4().LIZIZ(this);
        activityCallbackRegisterApi.sy0().LIZIZ(this);
        ((C429650GmG) activityCallbackRegisterApi.j.getValue()).LIZIZ(this);
        ((C429650GmG) activityCallbackRegisterApi.g.getValue()).LIZIZ(this);
        activityCallbackRegisterApi.DC().LIZIZ(this);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 312));
        this.n = true;
    }
}
