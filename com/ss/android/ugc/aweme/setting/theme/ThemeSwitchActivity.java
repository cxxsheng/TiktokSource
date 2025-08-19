package com.ss.android.ugc.aweme.setting.theme;

import X.C038Z;
import X.C0X4Y;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C511640JvD;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS107S0100000_20;
import Y.ADListenerS708S0100000_20;
import Y.AFunctionS453S0100000_20;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.transition.ChangeBounds;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.theme.SkinPreviewManager;
import com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity;
import com.ss.android.ugc.aweme.setting.theme.guide.LightThemeGuideDialogFragment;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.subjects.PublishSubject;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class ThemeSwitchActivity extends AmeSSActivity implements Observer<Integer> {
    public static Bitmap s;
    public Map<Integer, View> a = new LinkedHashMap();
    public final TransmitHandler b;
    public PthreadTimer c;
    public SkinPreviewManager d;
    public final ValueAnimator e;
    public int f;
    public int g;
    public final Lazy h;
    public final Lazy i;
    public final ValueAnimator j;
    public int k;
    public CustomOptionBottomFragment l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12279m;
    public boolean n;
    public boolean o;
    public String p;
    public final PublishSubject<Boolean> q;
    public Disposable r;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        d4(new ALambdaS851S0100000_20(this, 692), false);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.Transparent);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        Disposable disposable = this.r;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    public final void Y3() {
        _$_findCachedViewById(R.id.wcb).setScaleX(1.0f);
        _$_findCachedViewById(R.id.wcb).setScaleY(1.0f);
        _$_findCachedViewById(R.id.wdf).setScaleX(1.0f);
        _$_findCachedViewById(R.id.wdf).setScaleY(1.0f);
        this.e.start();
    }

    public final String Z3() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) ((DmtTextView) _$_findCachedViewById(R.id._0af_res_0x7f0aab75)).getText());
        sb.append(", ");
        if (((CompoundButton) _$_findCachedViewById(R.id.zni)).isChecked()) {
            str = "已打开";
        } else {
            str = "已关闭";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: X.0X4b
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    final ThemeSwitchActivity themeSwitchActivity = this.b;
                    themeSwitchActivity.b.post(new Runnable() { // from class: X.0X4a
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            themeSwitchActivity.a4(false);
                        }
                    });
                } finally {
                    StackCarrier.restore(this);
                }
            }
        };
        int i = 60 - Calendar.getInstance().get(13);
        PthreadTimer pthreadTimer = new PthreadTimer("ThemeSwitchActivity");
        this.c = pthreadTimer;
        pthreadTimer.schedule(transmitTimerTask, (i * 1000) + 100, 60000L);
    }

    public final void j4() {
        ((Guideline) _$_findCachedViewById(R.id.k6x)).setGuidelineEnd(this.g + this.f + DimensUtilKt.getDp(24) + _$_findCachedViewById(R.id.d_p_res_0x7f0a1fe3).getHeight());
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.d_p_res_0x7f0a1fe3).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) layoutParams).topToBottom = R.id.b_d_res_0x7f0a1324;
        ViewExtensionsKt.LJIIIIZZ(_$_findCachedViewById(R.id.b_d_res_0x7f0a1324));
    }

    public final void k4() {
        ((Guideline) _$_findCachedViewById(R.id.k6x)).setGuidelineEnd(this.g + DimensUtilKt.getDp(24) + _$_findCachedViewById(R.id.d_p_res_0x7f0a1fe3).getHeight());
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.d_p_res_0x7f0a1fe3).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) layoutParams).topToBottom = R.id.a_8_res_0x7f0a0ce4;
        ViewExtensionsKt.makeGone(_$_findCachedViewById(R.id.b_d_res_0x7f0a1324));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        this.c.cancel();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.the.ThemeSwitchActivity", "com_ss_android_ugc_aweme_setting_theme_ThemeSwitchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.the.ThemeSwitchActivity", "com_ss_android_ugc_aweme_setting_theme_ThemeSwitchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public ThemeSwitchActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThemeSwitchActivity_<init>_mHandler");
        this.b = transmitHandler;
        this.c = new PthreadTimer("ThemeSwitchActivity");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.9f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(this, 97));
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(300L);
        this.e = valueAnimatorOfFloat;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 694));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 695));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS205S0100000_20(this, 95));
        valueAnimatorOfFloat2.setStartDelay(100L);
        valueAnimatorOfFloat2.setDuration(200L);
        this.j = valueAnimatorOfFloat2;
        this.f12279m = true;
        this.o = true;
        this.p = "settings_page";
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.q = publishSubjectCreate;
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            c4(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        c4(z);
    }

    public final void a4(boolean z) {
        Integer numValueOf;
        if ((this.k == -100 || z) && !isFinishing()) {
            CustomOptionBottomFragment customOptionBottomFragment = this.l;
            Boolean boolValueOf = null;
            if (customOptionBottomFragment != null && (numValueOf = Integer.valueOf(customOptionBottomFragment.getCurrentSetting())) != null) {
                if (numValueOf.intValue() == -3) {
                    if (ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") != 0 && ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(this, TokenCert.Companion.with("bpea-theme_switch_request_location_permission"));
                        ezPermissionRequestBuilderWith.permissions(ArraysKt___ArraysKt.toList(SimpleLocationHelper.Companion.getPermissions()));
                        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0X4W
                            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                            public final void onResult(boolean z2, List<String> grantedList, List<String> list) {
                                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                                Intrinsics.checkNotNullParameter(list, "<unused var>");
                                this.a.h4(22, !grantedList.isEmpty());
                            }
                        });
                        return;
                    }
                    this.k = -100;
                    CustomOptionBottomFragment customOptionBottomFragment2 = this.l;
                    if (customOptionBottomFragment2 != null) {
                        boolValueOf = Boolean.valueOf(customOptionBottomFragment2.updateThemeByTwilight());
                    }
                    if (z && !SimpleLocationHelper.Companion.isLocationServiceEnabled()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, R.string.__res_0x7f117b3f, 0));
                    }
                    if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || !z) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, R.string.__res_0x7f117b3e, 0));
                    return;
                }
                if (numValueOf.intValue() != -4) {
                    return;
                }
                this.k = -100;
                CustomOptionBottomFragment customOptionBottomFragment3 = this.l;
                if (customOptionBottomFragment3 == null || !customOptionBottomFragment3.updateThemeByTime(null, customOptionBottomFragment3.darkStartHour, customOptionBottomFragment3.darkStartMinute, customOptionBottomFragment3.darkEndHour, customOptionBottomFragment3.darkEndMinute) || !z) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, R.string.__res_0x7f117b3e, 0));
            }
        }
    }

    public final void c4(boolean z) {
        CustomOptionBottomFragment customOptionBottomFragment;
        super.onWindowFocusChanged(z);
        if (z) {
            if (this.k == -100 && (customOptionBottomFragment = this.l) != null && customOptionBottomFragment.getCurrentSetting() == -3 && this.f12279m && ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") != 0 && ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(this, TokenCert.Companion.with("bpea-theme_switch_request_location_permission"));
                ezPermissionRequestBuilderWith.permissions(ArraysKt___ArraysKt.toList(SimpleLocationHelper.Companion.getPermissions()));
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0X4X
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z2, List<String> grantedList, List<String> list) {
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(list, "<unused var>");
                        this.a.h4(21, !grantedList.isEmpty());
                    }
                });
            }
            if (this.f12279m && this.n) {
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(600L);
                changeBounds.setInterpolator(new FastOutSlowInInterpolator());
                changeBounds.addListener(new Transition.TransitionListener() { // from class: X.0X4T
                    @Override // androidx.transition.Transition.TransitionListener
                    public final void onTransitionPause(Transition transition) {
                        Intrinsics.checkNotNullParameter(transition, "transition");
                    }

                    @Override // androidx.transition.Transition.TransitionListener
                    public final void onTransitionResume(Transition transition) {
                        Intrinsics.checkNotNullParameter(transition, "transition");
                    }

                    @Override // androidx.transition.Transition.TransitionListener
                    public final void onTransitionCancel(Transition transition) {
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.awj);
                        if (view_$_findCachedViewById != null) {
                            view_$_findCachedViewById.setAlpha(0.0f);
                        }
                        ImageView imageView = (ImageView) this.a._$_findCachedViewById(R.id.awi);
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                        Bitmap bitmap = ThemeSwitchActivity.s;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        ThemeSwitchActivity.s = null;
                    }

                    @Override // androidx.transition.Transition.TransitionListener
                    public final void onTransitionEnd(Transition transition) {
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.awj);
                        if (view_$_findCachedViewById != null) {
                            view_$_findCachedViewById.setAlpha(0.0f);
                        }
                        ImageView imageView = (ImageView) this.a._$_findCachedViewById(R.id.awi);
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                    }

                    @Override // androidx.transition.Transition.TransitionListener
                    public final void onTransitionStart(Transition transition) {
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(this.a, 96));
                        valueAnimatorOfFloat.setDuration(350L);
                        valueAnimatorOfFloat.start();
                    }
                });
                Intrinsics.checkNotNull(changeBounds);
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.root_view);
                Intrinsics.checkNotNull(view_$_findCachedViewById, "null cannot be cast to non-null type android.view.ViewGroup");
                TransitionManager.beginDelayedTransition((ViewGroup) view_$_findCachedViewById, changeBounds);
                this.f = _$_findCachedViewById(R.id.b_d_res_0x7f0a1324).getHeight() + _$_findCachedViewById(R.id.a_n_res_0x7f0a0c57).getHeight();
                this.g = (int) (_$_findCachedViewById(R.id.zl2).getY() - _$_findCachedViewById(R.id.space).getY());
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.awi);
                ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.awi).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ImageView) _$_findCachedViewById(R.id.awi)).setScaleType(ImageView.ScaleType.FIT_XY);
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
                layoutParams2.dimensionRatio = "1:1.88";
                layoutParams2.startToStart = R.id.wcb;
                layoutParams2.endToEnd = R.id.wcb;
                layoutParams2.topToTop = R.id.wcb;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = DimensUtilKt.getDp(8);
                layoutParams2.setMarginStart(DimensUtilKt.getDp(16));
                layoutParams2.setMarginEnd(DimensUtilKt.getDp(8));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, layoutParams2);
                View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.awj);
                ViewGroup.LayoutParams layoutParams3 = _$_findCachedViewById(R.id.awj).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                ((ImageView) _$_findCachedViewById(R.id.awj)).setScaleType(ImageView.ScaleType.FIT_XY);
                ((ViewGroup.MarginLayoutParams) layoutParams4).width = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams4).height = 0;
                layoutParams4.dimensionRatio = "1:1.88";
                layoutParams4.startToStart = R.id.wcb;
                layoutParams4.endToEnd = R.id.wcb;
                layoutParams4.topToTop = R.id.wcb;
                ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = DimensUtilKt.getDp(8);
                layoutParams4.setMarginStart(DimensUtilKt.getDp(16));
                layoutParams4.setMarginEnd(DimensUtilKt.getDp(8));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById3, layoutParams4);
                View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.wdf);
                ViewGroup.LayoutParams layoutParams5 = _$_findCachedViewById(R.id.wdf).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
                layoutParams6.startToEnd = -1;
                layoutParams6.startToStart = R.id.axj;
                layoutParams6.endToEnd = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById4, layoutParams6);
                if (((CompoundButton) _$_findCachedViewById(R.id.zni)).isChecked()) {
                    j4();
                } else {
                    k4();
                }
            } else {
                this.g = (int) (_$_findCachedViewById(R.id.zl2).getY() - _$_findCachedViewById(R.id.space).getY());
                if (((CompoundButton) _$_findCachedViewById(R.id.zni)).isChecked()) {
                    this.f = _$_findCachedViewById(R.id.b_d_res_0x7f0a1324).getHeight() + _$_findCachedViewById(R.id.a_n_res_0x7f0a0c57).getHeight();
                    j4();
                } else {
                    k4();
                }
            }
            this.f12279m = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v118, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int iCurrentSetting;
        boolean z;
        boolean z2;
        String str;
        String str2;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        int i;
        MutableLiveData<Integer> mutableLiveData3;
        String name = ThemeSwitchActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (TiktokSkinHelper.currentSetting() < 0) {
            iCurrentSetting = -100;
        } else {
            iCurrentSetting = TiktokSkinHelper.currentSetting();
        }
        this.k = iCurrentSetting;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3283);
        SkinPreviewManager skinPreviewManager = (SkinPreviewManager) ViewModelProviders.of(this).get(SkinPreviewManager.class);
        this.d = skinPreviewManager;
        if (skinPreviewManager != null) {
            skinPreviewManager.b = _$_findCachedViewById(R.id.root_view);
        }
        SkinPreviewManager skinPreviewManager2 = this.d;
        if (skinPreviewManager2 != null && (mutableLiveData3 = skinPreviewManager2.a) != null) {
            mutableLiveData3.observeForever(this);
        }
        SkinPreviewManager skinPreviewManager3 = this.d;
        if (skinPreviewManager3 != null && (mutableLiveData2 = skinPreviewManager3.a) != null) {
            if (TiktokSkinHelper.isNightMode()) {
                i = 0;
            } else {
                i = 1;
            }
            mutableLiveData2.setValue(i);
        }
        this.r = this.q.flatMap(new AFunctionS453S0100000_20(AFLambdaS378S0000000_20.get$arr$(189), 2)).doOnError(new AConsumerS107S0100000_20((Function1) new ALambdaS909S0100000_25(this, 181), 53)).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 303), 53), Functions.LIZLLL);
        ViewExtensionsKt.LJIIIIZZ(_$_findCachedViewById(R.id.d_p_res_0x7f0a1fe3));
        int i2 = C038Z.LIZ().getInt("sync_bg_to_comment", -1);
        SwitchCompat switchCompat = (SwitchCompat) _$_findCachedViewById(R.id.d_q_res_0x7f0a1fe4);
        if (i2 == 1) {
            z = true;
        } else {
            z = false;
        }
        switchCompat.setChecked(z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener((CompoundButton) _$_findCachedViewById(R.id.d_q_res_0x7f0a1fe4), new CompoundButton.OnCheckedChangeListener() { // from class: X.16Lo
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                if (!PlatformAbility.LIZIZ.getNetwork().LJIIJJI(this.a)) {
                    ToastUtils.INSTANCE.showToast(this.a, "网络错误，请稍后再试", 0);
                } else {
                    this.a.q.onNext(Boolean.valueOf(z3));
                }
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        boolean zIsNightMode = TiktokSkinHelper.isNightMode();
        int i3 = R.drawable.__res_0x7f085876;
        if (zIsNightMode) {
            this.o = true;
            ((AppCompatImageView) _$_findCachedViewById(R.id.m8g)).setImageDrawable(ContextCompat.getDrawable(this, R.drawable.__res_0x7f085876));
            ((AppCompatImageView) _$_findCachedViewById(R.id.ngf)).setImageDrawable(ContextCompat.getDrawable(this, R.drawable.__res_0x7f085877));
            ((TextView) _$_findCachedViewById(R.id.tv_left)).setText(R.string.__res_0x7f117bed);
            ((TextView) _$_findCachedViewById(R.id.tv_right)).setText(R.string.__res_0x7f117d3c);
        } else {
            this.o = false;
            ((AppCompatImageView) _$_findCachedViewById(R.id.m8g)).setImageDrawable(ContextCompat.getDrawable(this, R.drawable.__res_0x7f085877));
            ((AppCompatImageView) _$_findCachedViewById(R.id.ngf)).setImageDrawable(ContextCompat.getDrawable(this, R.drawable.__res_0x7f085876));
            ((TextView) _$_findCachedViewById(R.id.tv_left)).setText(R.string.__res_0x7f117d3c);
            ((TextView) _$_findCachedViewById(R.id.tv_right)).setText(R.string.__res_0x7f117bed);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wcb), new ACListenerS57S0100000_20(this, 159));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wdf), new ACListenerS57S0100000_20(this, BalanceExecutionNormalLow.ID));
        SkinPreviewManager skinPreviewManager4 = this.d;
        if (skinPreviewManager4 != null && (mutableLiveData = skinPreviewManager4.a) != null) {
            mutableLiveData.observeForever(new C511640JvD(new ALambdaS904S0100000_20(this, 304)));
        }
        SwitchCompat switchCompat2 = (SwitchCompat) _$_findCachedViewById(R.id.zni);
        if (this.k == -100) {
            z2 = true;
        } else {
            z2 = false;
        }
        switchCompat2.setChecked(z2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener((CompoundButton) _$_findCachedViewById(R.id.zni), new CompoundButton.OnCheckedChangeListener() { // from class: X.0X4R
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                int iIntValue;
                MutableLiveData<Integer> mutableLiveData4;
                Integer value;
                ThemeSwitchActivity themeSwitchActivity = this.a;
                themeSwitchActivity.f = themeSwitchActivity._$_findCachedViewById(R.id.b_d_res_0x7f0a1324).getHeight() + this.a._$_findCachedViewById(R.id.a_n_res_0x7f0a0c57).getHeight();
                ThemeSwitchActivity themeSwitchActivity2 = this.a;
                themeSwitchActivity2.g = (int) (themeSwitchActivity2._$_findCachedViewById(R.id.zl2).getY() - this.a._$_findCachedViewById(R.id.space).getY());
                if (z3) {
                    this.a.j.removeAllListeners();
                    ValueAnimator valueAnimator = this.a.j;
                    Intrinsics.checkNotNullExpressionValue(valueAnimator, "access$getBottomOptionAnimator$p(...)");
                    final ThemeSwitchActivity themeSwitchActivity3 = this.a;
                    TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.0X4Q
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            ViewGroup.LayoutParams layoutParams = themeSwitchActivity3._$_findCachedViewById(R.id.d_p_res_0x7f0a1fe3).getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                            ((ConstraintLayout.LayoutParams) layoutParams).topToBottom = R.id.b_d_res_0x7f0a1324;
                            ViewExtensionsKt.LJIIIIZZ(themeSwitchActivity3._$_findCachedViewById(R.id.b_d_res_0x7f0a1324));
                        }
                    });
                    this.a.j.start();
                    this.a.a4(true);
                    return;
                }
                this.a.j.removeAllListeners();
                ValueAnimator valueAnimator2 = this.a.j;
                Intrinsics.checkNotNullExpressionValue(valueAnimator2, "access$getBottomOptionAnimator$p(...)");
                final ThemeSwitchActivity themeSwitchActivity4 = this.a;
                TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new Animator.AnimatorListener() { // from class: X.0X4S
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        ViewGroup.LayoutParams layoutParams = themeSwitchActivity4._$_findCachedViewById(R.id.d_p_res_0x7f0a1fe3).getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        ((ConstraintLayout.LayoutParams) layoutParams).topToBottom = R.id.a_8_res_0x7f0a0ce4;
                        ViewExtensionsKt.makeGone(themeSwitchActivity4._$_findCachedViewById(R.id.b_d_res_0x7f0a1324));
                    }
                });
                this.a.j.reverse();
                ThemeSwitchActivity themeSwitchActivity5 = this.a;
                SkinPreviewManager skinPreviewManager5 = themeSwitchActivity5.d;
                if (skinPreviewManager5 != null && (mutableLiveData4 = skinPreviewManager5.a) != null && (value = mutableLiveData4.getValue()) != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                themeSwitchActivity5.k = iIntValue;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.back_btn), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity.onCreate.10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass10.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass10 anonymousClass10, View view) {
                String simpleName;
                ThemeSwitchActivity themeSwitchActivity = ThemeSwitchActivity.this;
                themeSwitchActivity.d4(new ALambdaS833S0100000_2(themeSwitchActivity, 384), false);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass10.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.ThemeSwitchActivity$onCreate$10", "com_ss_android_ugc_aweme_setting_theme_ThemeSwitchActivity$onCreate$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        String stringExtra = getIntent().getStringExtra("previousPage");
        if (stringExtra == null) {
            stringExtra = "settings_page";
        }
        this.p = stringExtra;
        this.n = getIntent().getBooleanExtra("showTransition", false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.tv_confirm), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity.onCreate.11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass11.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x015d  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity.AnonymousClass11 r9, android.view.View r10) {
                /*
                    Method dump skipped, instructions count: 442
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity.AnonymousClass11.LIZ(com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity$onCreate$11, android.view.View):void");
            }
        });
        CustomOptionBottomFragment customOptionBottomFragment = new CustomOptionBottomFragment();
        customOptionBottomFragment.setArguments(new Bundle());
        Bundle arguments = customOptionBottomFragment.getArguments();
        if (arguments != null) {
            arguments.putString("previous_page", this.p);
        }
        Bundle arguments2 = customOptionBottomFragment.getArguments();
        String str3 = "click_button";
        if (arguments2 != null) {
            if (this.n) {
                str2 = "click_button";
            } else {
                str2 = "click_popup";
            }
            arguments2.putString("enter_method", str2);
        }
        this.l = customOptionBottomFragment;
        customOptionBottomFragment.setSwitchManager(this.d);
        TextView textView = (TextView) _$_findCachedViewById(R.id._1qn_res_0x7f0ab460);
        CustomOptionBottomFragment customOptionBottomFragment2 = this.l;
        Intrinsics.checkNotNull(customOptionBottomFragment2);
        textView.setText(customOptionBottomFragment2.getCurrentSettingText());
        CustomOptionBottomFragment customOptionBottomFragment3 = this.l;
        Intrinsics.checkNotNull(customOptionBottomFragment3);
        customOptionBottomFragment3.setDismissListener(new ADListenerS708S0100000_20(this, 8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.b_d_res_0x7f0a1324), new ACListenerS40S0100000_2(this, 3765));
        CustomOptionBottomFragment customOptionBottomFragment4 = this.l;
        if (customOptionBottomFragment4 != null && customOptionBottomFragment4.getCurrentSetting() == -3 && ((CompoundButton) _$_findCachedViewById(R.id.zni)).isChecked() && !SimpleLocationHelper.Companion.isLocationServiceEnabled()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, R.string.__res_0x7f117b3f, 0));
        }
        LightThemeGuideDialogFragment.Companion.getClass();
        Keva.getRepo("setting").storeBoolean("shown_theme_guide", true);
        if (this.n) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.awi);
            ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.awi).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.width = getResources().getDisplayMetrics().widthPixels;
            marginLayoutParams.height = getResources().getDisplayMetrics().heightPixels;
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, marginLayoutParams);
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.awj);
            ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.awj).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.width = getResources().getDisplayMetrics().widthPixels;
            marginLayoutParams2.height = getResources().getDisplayMetrics().heightPixels;
            marginLayoutParams2.leftMargin = 0;
            marginLayoutParams2.topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, marginLayoutParams2);
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.wdf);
            ViewGroup.LayoutParams layoutParams3 = _$_findCachedViewById(R.id.wdf).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            layoutParams4.startToEnd = 0;
            layoutParams4.startToStart = -1;
            layoutParams4.endToEnd = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById3, layoutParams4);
            ((ImageView) _$_findCachedViewById(R.id.awi)).setVisibility(0);
            Bitmap bitmap = s;
            if (bitmap != null && !bitmap.isRecycled()) {
                RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(getResources(), bitmap);
                Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(...)");
                roundedBitmapDrawableCreate.setCornerRadius(40.0f);
                ((ImageView) _$_findCachedViewById(R.id.awi)).setImageDrawable(roundedBitmapDrawableCreate);
            }
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.awj);
            Resources resources = getResources();
            Resources resources2 = getResources();
            if (!TiktokSkinHelper.isNightMode()) {
                i3 = R.drawable.__res_0x7f085877;
            }
            RoundedBitmapDrawable roundedBitmapDrawableCreate2 = RoundedBitmapDrawableFactory.create(resources, BitmapFactory.decodeResource(resources2, i3));
            roundedBitmapDrawableCreate2.setCornerRadius(40.0f);
            imageView.setImageDrawable(roundedBitmapDrawableCreate2);
        }
        ViewCompat.setAccessibilityDelegate(_$_findCachedViewById(R.id.a_8_res_0x7f0a0ce4), new AccessibilityDelegateCompat() { // from class: X.0X4V
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClickable(true);
                info.setClassName(Button.class.getName());
                info.setContentDescription(this.a.Z3());
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i4, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(host, "host");
                if (i4 == 16) {
                    ((CompoundButton) this.a._$_findCachedViewById(R.id.zni)).performClick();
                    if (Build.VERSION.SDK_INT >= 28) {
                        host.setAccessibilityPaneTitle(this.a.Z3());
                        return true;
                    }
                    host.announceForAccessibility(this.a.Z3());
                    return true;
                }
                return super.performAccessibilityAction(host, i4, bundle2);
            }
        });
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("previous_page", this.p);
        if (!this.n) {
            str3 = "click_popup";
        }
        eventMapBuilder.appendParam("enter_method", str3);
        if (TiktokSkinHelper.isNightMode()) {
            str = "dark";
        } else {
            str = "light";
        }
        eventMapBuilder.appendParam("current_theme", str);
        C0X4Y.LIZIZ("enter_theme_settings", eventMapBuilder.builder());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ThemeSwitchActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005d, code lost:
    
        if (r4.timeRangeChanged(r3, r2, r1, r0.getDarkStartMinute()) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00af, code lost:
    
        if (r0.getCurrentSetting() != com.ss.android.ugc.aweme.setting.TiktokSkinHelper.currentSetting()) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b6, code lost:
    
        if (r1 != com.ss.android.ugc.aweme.setting.TiktokSkinHelper.currentSetting()) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        r6.invoke();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bc, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d4(final kotlin.jvm.functions.Function0 r6, final boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = "exit"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            r1 = r0 ^ 1
            com.ss.android.ugc.aweme.setting.theme.SkinPreviewManager r0 = r5.d
            if (r0 == 0) goto L5f
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L5f
            int r0 = r0.intValue()
            if (r0 != r1) goto L5f
            int r1 = r5.k
            r0 = -100
            if (r1 != r0) goto Lb2
            com.ss.android.ugc.aweme.setting.theme.CustomOptionBottomFragment r0 = r5.l
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.getCurrentSetting()
            r0 = -4
            if (r1 != r0) goto La2
            com.ss.android.ugc.aweme.setting.ThemeTimeManager r4 = com.ss.android.ugc.aweme.setting.ThemeTimeManager.INSTANCE
            com.ss.android.ugc.aweme.setting.theme.CustomOptionBottomFragment r0 = r5.l
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r3 = r0.getDarkEndHour()
            com.ss.android.ugc.aweme.setting.theme.CustomOptionBottomFragment r0 = r5.l
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r2 = r0.getDarkEndMinute()
            com.ss.android.ugc.aweme.setting.theme.CustomOptionBottomFragment r0 = r5.l
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.getDarkStartHour()
            com.ss.android.ugc.aweme.setting.theme.CustomOptionBottomFragment r0 = r5.l
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getDarkStartMinute()
            boolean r0 = r4.timeRangeChanged(r3, r2, r1, r0)
            if (r0 == 0) goto Lb9
        L5f:
            com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder r2 = new com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder
            r2.<init>(r5)
            r1 = 2131853158(0x7f117f66, float:1.9339955E38)
            if (r7 == 0) goto L9e
            r0 = 2131853158(0x7f117f66, float:1.9339955E38)
        L6c:
            r2.setTitle(r0)
            if (r7 != 0) goto L74
            r1 = 2131853160(0x7f117f68, float:1.933996E38)
        L74:
            r2.setMessage(r1)
            if (r7 == 0) goto L9a
            r1 = 2131852221(0x7f117bbd, float:1.9338055E38)
        L7c:
            X.0X4U r0 = new X.0X4U
            r0.<init>()
            r2.setPositiveButton(r1, r0)
            if (r7 == 0) goto L96
            r1 = 2131823818(0x7f110cca, float:1.9280446E38)
        L89:
            X.0X4Z r0 = new android.content.DialogInterface.OnClickListener() { // from class: X.0X4Z
                static {
                    /*
                        X.0X4Z r0 = new X.0X4Z
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0X4Z) X.0X4Z.a X.0X4Z
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0X4Z.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0X4Z.<init>():void");
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface r1, int r2) {
                    /*
                        r0 = this;
                        r1.dismiss()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0X4Z.onClick(android.content.DialogInterface, int):void");
                }
            }
            r2.setNegativeButton(r1, r0)
            com.bytedance.ies.dmt.ui.dialog.DmtDialog r0 = r2.create()
            r0.showDmtDialog()
            return
        L96:
            r1 = 2131852674(0x7f117d82, float:1.9338973E38)
            goto L89
        L9a:
            r1 = 2131828320(0x7f111e60, float:1.9289578E38)
            goto L7c
        L9e:
            r0 = 2131853161(0x7f117f69, float:1.9339961E38)
            goto L6c
        La2:
            com.ss.android.ugc.aweme.setting.theme.CustomOptionBottomFragment r0 = r5.l
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.getCurrentSetting()
            int r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.currentSetting()
            if (r1 == r0) goto Lb9
            goto L5f
        Lb2:
            int r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.currentSetting()
            if (r1 == r0) goto Lb9
            goto L5f
        Lb9:
            r6.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity.d4(kotlin.jvm.functions.Function0, boolean):void");
    }

    public final void h4(int i, boolean z) {
        CustomOptionBottomFragment customOptionBottomFragment;
        Boolean boolValueOf;
        if (!z) {
            CustomOptionBottomFragment customOptionBottomFragment2 = this.l;
            if (customOptionBottomFragment2 != null) {
                customOptionBottomFragment2.setCurrentSetting(-4);
            }
            CustomOptionBottomFragment customOptionBottomFragment3 = this.l;
            if (customOptionBottomFragment3 != null) {
                boolValueOf = Boolean.valueOf(customOptionBottomFragment3.updateThemeByTime(null, customOptionBottomFragment3.darkStartHour, customOptionBottomFragment3.darkStartMinute, customOptionBottomFragment3.darkEndHour, customOptionBottomFragment3.darkEndMinute));
            } else {
                boolValueOf = null;
            }
            if (i == 22 && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, R.string.__res_0x7f117b3e, 0));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, R.string.__res_0x7f117dce, 0));
        } else {
            CustomOptionBottomFragment customOptionBottomFragment4 = this.l;
            if (customOptionBottomFragment4 != null) {
                customOptionBottomFragment4.setCurrentSetting(-3);
            }
            if (!SimpleLocationHelper.Companion.isLocationServiceEnabled()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, R.string.__res_0x7f117b3f, 0));
            }
            if (i == 22 && (customOptionBottomFragment = this.l) != null && customOptionBottomFragment.updateThemeByTwilight()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, R.string.__res_0x7f117b3e, 0));
            }
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id._1qn_res_0x7f0ab460);
        CustomOptionBottomFragment customOptionBottomFragment5 = this.l;
        Intrinsics.checkNotNull(customOptionBottomFragment5);
        textView.setText(customOptionBottomFragment5.getCurrentSettingText());
        if (i == 22) {
            this.k = -100;
        }
    }
}
