package com.ss.android.ugc.aweme.external.ability;

import X.C0RZI;
import X.C1765870vwc;
import X.C1765890vwe;
import X.C1766180vx7;
import X.C1766590vxm;
import X.C1774640wAl;
import X.C2317371Fga;
import X.C464620I3t;
import X.C683880QlL;
import X.C701690RXo;
import X.C703550Rby;
import X.InterfaceC527140Kf7;
import X.InterfaceC675480QUt;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.SurfaceHolder;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.CameraWidgetServiceImpl;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.router.SmartRouter;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.external.ability.camera.AVCameraViewImpl;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.services.bean.QuitRecordPageParams;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ability.IAVLoaderService;
import com.ss.android.ugc.aweme.services.external.ability.IAVMusicService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.external.ability.IAVTransformService;
import com.ss.android.ugc.aweme.services.external.ability.IAVUtilsService;
import com.ss.android.ugc.aweme.services.external.ability.IAVVeSdkService;
import com.ss.android.ugc.aweme.services.external.ability.IAbilityService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraView;
import com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService;
import com.ss.android.ugc.aweme.services.watermark.IWaterMarkService;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordPermissionActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.watermark.WaterMarkServiceImpl;
import com.ss.ttm.player.MediaPlayer;
import dmt.av.video.loader.TELibraryLoaderManager;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS15S0600000_35;
import kotlin.jvm.internal.ALambdaS61S0500000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class AbilityServiceImpl implements IAbilityService {
    public final BehaviorSubject<QuitRecordPageParams> LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public final void cameraMarkPreOpenRoutineOver() {
        C1766180vx7.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public final IAVCameraService cameraService() {
        return new IAVCameraService() { // from class: com.ss.android.ugc.aweme.external.ability.AbilityServiceImpl.cameraService.1
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService
            public final BehaviorSubject<QuitRecordPageParams> observeQuitRecordPage() {
                return AbilityServiceImpl.this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService
            public final void saveCameraWidgetEffectPathExitCount() {
                CameraWidgetServiceImpl.LIZLLL().LIZJ();
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService
            public final boolean isCameraWidgetPopInToday() {
                return CameraWidgetServiceImpl.LIZLLL().isCameraWidgetPopInToday();
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService
            public final IAVCameraView createAVCameraView(AppCompatActivity context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new AVCameraViewImpl(context);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService
            public final boolean isRecordPermissionAllow(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return CreativePermissionManager.LJIILIIL(1, context);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService
            public final void quitRecordPage(QuitRecordPageParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                AbilityServiceImpl.this.LIZ.onNext(params);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService
            public final void onUIFirstFrameListener(View view, Function0<Unit> onUIFirstFrameListener) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(onUIFirstFrameListener, "onUIFirstFrameListener");
                C1774640wAl.LIZ(view, onUIFirstFrameListener);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService
            public final boolean canAddCameraWidgetPop(Context context, String enterFrom, String showFrom, String enterMethod) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(showFrom, "showFrom");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", enterFrom);
                bundle.putString("show_from", showFrom);
                bundle.putString("enter_method", enterMethod);
                return CameraWidgetServiceImpl.LIZLLL().LIZIZ(context, bundle);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService
            public final void openAddCameraWidgetPop(Context context, String enterFrom, String showFrom, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(showFrom, "showFrom");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                if (context != null && Build.VERSION.SDK_INT >= 26) {
                    Bundle bundle = new Bundle();
                    bundle.putString("enter_from", enterFrom);
                    bundle.putString("show_from", showFrom);
                    bundle.putString("enter_method", enterMethod);
                    C464620I3t.LIZ(context, bundle, AppWidgetKey.CAMERA_APP_WIDGET);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService
            public final void jumpToRecordActivity(final Context context, Uri uri, String creationId, final Intent intent, final boolean z) {
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                if (context != null && uri != null) {
                    final Activity activityLIZJ = ActivityUtil.INSTANCE.LIZJ();
                    boolean zLIZ = C0RZI.LIZ();
                    final boolean zLJIILIIL = CreativePermissionManager.LJIILIIL(1, context);
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    if (!zLIZ) {
                        SmartRouter.buildRoute(context, "aweme://main").open();
                        ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0RZi
                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityCreated(Activity activity, Bundle bundle) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityDestroyed(Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityPaused(Activity activity) {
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

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityResumed(Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                boolean z2 = true;
                                if (activity instanceof IMainActivity) {
                                    Intent intent2 = intent;
                                    if (intent2 != null) {
                                        boolean z3 = z;
                                        boolean z4 = zLJIILIIL;
                                        Context context2 = context;
                                        Activity activity2 = activityLIZJ;
                                        C702250RZs.LIZ(intent2, intent2.getStringExtra("shoot_way"));
                                        if (!z3 && z4) {
                                            intent2.setClassName(context2, VideoRecordNewActivity.class.getName());
                                            if (activity2 != 0) {
                                                Lazy lazy = SCreationConfig.LIZ;
                                                if (!SCreationConfig.LJIIIZ() || !(activity2 instanceof C0R65) || !((C0R65) activity2).LJJJJZI()) {
                                                    z2 = false;
                                                }
                                                SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z2);
                                                if (singleCreativeCallScope.getEnable()) {
                                                    CallResult callResult = singleCreativeCallScope.getCallResult();
                                                    C765560Ttn.LIZJ(activity2, intent2.getExtras(), null, null);
                                                    callResult.setValue(Unit.INSTANCE);
                                                }
                                                if (!singleCreativeCallScope.getEnable()) {
                                                    CallResult callResult2 = singleCreativeCallScope.getCallResult();
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intent2);
                                                    callResult2.setValue(Unit.INSTANCE);
                                                }
                                                if (singleCreativeCallScope.getCallResult().getValue() == null) {
                                                    "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
                                                    throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
                                                }
                                            }
                                        } else {
                                            intent2.setClassName(context2, VideoRecordPermissionActivity.class.getName());
                                            if (activity2 != 0) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intent2);
                                            }
                                        }
                                    }
                                    C701690RXo.LJ().LJI(null, false);
                                } else if (z && !booleanRef.element) {
                                    CreativeStyleToastFactory.LIZJ(activity.getApplicationContext(), "已开启儿童/未成年人模式");
                                    booleanRef.element = true;
                                }
                                ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this);
                            }
                        });
                        return;
                    }
                    if (intent != null) {
                        intent.setClassName(context, VideoRecordPermissionActivity.class.getName());
                    }
                    if (activityLIZJ != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLIZJ, intent);
                    }
                    C701690RXo.LJ().LJI(null, false);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService
            public final void getScanner(boolean z, Context context, SurfaceHolder surfaceHolder, Cert cert, Cert cert2, IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner> callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(callback, "callback");
                InternalTask internalTask = new InternalTask();
                internalTask.LIZIZ = new ALambdaS61S0500000_35(context, (Context) surfaceHolder, (SurfaceHolder) cert, cert2, (Cert) callback, (IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner>) 2);
                internalTask.LIZ = new ALambdaS866S0100000_35(callback, (IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner>) 259);
                internalTask.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService
            public final void getScannerForQR(Context context, SurfaceHolder surfaceHolder, Cert cert, Cert cert2, IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner> callback, Fragment fragment) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(callback, "callback");
                InternalTask internalTask = new InternalTask();
                internalTask.LIZIZ = new ALambdaS15S0600000_35(context, (Context) surfaceHolder, (SurfaceHolder) cert, cert2, (Cert) callback, (IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner>) fragment, (Fragment) 2);
                internalTask.LIZ = new ALambdaS866S0100000_35(callback, (IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner>) 260);
                internalTask.LIZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public final IAVLoaderService libraryLoaderService() {
        return new IAVLoaderService() { // from class: com.ss.android.ugc.aweme.external.ability.AbilityServiceImpl.libraryLoaderService.1
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVLoaderService
            public final void setLoaderOnly() {
                C1766590vxm c1766590vxm = TELibraryLoaderManager.LJFF;
                Application application = C2317371Fga.LIZ;
                Intrinsics.checkNotNullExpressionValue(application, "application");
                c1766590vxm.LIZ(application).LIZ();
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVLoaderService
            public final void setLoader(IAVLoaderService.ILoaderCallback<Boolean> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                InternalTask internalTask = new InternalTask();
                internalTask.LIZIZ = new ALambdaS866S0100000_35(callback, (IAVLoaderService.ILoaderCallback<Boolean>) 261);
                internalTask.LIZ = new ALambdaS866S0100000_35(callback, (IAVLoaderService.ILoaderCallback<Boolean>) 262);
                internalTask.LIZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public final IAVMusicService avMusicService() {
        return (C703550Rby) this.LJIIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public final IAVUtilsService avUtilsService() {
        return (C683880QlL) this.LJIIIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public final InterfaceC675480QUt creativeVBoostService() {
        return (C1765890vwe) this.LJIIIIZZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public final IAVEffectService effectService() {
        return (AVEffectServiceImpl) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public final IAVInfoService infoService() {
        return (AVInfoServiceImpl) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public final IMvThemeService mvThemeService() {
        return (MvThemeServiceImpl) this.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public final IAVProcessService processService() {
        return (AVProcessServiceImpl) this.LJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public final IAVTransformService transformService() {
        return (AVTransformServiceImpl) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public final IAVVeSdkService veSdkService() {
        return (C1765870vwc) this.LJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public final IWaterMarkService waterMarkService() {
        return (WaterMarkServiceImpl) this.LJII.getValue();
    }

    /* loaded from: classes5.dex */
    public static final class InternalTask {
        public Function0<Unit> LIZ;
        public Function0<Unit> LIZIZ;

        public final void LIZ() {
            InterfaceC527140Kf7 decompressService = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getDecompressService();
            ALambdaS949S0100000_12 aLambdaS949S0100000_12 = new ALambdaS949S0100000_12(this, 15);
            decompressService.getClass();
            aLambdaS949S0100000_12.invoke(Boolean.TRUE, -1L);
        }
    }

    public AbilityServiceImpl() {
        BehaviorSubject<QuitRecordPageParams> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LIZ = behaviorSubjectCreate;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(128));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(148));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(129));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(214));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(149));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(150));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(146));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(213));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(212));
    }
}
