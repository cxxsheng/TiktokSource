package com.ss.android.ugc.aweme.multitab;

import X.C08SF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1334230kiQ;
import X.C445150HQw;
import X.C714640Rtr;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.ActivityTransUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MultiTabActivity extends AmeSSActivity implements C08SF {
    public static final /* synthetic */ int c = 0;
    public C1334230kiQ a;
    public String b = "multi_tab_dialog";

    @Override // X.C08SF
    public final void h(int i) {
    }

    @Override // X.C08SF
    public final void LLIL() {
        finish();
    }

    @Override // X.C08SF
    public final String cT() {
        String str = this.b;
        if (str == null) {
            return "multi_tab_dialog";
        }
        return str;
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mul.MultiTabActivity", "com_ss_android_ugc_aweme_multitab_MultiTabActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mul.MultiTabActivity", "com_ss_android_ugc_aweme_multitab_MultiTabActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        C1334230kiQ c1334230kiQ;
        String name = MultiTabActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.b = C445150HQw.LIZ();
        ActivityTransUtils.startActivityAnim(this, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d010d);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("multi_tab_fragment");
        if (fragmentFindFragmentByTag instanceof C1334230kiQ) {
            c1334230kiQ = (C1334230kiQ) fragmentFindFragmentByTag;
        } else {
            c1334230kiQ = null;
        }
        this.a = c1334230kiQ;
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "biz_arguments");
        if (this.a == null) {
            if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null) {
                C1334230kiQ c1334230kiQ2 = new C1334230kiQ();
                c1334230kiQ2.o = null;
                c1334230kiQ2.l = null;
                c1334230kiQ2.e = this;
                this.a = c1334230kiQ2;
                Bundle bundle2 = new Bundle();
                bundle2.putAll(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra);
                c1334230kiQ2.setArguments(bundle2);
            }
            C1334230kiQ c1334230kiQ3 = this.a;
            if (c1334230kiQ3 != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.add(R.id.rok, c1334230kiQ3, "multi_tab_fragment");
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        }
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        C714640Rtr.LIZ(window);
    }

    @Override // X.C08SF
    public final void z2(int i, Function2<? super Boolean, ? super String, Unit> endCallBackOnce) {
        Intrinsics.checkNotNullParameter(endCallBackOnce, "endCallBackOnce");
        endCallBackOnce.invoke(Boolean.FALSE, "can not switch");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MultiTabActivity.class.getName(), null);
        }
        if (i == 4) {
            finish();
        }
        return super.onKeyDown(i, keyEvent);
    }
}
