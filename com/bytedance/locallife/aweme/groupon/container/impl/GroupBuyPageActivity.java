package com.bytedance.locallife.aweme.groupon.container.impl;

import X.C1000010c1M;
import X.C1003890c7c;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1690660tzJ;
import X.C1B2O;
import X.C972410bIq;
import X.C972460bIv;
import X.C972560bJ5;
import X.C972830bJW;
import X.C973600bKl;
import X.C975710bOA;
import X.C988360biZ;
import X.C989160bjr;
import X.C994430bsM;
import X.InterfaceC1003830c7W;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.GrouponBsrSessionManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.refresh.FeedEventAutoRefreshHelper;
import com.bytedance.locallife.aweme.groupon.container.impl.model.LaunchParams;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2PrefetchType;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponRefreshRefactorExp;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerOptExperiment;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GroupBuyPageActivity extends AmeSSActivity implements InterfaceC1003830c7W {
    public C1B2O a;
    public boolean b;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        C1B2O c1b2o = this.a;
        C1B2O c1b2o2 = null;
        if (c1b2o == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerFragment");
            c1b2o = null;
        }
        c1b2o.setUserVisibleHint(false);
        C1B2O c1b2o3 = this.a;
        if (c1b2o3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerFragment");
            c1b2o3 = null;
        }
        c1b2o3.handlePageStop(false);
        C1B2O c1b2o4 = this.a;
        if (c1b2o4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerFragment");
        } else {
            c1b2o2 = c1b2o4;
        }
        C1690660tzJ c1690660tzJ = new C1690660tzJ(0, 3, 0);
        boolean zPush = SceneContextTracker.push(c1b2o2, "handlePauseP", "fragment");
        c1b2o2.handlePauseP(c1690660tzJ);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        Log.INSTANCE.d("NearbyPageStateManager", "clearPageState");
        C1000010c1M.LIZ = null;
        C972830bJW<FeedEventAutoRefreshHelper> c972830bJW = FeedEventAutoRefreshHelper.LJFF;
        NearbyPageType pageType = NearbyPageType.PAGE_GROUP_BUY;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C972830bJW<FeedEventAutoRefreshHelper> c972830bJW2 = FeedEventAutoRefreshHelper.LJFF;
        synchronized (c972830bJW2) {
            c972830bJW2.LIZIZ.remove(pageType);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.con.im.GroupBuyPageActivity", "com_bytedance_locallife_aweme_groupon_container_impl_GroupBuyPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.con.im.GroupBuyPageActivity", "com_bytedance_locallife_aweme_groupon_container_impl_GroupBuyPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (!this.b) {
            C1B2O c1b2o = this.a;
            C1B2O c1b2o2 = null;
            if (c1b2o == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerFragment");
                c1b2o = null;
            }
            c1b2o.setUserVisibleHint(true);
            C1B2O c1b2o3 = this.a;
            if (c1b2o3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerFragment");
                c1b2o3 = null;
            }
            c1b2o3.handlePageResume(false);
            C1B2O c1b2o4 = this.a;
            if (c1b2o4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerFragment");
            } else {
                c1b2o2 = c1b2o4;
            }
            C1690660tzJ c1690660tzJ = new C1690660tzJ(0, 3, 0);
            boolean zPush = SceneContextTracker.push(c1b2o2, "handleResumeP", "fragment");
            c1b2o2.handleResumeP(c1690660tzJ);
            SceneContextTracker.pop(zPush);
            this.b = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        C1B2O c1b2oLIZ;
        NearbyContainerFragment nearbyContainerFragment;
        NearbyC2BaseFragment nearbyC2BaseFragment;
        String string;
        Bundle extras;
        Bundle extras2;
        String string2;
        String string3;
        Bundle extras3;
        Bundle extras4;
        String name = GroupBuyPageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        String string4 = null;
        super.onCreate(null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0102);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.transparentStatusBar();
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
        if (GrouponRefreshRefactorExp.LIZJ().LJFF()) {
            C973600bKl c973600bKl = new C973600bKl(RefreshScene.NOW, RefreshType.INIT, null, null, null, null, false, NearbyC2PrefetchType.PREFETCH, 0, 316);
            C972560bJ5.LIZ("prefetch GroupBuyPageActivity onCreate", null);
            NearbyPageType pageType = NearbyPageType.PAGE_GROUP_BUY;
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            C972560bJ5.LIZ("doPrefetchGroupon", null);
            C988360biZ.LIZJ.put(pageType.name(), Boolean.TRUE);
            new GrouponRefreshEngine(pageType).LIZLLL(new C972410bIq(c973600bKl, null, null, this), new C972460bIv(), AFLambdaS381S0000000_23.get$arr$(72));
        }
        if (GrouponRefreshRefactorExp.LIZ()) {
            C1003890c7c.LIZIZ(this, NearbyPageType.PAGE_GROUP_BUY);
        }
        if (GrouponContainerOptExperiment.LIZ()) {
            c1b2oLIZ = C989160bjr.LIZ(new LaunchParams(NearbyPageType.PAGE_GROUP_BUY));
        } else {
            c1b2oLIZ = C994430bsM.LIZ(new LaunchParams(NearbyPageType.PAGE_GROUP_BUY));
        }
        this.a = c1b2oLIZ;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        C1B2O c1b2o = this.a;
        if (c1b2o == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerFragment");
            c1b2o = null;
        }
        fragmentTransactionBeginTransaction.add(R.id.it7, c1b2o, "container_fragment_tag");
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        C1B2O c1b2o2 = this.a;
        if (c1b2o2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerFragment");
            c1b2o2 = null;
        }
        if (c1b2o2 instanceof NearbyContainerFragment) {
            nearbyContainerFragment = (NearbyContainerFragment) c1b2o2;
        } else {
            nearbyContainerFragment = null;
        }
        if (nearbyContainerFragment != null) {
            Intent intent = getIntent();
            if (intent != null && (extras4 = intent.getExtras()) != null) {
                string2 = extras4.getString("enter_from");
            } else {
                string2 = null;
            }
            Intent intent2 = getIntent();
            if (intent2 != null && (extras3 = intent2.getExtras()) != null) {
                string3 = extras3.getString("enter_method");
            } else {
                string3 = null;
            }
            nearbyContainerFragment.s(string2, string3);
        }
        C1B2O c1b2o3 = this.a;
        if (c1b2o3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerFragment");
            c1b2o3 = null;
        }
        if ((c1b2o3 instanceof NearbyC2FragmentV2) && (nearbyC2BaseFragment = (NearbyC2BaseFragment) c1b2o3) != null) {
            Intent intent3 = getIntent();
            if (intent3 != null && (extras2 = intent3.getExtras()) != null) {
                string = extras2.getString("enter_from");
            } else {
                string = null;
            }
            Intent intent4 = getIntent();
            if (intent4 != null && (extras = intent4.getExtras()) != null) {
                string4 = extras.getString("enter_method");
            }
            nearbyC2BaseFragment.s(string, string4);
        }
        C972830bJW<GrouponBsrSessionManager> c972830bJW = GrouponBsrSessionManager.LIZIZ;
        GrouponBsrSessionManager grouponBsrSessionManagerLIZ = C975710bOA.LIZ(NearbyPageType.PAGE_GROUP_BUY);
        if (grouponBsrSessionManagerLIZ != null) {
            grouponBsrSessionManagerLIZ.LIZ(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupBuyPageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
