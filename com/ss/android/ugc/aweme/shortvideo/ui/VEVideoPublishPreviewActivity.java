package com.ss.android.ugc.aweme.shortvideo.ui;

import O.O;
import X.C0S1J;
import X.C0SB5;
import X.C0SB6;
import X.C0TDB;
import X.C0TMS;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2317371Fga;
import X.C427150GiE;
import X.C433820Gsz;
import X.C706770RhA;
import X.C713000RrD;
import X.C713010RrE;
import X.C714340RtN;
import X.C714970RuO;
import X.C715160Ruh;
import X.C715310Ruw;
import X.C718540S0j;
import X.C718650S0u;
import X.C719710S4w;
import X.C720770S8y;
import X.C720780S8z;
import X.C728750SbW;
import X.C908020Zcz;
import X.InterfaceC2200101Awv;
import Y.ACListenerS54S0100000_17;
import Y.AObjectS26S0000000_17;
import Y.AObjectS497S0100000_17;
import Y.AObjectS59S1100000_16;
import Y.AObserverS247S0100000_17;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.transition.AutoTransition;
import android.transition.Transition;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.util.Pair;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.drawee.view.SimpleDraweeView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishFakeFeedView;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishPreviewCloseTouchSpaceExitExperiment;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishPreviewFeedComponentsStyleExperiment;
import com.ss.android.ugc.aweme.services.video.IVideoConfigService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobUtils;
import com.ss.android.ugc.aweme.view.RoundedCornerMaskView;
import com.ss.android.ugc.aweme.view.RoundedImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import dmt.av.video.VEPreviewParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class VEVideoPublishPreviewActivity extends AppCompatActivity implements InterfaceC2200101Awv {
    public static final /* synthetic */ int o = 0;
    public RoundedImageView a;
    public VideoPublishEditModel b;
    public C718650S0u c;
    public SurfaceView d;
    public RoundedCornerMaskView e;
    public PublishFakeFeedView f;
    public LifecycleRegistry g;
    public HashMap<String, StickerItemModel> h;
    public String i;
    public String j;
    public InteractStickerContainer k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public PublishPageAnimation f12578m;
    public final Intent n = new Intent();

    @Override // X.InterfaceC2200101Awv
    public final void LJLJLJ() {
    }

    @Override // X.InterfaceC2200101Awv
    public final void w1() {
    }

    @Override // android.app.Activity
    public final Intent getIntent() {
        return super.getIntent();
    }

    static {
        NLE.LIZ.LIZIZ(false);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.vev1", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final Intent Z3() {
        if (EnableLargeTransaction.LIZ() && EnableLargeTransactionNotReplaceIntent.LIZ() && this.n.getExtras() != null) {
            return this.n;
        }
        return getIntent();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        if (this.g == null) {
            synchronized (this) {
                if (this.g == null) {
                    this.g = new LifecycleRegistry(this);
                }
            }
        }
        return this.g;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        if (this.b != null) {
            CreativeMonitorExperiment.LJII("quit_preview_page", new AObjectS59S1100000_16(this, "back", 3));
        }
        X3();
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ((LifecycleRegistry) getLifecycle()).markState(Lifecycle.State.DESTROYED);
        ImmersionBar.with(this).destroy();
        C718650S0u c718650S0u = this.c;
        if (c718650S0u != null) {
            c718650S0u.LJ();
        }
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.vev1", "com_ss_android_ugc_aweme_shortvideo_ui_VEVideoPublishPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.vev1", "com_ss_android_ugc_aweme_shortvideo_ui_VEVideoPublishPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        if (this.f12578m != null) {
            finish();
            this.f12578m.LIZJ(this);
            return;
        }
        if ("choose_cover_page".equals(this.i)) {
            finish();
            overridePendingTransition(0, 0);
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.5f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0SB3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0SB4
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                SurfaceView surfaceView = this.a.d;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
            }
        });
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.start();
        this.a.bringToFront();
        this.a.setAlpha(1.0f);
        this.a.setVisibility(0);
        finishAfterTransition();
    }

    public final void Y3() {
        final List<InteractStickerStruct> listLIZIZ;
        SurfaceView surfaceView;
        RoundedImageView roundedImageView = this.a;
        if (roundedImageView != null) {
            roundedImageView.setVisibility(8);
            this.a.setAlpha(0.0f);
        }
        this.d.setVisibility(0);
        this.d.bringToFront();
        this.e.bringToFront();
        VideoPublishEditModel videoPublishEditModel = this.b;
        if (videoPublishEditModel != null && (listLIZIZ = C0TMS.LIZIZ(videoPublishEditModel.getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_EDIT)) != null && !listLIZIZ.isEmpty() && (surfaceView = this.d) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(surfaceView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0T2t
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int i;
                    List<UrlModel> list;
                    FlashMobInfoStruct flashMobInfoStruct;
                    List<UrlModel> list2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.d.getViewTreeObserver(), this);
                    float height = (this.b.d.getHeight() - this.b.c.LJIJJ.LJJ().height) / 2.0f;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.d.getLayoutParams();
                    int i2 = this.b.c.LJIJJ.LJJ().width;
                    VideoPublishEditModel videoPublishEditModel2 = this.b.b;
                    if (videoPublishEditModel2 != null && videoPublishEditModel2.isEnableOptimizedRatioMask()) {
                        i = (int) (i2 / 0.75f);
                    } else {
                        i = this.b.c.LJIJJ.LJJ().height;
                    }
                    int i3 = ((int) (layoutParams.topMargin + height)) + ((this.b.c.LJIJJ.LJJ().height - i) / 2);
                    Aweme aweme = null;
                    this.b.k.LIZJ(null, new C1665620tKv(i2, i, layoutParams.leftMargin, i3), new AObjectS26S0000000_17(2));
                    for (InteractStickerStruct interactStickerStruct : listLIZIZ) {
                        FlashMobInfoStruct flashMobInfoStruct2 = interactStickerStruct.flashMobInfo;
                        if (flashMobInfoStruct2 != null && flashMobInfoStruct2.isJoinMode) {
                            User curUser = C2268221DjV.LIZ().getAccountService().getCurUser();
                            FlashMobUtils flashMobUtils = FlashMobUtils.LIZ;
                            Intrinsics.checkNotNullParameter(curUser, "curUser");
                            UrlModel avatarThumb = curUser.getAvatarThumb();
                            if (avatarThumb != null) {
                                try {
                                    FlashMobInfoStruct flashMobInfoStruct3 = interactStickerStruct.flashMobInfo;
                                    if (flashMobInfoStruct3 != null && flashMobInfoStruct3.userAvatarList != null) {
                                        if (flashMobInfoStruct3 == null) {
                                            list = null;
                                        } else {
                                            list = flashMobInfoStruct3.userAvatarList;
                                        }
                                        if (!FlashMobUtils.LIZ(curUser, list) && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null && (list2 = flashMobInfoStruct.userAvatarList) != null) {
                                            list2.add(0, avatarThumb);
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fla.fla7", "aava1tstr5", "java/lang/Exception", ProfileManager.VERSION);
                                    ToolsLogUtil.e(C418520GMl.LIZIZ, O.C("getAvatarsForJoinMode error: ", e.getMessage()));
                                }
                            }
                        }
                    }
                    if (this.b.b.music != null) {
                        Iterator it = listLIZIZ.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (((InteractStickerStruct) it.next()).getType() == 27) {
                                aweme = new Aweme();
                                Music music = new Music();
                                music.setMid(this.b.b.music.getMid());
                                music.setCoverThumb(this.b.b.music.getCoverThumb());
                                music.setMusicName(this.b.b.music.musicName);
                                music.setAuthorName(this.b.b.music.authorName);
                                aweme.setMusic(music);
                                break;
                            }
                        }
                    }
                    this.b.k.bindSticker(listLIZIZ, null, InteractSceneType.VIEW, aweme, 0);
                    this.b.k.bringToFront();
                    this.b.e.bringToFront();
                }
            });
        }
    }

    public final int W3(int i) {
        return (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Z3();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, bundle);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        int iVideoWidth;
        int iVideoHeight;
        IVideoConfigService iVideoConfigService;
        IVideoConfigService iVideoConfigService2;
        boolean z;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Intent intent = getIntent();
            Intent intent2 = this.n;
            largeTransaction.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, bundle, true);
        }
        boolean booleanExtra = Z3().getBooleanExtra("preview_from_publish_page", false);
        this.l = booleanExtra;
        if (booleanExtra) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d017c);
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d017b);
        }
        this.b = (VideoPublishEditModel) Z3().getSerializableExtra("args");
        this.i = Z3().getStringExtra("enter_from");
        this.j = Z3().getStringExtra("intent_key_publish_title");
        this.f12578m = C714340RtN.LIZ(Z3());
        try {
            if (this.b == null) {
                finish();
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.vev1", "com_ss_android_ugc_aweme_shortvideo_ui_VEVideoPublishPreviewActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C2317371Fga.LJ();
        RoundedImageView roundedImageView = (RoundedImageView) findViewById(R.id._4h9_res_0x7f0ac5f4);
        this.a = roundedImageView;
        roundedImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Bitmap bitmap = C0SB5.a;
        if (bitmap != null) {
            this.a.setImageBitmap(bitmap);
        }
        if (this.f12578m == null) {
            ViewCompat.setTransitionName(this.a, "transition_view_v1");
            ViewCompat.setTransitionName(findViewById(R.id.yqx), "transition_view_v2");
        }
        this.d = (SurfaceView) findViewById(R.id.uk5);
        this.e = (RoundedCornerMaskView) findViewById(R.id.ujc);
        this.f = (PublishFakeFeedView) findViewById(R.id.h6y);
        VideoPublishEditModel videoPublishEditModel = this.b;
        if (videoPublishEditModel != null && videoPublishEditModel.isEnableOptimizedRatioMask()) {
            this.a.setUseCanvasWidth(true);
            this.a.setRadiusFraction(0.09f);
            this.e.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.d.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0SB2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.d.getViewTreeObserver(), this);
                    int width = this.a.d.getWidth();
                    int height = this.a.d.getHeight();
                    ViewGroup.LayoutParams layoutParams = this.a.a.getLayoutParams();
                    layoutParams.height = (int) (width / 0.75f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.a, layoutParams);
                    C0SBA.LIZ(this.a.e, ((FrameLayout.LayoutParams) this.a.d.getLayoutParams()).topMargin, width, height);
                }
            });
        }
        this.d.setVisibility(4);
        if (!PublishPreviewCloseTouchSpaceExitExperiment.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS54S0100000_17(this, 47));
        }
        this.k = (InteractStickerContainer) findViewById(R.id.l3n);
        if (this.l) {
            View viewFindViewById = findViewById(R.id.u5r);
            getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            if ((r2.heightPixels * 1.0d) / r2.widthPixels > 1.7777777777777777d) {
                viewFindViewById.setPadding(W3(10), 0, W3(10), W3(16));
            } else {
                viewFindViewById.setPadding(W3(10), 0, W3(10), 0);
            }
            PublishFakeFeedView publishFakeFeedView = this.f;
            if (publishFakeFeedView != null) {
                Boolean boolValueOf = Boolean.valueOf(PublishPreviewFeedComponentsStyleExperiment.LIZ());
                if (((Number) PublishPreviewFeedComponentsStyleExperiment.LIZ.getValue()).intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                publishFakeFeedView.LIZ(new C728750SbW(boolValueOf, Boolean.valueOf(z), null, this.j));
            }
            View viewFindViewById2 = findViewById(R.id.u5z);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS54S0100000_17(this, 48));
            AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.u7a);
            Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f082a1c);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            appCompatTextView.setCompoundDrawables(drawable, null, null, null);
            if (Z3().getBooleanExtra("preview_from_reedit", false)) {
                appCompatTextView.setText(R.string.__res_0x7f1171f3);
                viewFindViewById2.setContentDescription(getString(R.string.__res_0x7f1171f3));
            }
            VideoPublishEditModel videoPublishEditModel2 = this.b;
            if (videoPublishEditModel2 != null && videoPublishEditModel2.isRapidRedPacketVideo()) {
                VideoPublishEditModel videoPublishEditModel3 = this.b;
                if (!C0TDB.LJFF(videoPublishEditModel3, C0TDB.LJIILIIL(videoPublishEditModel3))) {
                    appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f08278d, 0, 0, 0);
                    appCompatTextView.setText(R.string.__res_0x7f1171f5);
                    appCompatTextView.setContentDescription(getResources().getString(R.string.__res_0x7f1171f5));
                }
            }
            if (C433820Gsz.LIZ()) {
                viewFindViewById2.setBackgroundResource(R.drawable.__res_0x7f080cba);
            } else {
                viewFindViewById2.setBackgroundResource(R.drawable.__res_0x7f08519a);
            }
            View viewFindViewById3 = findViewById(R.id.xoc);
            View viewFindViewById4 = findViewById(R.id.dyd);
            viewFindViewById3.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS54S0100000_17(this, 49));
            viewFindViewById4.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = viewFindViewById4.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C706770RhA.LJIILIIL(this) + C427150GiE.LIZ(2.0d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById4, layoutParams);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS54S0100000_17(this, 51));
        }
        if (this.b != null) {
            C715310Ruw.LJ("VVPPA#initData#Constructor", new AObjectS497S0100000_17(this, 12));
            this.c.LJFF(3);
            if (this.b.notUseCanvasSize()) {
                int[] iArrLJIIIIZZ = C719710S4w.LJIIIIZZ(this.b);
                iVideoWidth = iArrLJIIIIZZ[0];
                iVideoHeight = iArrLJIIIIZZ[1];
            } else {
                VideoPublishEditModel videoPublishEditModel4 = this.b;
                iVideoWidth = videoPublishEditModel4.mVideoCanvasWidth;
                if (iVideoWidth <= 0 || (iVideoHeight = videoPublishEditModel4.mVideoCanvasHeight) <= 0) {
                    iVideoWidth = videoPublishEditModel4.videoWidth();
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
            VEPreviewParams vEPreviewParamsLJIIIZ = EditPageModelExtension.LJIIIZ(this.b, 2, 30);
            if (this.b.notUseCanvasSize()) {
                vEPreviewParamsLJIIIZ.mCanvasWidth = iVideoWidth;
                vEPreviewParamsLJIIIZ.mCanvasHeight = iVideoHeight;
            }
            MutableLiveData mutableLiveData = new MutableLiveData();
            mutableLiveData.setValue(vEPreviewParamsLJIIIZ);
            MutableLiveData mutableLiveData2 = new MutableLiveData();
            C908020Zcz c908020Zcz = new C908020Zcz();
            MutableLiveData<InfoStickerModel> mutableLiveData3 = new MutableLiveData<>();
            mutableLiveData3.setValue(this.b.infoStickerModel);
            C0S1J<C714970RuO> c0s1j = new C0S1J<>();
            MutableLiveData mutableLiveData4 = new MutableLiveData();
            if (this.b.getTuningData() != null) {
                mutableLiveData4.setValue(this.b.getTuningData());
            }
            C718650S0u c718650S0u = this.c;
            c718650S0u.LJFF = mutableLiveData;
            c718650S0u.LJI = mutableLiveData2;
            c718650S0u.LJIIIZ = c908020Zcz;
            c718650S0u.LJII = new MutableLiveData();
            this.c.LJIIIIZZ = new MutableLiveData();
            this.c.LJJIIZI.LJFF = new ArrayList<>();
            this.c.LJIIJ = c0s1j;
            C0S1J<C715160Ruh> c0s1j2 = new C0S1J<>();
            C718650S0u c718650S0u2 = this.c;
            c718650S0u2.LJIIJJI = c0s1j2;
            c718650S0u2.LJIIL = new MutableLiveData();
            this.c.LJIILIIL = new MutableLiveData();
            this.c.LJIILJJIL = new MutableLiveData();
            this.c.LJJIIZI.LIZJ = new MutableLiveData<>();
            this.c.LJIILL = mutableLiveData3;
            MutableLiveData mutableLiveData5 = new MutableLiveData();
            C713000RrD c713000RrDLIZIZ = C720770S8y.LIZIZ(this.b.autoEnhanceType);
            VideoPublishEditModel videoPublishEditModel5 = this.b;
            mutableLiveData5.setValue(new C713010RrE(videoPublishEditModel5.autoEnhanceOn, videoPublishEditModel5.autoEnhanceType, true, C720780S8z.LIZ(), C720780S8z.LIZIZ(), c713000RrDLIZIZ));
            C718650S0u c718650S0u3 = this.c;
            c718650S0u3.LJIJ = mutableLiveData5;
            c718650S0u3.LJJ.observe(this, new AObserverS247S0100000_17(this, 21));
            this.c.LJJI = new AObjectS497S0100000_17(this, 13);
            ((LifecycleRegistry) getLifecycle()).markState(Lifecycle.State.STARTED);
            this.c.LIZJ(this, this, this.d);
            ViewCompat.setAccessibilityDelegate(this.d, new AccessibilityDelegateCompat() { // from class: X.0RIl
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                    accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                    view.setContentDescription(this.a.getText(R.string.__res_0x7f112c70));
                }
            });
        }
        if (!"choose_cover_page".equals(this.i) && this.f12578m == null) {
            AutoTransition autoTransition = new AutoTransition();
            getWindow().setSharedElementEnterTransition(autoTransition);
            getWindow().setSharedElementExitTransition(autoTransition);
            autoTransition.addListener((Transition.TransitionListener) new C0SB6(this));
        } else {
            Y3();
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f0603d9);
        immersionBarWith.autoStatusBarDarkModeEnable(false);
        immersionBarWith.init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (i == 4) {
            if (i2 == -1 && intent != null) {
                intent.putExtra("key_trans_request_code", 4);
                setResult(-1, intent);
                finish();
                overridePendingTransition(0, 0);
            }
        } else if (i == 11 && i2 == -1 && intent != null) {
            intent.putExtra("key_trans_request_code", 11);
            setResult(-1, intent);
            finish();
            overridePendingTransition(0, 0);
        }
        SceneContextTracker.pop(zPush);
    }

    public static void a4(FragmentActivity context, int i, SimpleDraweeView simpleDraweeView, View view, VideoPublishEditModel videoPublishEditModel, String str, PublishPageAnimation publishPageAnimation) {
        Intent intent = new Intent(context, (Class<?>) VEVideoPublishPreviewActivity.class);
        intent.putExtra("args", (Serializable) videoPublishEditModel);
        if (i == 8) {
            intent.putExtra("preview_from_publish_page", true);
            intent.putExtra("preview_from_reedit", true);
        } else if (i == 7) {
            intent.putExtra("preview_from_publish_page", true);
        }
        intent.putExtra("intent_key_publish_title", str);
        if (publishPageAnimation == null) {
            ViewCompat.setTransitionName(simpleDraweeView, "transition_view_v1");
            ViewCompat.setTransitionName(view, "transition_view_v2");
            ActivityOptionsCompat activityOptionsCompatMakeSceneTransitionAnimation = ActivityOptionsCompat.makeSceneTransitionAnimation(context, Pair.create(simpleDraweeView, "transition_view_v1"), Pair.create(view, "transition_view_v2"));
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction largeTransaction = LargeTransaction.LIZ;
                Bundle bundle = activityOptionsCompatMakeSceneTransitionAnimation.toBundle();
                largeTransaction.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                LargeTransaction.LIZJ(intent, false);
                context.startActivityForResult(intent, i, bundle);
                return;
            }
            context.startActivityForResult(intent, i, activityOptionsCompatMakeSceneTransitionAnimation.toBundle());
            return;
        }
        publishPageAnimation.LIZ(intent);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIJ(i, context, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(context, intent, i);
        }
        publishPageAnimation.LIZLLL(context);
    }
}
