package com.ss.android.ugc.aweme.interaction.profilevisitor;

import X.C0WHO;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1272600j71;
import X.C1328070kYU;
import X.C19512111Fk;
import X.C205139158s;
import X.InterfaceC1277160jEN;
import X.InterfaceC1328090kYW;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS106S0100000_19;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.interaction.api.profilevisitor.experiment.ProfileVisitorTextSetting;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;

/* loaded from: classes22.dex */
public final class ProfileVisitorActivity extends AmeSSActivity implements InterfaceC1277160jEN {
    public String a = "";
    public String b = "";
    public String c = "";
    public boolean d;
    public String e;
    public String f;
    public String g;
    public String h;
    public long i;
    public long j;
    public long k;
    public DuxTextTitleBar l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1328090kYW f10951m;
    public final Lazy n;

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        this.k = System.currentTimeMillis();
        X3();
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        this.j += System.currentTimeMillis() - this.k;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        HomepageComplexServiceImpl.LIZ().LJIIL(this);
        ImmersionBar.with(this).destroy();
        X3();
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
        StatusBarUtils.setTransparentSystemUI(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    public ProfileVisitorActivity() {
        InterfaceC1328090kYW monitor = C1328070kYU.LIZIZ.getMonitor();
        this.f10951m = monitor;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 363));
        monitor.LIZ("user_enter_page", null);
    }

    public final void X3() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.a);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.b);
        eventMapBuilderNewBuilder.appendParam("stay_duration", ((System.currentTimeMillis() - this.i) - this.j) / 1000);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_profile_visitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorActivity", "com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorActivity", "mobExitVisitor", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (StringUtils.equal(this.g, "notification")) {
            C205139158s.LIZIZ.LJJIJIL(64, this.f, null);
        }
        C1272600j71.LIZ(this);
        if (TextUtils.equals(this.c, "direct_push")) {
            overridePendingTransition(0, R.anim.bottom_out);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.int1.pro26.ProfileVisitorActivity", "com_ss_android_ugc_aweme_interaction_profilevisitor_ProfileVisitorActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.int1.pro26.ProfileVisitorActivity", "com_ss_android_ugc_aweme_interaction_profilevisitor_ProfileVisitorActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String stringExtra5;
        String stringExtra6;
        String stringExtra7;
        String stringExtra8;
        int intExtra;
        boolean booleanExtra;
        TextView endText;
        TextView titleView;
        ImageView backBtn;
        String name = ProfileVisitorActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        String stringExtra9 = null;
        this.f10951m.LIZ("activity_on_create_start", null);
        super.onCreate(bundle);
        ProfileVisitorFragment profileVisitorFragment = (ProfileVisitorFragment) this.n.getValue();
        profileVisitorFragment.getClass();
        String str = "";
        profileVisitorFragment.A.add(Observable.just("").observeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS912S0100000_28(profileVisitorFragment, 180), 165), new AConsumerS106S0100000_19((Function1) AFLambdaS383S0000000_25.get$arr$(421), 165)));
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        if (c19512111Fk.profileVisitorSwitchAutoOff(AccountProxyService.userService().getCurUser())) {
            this.d = true;
        } else if (!c19512111Fk.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false)) {
            finish();
            return;
        }
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("enter_style")) == null) {
            stringExtra = "";
        }
        this.c = stringExtra;
        C0WHO.LIZIZ(this, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2a19);
        getWindow().setSoftInputMode(2);
        Intent intent2 = getIntent();
        if (intent2 == null || (stringExtra2 = intent2.getStringExtra("enter_from")) == null) {
            stringExtra2 = "";
        }
        this.a = stringExtra2;
        Intent intent3 = getIntent();
        if (intent3 != null) {
            stringExtra3 = intent3.getStringExtra("insert_id");
        } else {
            stringExtra3 = null;
        }
        this.e = stringExtra3;
        Intent intent4 = getIntent();
        if (intent4 == null || (stringExtra4 = intent4.getStringExtra("enter_method")) == null) {
            stringExtra4 = "click";
        }
        this.b = stringExtra4;
        Intent intent5 = getIntent();
        if (intent5 != null) {
            stringExtra5 = intent5.getStringExtra("notice_id");
        } else {
            stringExtra5 = null;
        }
        this.f = stringExtra5;
        Intent intent6 = getIntent();
        if (intent6 != null) {
            stringExtra6 = intent6.getStringExtra("back_to");
        } else {
            stringExtra6 = null;
        }
        this.g = stringExtra6;
        this.i = System.currentTimeMillis();
        Intent intent7 = getIntent();
        if (intent7 != null) {
            stringExtra7 = intent7.getStringExtra("notice_type");
        } else {
            stringExtra7 = null;
        }
        Intent intent8 = getIntent();
        if (intent8 != null) {
            stringExtra9 = intent8.getStringExtra("visitor_user_id");
        }
        Intent intent9 = getIntent();
        if (intent9 != null) {
            stringExtra8 = intent9.getStringExtra("push_type");
        } else {
            stringExtra8 = null;
        }
        this.h = stringExtra8;
        HomepageComplexServiceImpl.LIZ().LJIILJJIL(this);
        Bundle bundle2 = new Bundle();
        bundle2.putString("enter_from", this.a);
        bundle2.putString("enter_method", this.b);
        bundle2.putString("notice_type", stringExtra7);
        bundle2.putString("visitor_user_id", stringExtra9);
        bundle2.putInt("profile_visitor_num", c19512111Fk.getLastNewVisitorCount(AccountProxyService.userService().getCurUser()));
        bundle2.putBoolean("profile_visitor_func_off", this.d);
        bundle2.putString("insert_id", this.e);
        bundle2.putString("notice_id", this.f);
        bundle2.putString("back_to", this.g);
        bundle2.putString("push_type", this.h);
        Intent intent10 = getIntent();
        if (intent10 != null) {
            intExtra = intent10.getIntExtra("hts_new_greet_count", 0);
        } else {
            intExtra = 0;
        }
        bundle2.putInt("hts_new_greet_count", intExtra);
        Intent intent11 = getIntent();
        if (intent11 != null) {
            booleanExtra = intent11.getBooleanExtra("has_show_hts_greet_popup", false);
        } else {
            booleanExtra = false;
        }
        bundle2.putBoolean("has_show_hts_greet_popup", booleanExtra);
        ((Fragment) this.n.getValue()).setArguments(bundle2);
        if (!((Fragment) this.n.getValue()).isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.container, (Fragment) this.n.getValue(), "ProfileVisitorFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 2993);
        this.l = (DuxTextTitleBar) findViewById(R.id.u12);
        if (TextUtils.equals(this.b, "pull_down")) {
            DuxTextTitleBar duxTextTitleBar = this.l;
            if (duxTextTitleBar != null) {
                duxTextTitleBar.setUseCloseIcon(true);
            }
        } else {
            DuxTextTitleBar duxTextTitleBar2 = this.l;
            if (duxTextTitleBar2 != null) {
                duxTextTitleBar2.setUseBackIcon(true);
            }
        }
        DuxTextTitleBar duxTextTitleBar3 = this.l;
        if (duxTextTitleBar3 != null && (backBtn = duxTextTitleBar3.getBackBtn()) != null) {
            backBtn.setContentDescription("返回");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backBtn, new ACListenerS40S0100000_2(this, 2994));
        }
        if (this.d) {
            DuxTextTitleBar duxTextTitleBar4 = this.l;
            if (duxTextTitleBar4 != null && (titleView = duxTextTitleBar4.getTitleView()) != null) {
                titleView.setVisibility(4);
            }
            DuxTextTitleBar duxTextTitleBar5 = this.l;
            if (duxTextTitleBar5 != null && (endText = duxTextTitleBar5.getEndText()) != null) {
                endText.setVisibility(4);
            }
        } else {
            DuxTextTitleBar duxTextTitleBar6 = this.l;
            if (duxTextTitleBar6 != null) {
                ProfileVisitorTextSetting.LIZ.getClass();
                String pageTitle = ProfileVisitorTextSetting.LIZ().getPageTitle();
                if (pageTitle != null || (pageTitle = ProfileVisitorTextSetting.LIZIZ.getPageTitle()) != null) {
                    str = pageTitle;
                }
                setTitle(str);
                duxTextTitleBar6.LIZLLL(false);
                duxTextTitleBar6.setEndTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextPrimary));
                duxTextTitleBar6.setEndText(duxTextTitleBar6.getResources().getString(R.string.__res_0x7f114eef));
                duxTextTitleBar6.setEndTextSize(15.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextTitleBar6.getEndText(), aCListenerS40S0100000_2);
            }
        }
        this.f10951m.LIZ("activity_on_create_end", null);
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b66340", (String) null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ProfileVisitorActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
