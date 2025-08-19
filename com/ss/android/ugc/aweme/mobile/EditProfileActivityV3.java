package com.ss.android.ugc.aweme.mobile;

import X.AbstractC817160Vup;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C819320VyJ;
import X.C819350VyM;
import X.C819580Vyj;
import X.InterfaceC817150Vuo;
import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileWithStoryFragment;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class EditProfileActivityV3 extends AmeSSActivity {
    public static final /* synthetic */ int d = 0;
    public Map<Integer, View> a = new LinkedHashMap();
    public String b = "";
    public final C819350VyM c = new C819350VyM();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Y3();
    }

    public final void d4() {
        this.c.onEvent(this, "finish_no_name");
        this.c.onEvent(this, "default_name");
        finish();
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        X3(null, false);
        if (getIntent().hasExtra("login_action_bundle")) {
            AccountProxyService.loginService().LJJJJLI(GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "login_action_bundle"));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mob4.EditProfileActivityV3", "com_ss_android_ugc_aweme_mobile_EditProfileActivityV3_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mob4.EditProfileActivityV3", "com_ss_android_ugc_aweme_mobile_EditProfileActivityV3_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3() {
        String str = this.b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1323650848) {
            if (iHashCode != -1116209456) {
                if (iHashCode == -371190897 && str.equals("EditProfileFragment")) {
                    d4();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", AccountProxyService.loginService().LJJIIZ());
                    eventMapBuilderNewBuilder.appendParam("enter_method", AccountProxyService.loginService().LJJJJI());
                    eventMapBuilderNewBuilder.appendParam("bio_type", "pic_username");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_bio_skip", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mobile.EditProfileActivityV3", "com.ss.android.ugc.aweme.mobile.EditProfileActivityV3", "onSkipClick", "()V", "0");
                    return;
                }
            } else if (str.equals("EditGenderAndAgeAfterLoginFragment")) {
                d4();
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", AccountProxyService.loginService().LJJIIZ());
                eventMapBuilderNewBuilder2.appendParam("enter_method", AccountProxyService.loginService().LJJJJI());
                eventMapBuilderNewBuilder2.appendParam("bio_type", "gender_age");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_bio_skip", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.mobile.EditProfileActivityV3", "com.ss.android.ugc.aweme.mobile.EditProfileActivityV3", "onSkipClick", "()V", "0");
                return;
            }
        } else if (str.equals("EditProfileWithStoryFragment")) {
            d4();
            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder3.appendParam("enter_from", AccountProxyService.loginService().LJJIIZ());
            eventMapBuilderNewBuilder3.appendParam("enter_method", AccountProxyService.loginService().LJJJJI());
            eventMapBuilderNewBuilder3.appendParam("bio_type", "pic_username");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_bio_skip", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.mobile.EditProfileActivityV3", "com.ss.android.ugc.aweme.mobile.EditProfileActivityV3", "onSkipClick", "()V", "0");
            return;
        }
        d4();
    }

    public final void init() {
        ((TextTitleBar) _$_findCachedViewById(R.id.title_bar)).setEndTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextReverse));
        ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin", null).then(new ALambdaS896S0100000_12(this, 592));
        ((TextTitleBar) _$_findCachedViewById(R.id.title_bar)).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0VyN
            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
                this.a.Y3();
            }
        });
        C819580Vyj c819580Vyj = new C819580Vyj();
        Activity activity = ViewUtils.getActivity(this);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((C819320VyJ) ViewModelProviders.of((FragmentActivity) activity).get(C819320VyJ.class)).a.setValue(c819580Vyj);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (Intrinsics.areEqual(this.b, "EditGenderAndAgeAfterLoginFragment")) {
            a4(2);
            return;
        }
        fragmentTransactionBeginTransaction.replace(R.id.kok, new EditProfileWithStoryFragment());
        this.b = "EditProfileWithStoryFragment";
        ((TextTitleBar) _$_findCachedViewById(R.id.title_bar)).getEndText().setAlpha(0.75f);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        a4(1);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putString("current_fragment", this.b);
        super.onSaveInstanceState(outState);
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        X3(null, false);
        return super.onTouchEvent(motionEvent);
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

    public final void c4(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(300L);
        ((AbstractC817160Vup) _$_findCachedViewById(R.id.title_bar)).getTitleView().startAnimation(alphaAnimation);
        ((AbstractC817160Vup) _$_findCachedViewById(R.id.title_bar)).setTitle(text);
    }

    public final void a4(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("/2");
        String strRelease = StringBuilderCache.release(sb);
        SpannableString spannableString = new SpannableString(strRelease);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823")), 1, strRelease.length(), 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")), 0, 1, 17);
        ((TextTitleBar) _$_findCachedViewById(R.id.title_bar)).setStartText(spannableString);
        ((TextTitleBar) _$_findCachedViewById(R.id.title_bar)).setEndTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String name = EditProfileActivityV3.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2a0a);
        getWindow().setStatusBarColor(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow())) ^ 8192);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), -1);
        String str = "";
        if (bundle != null && (string = bundle.getString("current_fragment", "")) != null) {
            str = string;
        }
        this.b = str;
        init();
    }

    public final void Z3(String str, boolean z) {
        if (z && str != null) {
            ((DmtLoadingLayout) _$_findCachedViewById(R.id.odu)).setVisibility(0);
        } else {
            ((DmtLoadingLayout) _$_findCachedViewById(R.id.odu)).setVisibility(8);
        }
    }

    public final void X3(View view, boolean z) {
        if (z && view != null) {
            showImeOnce(view);
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(_$_findCachedViewById(R.id.kok).getWindowToken(), 0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EditProfileActivityV3.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
