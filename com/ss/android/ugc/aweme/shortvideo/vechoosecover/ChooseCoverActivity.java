package com.ss.android.ugc.aweme.shortvideo.vechoosecover;

import X.C0GHI;
import X.C0S1E;
import X.C0S1H;
import X.C0SBB;
import X.C0SBC;
import X.C0SBE;
import X.C0SBH;
import X.C0SBJ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1546650qF2;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C706770RhA;
import X.C718540S0j;
import X.C719710S4w;
import Y.ACallableS404S0100000_17;
import Y.AObjectS141S0100000_1;
import Y.AObjectS189S0200000_17;
import Y.AObjectS26S0000000_17;
import Y.AObjectS308S0100000_17;
import Y.ARunnableS353S0100000_17;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.Window;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.ScreenAdaptUseWindowMetrics;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.services.video.IVideoConfigService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.crop.ChooseCoverVideoPlayerController;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class ChooseCoverActivity extends AppCompatActivity implements C0SBH, C0SBC {
    public static final /* synthetic */ int i = 0;
    public LifecycleRegistry a;
    public VideoPublishEditModel b;
    public C0S1E c;
    public ChooseCoverVideoPlayerController d;
    public C0SBJ e;
    public SurfaceView f;
    public ImageView g;
    public final Intent h = new Intent();

    @Override // X.C0SBH
    public final ChooseCoverVideoPlayerController LLJLIL() {
        return this.d;
    }

    @Override // X.C0SBH
    public final VideoPublishEditModel getModel() {
        return this.b;
    }

    @Override // X.C0SBH
    public final C0S1H getEditor() {
        return this.c.LJIJJ;
    }

    @Override // X.C0SBC
    public final void J() {
        TimonTransmit.android_app_Activity_runOnUiThread(this, new ARunnableS353S0100000_17(this, 10));
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.bottom_in, 0);
    }

    static {
        C2268221DjV.LIZ().LJIIZILJ().LJJIJIL();
        NLE.LIZ.LIZIZ(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
    }

    public final Intent X3() {
        if (EnableLargeTransaction.LIZ() && EnableLargeTransactionNotReplaceIntent.LIZ() && this.h.getExtras() != null) {
            return this.h;
        }
        return getIntent();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    this.a = new LifecycleRegistry(this);
                }
            }
        }
        return this.a;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C0SBJ c0sbj = this.e;
        if (c0sbj != null) {
            C2268221DjV.LIZ().LJJJLIIL().LJI(new AObjectS189S0200000_17(c0sbj, new AObjectS308S0100000_17(this, 28), 17), !C0SBB.LIZ(c0sbj.q.getModel().getVideoCoverStartTimeInSeconds(), c0sbj.r / 1000.0f));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ImmersionBar.with(this).destroy();
        ((LifecycleRegistry) getLifecycle()).markState(Lifecycle.State.DESTROYED);
        Task.callInBackground(new ACallableS404S0100000_17(this.c.LJIJJ, 7));
        this.c.LJ();
        C718540S0j.LJ = 0;
        C718540S0j.LJFF = 0;
        super.onDestroy();
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.vec1.ChooseCoverActivity", "com_ss_android_ugc_aweme_shortvideo_vechoosecover_ChooseCoverActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.vec1.ChooseCoverActivity", "com_ss_android_ugc_aweme_shortvideo_vechoosecover_ChooseCoverActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            X3();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, bundle);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int iVideoWidth;
        int iVideoHeight;
        IVideoConfigService iVideoConfigService;
        IVideoConfigService iVideoConfigService2;
        int iLIZLLL;
        int iLJIIJJI;
        Window window;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        getWindow().setSoftInputMode(32);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0179);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Intent intent = getIntent();
            Intent intent2 = this.h;
            largeTransaction.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, bundle, true);
        }
        if (!C1546650qF2.LIZ(this) && (window = getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f061bd2);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        C2317371Fga.LJ();
        this.g = (ImageView) findViewById(R.id._4h9_res_0x7f0ac5f4);
        this.f = (SurfaceView) findViewById(R.id.uk5);
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) X3().getSerializableExtra("KEY_VIDEO_PUBLISH_EDIT_MODEL");
        this.b = videoPublishEditModel;
        if (videoPublishEditModel == null) {
            new AObjectS26S0000000_17(5);
            C1G59.LJI(C0GHI.LIZIZ, "ChooseCoverActivity onCreate error, model == null");
            finish();
        }
        ChooseCoverVideoPlayerController chooseCoverVideoPlayerController = new ChooseCoverVideoPlayerController();
        this.d = chooseCoverVideoPlayerController;
        chooseCoverVideoPlayerController.LJ(this, this, this.b);
        this.c = this.d.LIZIZ;
        if (this.b.notUseCanvasSize()) {
            int[] iArrLJIIIIZZ = C719710S4w.LJIIIIZZ(this.b);
            iVideoWidth = iArrLJIIIIZZ[0];
            iVideoHeight = iArrLJIIIIZZ[1];
        } else {
            VideoPublishEditModel videoPublishEditModel2 = this.b;
            iVideoWidth = videoPublishEditModel2.mVideoCanvasWidth;
            if (iVideoWidth <= 0 || (iVideoHeight = videoPublishEditModel2.mVideoCanvasHeight) <= 0) {
                iVideoWidth = videoPublishEditModel2.videoWidth();
                iVideoHeight = this.b.videoHeight();
                if (iVideoHeight == 0 || iVideoWidth == 0) {
                    if (this.b.getOriginal() == 0) {
                        iVideoConfigService = C2317371Fga.LJIILL;
                    } else {
                        iVideoConfigService = C2317371Fga.LJIILJJIL;
                    }
                    iVideoWidth = iVideoConfigService.getVideoWidth();
                    if (this.b.getOriginal() == 0) {
                        iVideoConfigService2 = C2317371Fga.LJIILL;
                    } else {
                        iVideoConfigService2 = C2317371Fga.LJIILJJIL;
                    }
                    iVideoHeight = iVideoConfigService2.getVideoHeight();
                }
            }
        }
        ((LifecycleRegistry) getLifecycle()).markState(Lifecycle.State.STARTED);
        this.c.LIZJ(this, this, this.f);
        SurfaceView surfaceView = this.f;
        Context context = surfaceView.getContext();
        Display displayLIZIZ = C706770RhA.LIZIZ(context);
        if (Build.VERSION.SDK_INT >= 30 && ((Boolean) ScreenAdaptUseWindowMetrics.LIZJ.getValue()).booleanValue()) {
            WindowMetrics windowMetricsLJIILJJIL = C706770RhA.LJIILJJIL(context);
            iLIZLLL = C706770RhA.LJ(windowMetricsLJIILJJIL);
            iLJIIJJI = C706770RhA.LJIIL(windowMetricsLJIILJJIL);
        } else {
            iLIZLLL = C706770RhA.LIZLLL(displayLIZIZ);
            iLJIIJJI = C706770RhA.LJIIJJI(displayLIZIZ);
        }
        int iLJIIIIZZ = C706770RhA.LJIIIIZZ(iLIZLLL, iLJIIJJI, context, displayLIZIZ);
        if (iLJIIIIZZ != 1 && iLJIIIIZZ != 3) {
            int i2 = iLIZLLL;
            iLIZLLL = iLJIIJJI;
            iLJIIJJI = i2;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (iLJIIJJI * 9 >= iLIZLLL * 16 && iVideoWidth < iVideoHeight) {
            int i3 = (iVideoWidth * iLJIIJJI) / iVideoHeight;
            layoutParams.width = i3;
            layoutParams.height = iLJIIJJI;
            layoutParams.leftMargin = (iLIZLLL - i3) / 2;
            layoutParams.topMargin = 0;
        } else {
            layoutParams.width = iLIZLLL;
            layoutParams.height = iLJIIJJI;
            layoutParams.topMargin = 0;
            layoutParams.leftMargin = 0;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceView, layoutParams);
        Bundle bundle2 = new Bundle();
        bundle2.putString("enter_from", X3().getStringExtra("enter_from"));
        if (bundle != null && !(true ^ (getSupportFragmentManager().findFragmentByTag("cover") instanceof C0SBJ))) {
            this.e = (C0SBJ) getSupportFragmentManager().findFragmentByTag("cover");
        } else {
            this.e = new C0SBJ();
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.oio, this.e, "cover");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        this.e.setArguments(bundle2);
        ChooseCoverVideoPlayerController chooseCoverVideoPlayerController2 = this.d;
        ImageView videoPreviewImg = this.g;
        chooseCoverVideoPlayerController2.getClass();
        Intrinsics.checkNotNullParameter(videoPreviewImg, "videoPreviewImg");
        MutableLiveData<Boolean> mutableLiveData = chooseCoverVideoPlayerController2.LJIIIZ;
        LifecycleOwner lifecycleOwner = chooseCoverVideoPlayerController2.LIZLLL;
        LifecycleOwner lifecycleOwner2 = null;
        if (lifecycleOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("owner");
            lifecycleOwner = null;
        }
        mutableLiveData.observe(lifecycleOwner, new AObjectS141S0100000_1(videoPreviewImg, 65));
        MutableLiveData<Bitmap> mutableLiveData2 = chooseCoverVideoPlayerController2.LJIIIIZZ;
        LifecycleOwner lifecycleOwner3 = chooseCoverVideoPlayerController2.LIZLLL;
        if (lifecycleOwner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("owner");
        } else {
            lifecycleOwner2 = lifecycleOwner3;
        }
        mutableLiveData2.observe(lifecycleOwner2, new AObjectS141S0100000_1(videoPreviewImg, 66));
        getSupportFragmentManager().registerFragmentLifecycleCallbacks(new C0SBE(this), false);
    }

    public static /* synthetic */ void W3(ChooseCoverActivity chooseCoverActivity, Boolean bool) {
        chooseCoverActivity.getClass();
        if (!bool.booleanValue()) {
            super.onBackPressed();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    public static void Y3(FragmentActivity fragmentActivity, VideoPublishEditModel videoPublishEditModel, String str, int i2) {
        Intent intent = new Intent(fragmentActivity, (Class<?>) ChooseCoverActivity.class);
        intent.addFlags(603979776);
        intent.putExtra("KEY_VIDEO_PUBLISH_EDIT_MODEL", (Serializable) videoPublishEditModel);
        intent.putExtra("enter_from", str);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIJ(i2, fragmentActivity, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(fragmentActivity, intent, i2);
        }
        fragmentActivity.overridePendingTransition(R.anim.bottom_in, 0);
    }
}
