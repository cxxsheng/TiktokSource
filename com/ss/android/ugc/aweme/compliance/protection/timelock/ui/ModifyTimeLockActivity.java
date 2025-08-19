package com.ss.android.ugc.aweme.compliance.protection.timelock.ui;

import X.AbstractActivityC819310VyI;
import X.C020P;
import X.C0WHO;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1315200kDj;
import X.C1315290kDs;
import X.C1315320kDv;
import X.C1315370kE0;
import X.C1315380kE1;
import X.C1315560kEJ;
import X.C837190Wm2;
import X.C837200Wm3;
import X.InterfaceC1313670kBG;
import X.InterfaceC1315350kDy;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.ModifyTimeLockActivity;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockFragmentFactory;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS123S1000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class ModifyTimeLockActivity extends AbstractActivityC819310VyI {
    public String d;
    public boolean e;
    public DmtLoadingLayout g;
    public String b = "";
    public int c = -1;
    public ChangeType f = ChangeType.UnKnow;

    @Override // X.AbstractActivityC819310VyI
    public final int getLayout() {
        return R.layout.__res_0x7f0d0a2d;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (this.f == ChangeType.Open && this.e) {
            return;
        }
        overridePendingTransition(0, R.anim.slide_out_right);
    }

    @Override // X.AbstractActivityC819310VyI, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.f == ChangeType.Open && this.e) {
            finish();
        } else {
            super.onBackPressed();
        }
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
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.AbstractActivityC819310VyI, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.tim6.ui.ModifyTimeLockActivity", "com_ss_android_ugc_aweme_compliance_protection_timelock_ui_ModifyTimeLockActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com6.pro1.tim6.ui.ModifyTimeLockActivity", "com_ss_android_ugc_aweme_compliance_protection_timelock_ui_ModifyTimeLockActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC819310VyI
    public final void Z3(Bundle bundle) {
        ChangeType changeType;
        String stringExtra = getIntent().getStringExtra("operation");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.b = stringExtra;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("时间锁 operation: ");
        sb.append(this.b);
        CrashlyticsWrapper.log("TAGModifyTimeLock", StringBuilderCache.release(sb));
        this.c = getIntent().getIntExtra("duration", 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("时间锁 duration: ");
        sb2.append(this.c);
        CrashlyticsWrapper.log("TAGModifyTimeLock", StringBuilderCache.release(sb2));
        this.d = getIntent().getStringExtra("enter_from");
        String str = this.b;
        if (Intrinsics.areEqual(str, "change_time_lock_status")) {
            int i = this.c;
            if (i < 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("invalid duration，reason： 传过来的时间 ");
                sb3.append(this.c);
                sb3.append(" < 0");
                ALog.e("TAGModifyTimeLock", StringBuilderCache.release(sb3));
                changeType = ChangeType.UnKnow;
            } else if (i == 0) {
                changeType = ChangeType.Close;
            } else {
                changeType = ChangeType.Open;
            }
        } else if (Intrinsics.areEqual(str, "change_time_lock_password")) {
            changeType = ChangeType.ModifyPwd;
        } else {
            ALog.e("TAGModifyTimeLock", "invalid operation");
            changeType = ChangeType.UnKnow;
        }
        this.f = changeType;
        if (changeType != ChangeType.Open) {
            C0WHO.LIZIZ(this, 0);
        }
        String str2 = this.d;
        if (str2 != null) {
            Lazy lazy = TeenageEERefactorExp.LIZ;
            TeenageEERefactorExp.LIZ(new ALambdaS123S1000000_28(str2, 0), new ALambdaS123S1000000_28(str2, 1));
        }
        C1315380kE1 c1315380kE1 = new C1315380kE1();
        c1315380kE1.LIZ = 0;
        ((C1315370kE0) ViewModelProviders.of(this).get(C1315370kE0.class)).a.setValue(c1315380kE1);
        this.g = (DmtLoadingLayout) findViewById(R.id._0jf_res_0x7f0aace3);
        int i2 = C1315560kEJ.LIZ[this.f.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        finish();
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Fragment fragmentLIZIZ = TimeLockFragmentFactory.LIZIZ(2);
                C1315320kDv c1315320kDvLIZIZ = C1315290kDs.LIZ().LIZIZ("TimeLockEnterFragmentV2");
                c1315320kDvLIZIZ.LIZIZ(fragmentLIZIZ);
                c1315320kDvLIZIZ.LIZ(this, new InterfaceC1315350kDy<Boolean>() { // from class: X.0kEK
                    @Override // X.InterfaceC1315350kDy
                    public final void onSuccess(Boolean bool) {
                        this.LIZ.X3(TimeLockFragmentFactory.LIZLLL(true), false);
                    }
                });
                X3(fragmentLIZIZ, false);
                return;
            }
            Fragment fragmentLIZIZ2 = TimeLockFragmentFactory.LIZIZ(1);
            C1315320kDv c1315320kDvLIZIZ2 = C1315290kDs.LIZ().LIZIZ("TimeLockEnterFragmentV2");
            c1315320kDvLIZIZ2.LIZIZ(fragmentLIZIZ2);
            c1315320kDvLIZIZ2.LIZ(this, new InterfaceC1315350kDy<Boolean>() { // from class: X.0kES
                @Override // X.InterfaceC1315350kDy
                public final void onSuccess(Boolean bool) {
                    Lazy lazy2 = TeenageEERefactorExp.LIZ;
                    TeenageEERefactorExp.LIZ(new ALambdaS859S0100000_28(this.LIZ, 185), new ALambdaS859S0100000_28(this.LIZ, 186));
                    View viewFindViewById = this.LIZ.findViewById(R.id.hkp);
                    if (viewFindViewById != null) {
                        final ModifyTimeLockActivity modifyTimeLockActivity = this.LIZ;
                        TimonTransmit.android_view_View_postDelayed(viewFindViewById, new Runnable() { // from class: X.0kET
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                modifyTimeLockActivity.finish();
                            }
                        }, 100L);
                    }
                }
            });
            X3(fragmentLIZIZ2, false);
            return;
        }
        if (this.c <= 0) {
            finish();
            return;
        }
        ((C837190Wm2) ViewModelProviders.of(this).get(C837190Wm2.class)).a.setValue(new C837200Wm3(this.c));
        this.e = true;
        DmtLoadingLayout dmtLoadingLayout = this.g;
        if (dmtLoadingLayout != null) {
            dmtLoadingLayout.setVisibility(0);
        }
        TeenagerModePresenter teenagerModePresenter = new TeenagerModePresenter();
        teenagerModePresenter.LIZJ = new InterfaceC1313670kBG() { // from class: com.ss.android.ugc.aweme.compliance.protection.timelock.ui.ModifyTimeLockActivity$tryOpenTimeLock$1
            @Override // X.InterfaceC1313670kBG
            public final void onSuccess() {
                C020P.LIZ("ModifyTimeLockActivity tryOpenTimeLock onSuccess.");
                Lazy lazy2 = TeenageEERefactorExp.LIZ;
                TeenageEERefactorExp.LIZ(new ALambdaS859S0100000_28(this.a, 187), new ALambdaS859S0100000_28(this.a, 188));
            }

            @Override // X.InterfaceC1313670kBG
            public final void onFailed() {
                boolean z;
                this.a.getClass();
                Lazy lazy2 = TeenageEERefactorExp.LIZ;
                int iIntValue = ((Number) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(233), AFLambdaS326S0000000_28.get$arr$(234))).intValue();
                if (iIntValue > 0) {
                    z = true;
                } else {
                    z = false;
                }
                C1315200kDj.LIZLLL(iIntValue, z);
                DmtLoadingLayout dmtLoadingLayout2 = this.a.g;
                if (dmtLoadingLayout2 != null) {
                    dmtLoadingLayout2.setVisibility(8);
                }
                this.a.finish();
            }
        };
        teenagerModePresenter.LIZIZ(null, 0, this.c, new ALambdaS859S0100000_28(this, 189));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ModifyTimeLockActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
