package com.ss.android.ugc.aweme.applet.publish;

import X.C0S1E;
import X.C0S1J;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1ANX;
import X.C2317371Fga;
import X.C2382891I9s;
import X.C701690RXo;
import X.C713010RrE;
import X.C714970RuO;
import X.C715310Ruw;
import X.C715480RvD;
import X.C720770S8y;
import X.C720780S8z;
import X.C721060SAb;
import X.C908020Zcz;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS104S0100000_17;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ixigua.utility.ImmersedStatusBarUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.applet.publish.AppletPublishPreviewActivity;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.vesdk.VEEditor;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.VEPreviewParams;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AppletPublishPreviewActivity extends AppCompatActivity {
    public static final /* synthetic */ int n = 0;
    public ImageView a;
    public SeekBar b;
    public DmtTextView c;
    public DmtTextView d;
    public SurfaceView e;
    public ImageView f;
    public VideoPublishEditModel g;
    public C0S1E h;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public long f8608m;
    public final CompositeDisposable i = new CompositeDisposable();
    public boolean j = true;
    public final LifecycleRegistry l = new LifecycleRegistry(this);

    public final VideoPublishEditModel W3() {
        VideoPublishEditModel videoPublishEditModel = this.g;
        if (videoPublishEditModel != null) {
            return videoPublishEditModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mModel");
        return null;
    }

    public final C0S1E X3() {
        C0S1E c0s1e = this.h;
        if (c0s1e != null) {
            return c0s1e;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (!this.i.isDisposed()) {
            this.i.dispose();
        }
        X3().LJ();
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

    public final void Y3() {
        X3().LJIJJ.play();
        ImageView imageView = this.a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("button");
            imageView = null;
        }
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f080491));
        this.j = true;
    }

    public final void Z3() {
        X3().LJIJJ.pause();
        ImageView imageView = this.a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("button");
            imageView = null;
        }
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f085ca0));
        this.j = false;
    }

    public final void a4() {
        this.i.add(Observable.interval(300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 16), 0)));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.app23.pu.AppletPublishPreviewActivity", "com_ss_android_ugc_aweme_applet_publish_AppletPublishPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.app23.pu.AppletPublishPreviewActivity", "com_ss_android_ugc_aweme_applet_publish_AppletPublishPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = AppletPublishPreviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00d5);
        this.f8608m = System.currentTimeMillis();
        Serializable serializableExtra = getIntent().getSerializableExtra("args");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) serializableExtra;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<set-?>");
        this.g = videoPublishEditModel;
        if (W3() == null) {
            finish();
        }
        ImmersedStatusBarUtils.enterFullScreen(this);
        View viewFindViewById = findViewById(R.id.xm3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.a = imageView;
        View viewFindViewById2 = findViewById(R.id.u21);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        SeekBar seekBar = (SeekBar) viewFindViewById2;
        Intrinsics.checkNotNullParameter(seekBar, "<set-?>");
        this.b = seekBar;
        View viewFindViewById3 = findViewById(R.id.fgs);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewFindViewById3;
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.c = dmtTextView;
        View viewFindViewById4 = findViewById(R.id.zi0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewFindViewById4;
        Intrinsics.checkNotNullParameter(dmtTextView2, "<set-?>");
        this.d = dmtTextView2;
        View viewFindViewById5 = findViewById(R.id.zkf);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        SurfaceView surfaceView = (SurfaceView) viewFindViewById5;
        Intrinsics.checkNotNullParameter(surfaceView, "<set-?>");
        this.e = surfaceView;
        View viewFindViewById6 = findViewById(R.id.a11);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById6;
        Intrinsics.checkNotNullParameter(imageView2, "<set-?>");
        this.f = imageView2;
        C715310Ruw.LJ("AppletPublishPreviewActivity#initPresenter", new ALambdaS848S0100000_17(this, 15));
        X3().LJFF(3);
        X3().LJJI = new ALambdaS848S0100000_17(this, 16);
        int iVideoWidth = W3().videoWidth();
        int iVideoHeight = W3().videoHeight();
        if (iVideoHeight == 0 || iVideoWidth == 0) {
            C2317371Fga.LJIILL.LIZ();
            iVideoWidth = C2382891I9s.LIZ;
            C2317371Fga.LJIILL.LIZ();
            iVideoHeight = C2382891I9s.LIZIZ;
        }
        VEPreviewParams vEPreviewParamsLJIIIZ = EditPageModelExtension.LJIIIZ(W3(), 2, 30);
        if (W3().notUseCanvasSize()) {
            vEPreviewParamsLJIIIZ.mCanvasWidth = iVideoWidth;
            vEPreviewParamsLJIIIZ.mCanvasHeight = iVideoHeight;
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(vEPreviewParamsLJIIIZ);
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        VEPreviewMusicParams vEPreviewMusicParams = new VEPreviewMusicParams();
        vEPreviewMusicParams.l = W3().isFastImport();
        vEPreviewMusicParams.k = 2;
        vEPreviewMusicParams.a = W3().getMusicPath();
        vEPreviewMusicParams.b = W3().mMusicStart;
        vEPreviewMusicParams.c = C721060SAb.LIZ(C701690RXo.LJ().LIZ, W3().getMusicPath());
        if ((!W3().isDuet() || W3().isDuetSing()) && W3().music != null && Math.abs(vEPreviewMusicParams.c - W3().music.getShootDuration()) >= 1000) {
            vEPreviewMusicParams.d = W3().music.getShootDuration();
        } else {
            vEPreviewMusicParams.d = vEPreviewMusicParams.c;
        }
        vEPreviewMusicParams.e = W3().musicVolume;
        vEPreviewMusicParams.f = W3().musicId;
        vEPreviewMusicParams.j = W3().previewStartTime;
        vEPreviewMusicParams.o = W3().getEditMusicModel().getEnableMusicLoop();
        vEPreviewMusicParams.p = W3().getRecordBgmDelay();
        mutableLiveData2.setValue(vEPreviewMusicParams);
        C908020Zcz c908020Zcz = new C908020Zcz();
        MutableLiveData<InfoStickerModel> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(W3().infoStickerModel);
        C0S1J<C714970RuO> c0s1j = new C0S1J<>();
        C714970RuO c714970RuOLIZLLL = C1ANX.LIZLLL(X3().LJJIIZI.LJIJJLI(), W3().mTimeEffect);
        if (c714970RuOLIZLLL != null) {
            c0s1j.setValue(c714970RuOLIZLLL);
        }
        X3().LJFF = mutableLiveData;
        X3().LJI = mutableLiveData2;
        X3().LJIIIZ = c908020Zcz;
        X3().LJII = new MutableLiveData();
        X3().LJIIIIZZ = new MutableLiveData();
        X3().LJJIIZI.LJFF = new ArrayList<>();
        X3().LJIIJ = c0s1j;
        X3().LJIIJJI = new C0S1J<>();
        X3().LJIIL = new MutableLiveData();
        X3().LJIILIIL = new MutableLiveData();
        X3().LJIILJJIL = new MutableLiveData();
        X3().LJJIIZI.LIZJ = new MutableLiveData<>();
        X3().LJIILL = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        mutableLiveData4.setValue(new C713010RrE(W3().autoEnhanceOn, W3().autoEnhanceType, true, C720780S8z.LIZ(), C720780S8z.LIZIZ(), C720770S8y.LIZIZ(W3().autoEnhanceType)));
        X3().LJIJ = mutableLiveData4;
        this.l.markState(Lifecycle.State.STARTED);
        C0S1E c0s1eX3 = X3();
        SurfaceView surfaceView2 = this.e;
        ImageView imageView3 = null;
        if (surfaceView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSurfaceView");
            surfaceView2 = null;
        }
        c0s1eX3.LIZJ(this, this, surfaceView2);
        SeekBar seekBar2 = this.b;
        if (seekBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            seekBar2 = null;
        }
        seekBar2.setMax((int) W3().getPreviewInfo().getVideoList().get(0).getVideoFileInfo().getDuration());
        DmtTextView dmtTextView3 = this.d;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sumTime");
            dmtTextView3 = null;
        }
        SeekBar seekBar3 = this.b;
        if (seekBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            seekBar3 = null;
        }
        dmtTextView3.setText(C715480RvD.LIZIZ(seekBar3.getMax() / 1000));
        SeekBar seekBar4 = this.b;
        if (seekBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            seekBar4 = null;
        }
        seekBar4.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0S2m
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar5) {
                this.a.Z3();
                this.a.i.clear();
                this.a.k = true;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar5) {
                Intrinsics.checkNotNullParameter(seekBar5, "seekBar");
                AppletPublishPreviewActivity appletPublishPreviewActivity = this.a;
                appletPublishPreviewActivity.k = false;
                appletPublishPreviewActivity.X3().LJIJJ.LJJJJZ(seekBar5.getProgress(), VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek);
                this.a.Y3();
                AppletPublishPreviewActivity appletPublishPreviewActivity2 = this.a;
                seekBar5.getProgress();
                appletPublishPreviewActivity2.getClass();
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar5, int i, boolean z) {
                DmtTextView dmtTextView4 = this.a.c;
                if (dmtTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentTime");
                    dmtTextView4 = null;
                }
                dmtTextView4.setText(C715480RvD.LIZIZ(i / 1000));
                this.a.a4();
            }
        });
        ImageView imageView4 = this.a;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("button");
            imageView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS40S0100000_2(this, 1451));
        SurfaceView surfaceView3 = this.e;
        if (surfaceView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSurfaceView");
            surfaceView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(surfaceView3, new ACListenerS40S0100000_2(this, 1452));
        ImageView imageView5 = this.f;
        if (imageView5 != null) {
            imageView3 = imageView5;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mBack");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(this, 1453));
        a4();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AppletPublishPreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
