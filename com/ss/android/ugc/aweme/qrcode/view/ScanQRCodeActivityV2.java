package com.ss.android.ugc.aweme.qrcode.view;

import X.C0X1W;
import X.C0XNL;
import X.C10W6;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C14L8;
import X.C19512111Fk;
import X.C1HKU;
import X.C1HKV;
import X.C20701015sj;
import X.C20717015vJ;
import X.C21327518Rq;
import X.C21327618Rr;
import X.C2360131HKe;
import X.C2360141HKf;
import X.C2360151HKg;
import X.C2360181HKj;
import X.C459680Htb;
import X.C834310WhO;
import X.InterfaceC20719915vm;
import X.InterfaceC2201201Ayh;
import X.InterfaceC2360121HKd;
import X.InterfaceC2360561HLv;
import X.InterfaceC539680KzL;
import X.InterfaceC817150Vuo;
import Y.ACallableS28S1100000_51;
import Y.ACallableS437S0100000_51;
import Y.ACallableS74S0300000_51;
import Y.AContinuationS695S0100000_51;
import Y.AObjectS141S0000000_51;
import Y.AObjectS207S0200000_51;
import Y.ARunnableS364S0100000_28;
import Y.ARunnableS387S0100000_51;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.SearchTarget15CompatExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.poi.PoiABTestServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.promotion.api.campaign.exps.SocialCampaignSettings;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.ISocialCampaignParamInjector;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.SocialCampaignExpressParam;
import com.ss.android.ugc.aweme.qrcode.data.BusinessInfoConfig;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.qrcode.presenter.QRCodeScanPresenterV2;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService;
import com.ss.android.ugc.aweme.qrcode.scanner.MediaScanConfigure;
import com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.ability.camera.AVCameraParams;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVScanSettings;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class ScanQRCodeActivityV2 extends AmeSSActivity implements View.OnClickListener, IScanView, InterfaceC539680KzL {
    public static final /* synthetic */ int U = 0;
    public ScaleGestureDetector A;
    public GestureDetector B;
    public QrCodeScanService D;
    public long E;
    public boolean F;
    public MediaScanConfigure G;
    public int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11935J;
    public C834310WhO N;

    /* renamed from: O, reason: collision with root package name */
    public AnimatorSet f11936O;
    public Bitmap P;
    public TextView a;
    public TextTitleBar b;
    public LoadingDialog c;
    public View d;
    public int e;
    public boolean f;
    public SurfaceView g;
    public IQRCodeScanner h;
    public InterfaceC2360561HLv i;
    public QRCodeScanPresenterV2 j;
    public InterfaceC2201201Ayh k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11937m;
    public TextView n;
    public boolean o;
    public boolean p;
    public TextView q;
    public boolean r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f11938t;
    public TextView u;
    public RemoteImageView v;
    public TextView w;
    public TextView x;
    public FrameLayout y;
    public GestureDetector z;
    public float C = 1.0f;
    public final SocialCampaignExpressParam K = new SocialCampaignExpressParam();
    public boolean L = false;
    public String M = null;
    public final C2360151HKg Q = new C2360151HKg(this);
    public final C2360141HKf R = new C2360141HKf(this);
    public final ActivityStack.OnAppBackGroundListener S = new ActivityStack.OnAppBackGroundListener() { // from class: X.0hrG
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
            C1HKV.LJ();
            if (!C112O.LIZJ.getDisableQrPermissionCheck() && ContextCompat.checkSelfPermission(this.a, "android.permission.CAMERA") != 0 && !this.a.isFinishing()) {
                this.a.finish();
            }
        }
    };
    public final AtomicBoolean T = new AtomicBoolean(false);

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void O4(ScanFrom scanFrom) {
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadFailed(Exception exc) {
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
    }

    @Subscribe
    public void onScanResultEvent(C2360131HKe c2360131HKe) {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void vq() {
        this.s.clearAnimation();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void LLLJL() {
        LoadingDialog loadingDialog = this.c;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            C0X1W.LIZ(this.c);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void YU() {
        ThreadUtils.LIZJ(4000L, new ARunnableS387S0100000_51(this, 15));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void stopCamera() {
        Task.callInBackground(new ACallableS437S0100000_51(this, 12));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void TK() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -this.s.getHeight(), this.y.getHeight() - UnitUtils.dp2px(20.0d));
        translateAnimation.setDuration(2500L);
        translateAnimation.setRepeatCount(-1);
        translateAnimation.setRepeatMode(1);
        translateAnimation.setFillAfter(false);
        translateAnimation.setInterpolator(new DecelerateInterpolator());
        this.s.startAnimation(translateAnimation);
    }

    public final void X3() {
        IQRCodeScanner iQRCodeScanner = this.h;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.closeLight();
        }
        this.o = false;
        this.n.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getResources().getDrawable(R.drawable.__res_0x7f0828cd), (Drawable) null, (Drawable) null);
        this.n.setText(R.string.__res_0x7f115091);
    }

    public final void j4() {
        User curUser = AccountProxyService.userService().getCurUser();
        String strLJFF = C10W6.LJFF(curUser);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "aweme://qrcodev2");
        C20701015sj c20701015sj = new C20701015sj();
        c20701015sj.LIZIZ(C10W6.LJII(curUser), "scan");
        c20701015sj.LIZ(strLJFF, C10W6.LJI(curUser), C10W6.LJIIJJI(curUser));
        smartRouteBuildRoute.withParam("extra_params", c20701015sj.LIZ);
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        AnimatorSet animatorSet;
        super.onPause();
        this.E = System.currentTimeMillis();
        if (this.o) {
            X3();
        }
        IQRCodeScanner iQRCodeScanner = this.h;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.setCloseCameraInfoCallbackTime(this.E, System.currentTimeMillis());
            this.h.closeCamera();
        }
        if (!this.f11935J && (animatorSet = this.f11936O) != null) {
            animatorSet.cancel();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        AnimatorSet animatorSet;
        IQRCodeScanner iQRCodeScanner;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        this.D.LIZIZ();
        super.onResume();
        if (!this.L && (iQRCodeScanner = this.h) != null) {
            iQRCodeScanner.openCamera();
        }
        IQRCodeScanner iQRCodeScanner2 = this.h;
        if (iQRCodeScanner2 != null) {
            iQRCodeScanner2.removeCloseCameraVerification(this.g);
        }
        if (!this.f11935J && (animatorSet = this.f11936O) != null && !animatorSet.isRunning()) {
            k4();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.v.ScanQRCodeActivityV2", "com_ss_android_ugc_aweme_qrcode_view_ScanQRCodeActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.qr.v.ScanQRCodeActivityV2", "com_ss_android_ugc_aweme_qrcode_view_ScanQRCodeActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void showLoadingDialog() {
        LoadingDialog loadingDialog = this.c;
        if (loadingDialog == null) {
            LoadingDialog loadingDialogShow = LoadingDialog.show(this, "");
            this.c = loadingDialogShow;
            loadingDialogShow.setIndeterminate(false);
        } else {
            if (loadingDialog.isShowing()) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.c);
            this.c.showLoading();
        }
    }

    public final void k4() {
        AnimatorSet animatorSet = this.f11936O;
        if (animatorSet != null && this.N != null) {
            AnimatorSet.Builder builderPlay = animatorSet.play(C834310WhO.LIZ(2000L, this.s));
            C834310WhO c834310WhO = this.N;
            ImageView imageView = this.s;
            float fDip2Px = UIUtils.dip2Px(this, 20.0f);
            float y = ((this.n.getY() - this.s.getHeight()) + 96.0f) - UIUtils.dip2Px(this, 12.0f);
            c834310WhO.getClass();
            builderPlay.with(C834310WhO.LIZIZ(imageView, 2000L, fDip2Px, y));
            this.f11936O.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        long jCurrentTimeMillis;
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        ActivityStack.removeAppBackGroundListener(this.S);
        C14L8.LIZ = 0;
        String str = this.M;
        boolean z = this.I;
        boolean z2 = C1HKV.LIZ.getBoolean(C1HKV.LJFF, false);
        if (System.currentTimeMillis() - C1HKV.LIZIZ() > Long.MAX_VALUE) {
            jCurrentTimeMillis = -1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - C1HKV.LIZIZ();
        }
        C14L8.LIZ(z ? 1 : 0, jCurrentTimeMillis, str, z2);
        InterfaceC2360561HLv interfaceC2360561HLv = this.i;
        if (interfaceC2360561HLv != null) {
            interfaceC2360561HLv.onDestroy();
            this.i = null;
        }
        InterfaceC2201201Ayh interfaceC2201201Ayh = this.k;
        if (interfaceC2201201Ayh != null) {
            interfaceC2201201Ayh.dismissProgressDialog();
            this.k.bindView(null);
        }
        Task.callInBackground(new ACallableS437S0100000_51(this, 9));
        GestureDetector gestureDetector = this.z;
        if (gestureDetector != null) {
            gestureDetector.setOnDoubleTapListener(null);
        }
        Bitmap bitmap = this.P;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void startScan() {
        if (this.h == null) {
            c4(null);
        }
        AVCameraParams aVCameraParams = new AVCameraParams(AppContextManager.INSTANCE.getApplicationContext(), 1);
        AVScanSettings aVScanSettings = new AVScanSettings();
        aVScanSettings.width = this.H;
        aVScanSettings.height = OpenOptimizeTakePhotoMaxW.OPTION_W;
        float screenWidth = ScreenUtils.getScreenWidth(this);
        float screenHeight = ScreenUtils.getScreenHeight(this);
        aVScanSettings.detectRectLeft = this.y.getX() / screenWidth;
        aVScanSettings.detectRectTop = this.y.getY() / screenHeight;
        aVScanSettings.detectRectWidth = this.y.getWidth() / screenWidth;
        aVScanSettings.detectRectHeight = this.y.getHeight() / screenHeight;
        aVScanSettings.detectRequirement = this.i.LIZIZ();
        aVScanSettings.buildChainFlag = 1;
        aVScanSettings.enableDetectRect = true;
        ACallableS74S0300000_51 aCallableS74S0300000_51 = new ACallableS74S0300000_51(aVCameraParams, aVScanSettings, this, 2);
        ExecutorService executorService = Task.BACKGROUND_EXECUTOR;
        Task.call(aCallableS74S0300000_51, executorService).continueWith(new AContinuationS695S0100000_51(this, 13), executorService).continueWith(new AContinuationS695S0100000_51(this, 12), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void Ni(int i) {
        SurfaceView surfaceView = this.g;
        if (surfaceView != null) {
            TimonTransmit.android_view_View_postDelayed(surfaceView, new ARunnableS364S0100000_28(this, 20), i);
        }
    }

    public final void c4(InterfaceC2360121HKd interfaceC2360121HKd) {
        this.p = false;
        this.T.set(false);
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
        asyncServiceAsyncSpi.withDialog(this);
        asyncServiceAsyncSpi.execute(new AObjectS207S0200000_51(this, interfaceC2360121HKd, 1));
    }

    @Override // X.InterfaceC539680KzL
    public final void onChooseAvatarSuccess(final String str) {
        if (this.h == null) {
            c4(new InterfaceC2360121HKd() { // from class: X.1HKa
                @Override // X.InterfaceC2360121HKd
                public final void onReady() {
                    ScanQRCodeActivityV2 scanQRCodeActivityV2 = this.LIZ;
                    String str2 = str;
                    scanQRCodeActivityV2.getClass();
                    Task.call(new ACallableS28S1100000_51(scanQRCodeActivityV2, str2, 4), MainThreadExecutor.INSTANCE);
                }
            });
        } else {
            d4(str);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Y3(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            Y3(this, view);
        }
    }

    public final synchronized void Z3(final InterfaceC2360121HKd interfaceC2360121HKd) {
        if (this.T.get()) {
            if (interfaceC2360121HKd != null) {
                interfaceC2360121HKd.onReady();
            }
        } else {
            IExternalService.Companion.getOrDefault().abilityService().cameraService().getScanner(true, this, this.g.getHolder(), TokenCert.with("bpea-scan_qr_code_open_camera"), TokenCert.with("bpea-scan_qr_code_close_camera"), new IAVCameraService.IAVCameraReadyCallback() { // from class: X.1HKW
                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService.IAVCameraReadyCallback
                public final void finish(Object obj) {
                    ScanQRCodeActivityV2 scanQRCodeActivityV2 = this.LIZ;
                    InterfaceC2360121HKd interfaceC2360121HKd2 = interfaceC2360121HKd;
                    IQRCodeScanner iQRCodeScanner = (IQRCodeScanner) obj;
                    if (iQRCodeScanner != null) {
                        scanQRCodeActivityV2.h = iQRCodeScanner;
                        if (scanQRCodeActivityV2.i == scanQRCodeActivityV2.j) {
                            iQRCodeScanner.setScanListener(scanQRCodeActivityV2.R);
                        }
                        scanQRCodeActivityV2.T.set(true);
                    } else {
                        scanQRCodeActivityV2.getClass();
                    }
                    if (interfaceC2360121HKd2 != null) {
                        interfaceC2360121HKd2.onReady();
                    }
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onNetStateChangeEvent(C459680Htb c459680Htb) {
        if (!isViewValid()) {
            return;
        }
        if (NetworkStateManager.getInstance().LIZ()) {
            this.q.setVisibility(8);
            this.r = true;
        } else {
            this.q.setVisibility(0);
            this.r = false;
        }
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.z;
        if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
            return true;
        }
        GestureDetector gestureDetector2 = this.B;
        if (gestureDetector2 != null && gestureDetector2.onTouchEvent(motionEvent)) {
            return true;
        }
        ScaleGestureDetector scaleGestureDetector = this.A;
        if (scaleGestureDetector != null && scaleGestureDetector.onTouchEvent(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void com_ss_android_ugc_aweme_qrcode_view_ScanQRCodeActivityV2__onClick$___twin___(View view) {
        int id = view.getId();
        if (id == R.id._2kp_res_0x7f0ab9bb) {
            if (this.o) {
                X3();
                return;
            }
            IQRCodeScanner iQRCodeScanner = this.h;
            if (iQRCodeScanner != null) {
                iQRCodeScanner.openLight();
            }
            this.o = true;
            this.n.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getResources().getDrawable(R.drawable.__res_0x7f0828cf), (Drawable) null, (Drawable) null);
            this.n.setText(R.string.__res_0x7f115090);
            return;
        }
        if (id == R.id.per) {
            if (!this.o) {
                return;
            }
            X3();
        } else {
            if (id != R.id._2qv_res_0x7f0abab3 || NoDoubleClickUtils.isDoubleClick(view)) {
                return;
            }
            if (this.f11935J) {
                PoiOpenPageServiceImpl.LJIIJJI().LIZ(this);
            } else if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(this, "scan", "click_my_qr", null, new AccountProxyService.OnLoginCallback() { // from class: X.1HIl
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        this.a.j4();
                    }
                });
            } else {
                j4();
            }
        }
    }

    public final void d4(final String str) {
        this.p = false;
        this.l = true;
        C2360181HKj.LIZLLL(true);
        showLoadingDialog();
        if (C20717015vJ.LIZIZ()) {
            ((InterfaceC20719915vm) this.Q.get()).LIZIZ(str, C21327618Rr.LIZJ(this.G, new C21327518Rq()), new Function1() { // from class: X.1HL7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ScanQRCodeActivityV2 scanQRCodeActivityV2 = this.a;
                    String str2 = str;
                    AbstractC20719615vj abstractC20719615vj = (AbstractC20719615vj) obj;
                    scanQRCodeActivityV2.getClass();
                    if (abstractC20719615vj instanceof C20719715vk) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("scan media source error.filepath:");
                        sb.append(str2);
                        sb.append(",message:");
                        sb.append(((C20719715vk) abstractC20719615vj).LIZLLL);
                        sb.append(",type:");
                        sb.append(abstractC20719615vj.LIZIZ);
                        sb.append(",status:");
                        sb.append(abstractC20719615vj.LIZ);
                        CrashlyticsWrapper.log(5, "MediaQRCodeScanner", StringBuilderCache.release(sb));
                        scanQRCodeActivityV2.R.onFail(abstractC20719615vj.LIZIZ);
                    } else if (abstractC20719615vj instanceof C20719515vi) {
                        scanQRCodeActivityV2.R.onSuccess(C21327618Rr.LIZ(abstractC20719615vj.LIZIZ, ((C20719515vi) abstractC20719615vj).LIZLLL));
                    }
                    scanQRCodeActivityV2.l = false;
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (this.h == null) {
            return;
        }
        AVScanSettings aVScanSettings = new AVScanSettings();
        aVScanSettings.width = OpenOptimizeTakePhotoMaxH.OPTION_H;
        aVScanSettings.height = OpenOptimizeTakePhotoMaxW.OPTION_W;
        aVScanSettings.buildChainFlag = 1;
        aVScanSettings.detectModelDir = "";
        this.h.startPicScan(str, aVScanSettings, 1000L);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void mq(boolean z) {
        String string;
        int iDip2Px = (int) UIUtils.dip2Px(this, 21.0f);
        if (z) {
            this.b.getEndText().setVisibility(8);
            this.u.setText(R.string.__res_0x7f11768d);
            FrescoHelper.bindDrawableResource(this.v, R.drawable.__res_0x7f083415);
            this.f11938t.setAlpha(0.0f);
            this.w.setVisibility(0);
            this.w.setAlpha(0.0f);
            this.x.setVisibility(4);
            this.a.setVisibility(8);
            ObjectAnimator.ofFloat(this.y, "scaleX", 1.0f, 1.16f);
            ObjectAnimator.ofFloat(this.y, "scaleY", 1.0f, 1.16f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.w, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
            this.b.setTitle("");
            return;
        }
        this.u.setText(R.string.__res_0x7f113636);
        this.f11938t.setAlpha(0.0f);
        this.w.setVisibility(8);
        this.x.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.y, "scaleX", 1.16f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.y, "scaleY", 1.16f, 1.0f);
        if (this.f11935J) {
            this.a.setVisibility(0);
            this.b.getEndText().setVisibility(0);
            TextTitleBar textTitleBar = this.b;
            if (this.e != 3) {
                string = getString(R.string.__res_0x7f117782);
            } else {
                string = getString(R.string.__res_0x7f11779e);
            }
            textTitleBar.setTitle(string);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.n, "translationY", iDip2Px, 0.0f);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f11938t, "alpha", 0.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
            animatorSet.play(objectAnimatorOfFloat5).after(objectAnimatorOfFloat3);
            animatorSet.setDuration(200L);
            animatorSet.start();
            return;
        }
        this.b.setTitle("");
        this.a.setVisibility(8);
        this.b.getEndText().setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        String string;
        String string2;
        String string3;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        EventBus.getDefault().register(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0158);
        this.H = UIUtils.getScreenWidth(this);
        getIntent().getBooleanExtra("is_from_user_qr_code_card", false);
        this.e = getIntent().getIntExtra("scan_page_from", 0);
        getIntent().getBooleanExtra("finishAfterScan", false);
        this.F = getIntent().getBooleanExtra("camera_only", false);
        if (!TextUtils.isEmpty(getIntent().getStringExtra("page_enter_from"))) {
            this.M = getIntent().getStringExtra("page_enter_from");
        } else {
            this.M = getIntent().getStringExtra("enter_from");
        }
        this.G = (MediaScanConfigure) getIntent().getParcelableExtra("extra_video_scan_configure");
        this.K.a = getIntent().getStringExtra("activity_id");
        this.K.b = getIntent().getStringExtra(MiPushMessage.KEY_TOPIC);
        this.K.c = getIntent().getStringExtra("task_token");
        if (this.K.LIZ() && TextUtils.equals(this.K.b, "scan_follow")) {
            DmtToast.makeNeutralToast(this, SocialCampaignSettings.LIZJ()).show();
        }
        this.f = getIntent().getBooleanExtra("is_kill_self_after_scan", false);
        if (this.e == 3) {
            z = true;
        } else {
            z = false;
        }
        this.f11935J = z;
        this.N = new C834310WhO();
        this.f11936O = new AnimatorSet();
        this.a = (TextView) findViewById(R.id._2qv_res_0x7f0abab3);
        TextTitleBar textTitleBar = (TextTitleBar) findViewById(R.id.title_bar);
        this.b = textTitleBar;
        textTitleBar.getBackBtn().setImageResource(R.drawable.__res_0x7f083163);
        this.d = findViewById(R.id.status_bar);
        this.f11937m = false;
        this.g = (SurfaceView) findViewById(R.id.zj9);
        this.n = (TextView) findViewById(R.id._2kp_res_0x7f0ab9bb);
        this.q = (TextView) findViewById(R.id._1xb_res_0x7f0ab56e);
        this.s = (ImageView) findViewById(R.id.wu__res_0x7f0a9573);
        this.f11938t = (LinearLayout) findViewById(R.id.per);
        this.u = (TextView) findViewById(R.id._1wd_res_0x7f0ab548);
        this.v = (RemoteImageView) findViewById(R.id.mpt);
        this.w = (TextView) findViewById(R.id._2n3_res_0x7f0aba43);
        this.x = (TextView) findViewById(R.id._22o_res_0x7f0abc90);
        this.y = (FrameLayout) findViewById(R.id.i5__res_0x7f0a3e96);
        findViewById(R.id.root_view);
        findViewById(R.id.u_v);
        findViewById(R.id.u_u);
        findViewById(R.id.u_6);
        findViewById(R.id.u_5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f11938t, this);
        TextView hintView = this.x;
        Intrinsics.checkNotNullParameter(hintView, "hintView");
        hintView.setText(R.string.__res_0x7f1177a4);
        SurfaceHolder holder = this.g.getHolder();
        C1HKU c1hku = new C1HKU(this);
        CallbackContextCarrier.captureAndSet(c1hku);
        holder.addCallback(c1hku);
        this.b.showLine(false);
        ViewUtils.LJIIL(this);
        this.d.getLayoutParams().height = StatusBarUtils.getStatusBarHeight(this);
        if (this.f11935J) {
            this.y.getLayoutParams().width = (int) UIUtils.dip2Px(this, 256.0f);
            this.s.getLayoutParams().width = (int) UIUtils.dip2Px(this, 258.0f);
            this.y.requestLayout();
            this.s.requestLayout();
        }
        if (!this.f11935J) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.s.getLayoutParams();
            layoutParams.height = (int) UIUtils.dip2Px(this, 172.0f);
            layoutParams.leftMargin = (int) UIUtils.dip2Px(this, 16.0f);
            layoutParams.rightMargin = (int) UIUtils.dip2Px(this, 16.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.s, layoutParams);
            this.s.requestLayout();
            if (this.P == null) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(a4(this, (GradientDrawable) getResources().getDrawable(R.drawable.__res_0x7f0851ed), 0), 0, 0, UIUtils.getScreenWidth(this), (int) UIUtils.dip2Px(this, 130.0f), null, false);
                GradientDrawable gradientDrawable = (GradientDrawable) getResources().getDrawable(R.drawable.__res_0x7f0851ec);
                gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                Bitmap bitmapA4 = a4(this, gradientDrawable, 2);
                this.P = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(UIUtils.getScreenWidth(this), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() + bitmapA4.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.P);
                canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0.0f, 0.0f, (Paint) null);
                canvas.drawBitmap(bitmapA4, 0.0f, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), (Paint) null);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                bitmapA4.recycle();
            }
            this.s.setImageBitmap(this.P);
        } else {
            ImageView imageView = this.s;
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f0851e7);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapDecodeResource.getWidth() * 2, bitmapDecodeResource.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
            canvas2.drawBitmap(bitmapDecodeResource, 0.0f, 0.0f, (Paint) null);
            canvas2.drawBitmap(bitmapDecodeResource, bitmapDecodeResource.getWidth(), 0.0f, (Paint) null);
            imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, this);
        TextView textView = this.a;
        if (this.e != 3) {
            string = getString(R.string.__res_0x7f11612f);
        } else {
            string = getString(R.string.__res_0x7f11646e);
        }
        textView.setText(string);
        TextTitleBar textTitleBar2 = this.b;
        if (this.e != 3) {
            string2 = getString(R.string.__res_0x7f117782);
        } else {
            string2 = getString(R.string.__res_0x7f11779e);
        }
        textTitleBar2.setTitle(string2);
        TextTitleBar textTitleBar3 = this.b;
        String str = "";
        if (this.e != 3) {
            if (this.F) {
                string3 = "";
            } else {
                string3 = getString(R.string.__res_0x7f1104f2);
            }
        } else {
            string3 = getString(R.string.__res_0x7f11b67e);
        }
        textTitleBar3.setEndText(string3);
        this.b.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.165y
            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.finish();
            }

            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
                int i;
                ScanQRCodeActivityV2 scanQRCodeActivityV2 = this.a;
                if (scanQRCodeActivityV2.e != 3) {
                    if (!scanQRCodeActivityV2.F) {
                        HashMap map = new HashMap();
                        map.put("enter_from", "scan");
                        map.put("tab_name", "all");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_upload_tab", map, "com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2", "com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2", "mobAlbumClickEvent", "()V", "0");
                        if (Build.VERSION.SDK_INT >= 33 && SearchTarget15CompatExp.LIZ()) {
                            if (scanQRCodeActivityV2.h != null && ContextCompat.checkSelfPermission(scanQRCodeActivityV2, "android.permission.READ_MEDIA_IMAGES") == 0) {
                                scanQRCodeActivityV2.L = true;
                                scanQRCodeActivityV2.h.closeCamera();
                            }
                        } else if (scanQRCodeActivityV2.h != null && ContextCompat.checkSelfPermission(scanQRCodeActivityV2, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                            scanQRCodeActivityV2.L = true;
                            scanQRCodeActivityV2.h.closeCamera();
                        }
                        if (C20717015vJ.LIZIZ()) {
                            i = 9;
                        } else {
                            i = 2;
                        }
                        scanQRCodeActivityV2.k.chooseImage(i);
                        return;
                    }
                    return;
                }
                String strLIZJ = PoiABTestServiceImpl.LJ().LIZJ();
                C2249061Cth.LIZLLL();
                C2249061Cth.LJFF.LJIIIZ(strLIZJ);
            }
        });
        this.D = QrCodeScanImpl.LJIIL();
        c4(null);
        QRCodeScanPresenterV2 qRCodeScanPresenterV2 = new QRCodeScanPresenterV2(this, this, null);
        this.j = qRCodeScanPresenterV2;
        qRCodeScanPresenterV2.onCreate();
        QRCodeScanPresenterV2 qRCodeScanPresenterV22 = this.j;
        if (qRCodeScanPresenterV22 instanceof ISocialCampaignParamInjector) {
            qRCodeScanPresenterV22.setSocialCampaignExpressParam(this.K);
        }
        QRCodeScanPresenterV2 qRCodeScanPresenterV23 = this.j;
        this.i = qRCodeScanPresenterV23;
        if (qRCodeScanPresenterV23 != null) {
            qRCodeScanPresenterV23.start();
        }
        InterfaceC2201201Ayh interfaceC2201201AyhNewAvatarPresenter = C19512111Fk.LIZIZ.newAvatarPresenter();
        this.k = interfaceC2201201AyhNewAvatarPresenter;
        interfaceC2201201AyhNewAvatarPresenter.bindView(this);
        this.k.initHeadUploadHelper(this, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, this);
        if (NetworkStateManager.getInstance().LIZ()) {
            this.q.setVisibility(8);
            this.r = true;
        } else {
            this.r = false;
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
        asyncServiceAsyncSpi.withDialog(this);
        asyncServiceAsyncSpi.execute(new AObjectS141S0000000_51(1));
        ActivityStack.addAppBackGroundListener(this.S);
        C1HKV.LJ();
        C2360181HKj.LIZLLL(false);
        C1HKV.LIZLLL(false);
        Keva keva = C1HKV.LIZ;
        keva.storeLong(C1HKV.LIZIZ, System.currentTimeMillis());
        String str2 = this.M;
        String str3 = C1HKV.LIZLLL;
        if (str2 != null) {
            str = str2;
        }
        keva.storeString(str3, str);
        BusinessInfoConfig.LIZ();
        ALog.i("scan_", "enter scanqrcodeactivityv2");
    }

    public static void h4(int i, Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) ScanQRCodeActivityV2.class);
        intent.putExtra("is_from_user_qr_code_card", false);
        intent.putExtra("is_kill_self_after_scan", true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Y3(ScanQRCodeActivityV2 scanQRCodeActivityV2, View view) {
        String simpleName;
        scanQRCodeActivityV2.com_ss_android_ugc_aweme_qrcode_view_ScanQRCodeActivityV2__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(scanQRCodeActivityV2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.v.ScanQRCodeActivityV2", "com_ss_android_ugc_aweme_qrcode_view_ScanQRCodeActivityV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static Bitmap a4(Context context, GradientDrawable gradientDrawable, int i) {
        if (i == 0) {
            i = LivePhotoEditExperiments.DEFAULT;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(UIUtils.getScreenWidth(context), (int) UIUtils.dip2Px(context, i), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        gradientDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        gradientDrawable.draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        IQRCodeScanner iQRCodeScanner;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (i == 10007 && (iQRCodeScanner = this.h) != null) {
            iQRCodeScanner.openCamera();
            this.L = false;
        }
        InterfaceC2360561HLv interfaceC2360561HLv = this.i;
        if (interfaceC2360561HLv != null) {
            interfaceC2360561HLv.onActivityResult(i, i2, intent);
        }
        this.k.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
