package com.ss.android.ugc.aweme.setting.privacy.closerecommend;

import X.C0W02;
import X.C0W5X;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2397761Imx;
import X.C511560Jv5;
import X.C781802uj;
import X.C820240Vzn;
import X.InterfaceC817150Vuo;
import X.InterfaceC820910W2c;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.privacy.exp.CloseRecommendPageSettings;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CloseRecommendActivity extends AmeSSActivity implements C0W5X {
    public CommonItemView a;
    public CommonItemView b;
    public PrivacySettingViewModel c;
    public boolean d;
    public boolean e;

    @Override // X.C0W5X
    public final boolean S() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.slide_out_right);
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
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        InterfaceC820910W2c interfaceC820910W2c;
        CompositeDisposable compositeDisposable;
        super.onDestroy();
        PrivacySettingViewModel privacySettingViewModel = this.c;
        if (privacySettingViewModel != null && (compositeDisposable = privacySettingViewModel.a) != null) {
            compositeDisposable.dispose();
        }
        PrivacySettingViewModel privacySettingViewModel2 = this.c;
        if (privacySettingViewModel2 != null && (interfaceC820910W2c = privacySettingViewModel2.c) != null) {
            interfaceC820910W2c.LIZJ();
        }
        C2397761Imx.LIZIZ.getPushSettingsManager().LJ(this);
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.pri.closerecommend.CloseRecommendActivity", "com_ss_android_ugc_aweme_setting_privacy_closerecommend_CloseRecommendActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.pri.closerecommend.CloseRecommendActivity", "com_ss_android_ugc_aweme_setting_privacy_closerecommend_CloseRecommendActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(String str) {
        String str2;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        PrivacySettingViewModel privacySettingViewModel = this.c;
        if (privacySettingViewModel == null || (str2 = privacySettingViewModel.d) == null) {
            str2 = "";
        }
        eventMapBuilder.appendParam("enter_from", str2);
        eventMapBuilder.appendParam("event_type", str);
        eventMapBuilder.appendParam("card_type", "setting");
        eventMapBuilder.appendParam("trigger_rule", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("decrease_follow_card", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.setting.privacy.closerecommend.CloseRecommendActivity", "com.ss.android.ugc.aweme.setting.privacy.closerecommend.CloseRecommendActivity", "mobCloseRecommendToMe", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        InterfaceC820910W2c interfaceC820910W2c;
        Intrinsics.checkNotNullParameter(e, "e");
        PrivacySettingViewModel privacySettingViewModel = this.c;
        if (privacySettingViewModel != null && (interfaceC820910W2c = privacySettingViewModel.c) != null) {
            interfaceC820910W2c.LIZ();
        }
        if (this.c != null) {
            PrivacySettingViewModel.ml1(C820240Vzn.LIZ(Boolean.valueOf(!AccountProxyService.userService().getCurUser().isHideSearch())));
        }
        DuxToast.showText(this, R.string.__res_0x7f117d7e);
    }

    @Override // X.C0W5X
    public final void onSuccess(PushSettings settings) {
        InterfaceC820910W2c interfaceC820910W2c;
        Intrinsics.checkNotNullParameter(settings, "settings");
        PrivacySettingViewModel privacySettingViewModel = this.c;
        if (privacySettingViewModel != null && (interfaceC820910W2c = privacySettingViewModel.c) != null) {
            interfaceC820910W2c.LJ();
        }
        if (this.c != null) {
            PrivacySettingViewModel.ml1(C820240Vzn.LIZ(Boolean.valueOf(!AccountProxyService.userService().getCurUser().isHideSearch())));
        }
        if (this.c != null) {
            PrivacySettingViewModel.nl1(PrivacySettingManager.INSTANCE.getDecreaseRecommendUser(settings));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        MutableLiveData mutableLiveDataHl1;
        MutableLiveData<Integer> value;
        InterfaceC820910W2c interfaceC820910W2c;
        ViewGroup.LayoutParams layoutParams;
        String name = CloseRecommendActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3327);
        overridePendingTransition(R.anim.slide_in_right, 0);
        View viewFindViewById = findViewById(R.id.status_bar);
        if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
        }
        TextTitleBar textTitleBar = (TextTitleBar) findViewById(R.id.title_bar);
        if (textTitleBar != null) {
            textTitleBar.setTitle(CloseRecommendPageSettings.LIZ(((C781802uj) CloseRecommendPageSettings.LIZIZ.getValue()).LIZJ(), "推荐可能认识的人"));
            textTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0W10
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    this.a.finish();
                }
            });
        }
        Lazy lazy = CloseRecommendPageSettings.LIZIZ;
        String strLIZ = CloseRecommendPageSettings.LIZ(((C781802uj) lazy.getValue()).LIZ(), "关闭以下设置后，不会因为可能认识，或通讯录存储了手机号码，而推荐给对方。此外，也不会推荐彼此的朋友。");
        String strLIZ2 = CloseRecommendPageSettings.LIZ(((C781802uj) lazy.getValue()).LIZIZ(), "为什么看到朋友推荐？");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(strLIZ2);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0W12
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060103));
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                    return;
                }
                C19453610x1.LIZIZ.openPrivacyReminder(this.a, SharePrefCache.inst().getPrivacyReminderH5Url().getCache());
            }
        }, strLIZ.length(), strLIZ.length() + strLIZ2.length(), 33);
        TextView textView = (TextView) findViewById(R.id.sys);
        if (textView != null) {
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setHighlightColor(0);
        }
        CommonItemView commonItemView = (CommonItemView) findViewById(R.id.privacy_item_close_recommend_to_others);
        if (commonItemView != null) {
            commonItemView.setLeftTextOnly(CloseRecommendPageSettings.LIZ(((C781802uj) lazy.getValue()).LJ(), "把我推荐给可能认识的人"));
            ViewExtensionFunctionsKt.onDebounceClick(500L, commonItemView, new ALambdaS492S0200000_19(this, commonItemView, 100));
        } else {
            commonItemView = null;
        }
        this.a = commonItemView;
        CommonItemView commonItemView2 = (CommonItemView) findViewById(R.id.privacy_item_close_recommend_to_me);
        if (commonItemView2 != null) {
            commonItemView2.setLeftTextOnly(CloseRecommendPageSettings.LIZIZ());
            ViewExtensionFunctionsKt.onDebounceClick(500L, commonItemView2, new ALambdaS492S0200000_19(this, commonItemView2, 101));
        } else {
            commonItemView2 = null;
        }
        this.b = commonItemView2;
        Lazy<MutableLiveData<Integer>> lazy2 = PrivacySettingViewModel.i;
        PrivacySettingViewModel privacySettingViewModelLIZ = C0W02.LIZ(this);
        this.c = privacySettingViewModelLIZ;
        if (privacySettingViewModelLIZ != null) {
            String stringExtra = getIntent().getStringExtra("enter_from");
            if (stringExtra == null) {
                stringExtra = "privacy_setting";
            }
            privacySettingViewModelLIZ.d = stringExtra;
        }
        PrivacySettingViewModel privacySettingViewModel = this.c;
        if (privacySettingViewModel != null) {
            privacySettingViewModel.Yk1(this);
        }
        PrivacySettingViewModel privacySettingViewModel2 = this.c;
        if (privacySettingViewModel2 != null && (interfaceC820910W2c = privacySettingViewModel2.c) != null) {
            interfaceC820910W2c.LIZLLL(1000L);
        }
        if (this.c != null && (value = PrivacySettingViewModel.f12320J.getValue()) != null) {
            value.observe(this, new C511560Jv5(new ALambdaS903S0100000_19(this, 579)));
        }
        if (this.c != null && (mutableLiveDataHl1 = PrivacySettingViewModel.hl1()) != null) {
            mutableLiveDataHl1.observe(this, new C511560Jv5(new ALambdaS903S0100000_19(this, 580)));
        }
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        c2397761Imx.getPushSettingsManager().LIZLLL(this, false, false, "");
        c2397761Imx.landingFromSearch(this, (FrameLayout) findViewById(R.id.xy0), getIntent());
        X3("show");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CloseRecommendActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
