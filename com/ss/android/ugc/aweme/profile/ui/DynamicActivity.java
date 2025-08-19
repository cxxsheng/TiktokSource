package com.ss.android.ugc.aweme.profile.ui;

import X.C1073570dw0;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1323980kRt;
import X.InterfaceC1073580dw1;
import X.InterfaceC817150Vuo;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DynamicActivity extends AmeSSActivity {
    public static final /* synthetic */ int e = 0;
    public Map<Integer, View> a = new LinkedHashMap();
    public ScrollableLayout b;
    public DmtStatusView c;
    public C1073570dw0 d;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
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
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.DynamicActivity", "com_ss_android_ugc_aweme_profile_ui_DynamicActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.ui.DynamicActivity", "com_ss_android_ugc_aweme_profile_ui_DynamicActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void init() {
        C1323980kRt helper;
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.title_bar));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.title_bar);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(R.id.title_bar), viewFindViewById);
            } else {
                viewFindViewById = null;
            }
        }
        ((TextTitleBar) viewFindViewById).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0M1n
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.a.onBackPressed();
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("dynamic_album_tag");
        if (fragmentFindFragmentByTag == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            String curUserId = AccountProxyService.userService().getCurUserId();
            String curSecUserId = AccountProxyService.userService().getCurSecUserId();
            fragmentFindFragmentByTag = new C1073570dw0();
            Bundle bundle = new Bundle();
            bundle.putString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", "trends");
            bundle.putString("uid", curUserId);
            bundle.putString("sec_user_id", curSecUserId);
            fragmentFindFragmentByTag.setArguments(bundle);
            fragmentTransactionBeginTransaction.add(R.id.hkp, fragmentFindFragmentByTag, "dynamic_album_tag");
            fragmentTransactionBeginTransaction.commit();
        }
        ScrollableLayout scrollableLayout = (ScrollableLayout) findViewById(R.id.scroll_layout);
        this.b = scrollableLayout;
        if (scrollableLayout != null) {
            scrollableLayout.setVisibility(0);
        }
        this.c = (DmtStatusView) findViewById(R.id.f_0_res_0x7f0a2cff);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.LIZLLL(R.drawable.__res_0x7f0840c0);
        builder.title(R.string.__res_0x7f115027);
        builder.desc(R.string.__res_0x7f115026);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(this, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextSecondary));
        dmtTextView.setText(R.string.__res_0x7f115413);
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.ui.UserStateFragment");
        C1073570dw0 c1073570dw0 = (C1073570dw0) fragmentFindFragmentByTag;
        this.d = c1073570dw0;
        c1073570dw0.setUserVisibleHint(true);
        c1073570dw0.c = true;
        c1073570dw0.r = new InterfaceC1073580dw1() { // from class: X.0M1m
            @Override // X.InterfaceC1073580dw1
            public final void LIZ() {
                DmtStatusView dmtStatusView2 = this.LIZ.c;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.showEmpty();
                }
                ScrollableLayout scrollableLayout2 = this.LIZ.b;
                if (scrollableLayout2 != null) {
                    scrollableLayout2.setVisibility(8);
                }
            }
        };
        ScrollableLayout scrollableLayout2 = this.b;
        if (scrollableLayout2 != null && (helper = scrollableLayout2.getHelper()) != null) {
            helper.LIZIZ = this.d;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = DynamicActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2a09);
        init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DynamicActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
