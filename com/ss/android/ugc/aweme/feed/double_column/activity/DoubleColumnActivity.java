package com.ss.android.ugc.aweme.feed.double_column.activity;

import X.AbstractC1672280tVf;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1672260tVd;
import X.C1679820thp;
import X.C1679840thr;
import X.C1679860tht;
import X.ViewOnTouchListenerC1079020e4n;
import android.graphics.Rect;
import android.os.Bundle;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.double_column.activity.DoubleColumnActivity;
import com.ss.android.ugc.aweme.feed.double_column.fragment.DoubleColumnFragment;
import com.ss.android.ugc.aweme.feed.double_column.ui.DoubleColumnContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class DoubleColumnActivity extends AmeSSActivity {
    public DoubleColumnContainer a;
    public DoubleColumnFragment b;
    public String c = "homepage_hot";
    public long d = -1;
    public final ArrayList<String> e = new ArrayList<>();
    public boolean f;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        this.d = System.currentTimeMillis();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C1679820thp c1679820thp;
        C1679840thr c1679840thr;
        DoubleColumnFragment doubleColumnFragment = this.b;
        if (doubleColumnFragment != null && (c1679820thp = doubleColumnFragment.r) != null && (c1679840thr = c1679820thp.g) != null) {
            LottieAnimationView lottieAnimationView = c1679840thr.i;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            View view = c1679840thr.h;
            if (view != null) {
                view.setVisibility(8);
            }
        }
        Y3(4);
        AbstractC1672280tVf abstractC1672280tVfLIZ = C1672260tVd.LIZ(this.c);
        if (abstractC1672280tVfLIZ != null) {
            abstractC1672280tVfLIZ.LIZIZ();
        }
        X3(null, null);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        Y3(2);
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.double_column.act.DoubleColumnActivity", "com_ss_android_ugc_aweme_feed_double_column_activity_DoubleColumnActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.double_column.act.DoubleColumnActivity", "com_ss_android_ugc_aweme_feed_double_column_activity_DoubleColumnActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3(int i) {
        if (this.f) {
            return;
        }
        if (i != 2) {
            this.f = true;
        }
        C1679860tht.LIZIZ = i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
        eventMapBuilderNewBuilder.appendParam("group_id", (String) null);
        eventMapBuilderNewBuilder.appendParam("exit_method", i);
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.d);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_global_model", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.double_column.activity.DoubleColumnActivity", "com.ss.android.ugc.aweme.feed.double_column.activity.DoubleColumnActivity", "mobExit", "(I)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = DoubleColumnActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d084b);
        getWindow().setEnterTransition(null);
        String stringExtra = getIntent().getStringExtra("enter_from");
        if (stringExtra == null) {
            stringExtra = "homepage_hot";
        }
        this.c = stringExtra;
        View viewFindViewById = findViewById(R.id.j25);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        DoubleColumnContainer doubleColumnContainer = (DoubleColumnContainer) viewFindViewById;
        this.a = doubleColumnContainer;
        if (doubleColumnContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            doubleColumnContainer = null;
        }
        doubleColumnContainer.setOnScaleListener(new ALambdaS917S0100000_33(this, 269));
        Keva keva = ViewOnTouchListenerC1079020e4n.j;
        String enterFrom = this.c;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Keva keva2 = ViewOnTouchListenerC1079020e4n.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_has_enter_by_pinch_");
        sb.append(enterFrom);
        keva2.storeBoolean(StringBuilderCache.release(sb), true);
        getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0608c7));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), 1024);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        DoubleColumnFragment doubleColumnFragment = new DoubleColumnFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putString("enter_from", this.c);
        doubleColumnFragment.setArguments(bundle2);
        this.b = doubleColumnFragment;
        fragmentTransactionBeginTransaction.add(R.id.gbn, doubleColumnFragment, "dc");
        fragmentTransactionBeginTransaction.commit();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
        eventMapBuilderNewBuilder.appendParam("group_id", (String) null);
        eventMapBuilderNewBuilder.appendParam("aweme_type", (Object) null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_global_model", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.double_column.activity.DoubleColumnActivity", "com.ss.android.ugc.aweme.feed.double_column.activity.DoubleColumnActivity", "mobEnter", "()V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DoubleColumnActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void X3(final View view, final Aweme aweme) {
        ViewGroup viewGroup;
        if (view != null && aweme != null) {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            ViewParent parent = view.getParent();
            ViewGroup viewGroup2 = null;
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            DoubleColumnContainer doubleColumnContainer = this.a;
            if (doubleColumnContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
            } else {
                viewGroup2 = doubleColumnContainer;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(view.getWidth(), view.getHeight());
            layoutParams.setMarginStart(rect.left);
            layoutParams.topMargin = rect.top;
            viewGroup2.addView(view, layoutParams);
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ths
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int width;
                    DoubleColumnContainer doubleColumnContainer2 = this.a.a;
                    DoubleColumnContainer doubleColumnContainer3 = null;
                    if (doubleColumnContainer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                        doubleColumnContainer2 = null;
                    }
                    TransitionSet transitionSet = new TransitionSet();
                    transitionSet.addTransition(new ChangeBounds());
                    transitionSet.addTransition(new Fade());
                    transitionSet.setDuration(200L);
                    TransitionManager.beginDelayedTransition(doubleColumnContainer2, transitionSet);
                    Video video = aweme.getVideo();
                    int height = 1;
                    if (video != null) {
                        width = video.getWidth();
                    } else {
                        width = 1;
                    }
                    Video video2 = aweme.getVideo();
                    if (video2 != null) {
                        height = video2.getHeight();
                    }
                    int screenWidth = UIUtils.getScreenWidth(this.a);
                    int i = (height * screenWidth) / width;
                    View view2 = view;
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(screenWidth, i);
                    DoubleColumnActivity doubleColumnActivity = this.a;
                    layoutParams2.setMarginStart(0);
                    DoubleColumnContainer doubleColumnContainer4 = doubleColumnActivity.a;
                    if (doubleColumnContainer4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                    } else {
                        doubleColumnContainer3 = doubleColumnContainer4;
                    }
                    layoutParams2.topMargin = (doubleColumnContainer3.getHeight() - i) / 2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                    this.a.finish();
                    this.a.overridePendingTransition(R.anim.__res_0x7f0100cd, R.anim.__res_0x7f0100ce);
                }
            });
            return;
        }
        finish();
    }
}
