package com.ss.android.ugc.aweme.album;

import X.AbstractC1386510m4k;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0QNB;
import X.C0QNU;
import X.C0S8O;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1G59;
import X.C2268221DjV;
import X.C2273761DsR;
import X.C2274291DtI;
import X.C418110GKw;
import X.C507470JoU;
import X.C673870QOo;
import X.C677990Qbq;
import X.InterfaceC676920Qa7;
import X.InterfaceC709770Rm0;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventComponent;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.FirstFrameState;
import com.ss.android.ugc.aweme.album.settings.AlbumOtherPerfOptimize;
import com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.property.ToolsFixAlbumFindAlsContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationDataTemporarySaver;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.InitVESDKInChoosePhoto;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes9.dex */
public final class MvChoosePhotoActivity extends AbsActivityAdaptationActivity implements C0GX3 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f8553m = 0;
    public ActivityEventComponent f;
    public ShortVideoContext h;
    public boolean i;
    public boolean j;
    public final ArrayList<C0GR4> d = new ArrayList<>();
    public final ArrayList<C0GR3> e = new ArrayList<>();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 88));
    public String k = "";
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 89));

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        super.finish();
        InterfaceC676920Qa7 interfaceC676920Qa7K4 = k4();
        if (interfaceC676920Qa7K4 != null) {
            interfaceC676920Qa7K4.fI();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        AVPerformanceMonitor.LJIL("album_panel_show");
    }

    public final InterfaceC676920Qa7 k4() {
        if (((Boolean) ToolsFixAlbumFindAlsContainer.LIZ.getValue()).booleanValue()) {
            return this.f;
        }
        return (InterfaceC676920Qa7) this.g.getValue();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void j4() {
        finish();
        if (getIntent() != null && getIntent().getBooleanExtra("key_is_transition_direction_horizontal", false)) {
            overridePendingTransition(0, R.anim.__res_0x7f010297);
        } else {
            overridePendingTransition(0, R.anim.bottom_out);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        if (this.i && Intrinsics.areEqual(ActivityStack.getTopActivity(), this)) {
            CreativeStyleToastFactory.LIZJ(getApplicationContext(), getResources().getString(R.string.__res_0x7f11614f));
        }
        super.onDestroy();
        C1G59.LJIILIIL(C418110GKw.LIZIZ, "MvChoosePhotoActivity#onDestroy");
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIJJI("album");
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C1G59.LJIILIIL(C418110GKw.LIZIZ, "MvChoosePhotoActivity#onResume");
        if (this.j) {
            DraftMonitorLog.LJIILL(this.k, "A");
        }
        C677990Qbq.LJI(this.h, "album_panel_show");
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.mvc2", "com_ss_android_ugc_aweme_album_MvChoosePhotoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.al.mvc2", "com_ss_android_ugc_aweme_album_MvChoosePhotoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final boolean useImmerseMode() {
        boolean booleanExtra = getIntent().getBooleanExtra("force_landing_image_mode", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("key_full_screen_show", false);
        if (!booleanExtra && !booleanExtra2) {
            return !(this instanceof AdvancedEditorActivity);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow())) | 1024 | 8192);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
        getWindow().setStatusBarColor(-1);
        return false;
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.remove(listener);
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.add(listener);
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.add(0, listener);
    }

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.add(listener);
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.remove(listener);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0S8O event) {
        Intrinsics.checkNotNullParameter(event, "event");
        finish();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        InterfaceC676920Qa7 interfaceC676920Qa7K4 = k4();
        if (interfaceC676920Qa7K4 != null) {
            interfaceC676920Qa7K4.dg(intent);
        }
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC676920Qa7 interfaceC676920Qa7K4 = k4();
        if (interfaceC676920Qa7K4 != null) {
            return interfaceC676920Qa7K4.VJ0(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean booleanExtra;
        boolean booleanExtra2;
        Object objCreateFailure;
        Bundle bundle2;
        C0QNB c0qnbLIZ;
        MutableLiveData<ShortVideoContext> mutableLiveData;
        C0QNB c0qnbLIZ2;
        MutableLiveData<ShortVideoContext> mutableLiveData2;
        String str;
        MutableLiveData<FirstFrameState> mutableLiveData3;
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility;
        String name = MvChoosePhotoActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        C0QNU.LIZ("choose_photo");
        super.onCreate(bundle);
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        C1G59.LJIILIIL(c418110GKw, "MvChoosePhotoActivity#onCreate");
        if (getIntent() != null) {
            getIntent().setExtrasClassLoader(getClassLoader());
        }
        if (getIntent() != null && getIntent().getBooleanExtra("key_is_transition_direction_horizontal", false)) {
            overridePendingTransition(R.anim.__res_0x7f010296, 0);
        } else {
            Intent intent = getIntent();
            if (intent != null && intent.getBooleanExtra("key_enable_start_animation", true)) {
                overridePendingTransition(R.anim.bottom_in, 0);
            } else {
                overridePendingTransition(0, 0);
            }
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            booleanExtra = intent2.getBooleanExtra("key_need_set_status_bar_text_color", false);
        } else {
            booleanExtra = false;
        }
        Intent intent3 = getIntent();
        if (intent3 != null) {
            booleanExtra2 = intent3.getBooleanExtra("force_dark", true);
        } else {
            booleanExtra2 = true;
        }
        if (booleanExtra) {
            boolean booleanExtra3 = getIntent().getBooleanExtra("force_landing_image_mode", false);
            boolean booleanExtra4 = getIntent().getBooleanExtra("key_full_screen_show", false);
            if (!booleanExtra3 && !booleanExtra4) {
                Window window = getWindow();
                if (Build.VERSION.SDK_INT >= 30) {
                    WindowInsetsController insetsController = window.getInsetsController();
                    if (insetsController != null) {
                        if (booleanExtra2) {
                            insetsController.setSystemBarsAppearance(0, 8);
                        } else {
                            insetsController.setSystemBarsAppearance(8, 8);
                        }
                    }
                } else {
                    if (booleanExtra2) {
                        iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) & (-8193);
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | 8192;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility);
                }
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0126);
        try {
            if (((Boolean) InitVESDKInChoosePhoto.LIZ.getValue()).booleanValue()) {
                if ((AlbumOtherPerfOptimize.LIZ() & 1) != 0) {
                    ChooseMediaViewModel chooseMediaViewModel = (ChooseMediaViewModel) this.l.getValue();
                    if (chooseMediaViewModel != null && (mutableLiveData3 = chooseMediaViewModel.q) != null) {
                        mutableLiveData3.observe(this, new C507470JoU(AFLambdaS365S0000000_12.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)));
                    }
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C2268221DjV.LIZ().LJJJJLL().initVESDK();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initVESDK cose :");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    C1G59.LJIILJJIL(c418110GKw, "MvChoosePhotoActivity", StringBuilderCache.release(sb));
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.mvc2", "com_ss_android_ugc_aweme_album_MvChoosePhotoActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1G59.LJIIIIZZ(C418110GKw.LIZIZ, "MvChoosePhotoActivity", thM1869exceptionOrNullimpl);
        }
        Intent intent4 = getIntent();
        if (intent4 != null) {
            ShortVideoContext shortVideoContext = (ShortVideoContext) intent4.getParcelableExtra("key_short_video_context");
            this.h = shortVideoContext;
            if (shortVideoContext != null) {
                str = shortVideoContext.s4;
            } else {
                str = null;
            }
            if (TextUtils.equals(str, ProfileManager.VERSION)) {
                this.i = true;
            }
            this.j = intent4.getBooleanExtra("is_draft", false);
            String stringExtra = intent4.getStringExtra("creation_id");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.k = stringExtra;
            try {
                if (stringExtra.length() > 0) {
                    Lazy lazy = CreationDataTemporarySaver.LIZ;
                    CreationDataTemporarySaver.LIZIZ = stringExtra;
                    CreationDataTemporarySaver.LIZ();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.mvc2", "com_ss_android_ugc_aweme_album_MvChoosePhotoActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        AlsDSLKt.LJIIIZ(this);
        C2274291DtI.LIZ(this, new ALambdaS900S0100000_16(this, 42));
        AlsDSLKt.LIZ(this, new ALambdaS900S0100000_16(this, 43));
        AbstractC1386510m4k abstractC1386510m4kLIZJ = AlsDSLKt.LIZJ(this);
        Lazy lazy2 = SCreationConfig.LIZ;
        if (!SCreationConfig.LIZJ() && (c0qnbLIZ2 = C673870QOo.LIZ(this, null)) != null && (mutableLiveData2 = c0qnbLIZ2.a) != null) {
            mutableLiveData2.observe(this, new C507470JoU(new ALambdaS900S0100000_16(this, 44)));
        }
        final MvChoosePhotoScene mvChoosePhotoScene = new MvChoosePhotoScene(abstractC1386510m4kLIZJ.LJFF());
        Intent intent5 = getIntent();
        if (intent5 == null || (bundle2 = intent5.getExtras()) == null) {
            bundle2 = new Bundle();
        }
        mvChoosePhotoScene.setArguments(bundle2);
        C2273761DsR c2273761DsR = new C2273761DsR(this, MvChoosePhotoScene.class);
        c2273761DsR.LJ = R.id.gm_;
        c2273761DsR.LJII = "MvChoosePhotoActivity";
        c2273761DsR.LJI = new InterfaceC709770Rm0() { // from class: X.0LBN
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String className, Bundle bundle3) {
                Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                Intrinsics.checkNotNullParameter(className, "className");
                if (TextUtils.equals("com.ss.android.ugc.aweme.album.MvChoosePhotoScene", className)) {
                    return mvChoosePhotoScene;
                }
                return null;
            }
        };
        c2273761DsR.LJFF = false;
        NavigationScene navigationSceneLJJIJ = c2273761DsR.LIZ().LJJIJ();
        if (navigationSceneLJJIJ != null) {
            d4(navigationSceneLJJIJ);
        }
        if (SCreationConfig.LIZJ() && (c0qnbLIZ = C673870QOo.LIZ(this, mvChoosePhotoScene)) != null && (mutableLiveData = c0qnbLIZ.a) != null) {
            mutableLiveData.observe(this, new C507470JoU(new ALambdaS900S0100000_16(this, 44)));
        }
        AVPerformanceMonitor.a.LJFF("album");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        InterfaceC676920Qa7 interfaceC676920Qa7K4 = k4();
        if (interfaceC676920Qa7K4 != null) {
            return interfaceC676920Qa7K4.NJ0(i, keyEvent);
        }
        return super.onKeyLongPress(i, keyEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MvChoosePhotoActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        Boolean boolValueOf;
        InterfaceC676920Qa7 interfaceC676920Qa7K4 = k4();
        if (interfaceC676920Qa7K4 != null) {
            boolValueOf = Boolean.valueOf(interfaceC676920Qa7K4.Bk1(i, keyEvent));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return true;
        }
        Iterator<C0GR3> it = this.e.iterator();
        while (it.hasNext()) {
            if (it.next().onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return super.onKeyUp(i, keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        super.onActivityResult(r6, r7, r8);
     */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r6, int r7, android.content.Intent r8) {
        /*
            r5 = this;
            java.lang.String r1 = "onActivityResult"
            java.lang.String r0 = "activity"
            boolean r4 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r5, r1, r0)
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil r0 = com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.INSTANCE
            boolean r0 = r0.isInit()
            if (r0 == 0) goto L15
            java.lang.String r0 = "MvChoosePhotoActivity"
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.callOnActivityResult(r0)
        L15:
            X.0Qa7 r0 = r5.k4()
            if (r0 == 0) goto L7a
            boolean r0 = r0.Uj1(r6, r7, r8)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L23:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L74
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.h
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r0.U6
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r0 = r0.getFeatureConfig()
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum r0 = r0.getPageAlbum()
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbum r0 = r0.getBasic()
            if (r0 == 0) goto L78
            java.lang.Boolean r0 = r0.getEnableActivityResultCallback()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
        L4d:
            java.util.ArrayList<X.0GR4> r0 = r5.d
            java.util.Iterator r2 = r0.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
        L58:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r1 = r2.next()
            java.lang.String r0 = "next(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0GR4 r1 = (X.C0GR4) r1
            boolean r0 = r1.onActivityResult(r6, r7, r8)
            if (r0 == 0) goto L58
            if (r3 == 0) goto L74
        L71:
            super.onActivityResult(r6, r7, r8)
        L74:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r4)
            return
        L78:
            r3 = 0
            goto L4d
        L7a:
            r0 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.MvChoosePhotoActivity.onActivityResult(int, int, android.content.Intent):void");
    }
}
