package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1317030kGg;
import X.C1317040kGh;
import X.C1317190kGw;
import X.C1317600kHb;
import X.C464000I1j;
import X.InterfaceC1315280kDr;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindType;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class RelaxReminderActivity extends AppCompatActivity implements InterfaceC1315280kDr {
    public static final /* synthetic */ int c = 0;
    public CertificationFragment a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(142));

    static {
        new C1317030kGg();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
    }

    @Override // X.InterfaceC1315280kDr
    public final boolean M2() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.__res_0x7f01004c, R.anim.__res_0x7f01004d);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        if (M2()) {
            getApplication().unregisterActivityLifecycleCallbacks((C1317040kGh) this.b.getValue());
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.ui.RelaxReminderActivity", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_RelaxReminderActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com6.pro1.ant.ui.RelaxReminderActivity", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_RelaxReminderActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        Activity previousActivity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        super.onEnterAnimationComplete();
        final CertificationFragment certificationFragment = this.a;
        if (certificationFragment != null && !C464000I1j.LIZIZ() && (previousActivity = ActivityStack.getPreviousActivity()) != null && (window = previousActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            if (ViewCompat.isLaidOut(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) && !viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.isLayoutRequested()) {
                certificationFragment.uV();
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0kGc
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        view.removeOnLayoutChangeListener(this);
                        certificationFragment.uV();
                    }
                });
            }
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        RemindEvent remindEvent;
        String name = RelaxReminderActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), 5894);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0a36);
        RelaxReminderConfig config = (RelaxReminderConfig) getIntent().getParcelableExtra("key_config");
        if (config != null && (remindEvent = config.b) != null && remindEvent.LJIIJ() == 3) {
            Intrinsics.checkNotNullParameter(config, "config");
            CertificationFragment certificationFragment = new CertificationFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("key_config", config);
            certificationFragment.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.ith, certificationFragment);
            fragmentTransactionBeginTransaction.commit();
            this.a = certificationFragment;
            if (M2()) {
                getApplication().registerActivityLifecycleCallbacks((C1317040kGh) this.b.getValue());
                return;
            }
            return;
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        RelaxReminderConfig relaxReminderConfig;
        RelaxReminderConfig relaxReminderConfig2;
        String strLJ;
        String strLJ2;
        RemindEvent remindEvent;
        RemindEvent remindEvent2;
        RemindEvent remindEvent3;
        super.onNewIntent(intent);
        if (intent != null && (relaxReminderConfig = (RelaxReminderConfig) intent.getParcelableExtra("key_config")) != null) {
            Intent intent2 = getIntent();
            RemindEvent remindEvent4 = null;
            if (intent2 != null) {
                relaxReminderConfig2 = (RelaxReminderConfig) intent2.getParcelableExtra("key_config");
            } else {
                relaxReminderConfig2 = null;
            }
            boolean booleanExtra = intent.getBooleanExtra("should_replace", false);
            if (relaxReminderConfig2 != null && (remindEvent3 = relaxReminderConfig2.b) != null) {
                strLJ = remindEvent3.LJ();
            } else {
                strLJ = null;
            }
            RemindEvent remindEvent5 = relaxReminderConfig.b;
            if (remindEvent5 != null) {
                strLJ2 = remindEvent5.LJ();
            } else {
                strLJ2 = null;
            }
            if (!Intrinsics.areEqual(strLJ, strLJ2)) {
                if ((relaxReminderConfig2 == null || (remindEvent2 = relaxReminderConfig2.b) == null || remindEvent2.LJIIJ() != 3 || booleanExtra) && (remindEvent = relaxReminderConfig.b) != null && remindEvent.LJIIJ() == 3) {
                    C1317190kGw c1317190kGw = RemindType.Companion;
                    int iLJIIIZ = relaxReminderConfig.b.LJIIIZ();
                    c1317190kGw.getClass();
                    ALog.i("old event is:", C1317190kGw.LIZ(iLJIIIZ));
                    AntiAddictionNoticeComponent antiAddictionNoticeComponent = AntiAddictionNoticeComponent.a;
                    if (relaxReminderConfig2 != null) {
                        remindEvent4 = relaxReminderConfig2.b;
                    }
                    antiAddictionNoticeComponent.getClass();
                    C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.j;
                    if (remindEvent4 == null) {
                        C1317600kHb.LJJJJJ.erase(c1317600kHb.LJIIJJI);
                    } else {
                        C1317600kHb.LJJJJJ.storeString(c1317600kHb.LJIIJJI, GsonUtil.toJson(remindEvent4));
                    }
                    CertificationFragment certificationFragment = new CertificationFragment();
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("key_config", relaxReminderConfig);
                    certificationFragment.setArguments(bundle);
                    FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.replace(R.id.ith, certificationFragment);
                    fragmentTransactionBeginTransaction.commit();
                    this.a = certificationFragment;
                    if (!M2()) {
                        return;
                    }
                    getApplication().registerActivityLifecycleCallbacks((C1317040kGh) this.b.getValue());
                }
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RelaxReminderActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
