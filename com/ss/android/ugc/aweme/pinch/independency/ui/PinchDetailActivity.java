package com.ss.android.ugc.aweme.pinch.independency.ui;

import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1300930jqi;
import X.C1658870tA2;
import X.C1658990tAE;
import X.C1659080tAN;
import X.C1672450tVw;
import X.C1679070tgc;
import X.InterfaceC1659000tAF;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.LruCache;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.o.videocolouring.utils.DVideoColouring;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes28.dex */
public final class PinchDetailActivity extends C0XE4 {
    public static Integer b;
    public C1679070tgc a;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d27fc;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
        Aweme currentAweme;
        C1658990tAE c1658990tAELIZ;
        super.finish();
        Integer num = b;
        if (num != null) {
            int iIntValue = num.intValue();
            C1679070tgc c1679070tgc = this.a;
            if (c1679070tgc != null && c1679070tgc.isAdded()) {
                C1679070tgc c1679070tgc2 = this.a;
                if (c1679070tgc2 != null) {
                    currentAweme = c1679070tgc2.getCurrentAweme();
                } else {
                    currentAweme = null;
                }
                C1658870tA2.LJ = currentAweme;
                InterfaceC1659000tAF interfaceC1659000tAF = C1658870tA2.LJIIIIZZ.get(iIntValue);
                if (interfaceC1659000tAF != null && (c1658990tAELIZ = interfaceC1659000tAF.LIZ()) != null) {
                    c1658990tAELIZ.LIZ();
                }
            }
        }
        overridePendingTransition(0, R.anim.__res_0x7f010262);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Object objCreateFailure;
        super.onDestroy();
        try {
            ImmersionBar.with(this).destroy();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin.ind6.ui.pin4", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
        }
        LruCache<String, Integer> lruCache = DVideoColouring.LIZ;
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin.ind6.ui.pin4", "com_ss_android_ugc_aweme_pinch_independency_ui_PinchDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pin.ind6.ui.pin4", "com_ss_android_ugc_aweme_pinch_independency_ui_PinchDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object objCreateFailure;
        Bundle extras;
        String name = PinchDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Nita nita = Nita.INSTANCE;
        C1300930jqi c1300930jqi = C1300930jqi.LIZ;
        NitaSchdulerType nitaSchdulerType = NitaSchdulerType.AT_ONCE;
        nita.getClass();
        C1672450tVw c1672450tVw = new C1672450tVw("pinch_fragment_tag", c1300930jqi, nitaSchdulerType);
        c1672450tVw.b = this;
        c1672450tVw.c = 3;
        c1672450tVw.LIZIZ(R.layout.__res_0x7f0d106d);
        c1672450tVw.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        super.onCreate(bundle);
        try {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.fullScreen(true);
            immersionBarWith.navigationBarColor(R.color.__res_0x7f0603d9);
            immersionBarWith.init();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin.ind6.ui.pin4", "com_ss_android_ugc_aweme_pinch_independency_ui_PinchDetailActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
        }
        C1659080tAN.LIZ(System.currentTimeMillis(), "activity_on_create");
        Nita nita2 = Nita.INSTANCE;
        C1300930jqi c1300930jqi2 = C1300930jqi.LIZ;
        NitaSchdulerType nitaSchdulerType2 = NitaSchdulerType.AT_ONCE;
        nita2.getClass();
        C1672450tVw c1672450tVw2 = new C1672450tVw("feed_item_tag", c1300930jqi2, nitaSchdulerType2);
        c1672450tVw2.b = this;
        c1672450tVw2.c = 3;
        c1672450tVw2.LIZIZ(R.layout.__res_0x7f0d0888);
        c1672450tVw2.LIZ();
        C1659080tAN.LIZ(System.currentTimeMillis(), "launch_activity_on_preload");
        C1679070tgc c1679070tgc = new C1679070tgc();
        Intent intent = getIntent();
        if (intent != null) {
            extras = intent.getExtras();
        } else {
            extras = null;
        }
        c1679070tgc.setArguments(extras);
        this.a = c1679070tgc;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.container, c1679070tgc);
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PinchDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper
    public final void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        super.onApplyThemeResource(theme, i, z);
    }
}
