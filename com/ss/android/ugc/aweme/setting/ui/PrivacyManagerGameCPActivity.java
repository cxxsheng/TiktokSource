package com.ss.android.ugc.aweme.setting.ui;

import X.C0W02;
import X.C0W06;
import X.C0W0S;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2397761Imx;
import X.InterfaceC817150Vuo;
import X.InterfaceC820910W2c;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;

/* loaded from: classes13.dex */
public final class PrivacyManagerGameCPActivity extends AmeSSActivity {
    public Map<Integer, View> a = new LinkedHashMap();
    public final List<C0W06> b = new ArrayList();
    public PrivacySettingViewModel c;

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
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.PrivacyManagerGameCPActivity", "com_ss_android_ugc_aweme_setting_ui_PrivacyManagerGameCPActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.PrivacyManagerGameCPActivity", "com_ss_android_ugc_aweme_setting_ui_PrivacyManagerGameCPActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ButtonTitleBar buttonTitleBar;
        ViewGroup.LayoutParams layoutParams;
        String name = PrivacyManagerGameCPActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d32cc);
        overridePendingTransition(R.anim.slide_in_right, 0);
        Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
        PrivacySettingViewModel privacySettingViewModelLIZ = C0W02.LIZ(this);
        this.c = privacySettingViewModelLIZ;
        if (privacySettingViewModelLIZ != null) {
            privacySettingViewModelLIZ.Yk1(this);
        }
        PrivacySettingViewModel privacySettingViewModel = this.c;
        if (privacySettingViewModel != null) {
            String stringExtra = getIntent().getStringExtra("enter_from");
            if (stringExtra == null) {
                stringExtra = "";
            }
            privacySettingViewModel.d = stringExtra;
        }
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        c2397761Imx.getPushSettingsManager().LIZLLL(null, false, false, "");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.status_bar);
        if (view_$_findCachedViewById != null && (layoutParams = view_$_findCachedViewById.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.zub);
        if ((view_$_findCachedViewById2 instanceof ButtonTitleBar) && (buttonTitleBar = (ButtonTitleBar) view_$_findCachedViewById2) != null) {
            buttonTitleBar.setTitle(getString(R.string.__res_0x7f117e15));
            buttonTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0W09
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    this.a.finish();
                }
            });
        }
        X3((CommonItemView) _$_findCachedViewById(R.id.l_c_res_0x7f0a52da), "gamecp_privacy_game_dynamics");
        X3((CommonItemView) _$_findCachedViewById(R.id.l_b_res_0x7f0a52d9), "gamecp_privacy_comments_can_in_evaluate");
        c2397761Imx.landingFromSearch(this, (FrameLayout) _$_findCachedViewById(R.id.xy1), getIntent());
    }

    public final void X3(CommonItemView commonItemView, String str) {
        int i;
        C0W0S.LIZ.getClass();
        C0W06 c0w06LIZ = C0W0S.LIZ(str, commonItemView, this);
        if (c0w06LIZ != null) {
            ((ArrayList) this.b).add(c0w06LIZ);
            if (commonItemView != null) {
                if (c0w06LIZ.isVisible()) {
                    i = 0;
                } else {
                    i = 8;
                }
                commonItemView.setVisibility(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, c0w06LIZ);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PrivacyManagerGameCPActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
