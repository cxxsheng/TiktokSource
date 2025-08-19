package com.ss.android.ugc.aweme.profile.ui;

import X.C1008230cEc;
import X.C1008260cEf;
import X.C10K4;
import X.C10MT;
import X.C10RI;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19427610sp;
import X.C2227308hI;
import X.C537320KvX;
import Y.AActionS584S0100000_20;
import Y.AActionS598S0100000_38;
import Y.ACListenerS75S0100000_38;
import Y.AConsumerS125S0100000_38;
import Y.AConsumerS190S0000000_38;
import Y.ARunnableS146S0200000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileGeneralLargeFontModeOpt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.profile.experiment.BackgroundMaskOpt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter;
import com.ss.android.ugc.aweme.profile.ui.ProfileCoverPreviewActivity;
import com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView;
import com.ss.android.ugc.aweme.profile.ui.widget.StatedButton;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public class ProfileCoverPreviewActivity extends AmeSSActivity {
    public static final /* synthetic */ int x = 0;
    public PinchImageView a;
    public TextView b;
    public View c;
    public View d;
    public View e;
    public StatedButton f;
    public View g;
    public TextView h;
    public StatedButton i;
    public View j;
    public int k;
    public UrlModel l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11900m;
    public boolean n;
    public boolean o;
    public ChangeCoverPresenter p;
    public View q;
    public ViewGroup r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f11901t;
    public View u;
    public ValueAnimator v;
    public float w;

    public final void Y3() {
        super.finish();
        overridePendingTransition(R.anim.__res_0x7f010278, R.anim.__res_0x7f010278);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        if (this.r != null) {
            X3(true);
        } else {
            Y3();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ValueAnimator valueAnimator = this.v;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.v = null;
        }
        PinchImageView pinchImageView = this.a;
        if (pinchImageView != null) {
            pinchImageView.LJIIL();
        }
        ImmersionBar.with(this).destroy();
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.fitsSystemWindows(false);
        immersionBarWith.statusBarView(this.u);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.ProfileCoverPreviewActivity", "com_ss_android_ugc_aweme_profile_ui_ProfileCoverPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.ui.ProfileCoverPreviewActivity", "com_ss_android_ugc_aweme_profile_ui_ProfileCoverPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        String absolutePath;
        super.onSaveInstanceState(bundle);
        ChangeCoverPresenter changeCoverPresenter = this.p;
        if (changeCoverPresenter != null && bundle != null) {
            File file = changeCoverPresenter.LIZLLL;
            if (file == null || (absolutePath = file.getAbsolutePath()) == null) {
                absolutePath = "";
            }
            bundle.putString("profile_cover_file", absolutePath);
        }
    }

    public final void X3(boolean z) {
        final float bottomDistance;
        if (this.a == null) {
            Y3();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.v = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        PinchImageView pinchImageView = this.a;
        if (z) {
            bottomDistance = pinchImageView.getTopDistance();
        } else {
            bottomDistance = pinchImageView.getBottomDistance();
        }
        final float bottom = 0.0f;
        if (!z ? bottomDistance >= 0.0f : bottomDistance <= 0.0f) {
            this.w = bottomDistance;
            this.v.setInterpolator(new LinearInterpolator());
            if (!z) {
                bottom = this.a.getBottom();
            }
            final float alpha = this.f11901t.getAlpha();
            this.v.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.10MR
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ProfileCoverPreviewActivity profileCoverPreviewActivity = this.a;
                    float f = bottom;
                    float f2 = bottomDistance;
                    float f3 = alpha;
                    profileCoverPreviewActivity.getClass();
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    float f4 = 1.0f - animatedFraction;
                    float f5 = f2 * f4;
                    float f6 = f - f5;
                    PinchImageView pinchImageView2 = profileCoverPreviewActivity.a;
                    if (pinchImageView2 != null) {
                        pinchImageView2.f11919m.postTranslate(0.0f, f6 - (f - profileCoverPreviewActivity.w));
                        pinchImageView2.LJ();
                        pinchImageView2.invalidate();
                        float f7 = f3 * f4;
                        ViewGroup viewGroup = profileCoverPreviewActivity.r;
                        if (viewGroup != null) {
                            viewGroup.getBackground().setAlpha((int) (255.0f * f7));
                        }
                        View view = profileCoverPreviewActivity.f11901t;
                        if (view != null) {
                            view.setAlpha(f7);
                        }
                        profileCoverPreviewActivity.w = f5;
                        if (animatedFraction > 0.9d) {
                            profileCoverPreviewActivity.a.setAlpha(f4);
                        }
                    }
                }
            });
            TimonTransmit.android_animation_Animator_addListener(this.v, new Animator.AnimatorListener() { // from class: X.10MS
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
                    this.a.Y3();
                }
            });
            this.v.start();
            return;
        }
        Y3();
    }

    public void onViewClicked(View view) {
        String str;
        int id = view.getId();
        if (id == R.id.b3) {
            if (Build.VERSION.SDK_INT >= 28) {
                view.setAccessibilityPaneTitle(getText(R.string.__res_0x7f1108d8));
            } else {
                view.announceForAccessibility(getText(R.string.__res_0x7f1108d8));
            }
            finish();
            return;
        }
        if (id != R.id._1v9_res_0x7f0ab540 && id != R.id.yqq) {
            if (id != R.id.nnd && id != R.id.mv4) {
                return;
            }
            String strLJIILL = FrescoHelper.LJIILL(this.l);
            if (!TextUtils.isEmpty(strLJIILL)) {
                if (C10RI.LJIILIIL(this)) {
                    PandaLog.LIZIZ("ProfileCoverPreviewActivity", "activity is null or destroying");
                } else {
                    StatedButton statedButton = this.i;
                    Observable observableObserveOn = C537320KvX.LIZIZ(this, FrescoHelper.getImageFilePath(strLJIILL), "bpea-profile_change_cover_write_permission").observeOn(AndroidSchedulers.mainThread());
                    Objects.requireNonNull(statedButton);
                    observableObserveOn.doFinally(new AActionS584S0100000_20(statedButton, 1)).doOnComplete(new AActionS598S0100000_38(this, 5)).doOnError(new AConsumerS125S0100000_38(this, NitaOptAB.OPEN_ALL)).subscribe(new AConsumerS190S0000000_38(1), new AConsumerS190S0000000_38(2));
                }
            } else {
                DmtToast.makeNegativeToast(this, R.string.__res_0x7f11656e).show();
            }
            if (this.f11900m) {
                if (getIntent().getBooleanExtra("from_edit_profile", false)) {
                    str = "profile_edit";
                } else {
                    str = "personal_homepage";
                }
            } else {
                str = "others_homepage";
            }
            String stringExtra = getIntent().getStringExtra("user_id");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("author_id", stringExtra);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_cover_download");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("download_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileCoverPreviewActivity", "com.ss.android.ugc.aweme.profile.ui.ProfileCoverPreviewActivity", "mobCoverDownload", "()V", "0");
            return;
        }
        this.p.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        UrlModel urlModel;
        String uri;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        setTheme(R.style.__res_0x7f1201ea);
        super.onCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this).inflate(R.layout.__res_0x7f0d2a15, (ViewGroup) null);
        this.r = viewGroup;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, viewGroup);
        overridePendingTransition(R.anim.__res_0x7f0101ce, R.anim.__res_0x7f0101cf);
        ViewGroup viewGroup2 = this.r;
        this.a = (PinchImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.b3);
        this.f = (StatedButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.nnd);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._1v9_res_0x7f0ab540);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.cgo);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.yqq);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.j, R.id.mv4);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.i = (StatedButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.e3s);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.cancel_btn);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        this.f11901t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.r, R.id.e1h);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new ACListenerS75S0100000_38(this, 30));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS75S0100000_38(this, 30));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS75S0100000_38(this, 30));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS75S0100000_38(this, 30));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, new ACListenerS75S0100000_38(this, 32));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS75S0100000_38(this, 30));
        this.a.setCanDoubleTap(false);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.status_bar);
        this.l = (UrlModel) getIntent().getSerializableExtra("header_cover_url");
        this.f11900m = getIntent().getBooleanExtra("is_self", false);
        this.n = getIntent().getBooleanExtra("disable_edit", this.n);
        this.o = getIntent().getBooleanExtra("use_default_pure_cover", false);
        this.k = getIntent().getIntExtra("bg_color", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.ConstBGInverse));
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.fcj);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._0rc_res_0x7f0aae20);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.b_a_res_0x7f0a1321);
        int i = 8;
        findViewById(R.id.bwz).setVisibility(8);
        this.b.setVisibility(8);
        this.f.setVisibility(8);
        this.j.setVisibility(0);
        this.q.setVisibility(0);
        this.a.setMaxScale(2.5f);
        this.a.setCanScale(true);
        this.a.setmEnableOverMoveAnim(true);
        setStatusBarColor();
        this.a.setMoveAnimListener(new C10MT(this));
        TextView textView = this.h;
        if (this.f11900m && !this.n) {
            i = 0;
        }
        textView.setVisibility(i);
        TextView textView2 = this.h;
        if (textView2.getVisibility() == 0 && AccountProxyService.userService().getCurUser().getCanSetVideoCover() && !Keva.getRepo("keva_repo_profile_component").getBoolean("change_cover_by_post_btn_clicked", false)) {
            TimonTransmit.android_view_View_post(textView2, new ARunnableS146S0200000_4(this, textView2, 5));
        }
        if (this.i != null && ProfileGeneralLargeFontModeOpt.LIZ()) {
            StatedButton statedButton = this.i;
            ProfileLargeFontModeUtil.LIZ.getClass();
            PandaViewUtils.LJIILIIL(statedButton, ProfileLargeFontModeUtil.LJIIZILJ(20));
            PandaViewUtils.LJIILL(this.i, ProfileLargeFontModeUtil.LJIIZILJ(20));
        }
        this.b.setText(R.string.__res_0x7f116d2c);
        this.b.setContentDescription(getResources().getString(R.string.__res_0x7f116d2c));
        if (BackgroundMaskOpt.LIZ(getIntent().getStringExtra("user_id"))) {
            UrlModel urlModel2 = this.l;
            if (urlModel2 != null) {
                uri = urlModel2.getUri();
            } else {
                uri = null;
            }
            C1008260cEf c1008260cEf = C1008230cEc.LIZ;
            Integer numLIZ = C1008230cEc.LIZ(uri, this.f11900m);
            if (numLIZ != null) {
                this.r.setBackgroundColor(numLIZ.intValue());
            } else {
                this.r.setBackgroundColor(this.k);
            }
        } else {
            this.r.setBackgroundColor(this.k);
        }
        PinchImageView pinchImageView = this.a;
        pinchImageView.setContentDescription(pinchImageView.getContext().getString(R.string.__res_0x7f116d31));
        this.a.setNeedScaleToMin(true);
        if (this.o && (urlModel = this.l) != null && urlModel.getUrlList() != null) {
            this.l.getUrlList().clear();
            if (TiktokSkinHelper.isNightMode()) {
                this.l.getUrlList().add(C19427610sp.LIZ("profile_bg_black.png"));
                this.r.setBackgroundColor(-234881024);
            } else {
                this.l.getUrlList().add(C19427610sp.LIZ("profile_bg_white.png"));
                this.r.setBackgroundColor(-15329770);
            }
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(this.l));
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.LIZJ();
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(700));
        lightenImageRequestBuilderLoad.callerId("ProfileCoverPreviewActivity");
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.10MQ
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                PinchImageView pinchImageView2 = this.a.a;
                if (pinchImageView2 != null) {
                    pinchImageView2.setImageBitmap(bitmap);
                }
            }
        });
        ChangeCoverPresenter changeCoverPresenter = new ChangeCoverPresenter(this, null, false);
        this.p = changeCoverPresenter;
        changeCoverPresenter.LJFF(bundle);
        if (getIntent().getBooleanExtra("open_action_sheet", false)) {
            this.p.LIZ();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        this.p.LJ(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    public static void Z3(Context context, UrlModel urlModel, boolean z, String str, int i, String str2, boolean z2) {
        Intent intent = new Intent(context, (Class<?>) ProfileCoverPreviewActivity.class);
        intent.putExtra("header_cover_url", (Serializable) urlModel);
        intent.putExtra("is_self", z);
        intent.putExtra("enter_from", str);
        intent.putExtra("disable_edit", false);
        intent.putExtra("bg_color", i);
        intent.putExtra("from_edit_profile", context instanceof ProfileEditActivity);
        intent.putExtra("user_id", str2);
        intent.putExtra("open_action_sheet", z2);
        intent.putExtra("use_default_pure_cover", false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
