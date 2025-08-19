package com.ss.android.ugc.aweme.profile.ui;

import X.C0GIK;
import X.C0GOK;
import X.C0HHR;
import X.C0L4L;
import X.C0M4X;
import X.C0T9N;
import X.C0W45;
import X.C108Q;
import X.C10M9;
import X.C10W6;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1280360jJX;
import X.C1783520wP5;
import X.C1AVR;
import X.C1AVY;
import X.C1D81;
import X.C1D82;
import X.C1D88;
import X.C1D89;
import X.C2020807p5;
import X.C2137708Iy;
import X.C21606319aM;
import X.C2264041Dcl;
import X.C2313141FZl;
import X.C539650KzI;
import X.C564520LyJ;
import X.C819590Vyk;
import X.InterfaceC539680KzL;
import X.ViewOnClickListenerC2370609An;
import Y.ACListenerS75S0100000_38;
import Y.ACListenerS81S0100000_44;
import Y.ACListenerS84S0100000_48;
import Y.AObjectS138S0000000_48;
import Y.AObjectS206S0200000_48;
import Y.AObjectS303S0100000_12;
import Y.AObjectS347S0200000_48;
import Y.AObjectS525S0100000_48;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Instrumentation;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.aigc.LoraPortraitChangeEvent;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.format.FormatMyProfileAvatarStatus;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.profile.ui.avatar.settings.AvatarAnimationEnableSetting;
import com.ss.android.ugc.aweme.profile.ui.commercialize.AvatarDecorationEntryDelegate;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.AiPortraitHomepage;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.specact.legacy.SpecActServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class HeaderDetailActivity extends AmeActivity implements InterfaceC539680KzL, C108Q {
    public static final /* synthetic */ int p1 = 0;
    public String[] A;
    public ImageRequest[] B;
    public AvatarPresenter D;
    public UserPresenter E;
    public String F;
    public ObjectAnimator G;
    public C1D82 H;
    public C1D81 I;

    /* renamed from: J, reason: collision with root package name */
    public AvatarDecorationEntryDelegate f11891J;
    public boolean K;
    public boolean L;
    public C1AVR L0;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f11892O;
    public ImageView P;
    public ImageView Q;
    public ViewOnClickListenerC2370609An R;
    public LinearLayout S;
    public ViewGroup T;
    public FrameLayout U;
    public C2137708Iy V;
    public FrameLayout W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f11893X;
    public String[] a;
    public View b;
    public View c;
    public RemoteImageView d;
    public View e;
    public FixedRatioFrameLayout f;
    public ViewGroup g;
    public ImageView h;
    public ImageView i;
    public View j;
    public View k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f11895m;
    public StateDmtTextView n;
    public TextView o;
    public DmtTextView p;
    public RelativeLayout q;
    public RemoteImageView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f11896t;
    public RemoteImageView u;
    public float v;
    public User w;
    public Challenge z;
    public boolean x = true;
    public boolean y = true;
    public String C = "personal_homepage";
    public int M = -1;

    /* renamed from: Y, reason: collision with root package name */
    public final CompositeDisposable f11894Y = new CompositeDisposable();
    public final C1D89 Z = new C1D89(this);
    public Job H0 = null;
    public Job P0 = null;
    public AiProfileModelResponse V0 = null;
    public AiPortraitModelListResponse b1 = null;
    public C0M4X g1 = null;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x08df  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0918  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0923  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x09c8  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0a2a  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0a5f  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0ace  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0bdb  */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3115
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity.onCreate(android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f0101cf);
    }

    public final boolean k4() {
        if (this.w == null) {
            return false;
        }
        return AccountProxyService.userService().isMe(this.w.getUid());
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void Z3() {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone((ConstraintLayout) this.g);
        constraintSet.connect(R.id.jj3, 4, R.id.a_x_res_0x7f0a0c61, 3);
        constraintSet.connect(R.id.jj3, 3, R.id._0nd_res_0x7f0aad81, 3);
        constraintSet.applyTo((ConstraintLayout) this.g);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C1D82 c1d82 = this.H;
        if (c1d82 != null) {
            c1d82.onBackPressed();
        }
        if (this.K) {
            if (SettingsManager.getInstance().getBooleanValue("profile_header_avatar_detail_optimize", true)) {
                RemoteImageView remoteImageView = this.d;
                if (remoteImageView != null) {
                    remoteImageView.setTransitionName(null);
                }
            } else {
                C1D82 c1d822 = this.H;
                if (c1d822 != null) {
                    c1d822.dc();
                }
            }
            supportFinishAfterTransition();
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        IExternalService.Companion.getOrDefault().aiCreationService().clearProfilePortraitCache();
        EventBusWrapper.unregister(this);
        ObjectAnimator objectAnimator = this.G;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        Job job = this.P0;
        if (job != null) {
            job.cancel((CancellationException) null);
        }
        Job job2 = this.H0;
        if (job2 != null) {
            job2.cancel((CancellationException) null);
        }
        this.f11894Y.dispose();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (C21606319aM.LJ(this.w)) {
            C21606319aM.LIZIZ(this.w, "personal_homepage_headpage", "personal_homepage_headpage", FormatMyProfileAvatarStatus.fromCode(this.M), "personal_homepage");
        }
    }

    public final void l4() {
        C2313141FZl c2313141FZlLIZ;
        C1D88 c1d88LIZ;
        if (!C0W45.LIZLLL() || (c2313141FZlLIZ = C0W45.LIZ()) == null || (c1d88LIZ = c2313141FZlLIZ.LIZ()) == null) {
            return;
        }
        String strLIZJ = c1d88LIZ.LIZJ();
        if (TextUtils.isEmpty(strLIZJ)) {
            return;
        }
        SpecActServiceImpl.LJIILJJIL().LJIIJ(this, strLIZJ);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "head");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_activity_page", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity", "com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity", "onSetSameClicked", "()V", "0");
        if (C0W45.LIZLLL()) {
            EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
            eventMapBuilder2.appendParam("enter_from", "others_homepage");
            eventMapBuilder2.appendParam("gen", "donation");
            eventMapBuilder2.appendParam("to_user_id", this.w.getUid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("xmas_photo_activity_click", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity", "com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity", "onSetSameClicked", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        if (!isFinishing() && Build.VERSION.SDK_INT >= 29 && this.K) {
            new Instrumentation().callActivityOnSaveInstanceState(this, new Bundle());
        }
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.hea11", "com_ss_android_ugc_aweme_profile_ui_HeaderDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.ui.hea11", "com_ss_android_ugc_aweme_profile_ui_HeaderDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void d4() {
        boolean z;
        if (EnterpriseServiceImpl.LJJJJLL().LJIILLIIL(this, this.w, 1, new AObjectS525S0100000_48(this, 6)) || C10M9.LIZ(this, this.w, true)) {
            return;
        }
        if (getIntent() != null && getIntent().getBooleanExtra("change_avatar_with_camera_opt", false)) {
            z = true;
        } else {
            z = false;
        }
        String str = "click_head";
        if (z) {
            C539650KzI c539650KzI = new C539650KzI(11, this, null, null);
            c539650KzI.LJ = "personal_homepage";
            c539650KzI.LJFF = "click_head";
            c539650KzI.LJII = this;
            if (this.D == null) {
                this.D = new AvatarPresenter();
            }
            this.D.startChangeAvatarWithCameraOpt(c539650KzI);
        } else if (this.K) {
            this.D.enableGalleryActivityAnimation(false);
            this.D.chooseImage(11);
        } else {
            this.D.enableGalleryActivityAnimation(true);
            this.D.onClickUploadAvatarImage(11);
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_method", str);
            eventMapBuilder.appendParam("enter_from", this.C);
            eventMapBuilder.appendParam("is_first_replace", "0");
            C0L4L.LIZ(eventMapBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_profile_info", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity", "com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity", "changeAvatar", "()V", "0");
        }
        str = "profile_icon";
        EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
        eventMapBuilder2.appendParam("enter_method", str);
        eventMapBuilder2.appendParam("enter_from", this.C);
        eventMapBuilder2.appendParam("is_first_replace", "0");
        C0L4L.LIZ(eventMapBuilder2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_profile_info", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity", "com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity", "changeAvatar", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n4() {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity.n4():void");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        ViewOnClickListenerC2370609An viewOnClickListenerC2370609An = this.R;
        if (viewOnClickListenerC2370609An != null) {
            bundle.putBoolean("digg_status", viewOnClickListenerC2370609An.f);
        }
        super.onSaveInstanceState(bundle);
    }

    public final void r4(boolean z) {
        ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
        if (z) {
            layoutParams.width = -2;
            layoutParams.height = -1;
            this.f.setMode(0);
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
            this.f.setMode(1);
        }
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadFailed(Exception exc) {
        AvatarPresenter avatarPresenter;
        C1783520wP5.LIZ("HeaderDetailActivity", "onAvatarUploadFailed ");
        if (isViewValid() && (avatarPresenter = this.D) != null) {
            avatarPresenter.dismissProgressDialog();
            if ((exc instanceof ApiServerException) && ((ApiException) exc).getErrorCode() == 20022) {
                MobClickCombiner.onEvent(this, "profile_image_setting", "review_failure");
            }
            C819590Vyk.LJFF(this, exc, R.string.__res_0x7f1101c1);
        }
    }

    @Override // X.InterfaceC539680KzL
    public final void onChooseAvatarSuccess(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChooseAvatarSuccess path ");
        sb.append(str);
        C1783520wP5.LIZ("HeaderDetailActivity", StringBuilderCache.release(sb));
        this.F = str;
        AvatarPresenter avatarPresenter = this.D;
        if (avatarPresenter != null) {
            avatarPresenter.uploadAvatar();
            avatarPresenter.showProgressDialog();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.hea11", "INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_HeaderDetailActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new AObjectS347S0200000_48(this, configuration, 4));
    }

    public final void X3(ViewGroup viewGroup) throws Resources.NotFoundException {
        int i;
        SpannableStringBuilder spannableStringBuilder;
        if (k4() && C21606319aM.LJ(this.w)) {
            if (AiPortraitHomepage.isOpened()) {
                i = R.drawable.__res_0x7f084fa8;
            } else {
                i = R.drawable.__res_0x7f084fa7;
            }
            String string = getResources().getString(R.string.__res_0x7f116d1b);
            if (AiPortraitHomepage.isOpened()) {
                string = getResources().getString(R.string.__res_0x7f116d1c);
            }
            if (string != null && string.length() != 0) {
                spannableStringBuilder = new SpannableStringBuilder(string);
                final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00B7FF");
                final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#5379FF");
                spannableStringBuilder.setSpan(new ReplacementSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2) { // from class: X.04BP
                    public final int a;
                    public final int b;

                    {
                        this.a = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                        this.b = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(paint.measureText(charSequence, i2, i3));
                        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                        if (fontMetricsInt != null) {
                            fontMetricsInt.top = fontMetricsInt2.top;
                            fontMetricsInt.ascent = fontMetricsInt2.ascent;
                            fontMetricsInt.descent = fontMetricsInt2.descent;
                            fontMetricsInt.bottom = fontMetricsInt2.descent;
                        }
                        return iRoundToInt;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        if (charSequence == null) {
                            return;
                        }
                        float fMeasureText = paint.measureText(charSequence, 0, i2);
                        paint.setShader(new LinearGradient(fMeasureText, 0.0f, fMeasureText + paint.measureText(charSequence, i2, i3), 0.0f, this.a, this.b, Shader.TileMode.CLAMP));
                        canvas.drawText(charSequence, i2, i3, f, i5, paint);
                    }
                }, 0, string.length(), 33);
            } else {
                spannableStringBuilder = new SpannableStringBuilder("");
            }
            C0M4X c0m4x = new C0M4X(this);
            ImageView imageView = c0m4x.a;
            if (imageView != null) {
                imageView.setImageResource(i);
            }
            DmtTextView dmtTextView = c0m4x.b;
            if (dmtTextView != null) {
                dmtTextView.setText(spannableStringBuilder);
            }
            Y3(viewGroup, c0m4x, 6);
        }
    }

    public final ImageRequest h4(String str) {
        int i;
        int i2;
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        imageDecodeOptionsBuilder.setDecodeAllFrames(false);
        ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
        Uri uri = Uri.parse(str);
        if (FileHelper.LIZ(uri.getPath())) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(uri.getPath(), options);
            int i3 = options.outWidth;
            int i4 = options.outHeight;
            if (i3 <= 720 && i4 <= 1280) {
                i = 1;
            } else {
                int i5 = i3 >> 1;
                int i6 = i4 >> 1;
                i = 1;
                while (i5 / i > 720 && i6 / i > 1280) {
                    i <<= 1;
                }
            }
            int[] iArr = {i3 >> i, i4 >> i};
            int i7 = iArr[0];
            if (i7 > 0 && (i2 = iArr[1]) > 0) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i7, i2));
            }
        }
        return imageRequestBuilderNewBuilderWithSource.build();
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
        if (avatarUri == null) {
            DmtToast.makeNegativeToast(this, R.string.__res_0x7f1101c1).show();
            this.D.dismissProgressDialog();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAvatarUploadSuccess avatarUri ");
        sb.append(avatarUri.getUri());
        C1783520wP5.LIZ("HeaderDetailActivity", StringBuilderCache.release(sb));
        this.I.LIZ = avatarUri;
        this.E.updateAvatar(avatarUri);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("file://");
        sb2.append(this.F);
        Uri uri = Uri.parse(StringBuilderCache.release(sb2));
        Fresco.getImagePipeline().evictFromCache(uri);
        C1AVR c1avr = this.L0;
        if (c1avr != null) {
            c4(this.L0, false, new C2020807p5(c1avr.LJI(), this.F), uri.toString());
            k4();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(LoraPortraitChangeEvent loraPortraitChangeEvent) {
        IExternalService.Companion companion = IExternalService.Companion;
        if (companion.getOrDefault().abTestService().isSupportMultiLoraPortraitManager()) {
            return;
        }
        C0M4X c0m4x = this.g1;
        if (c0m4x != null) {
            c0m4x.LIZJ(R.drawable.__res_0x7f084e75, getResources().getString(R.string.__res_0x7f116d0c));
        }
        if (loraPortraitChangeEvent instanceof LoraPortraitChangeEvent.PortraitDeleteEvent) {
            this.V0 = null;
        } else {
            companion.asyncSpi().execute(new AObjectS303S0100000_12(this, 19)).onFailure(new AObjectS138S0000000_48(3));
        }
    }

    public void showLoadAnim(final View view) {
        ObjectAnimator objectAnimator = this.G;
        if (objectAnimator != null) {
            objectAnimator.start();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", 0.0f, 360.0f);
        this.G = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(600L);
        this.G.setRepeatCount(-1);
        this.G.setInterpolator(new LinearInterpolator());
        this.G.start();
        TimonTransmit.android_animation_Animator_addListener(this.G, new Animator.AnimatorListener() { // from class: X.0ht6
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                if (this.b.K) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    view.setAlpha(1.0f);
                } else {
                    view.setScaleX(0.0f);
                    view.setScaleY(0.0f);
                    view.setAlpha(0.0f);
                }
                view.setRotation(0.0f);
                view.setVisibility(0);
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(C0GOK c0gok) {
        IExternalService.Companion companion = IExternalService.Companion;
        if (!companion.getOrDefault().abTestService().isSupportMultiLoraPortraitManager()) {
            return;
        }
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent: ");
        sb.append(c0gok.LIZ);
        ToolsLogUtil.i(c0gik, "HeaderDetailActivity", StringBuilderCache.release(sb));
        C0M4X c0m4x = this.g1;
        if (c0m4x != null) {
            c0m4x.LIZJ(R.drawable.__res_0x7f084e75, getResources().getString(R.string.__res_0x7f116d0c));
        }
        companion.asyncSpi().execute(new AObjectS303S0100000_12(this, 21)).onFailure(new AObjectS138S0000000_48(3));
    }

    public static void o4(Activity activity, Bundle bundle) {
        if (activity != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "aweme://user/header/preview");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
            activity.overridePendingTransition(0, 0);
        }
    }

    public final void j4(View view, boolean z) throws Resources.NotFoundException {
        final String string;
        if (view == null) {
            return;
        }
        if (z) {
            string = getResources().getString(R.string.__res_0x7f116d14);
        } else {
            string = getResources().getString(R.string.__res_0x7f116d13);
        }
        C0HHR.LJ(view, new C0T9N() { // from class: X.0huB
            @Override // X.C0T9N
            public final void LIZ(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                String str = string;
                accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                accessibilityNodeInfoCompat.setContentDescription(str);
            }
        });
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
        if (!isViewValid()) {
            return;
        }
        this.D.dismissProgressDialog();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
        if (z) {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        if (i == 4) {
            C2264041Dcl c2264041Dcl = C2264041Dcl.LIZIZ;
            if (c2264041Dcl.LJIILIIL(C1280360jJX.LIZIZ(this))) {
                c2264041Dcl.LJI(C1280360jJX.LIZIZ(this), false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        if (isViewValid() && this.E != null && this.D != null) {
            if (i == 4) {
                c4(this.L0, false, null, this.A);
                k4();
            } else {
                if (i != 130 && i != 129) {
                    if (4 != i) {
                        if (i == 116) {
                            return;
                        }
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onUserUpdateFailed type ");
                    sb.append(i);
                    C1783520wP5.LIZ("HeaderDetailActivity", StringBuilderCache.release(sb));
                }
                C819590Vyk.LJFF(this, exc, R.string.__res_0x7f1170f7);
            }
            this.D.dismissProgressDialog();
            if (exc instanceof ApiServerException) {
                if (!TwiceVerifyManager.LIZIZ().LIZ(this, exc, new SingleObserver<String>() { // from class: X.1D80
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable disposable) {
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable th) {
                        DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f1170f7).show();
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(String str) {
                        AvatarUri avatarUri;
                        C1D81 c1d81 = this.a.I;
                        HeaderDetailActivity headerDetailActivity = c1d81.LIZIZ.get();
                        if (headerDetailActivity != null && (avatarUri = c1d81.LIZ) != null) {
                            headerDetailActivity.onAvatarUploadSuccess(avatarUri);
                            c1d81.LIZ = null;
                        }
                    }
                })) {
                    if (((ApiException) exc).getErrorCode() == 20022) {
                        MobClickCombiner.onEvent(this, "profile_image_setting", "review_failure");
                    }
                } else {
                    return;
                }
            }
            C819590Vyk.LJFF(this, exc, R.string.__res_0x7f1170f7);
        }
    }

    public static void q4(FragmentActivity fragmentActivity, Bundle bundle, Bundle bundle2) {
        Boolean boolValueOf = Boolean.FALSE;
        if (bundle != null) {
            boolValueOf = Boolean.valueOf(bundle.getBoolean("no_animation"));
        }
        if (bundle2 != null && fragmentActivity != null && !((Boolean) AvatarAnimationEnableSetting.LIZ.getValue()).booleanValue() && !boolValueOf.booleanValue()) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "aweme://user/header/preview");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.withBundleAnimation(bundle2);
            smartRouteBuildRoute.open();
            fragmentActivity.overridePendingTransition(0, 0);
            return;
        }
        o4(fragmentActivity, bundle);
    }

    public final void Y3(ViewGroup viewGroup, C0M4X c0m4x, int i) throws Resources.NotFoundException {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 6) {
                            if (i == 7) {
                                c0m4x.LIZ(true, new ACListenerS84S0100000_48(this, 27));
                            }
                        } else {
                            c0m4x.setId(R.id.uyo);
                            SceneContextHookUtil.setViewInvokePoint(c0m4x, "com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity.addChildView()");
                            c0m4x.LIZ(true, new ACListenerS81S0100000_44(this, 33));
                        }
                    } else {
                        ImageView loadingIcon = c0m4x.getLoadingIcon();
                        this.P = loadingIcon;
                        if (loadingIcon != null) {
                            loadingIcon.setImageResource(R.drawable.__res_0x7f084251);
                        }
                        this.Q = c0m4x.getIcon();
                        c0m4x.LIZ(false, new ACListenerS84S0100000_48(this, 25));
                    }
                } else {
                    c0m4x.LIZ(true, new ACListenerS75S0100000_38(this, 31));
                }
            } else {
                c0m4x.LIZ(true, new ACListenerS84S0100000_48(this, 26));
            }
        } else {
            ImageView icon = c0m4x.getIcon();
            if (icon != null) {
                this.R = new ViewOnClickListenerC2370609An(icon, this.N, this.w, c0m4x, new AObjectS206S0200000_48(this, c0m4x, 1));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0m4x, this.R);
            j4(c0m4x, this.N);
        }
        C564520LyJ.LIZ(c0m4x);
        viewGroup.addView(c0m4x);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r5, int r6, android.content.Intent r7) {
        /*
            r4 = this;
            java.lang.String r1 = "onActivityResult"
            java.lang.String r0 = "activity"
            boolean r3 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r4, r1, r0)
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil r0 = com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.INSTANCE
            boolean r0 = r0.isInit()
            if (r0 == 0) goto L1b
            java.lang.Class r0 = r4.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.callOnActivityResult(r0)
        L1b:
            super.onActivityResult(r5, r6, r7)
            r0 = -1
            r1 = 0
            if (r6 != r0) goto L33
            if (r7 == 0) goto L4c
            java.lang.String r0 = "extra_need_finish"
            boolean r0 = r7.getBooleanExtra(r0, r1)
            if (r0 == 0) goto L4c
            r4.finish()
        L2f:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r3)
            return
        L33:
            if (r6 != 0) goto L4c
            if (r7 == 0) goto L4c
            java.lang.String r0 = "extra_restart_gallery"
            boolean r0 = r7.getBooleanExtra(r0, r1)
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r0 = r4.D
            r0.enableGalleryActivityAnimation(r1)
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r1 = r4.D
            r0 = 11
            r1.chooseImage(r0)
            goto L2f
        L4c:
            java.lang.String r2 = "enter_from"
            if (r7 == 0) goto L5b
            java.lang.String r0 = r4.C
            r7.putExtra(r2, r0)
        L55:
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r0 = r4.D
            r0.onActivityResult(r5, r6, r7)
            goto L2f
        L5b:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            boolean r0 = X.C192374107t.LIZIZ(r0)
            if (r0 == 0) goto L55
            r0 = 10019(0x2723, float:1.404E-41)
            if (r5 != r0) goto L55
            java.lang.String r1 = r4.C
            java.lang.String r0 = "personal_homepage"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L55
            android.content.Intent r7 = new android.content.Intent
            r7.<init>()
            java.lang.String r0 = r4.C
            r7.putExtra(r2, r0)
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a4(com.ss.android.ugc.aweme.base.ui.RemoteImageView r8, boolean r9, com.ss.android.ugc.aweme.profile.model.User r10, java.lang.String... r11) {
        /*
            r7 = this;
            if (r8 != 0) goto L3
            return
        L3:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r4 = 0
            if (r11 == 0) goto L53
            int r0 = r11.length
            if (r0 == 0) goto L53
            int r6 = r11.length
            r3 = 0
        L10:
            if (r3 >= r6) goto L37
            r2 = r11[r3]
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r2)
            if (r0 != 0) goto L2c
            boolean r0 = X.C10W6.LJIL(r10)
            if (r0 != 0) goto L2f
            java.lang.String r1 = r2.toLowerCase()
            java.lang.String r0 = "webp"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L2f
        L2c:
            int r3 = r3 + 1
            goto L10
        L2f:
            com.facebook.imagepipeline.request.ImageRequest r0 = r7.h4(r2)
            r5.add(r0)
            goto L2c
        L37:
            boolean r0 = X.C619602Nb.LIZ(r5)
            if (r0 == 0) goto L53
            int r3 = r11.length
            r2 = 0
        L3f:
            if (r2 >= r3) goto L53
            r1 = r11[r2]
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)
            if (r0 != 0) goto L50
            com.facebook.imagepipeline.request.ImageRequest r0 = r7.h4(r1)
            r5.add(r0)
        L50:
            int r2 = r2 + 1
            goto L3f
        L53:
            r2 = 0
            if (r9 == 0) goto L97
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = X.C0W3D.LIZIZ(r10)
            if (r0 == 0) goto L95
            java.util.List r0 = r0.getUrlList()
            com.facebook.imagepipeline.core.ImagePipeline r6 = com.facebook.drawee.backends.pipeline.Fresco.getImagePipeline()
            java.util.Iterator r3 = r0.iterator()
        L68:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L95
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            android.net.Uri r0 = android.net.Uri.parse(r1)
            boolean r0 = r6.isInBitmapMemoryCache(r0)
            if (r0 == 0) goto L68
        L7e:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L88
            com.facebook.imagepipeline.request.ImageRequest r2 = r7.h4(r1)
        L88:
            boolean r0 = X.C619602Nb.LIZ(r5)
            if (r0 == 0) goto L97
            r0 = 2131241113(0x7f082899, float:1.809858E38)
            com.ss.android.ugc.aweme.base.FrescoHelper.bindDrawableResource(r8, r0)
            return
        L95:
            r1 = r2
            goto L7e
        L97:
            int r0 = r5.size()
            com.facebook.imagepipeline.request.ImageRequest[] r0 = new com.facebook.imagepipeline.request.ImageRequest[r0]
            r7.B = r0
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = com.facebook.drawee.backends.pipeline.Fresco.newDraweeControllerBuilder()
            com.facebook.imagepipeline.request.ImageRequest[] r0 = r7.B
            java.lang.Object[] r0 = r5.toArray(r0)
            r1.setFirstAvailableImageRequests(r0)
            com.facebook.drawee.interfaces.DraweeController r0 = r8.getController()
            r1.setOldController(r0)
            r1.setAutoPlayAnimations(r4)
            if (r2 == 0) goto Lbb
            r1.setLowResImageRequest(r2)
        Lbb:
            com.facebook.drawee.controller.AbstractDraweeController r0 = r1.build()
            r8.setController(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity.a4(com.ss.android.ugc.aweme.base.ui.RemoteImageView, boolean, com.ss.android.ugc.aweme.profile.model.User, java.lang.String[]):void");
    }

    public final void c4(C1AVR c1avr, boolean z, C2020807p5 c2020807p5, String... strArr) {
        if (C1AVY.b.LIZ() && c1avr != null) {
            if ((!c1avr.LJ() || !k4()) && c2020807p5 == null) {
                RemoteImageView remoteImageView = this.d;
                User user = this.w;
                a4(remoteImageView, true, user, C10W6.LJIIIIZZ(C10W6.LIZ(user)));
                return;
            }
            if (c2020807p5 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(c2020807p5.LIZIZ);
                a4(this.d, false, this.w, Uri.parse(StringBuilderCache.release(sb)).toString());
                return;
            }
            User curUser = AccountProxyService.get().userService().getCurUser();
            if (!c1avr.LJI()) {
                a4(this.d, true, curUser, C10W6.LJIIIIZZ(C10W6.LIZ(curUser)));
                return;
            } else if (c1avr.LJFF()) {
                a4(this.d, false, curUser, Uri.fromFile(new File(c1avr.LIZJ())).toString());
                return;
            } else {
                a4(this.d, true, curUser, C10W6.LJIIIIZZ(C10W6.LIZ(curUser)));
                return;
            }
        }
        a4(this.d, z, this.w, strArr);
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String str, boolean z, int i2) {
        if (i == 2) {
            onHitIllegalMsg(str, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(str, z);
        }
        if (i2 != 4) {
            if (i2 == 129 || i2 == 130) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserUpdateSuccess type ");
                sb.append(i2);
                C1783520wP5.LIZ("HeaderDetailActivity", StringBuilderCache.release(sb));
            }
        } else if (i == 0) {
            DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117086).show();
        }
        AvatarPresenter avatarPresenter = this.D;
        if (avatarPresenter != null) {
            avatarPresenter.dismissProgressDialog();
        }
    }
}
