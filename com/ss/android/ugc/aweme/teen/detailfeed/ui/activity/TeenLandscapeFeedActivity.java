package com.ss.android.ugc.aweme.teen.detailfeed.ui.activity;

import X.AbstractC1304120jvr;
import X.C09EX;
import X.C1218400hhb;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1295300jhd;
import X.C1300440jpv;
import X.C1305840jyd;
import X.C1305880jyh;
import X.C1308400k2l;
import X.C1312150k8o;
import X.InterfaceC1304000jvf;
import X.InterfaceC1306000jyt;
import X.InterfaceC1308480k2t;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.BarHide;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.mob.TeenVideoMobPresenter;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenLandscapeFeedFragment;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenLandscapeFeedActivity extends TeenBaseComponentActivity {
    public TeenLandscapeFeedFragment c;
    public boolean d;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 772));
    public String e = "click";

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity
    public final SparseArray<InterfaceC1304000jvf> Y3() {
        SparseArray<InterfaceC1304000jvf> sparseArray = new SparseArray<>();
        ModelExtKt.LIZ(sparseArray, new C1218400hhb());
        return sparseArray;
    }

    public final C1300440jpv a4() {
        return (C1300440jpv) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C1312150k8o c1312150k8o = a4().b;
        if (c1312150k8o != null) {
            c1312150k8o.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.ActivityC1298470jmk
    public final void X3() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 6);
        if (!C1295300jhd.LIZ()) {
            if (getWindowManager().getDefaultDisplay().getRotation() == 3) {
                overridePendingTransition(R.anim.__res_0x7f0102fc, R.anim.__res_0x7f0102fe);
            } else {
                overridePendingTransition(R.anim.__res_0x7f0102fb, R.anim.__res_0x7f0102fd);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.hideBar(BarHide.FLAG_HIDE_BAR);
        immersionBarWith.init();
        C1312150k8o c1312150k8o = a4().b;
        if (c1312150k8o != null) {
            C1312150k8o.LIZIZ(c1312150k8o);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.det2.ui.act.TeenLandscapeFeedActivity", "com_ss_android_ugc_aweme_teen_detailfeed_ui_activity_TeenLandscapeFeedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.det2.ui.act.TeenLandscapeFeedActivity", "com_ss_android_ugc_aweme_teen_detailfeed_ui_activity_TeenLandscapeFeedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C1305880jyh c1305880jyh;
        TeenVideoMobPresenter teenVideoMobPresenter;
        Long lValueOf;
        Aweme aweme;
        InterfaceC1308480k2t interfaceC1308480k2t;
        TeenLandscapeFeedFragment teenLandscapeFeedFragment = this.c;
        AbstractC1304120jvr abstractC1304120jvrLLIIJI = null;
        lValueOf = null;
        Long lValueOf2 = null;
        abstractC1304120jvrLLIIJI = null;
        if (teenLandscapeFeedFragment != null) {
            c1305880jyh = teenLandscapeFeedFragment.r;
        } else {
            c1305880jyh = null;
        }
        if ((c1305880jyh instanceof C1305880jyh) && c1305880jyh != null) {
            String enterMethod = this.e;
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            AbstractC1304120jvr abstractC1304120jvrLLIIJI2 = c1305880jyh.LLIIJI();
            if (abstractC1304120jvrLLIIJI2 != null) {
                lValueOf = Long.valueOf(abstractC1304120jvrLLIIJI2.LIZIZ());
            } else {
                lValueOf = null;
            }
            InterfaceC1306000jyt interfaceC1306000jytLLIIIL = c1305880jyh.LLIIIL();
            if (interfaceC1306000jytLLIIIL != null) {
                aweme = interfaceC1306000jytLLIIIL.getAweme();
            } else {
                aweme = null;
            }
            MobParams mobParams = c1305880jyh.a;
            String str = mobParams.getExtraMob().get("is_in_album");
            C1305840jyd c1305840jydLLIILZL = c1305880jyh.LLIILZL();
            if (c1305840jydLLIILZL != null && (interfaceC1308480k2t = c1305840jydLLIILZL.a) != null) {
                lValueOf2 = Long.valueOf(interfaceC1308480k2t.getCurPosition());
            }
            C09EX.LIZ("teen_landscape_quit", aweme, mobParams, str, enterMethod, lValueOf, lValueOf2);
            abstractC1304120jvrLLIIJI = c1305880jyh.LLIIJI();
        }
        if ((abstractC1304120jvrLLIIJI instanceof TeenVideoMobPresenter) && (teenVideoMobPresenter = (TeenVideoMobPresenter) abstractC1304120jvrLLIIJI) != null) {
            teenVideoMobPresenter.LJIIJ.clear();
            Aweme aweme2 = teenVideoMobPresenter.LJII;
            if (aweme2 != null) {
                teenVideoMobPresenter.LIZLLL(aweme2);
            }
        }
        if (!this.d) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        super.onBackPressed();
        overridePendingTransition(0, 0);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.det2.ui.act.TeenLandscapeFeedActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_ui_activity_TeenLandscapeFeedActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        Z3(newConfig.orientation);
    }

    public final void Z3(int i) {
        TeenLandscapeFeedFragment teenLandscapeFeedFragment;
        C1308400k2l.LIZ(this);
        Integer value = a4().a.getValue();
        if (value == null || value.intValue() != i) {
            a4().a.setValue(Integer.valueOf(i));
        }
        if (this.c == null) {
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("tag_landscape_feed_fragment");
            if (!(fragmentFindFragmentByTag instanceof TeenLandscapeFeedFragment) || (teenLandscapeFeedFragment = (TeenLandscapeFeedFragment) fragmentFindFragmentByTag) == null) {
                teenLandscapeFeedFragment = new TeenLandscapeFeedFragment();
            }
            this.c = teenLandscapeFeedFragment;
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.n7h, teenLandscapeFeedFragment, "tag_landscape_feed_fragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        MobParams mobParams;
        int i;
        String name = TeenLandscapeFeedActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d361a);
        C1300440jpv c1300440jpvA4 = a4();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        c1300440jpvA4.getClass();
        Serializable serializableExtra = intent.getSerializableExtra("extra_mob");
        if (serializableExtra instanceof MobParams) {
            mobParams = (MobParams) serializableExtra;
        } else {
            mobParams = null;
        }
        c1300440jpvA4.c = mobParams;
        MutableLiveData<Integer> mutableLiveData = c1300440jpvA4.a;
        if (intent.getBooleanExtra("bundle_orientation_landscape", false)) {
            i = 2;
        } else {
            i = 1;
        }
        mutableLiveData.setValue(i);
        this.d = getIntent().getBooleanExtra("bundle_orientation_landscape", false);
        Z3(2);
        if (!C1295300jhd.LIZ()) {
            C1300440jpv c1300440jpvA42 = a4();
            C1312150k8o c1312150k8o = new C1312150k8o(this);
            c1312150k8o.LJI = new ALambdaS859S0100000_28(this, 773);
            c1312150k8o.LJIIIIZZ = new ALambdaS553S0200000_28(c1312150k8o, this, 80);
            c1312150k8o.LJFF = 500L;
            c1300440jpvA42.b = c1312150k8o;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenLandscapeFeedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
