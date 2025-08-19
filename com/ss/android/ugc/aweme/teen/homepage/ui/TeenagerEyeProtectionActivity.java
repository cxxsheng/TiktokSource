package com.ss.android.ugc.aweme.teen.homepage.ui;

import X.AbstractC817160Vup;
import X.ActivityC1298470jmk;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1495505mY;
import X.InterfaceC817150Vuo;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.host.service.eyeprotection.EyeProtectionManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TeenagerEyeProtectionActivity extends ActivityC1298470jmk {
    public Map<Integer, View> a = new LinkedHashMap();
    public final String b = MiPushMessage.KEY_TITLE;
    public final String c = "EyeProtectionRepo";
    public final String d = "is_eye_remind_open";

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        TrackerAttributionWrapper.LIZLLL("teen_eye_protection_page_show", "com.ss.android.ugc.aweme.teen.homepage.ui.TeenagerEyeProtectionActivity", "com.ss.android.ugc.aweme.teen.homepage.ui.TeenagerEyeProtectionActivity", "com_ss_android_ugc_aweme_teen_homepage_ui_TeenagerEyeProtectionActivity__onResume$___twin___", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.ActivityC1298470jmk, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.ho.ui.TeenagerEyeProtectionActivity", "com_ss_android_ugc_aweme_teen_homepage_ui_TeenagerEyeProtectionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.ho.ui.TeenagerEyeProtectionActivity", "com_ss_android_ugc_aweme_teen_homepage_ui_TeenagerEyeProtectionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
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

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = TeenagerEyeProtectionActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3676);
        if (!SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2, 4}).contains(Integer.valueOf(ComplianceServiceProvider.teenModeService().getMinorModeType()))) {
            ((AbstractC817160Vup) _$_findCachedViewById(R.id.vv7)).getTitleView().setText(getString(R.string.__res_0x7f118a37));
        } else {
            ((AbstractC817160Vup) _$_findCachedViewById(R.id.vv7)).getTitleView().setText(getString(R.string.__res_0x7f118a36));
        }
        ((TextTitleBar) _$_findCachedViewById(R.id.vv7)).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.05mZ
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.onBackPressed();
            }
        });
        CommonItemView commonItemView = (CommonItemView) findViewById(R.id.h5k);
        Lazy<EyeProtectionManager> lazy = EyeProtectionManager.LIZLLL;
        commonItemView.setChecked(C1495505mY.LIZ().LIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS16S0200000_2(commonItemView, this, 1119));
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.h5m);
        if (TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
            view_$_findCachedViewById.setVisibility(8);
            return;
        }
        view_$_findCachedViewById.setVisibility(0);
        String string = getString(R.string.__res_0x7f118849);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0533
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                String str;
                Intrinsics.checkNotNullParameter(ds, "ds");
                if (TiktokSkinHelper.isNightMode()) {
                    str = "#FACE15";
                } else {
                    str = "#FE2C55";
                }
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                ds.setUnderlineText(false);
            }
        }, string.length() - 4, string.length(), 17);
        TextView textView = (TextView) _$_findCachedViewById(R.id.z66);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString);
        textView.setHighlightColor(0);
        UiExtKt.LJIL(_$_findCachedViewById(R.id.z66), new ALambdaS907S0100000_23(this, 471));
        ((CommonItemView) _$_findCachedViewById(R.id.h5l)).setChecked(Keva.getRepo(this.c).getBoolean(this.d, false));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.h5l), new ACListenerS40S0100000_2(this, 4157));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenagerEyeProtectionActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
