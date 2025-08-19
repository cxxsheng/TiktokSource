package com.ss.android.ugc.aweme.im.search.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1720520ulT;
import X.C1727210uwG;
import X.C1730050v0q;
import X.C1857330yK8;
import X.C1857510yKQ;
import X.C20433714qi;
import X.C509640Jrz;
import Y.AUListenerS223S0200000_26;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.def.PlatformEnum$IMBizScene;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.SwipeBackHelperV2;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.search.EnterImSearchParams;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes31.dex */
public final class ImSearchActivity extends ImBaseSearchActivity {
    public static final /* synthetic */ int w = 0;

    /* renamed from: t, reason: collision with root package name */
    public Map<Integer, View> f10884t = new LinkedHashMap();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 791));
    public int v = -1;

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1663;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "im_search";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivitySlideStyle() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        String str = C1720520ulT.LIZ;
        if (C1720520ulT.LIZJ) {
            modifyStatusBarColor();
        } else {
            super.setStatusBarColor();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity
    public final void initView() {
        super.initView();
        c4().c.observe(this, new C509640Jrz(new ALambdaS920S0100000_36(this, 438)));
        Z3().requestFocus();
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZIZ((View) this.f.getValue());
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        EnterImSearchParams enterImSearchParams;
        String from;
        super.finish();
        Y3().setVisibility(8);
        if (!IMExperienceOpt.LIZ(4)) {
            overridePendingTransition(0, 0);
        }
        KeyboardUtils.dismissKeyboard(Z3());
        String from2 = null;
        boolean z = true;
        if (this.v != 2 && (enterImSearchParams = this.p) != null && enterImSearchParams.getNeedAnim()) {
            EnterImSearchParams enterImSearchParams2 = this.p;
            if (enterImSearchParams2 != null) {
                from = enterImSearchParams2.getFrom();
            } else {
                from = null;
            }
            if (Intrinsics.areEqual(from, "click_message_tab")) {
                overridePendingTransition(R.anim.__res_0x7f01048b, R.anim.__res_0x7f01048a);
                d4(false);
            }
        }
        EnterImSearchParams enterImSearchParams3 = this.p;
        if (enterImSearchParams3 != null) {
            from2 = enterImSearchParams3.getFrom();
        }
        EnterImSearchParams enterImSearchParams4 = this.p;
        if (enterImSearchParams4 == null || !enterImSearchParams4.getNeedAnim() || this.v != -1) {
            z = false;
        }
        EventBusWrapper.post(new C1857510yKQ(from2, Boolean.valueOf(z), false));
    }

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        KeyboardUtils.LIZJ(this, 2, 15);
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sea.ui.ImSearchActivity", "com_ss_android_ugc_aweme_im_search_ui_ImSearchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sea.ui.ImSearchActivity", "com_ss_android_ugc_aweme_im_search_ui_ImSearchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity
    public final View _$_findCachedViewById(int i) {
        if (this.f10884t == null) {
            this.f10884t = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.f10884t).get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.f10884t.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void d4(boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        ViewGroup.LayoutParams layoutParams = ((View) this.i.getValue()).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        }
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS223S0200000_26(marginLayoutParams, this, 3));
        valueAnimatorOfFloat.start();
        if (!z) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.alpha = 0.8f;
            getWindow().setAttributes(attributes);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        String from;
        String from2;
        String name = ImSearchActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        EnterImSearchParams enterImSearchParams = this.p;
        boolean z2 = false;
        if (enterImSearchParams != null && enterImSearchParams.getNeedAnim()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            EnterImSearchParams enterImSearchParams2 = this.p;
            if (enterImSearchParams2 != null) {
                from2 = enterImSearchParams2.getFrom();
            } else {
                from2 = null;
            }
            if (Intrinsics.areEqual(from2, "click_message_tab")) {
                overridePendingTransition(R.anim.__res_0x7f010489, R.anim.__res_0x7f01048c);
                d4(true);
            }
        }
        EnterImSearchParams enterImSearchParams3 = this.p;
        if (enterImSearchParams3 != null) {
            from = enterImSearchParams3.getFrom();
        } else {
            from = null;
        }
        EnterImSearchParams enterImSearchParams4 = this.p;
        if (enterImSearchParams4 != null && enterImSearchParams4.getNeedAnim() && this.v == -1) {
            z2 = true;
        }
        EventBusWrapper.post(new C1857510yKQ(from, Boolean.valueOf(z2), true));
        if (C1720520ulT.LIZJ) {
            C1727210uwG.LIZIZ(this);
        }
        KeyboardUtils.LIZJ(this, 5, 15);
        ImSearchHistoryViewModel imSearchHistoryViewModel = (ImSearchHistoryViewModel) ViewModelProviders.of(this).get(ImSearchHistoryViewModel.class);
        if (imSearchHistoryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("historyVm");
            imSearchHistoryViewModel = null;
        }
        imSearchHistoryViewModel.getClass();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(imSearchHistoryViewModel), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImSearchHistoryViewModel$initHistory$1(imSearchHistoryViewModel, null), 2, null);
        ((C20433714qi) C1730050v0q.LIZ()).LIZJ(PlatformEnum$IMBizScene.ENTER_IM_SEARCH);
        C1857330yK8 c1857330yK8 = this.q;
        if (c1857330yK8 != null) {
            c1857330yK8.y = true;
        }
        SwipeBackHelperV2 swipeBackHelperV2 = this.mSwipeBackHelperV2;
        SwipeBackHelperV2.OnSwipeChangeListener onSwipeChangeListener = new SwipeBackHelperV2.OnSwipeChangeListener() { // from class: X.0yKK
            @Override // com.ss.android.ugc.aweme.base.utils.SwipeBackHelperV2.OnSwipeChangeListener
            public final boolean onPanelSlide(View panel, View leftContentView, float f) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                Intrinsics.checkNotNullParameter(leftContentView, "leftContentView");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.base.utils.SwipeBackHelperV2.OnSwipeChangeListener
            public final boolean onSwipePreCancelConfirm() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.base.utils.SwipeBackHelperV2.OnSwipeChangeListener
            public final void onSwipeStateChange(int i, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.a.v = i;
            }
        };
        swipeBackHelperV2.getClass();
        swipeBackHelperV2.LJ = onSwipeChangeListener;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ImSearchActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
