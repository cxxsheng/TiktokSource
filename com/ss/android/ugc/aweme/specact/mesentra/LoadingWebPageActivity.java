package com.ss.android.ugc.aweme.specact.mesentra;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C490510J5i;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.specact.legacy.SpecActServiceImpl;
import com.ss.android.ugc.aweme.specact.mesentra.LoadingWebPageActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class LoadingWebPageActivity extends AbsBulletContainerActivity {
    public RelativeLayout a;
    public SmartImageView b;
    public SmartImageView c;
    public ImageView d;
    public DmtTextView e;
    public Disposable f;
    public final TransmitHandler g;

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
    }

    public final DmtTextView W3() {
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            return dmtTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tips");
        return null;
    }

    public LoadingWebPageActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LoadingWebPageActivity_<init>_handler");
        this.g = transmitHandler;
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
            this.f = null;
            W3().setVisibility(4);
        }
        super.onDestroy();
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.mes4.LoadingWebPageActivity", "com_ss_android_ugc_aweme_specact_mesentra_LoadingWebPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.spe.mes4.LoadingWebPageActivity", "com_ss_android_ugc_aweme_specact_mesentra_LoadingWebPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        String name = LoadingWebPageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        RelativeLayout relativeLayout = null;
        C490510J5i.LIZIZ(this, null);
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), R.layout.__res_0x7f0d22b6, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout2 = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = relativeLayout2;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayer");
            relativeLayout2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout2, R.id.o9w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RelativeLayout relativeLayout3 = this.a;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayer");
            relativeLayout3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout3, R.id.pw8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        RelativeLayout relativeLayout4 = this.a;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayer");
            relativeLayout4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout4, R.id.pw__res_0x7f0a69b7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        RelativeLayout relativeLayout5 = this.a;
        if (relativeLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayer");
            relativeLayout5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout5, R.id.pyx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.e = dmtTextView;
        SmartImageView smartImageView = this.b;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleImage");
            smartImageView = null;
        }
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        float screenWidth = UIUtils.getScreenWidth(this) * 0.64f * 1.5f;
        layoutParams.height = (int) (screenWidth / 3.0f);
        layoutParams.width = (int) screenWidth;
        SmartImageView smartImageView2 = this.b;
        if (smartImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleImage");
            smartImageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams);
        int statusBarHeight = ScreenUtils.getStatusBarHeight();
        RelativeLayout relativeLayout6 = this.a;
        if (relativeLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayer");
            relativeLayout6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout6, R.id.pw9);
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams();
        layoutParams2.height = statusBarHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, layoutParams2);
        ImageView imageView = this.d;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4036));
        String stringExtra = getIntent().getStringExtra("bg_url");
        String stringExtra2 = getIntent().getStringExtra("title_url");
        getIntent().getStringExtra("multiSchema");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) stringExtra);
        SmartImageView smartImageView3 = this.c;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backGround");
            smartImageView3 = null;
        }
        lightenImageRequestBuilderLoad.into(smartImageView3);
        lightenImageRequestBuilderLoad.display();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) stringExtra2);
        SmartImageView smartImageView4 = this.b;
        if (smartImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleImage");
            smartImageView4 = null;
        }
        lightenImageRequestBuilderLoad2.into(smartImageView4);
        lightenImageRequestBuilderLoad2.display();
        RelativeLayout relativeLayout7 = this.a;
        if (relativeLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayer");
        } else {
            relativeLayout = relativeLayout7;
        }
        addContentView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
        this.g.postDelayed(new Runnable() { // from class: X.0WRI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.isFinishing()) {
                    C490510J5i.LIZ(this.a);
                    LoadingWebPageActivity loadingWebPageActivity = this.a;
                    Disposable disposable = loadingWebPageActivity.f;
                    if (disposable != null) {
                        disposable.dispose();
                        loadingWebPageActivity.f = null;
                        loadingWebPageActivity.W3().setVisibility(4);
                    }
                    this.a.getClass();
                    SpecActServiceImpl.LJIILJJIL().LJIILIIL();
                    final LoadingWebPageActivity loadingWebPageActivity2 = this.a;
                    loadingWebPageActivity2.getClass();
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0WRJ
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            RelativeLayout relativeLayout8 = loadingWebPageActivity2.a;
                            if (relativeLayout8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("loadingLayer");
                                relativeLayout8 = null;
                            }
                            C1149970fvE.LJ(relativeLayout8);
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation);
                            C1149970fvE.LJ(loadingWebPageActivity2.W3());
                        }
                    });
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(loadingWebPageActivity2, 101));
                    valueAnimatorOfFloat.setDuration(200L);
                    valueAnimatorOfFloat.start();
                }
            }
        }, 2000L);
        final String string = getResources().getString(R.string.__res_0x7f112b76);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TimonTransmit.android_view_View_post(W3(), new Runnable() { // from class: X.0WRC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int width = this.a.W3().getWidth();
                this.a.W3().setText(this.a.getResources().getString(R.string.__res_0x7f112b76));
                this.a.W3().setVisibility(0);
                DmtTextView dmtTextViewW3 = this.a.W3();
                ViewGroup.LayoutParams layoutParams3 = dmtTextViewW3.getLayoutParams();
                layoutParams3.width = width;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextViewW3, layoutParams3);
                LoadingWebPageActivity loadingWebPageActivity = this.a;
                Observable<Long> observableObserveOn = Observable.interval(500L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                final String str = string;
                final LoadingWebPageActivity loadingWebPageActivity2 = this.a;
                loadingWebPageActivity.f = observableObserveOn.subscribe(new Consumer<Long>() { // from class: X.0WRD
                    public int a = 1;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Long l) {
                        StringBuilder sb = new StringBuilder(str);
                        int i = this.a;
                        if (i >= 0) {
                            int i2 = 0;
                            while (true) {
                                sb.append(".");
                                if (i2 == i) {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        loadingWebPageActivity2.W3().setText(sb.toString());
                        int i3 = this.a;
                        if (i3 >= 2) {
                            this.a = 0;
                        } else {
                            this.a = i3 + 1;
                        }
                    }
                });
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LoadingWebPageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
