package com.ss.android.ugc.aweme.compliance.protection.digitalwellbeing;

import X.C0XE4;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1IMO;
import X.C818910Vxe;
import X.C819790Vz4;
import X.InterfaceC817150Vuo;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.compliance.api.model.NotifyParentMode;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.api.ParentalPlatformApi;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.entity.UserRedDotResponse;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.SetTimeLockActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Deprecated(message = "改版为 TeenagerProtectionToolsActivity")
/* loaded from: classes13.dex */
public final class DigitalWellbeingActivity extends C0XE4 implements View.OnClickListener {
    public ButtonTitleBar a;
    public CommonItemView b;
    public CommonItemView c;
    public CommonItemView d;
    public Disposable e;
    public boolean f;
    public String g;
    public final String h = "DigitalWellbeingActivity";
    public final String i = "has_yellow_dot";
    public boolean j;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d0a2b;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.e = null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        a4(false);
        Z3(false);
        c4();
        if (this.f) {
            X3();
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.dig2.DigitalWellbeingActivity", "com_ss_android_ugc_aweme_compliance_protection_digitalwellbeing_DigitalWellbeingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com6.pro1.dig2.DigitalWellbeingActivity", "com_ss_android_ugc_aweme_compliance_protection_digitalwellbeing_DigitalWellbeingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.e = ParentalPlatformApi.LIZJ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new Function1<UserRedDotResponse, Unit>() { // from class: com.ss.android.ugc.aweme.compliance.protection.digitalwellbeing.DigitalWellbeingActivity$checkWeeklyReportState$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserRedDotResponse userRedDotResponse) {
                boolean zBooleanValue;
                UserRedDotResponse userRedDotResponse2 = userRedDotResponse;
                if (userRedDotResponse2.status_code == 0) {
                    DigitalWellbeingActivity digitalWellbeingActivity = this.this$0;
                    Boolean guardian = userRedDotResponse2.getGuardian();
                    if (guardian != null) {
                        zBooleanValue = guardian.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    digitalWellbeingActivity.f = zBooleanValue;
                    this.this$0.g = userRedDotResponse2.getGuardian_text();
                    this.this$0.c4();
                }
                return Unit.INSTANCE;
            }
        }, BuildConfig.VERSION_CODE), new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(219), BuildConfig.VERSION_CODE));
    }

    public final void c4() {
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        CommonItemView commonItemView = null;
        if (C819790Vz4.LIZIZ() == IParentalPlatformService.Role.PARENT) {
            String string = getString(R.string.__res_0x7f11388d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (this.f) {
                String str = this.g;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    CommonItemView commonItemView2 = this.d;
                    if (commonItemView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mParentModeSetting");
                        commonItemView2 = null;
                    }
                    commonItemView2.setRightText(this.g);
                } else {
                    CommonItemView commonItemView3 = this.d;
                    if (commonItemView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mParentModeSetting");
                        commonItemView3 = null;
                    }
                    commonItemView3.setRightText(string);
                }
                CommonItemView commonItemView4 = this.d;
                if (commonItemView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mParentModeSetting");
                } else {
                    commonItemView = commonItemView4;
                }
                commonItemView.LJIILL();
                this.j = true;
                return;
            }
            CommonItemView commonItemView5 = this.d;
            if (commonItemView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mParentModeSetting");
                commonItemView5 = null;
            }
            commonItemView5.setRightText(string);
            CommonItemView commonItemView6 = this.d;
            if (commonItemView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mParentModeSetting");
            } else {
                commonItemView = commonItemView6;
            }
            commonItemView.LJFF();
            this.j = false;
            return;
        }
        CommonItemView commonItemView7 = this.d;
        if (commonItemView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParentModeSetting");
            commonItemView7 = null;
        }
        commonItemView7.setRightText(getString(R.string.__res_0x7f11637f));
        CommonItemView commonItemView8 = this.d;
        if (commonItemView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParentModeSetting");
        } else {
            commonItemView = commonItemView8;
        }
        commonItemView.LJFF();
        this.j = false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Y3(this, view);
        } else {
            OperateMonitor.onClick(view, DigitalWellbeingActivity.class.getName());
            Y3(this, view);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(NotifyParentMode notifyParentMode) {
        if (notifyParentMode != null && !notifyParentMode.isNotifyParentModeOnly()) {
            a4(false);
            Z3(false);
        }
        c4();
    }

    public final void Z3(boolean z) {
        int i;
        CommonItemView commonItemView = this.c;
        CommonItemView commonItemView2 = null;
        if (commonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTeenagerModeSetting");
            commonItemView = null;
        }
        if (TimeLockRuler.isContentFilterOn()) {
            i = R.string.__res_0x7f11388d;
        } else {
            i = R.string.__res_0x7f11637f;
        }
        commonItemView.setRightText(getString(i));
        if (z) {
            CommonItemView commonItemView3 = this.c;
            if (commonItemView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTeenagerModeSetting");
            } else {
                commonItemView2 = commonItemView3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView2, this);
        }
    }

    public final void a4(boolean z) {
        int i;
        CommonItemView commonItemView = this.b;
        CommonItemView commonItemView2 = null;
        if (commonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTimeLockSetting");
            commonItemView = null;
        }
        if (TimeLockRuler.isTimeLockOn()) {
            i = R.string.__res_0x7f11388d;
        } else {
            i = R.string.__res_0x7f11637f;
        }
        commonItemView.setRightText(getString(i));
        if (z) {
            CommonItemView commonItemView3 = this.b;
            if (commonItemView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTimeLockSetting");
            } else {
                commonItemView2 = commonItemView3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView2, this);
        }
    }

    public void com_ss_android_ugc_aweme_compliance_protection_digitalwellbeing_DigitalWellbeingActivity__onClick$___twin___(View view) {
        Integer numValueOf;
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id.f69) {
                CrashlyticsWrapper.log(this.h, "enter time lock from wellbeing setting");
                SetTimeLockActivity.a4(0, this, "teen_mode_setting");
            } else {
                if (numValueOf.intValue() != R.id.f68) {
                    return;
                }
                CrashlyticsWrapper.log(this.h, "enter teen mode from wellbeing setting");
                SetTimeLockActivity.a4(1, this, "teen_mode_setting");
            }
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = DigitalWellbeingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.zub);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ButtonTitleBar buttonTitleBar = (ButtonTitleBar) viewFindViewById;
        this.a = buttonTitleBar;
        CommonItemView commonItemView = null;
        if (buttonTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitle");
            buttonTitleBar = null;
        }
        buttonTitleBar.setTitle(R.string.__res_0x7f117c15);
        ButtonTitleBar buttonTitleBar2 = this.a;
        if (buttonTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitle");
            buttonTitleBar2 = null;
        }
        buttonTitleBar2.showDividerLine(false);
        ButtonTitleBar buttonTitleBar3 = this.a;
        if (buttonTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitle");
            buttonTitleBar3 = null;
        }
        buttonTitleBar3.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0Vuq
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.onBackPressed();
            }
        });
        C1IMO c1imo = C818910Vxe.LIZ;
        if (c1imo.LJJIII == null) {
            c1imo.LJJIII = new SharePrefCacheItem<>("had_enter_digital_wellbeing", Boolean.FALSE);
        }
        c1imo.LJJIII.LIZLLL(Boolean.TRUE, false);
        View viewFindViewById2 = findViewById(R.id.f69);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        CommonItemView commonItemView2 = (CommonItemView) viewFindViewById2;
        this.b = commonItemView2;
        if (commonItemView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTimeLockSetting");
            commonItemView2 = null;
        }
        commonItemView2.setLeftText(getString(R.string.__res_0x7f11249d));
        View viewFindViewById3 = findViewById(R.id.f68);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        CommonItemView commonItemView3 = (CommonItemView) viewFindViewById3;
        this.c = commonItemView3;
        if (commonItemView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTeenagerModeSetting");
            commonItemView3 = null;
        }
        commonItemView3.setLeftText(getString(R.string.__res_0x7f11249a));
        a4(true);
        Z3(true);
        View viewFindViewById4 = findViewById(R.id.f67);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.d = (CommonItemView) viewFindViewById4;
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        if (C819790Vz4.LIZIZ() != IParentalPlatformService.Role.CLOSE && !c1imo.LJI().getCache().booleanValue()) {
            CommonItemView commonItemView4 = this.d;
            if (commonItemView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mParentModeSetting");
                commonItemView4 = null;
            }
            commonItemView4.setVisibility(0);
            CommonItemView commonItemView5 = this.d;
            if (commonItemView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mParentModeSetting");
                commonItemView5 = null;
            }
            commonItemView5.setLeftText(getString(R.string.__res_0x7f117c79));
            if (C819790Vz4.LIZIZ() != IParentalPlatformService.Role.NONE) {
                CommonItemView commonItemView6 = this.d;
                if (commonItemView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mParentModeSetting");
                    commonItemView6 = null;
                }
                commonItemView6.setRightText(getString(R.string.__res_0x7f11388d));
                X3();
            } else {
                CommonItemView commonItemView7 = this.d;
                if (commonItemView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mParentModeSetting");
                    commonItemView7 = null;
                }
                commonItemView7.setRightText(getString(R.string.__res_0x7f11637f));
            }
            CommonItemView commonItemView8 = this.d;
            if (commonItemView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mParentModeSetting");
            } else {
                commonItemView = commonItemView8;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS42S0100000_4(this, 215));
            return;
        }
        CommonItemView commonItemView9 = this.d;
        if (commonItemView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParentModeSetting");
        } else {
            commonItemView = commonItemView9;
        }
        commonItemView.setVisibility(8);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DigitalWellbeingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Y3(DigitalWellbeingActivity digitalWellbeingActivity, View view) {
        String simpleName;
        digitalWellbeingActivity.com_ss_android_ugc_aweme_compliance_protection_digitalwellbeing_DigitalWellbeingActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(digitalWellbeingActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.dig2.DigitalWellbeingActivity", "com_ss_android_ugc_aweme_compliance_protection_digitalwellbeing_DigitalWellbeingActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
