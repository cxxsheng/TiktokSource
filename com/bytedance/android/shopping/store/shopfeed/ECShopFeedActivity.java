package com.bytedance.android.shopping.store.shopfeed;

import X.ActivityC612490NtU;
import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.shopfeed.ECShopFlowRootModule;
import com.bytedance.android.shopping.store.shopfeed.ECShopMomentFlowRootModule;
import com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopFeedActivity extends ActivityC612490NtU {
    public static final /* synthetic */ int d = 0;
    public ImmersionBar c;

    public ECShopFeedActivity() {
        super(0);
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f01012b);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar immersionBar = this.c;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        this.c = immersionBarWith;
        if (immersionBarWith != null) {
            immersionBarWith.statusBarDarkFont(true);
            immersionBarWith.init();
        }
    }

    @Override // X.ActivityC612490NtU, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.shopfeed.ECShopFeedActivity", "com_bytedance_android_shopping_store_shopfeed_ECShopFeedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.shopfeed.ECShopFeedActivity", "com_bytedance_android_shopping_store_shopfeed_ECShopFeedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int type;
        AbsShopFeedFragment absShopFeedFragment;
        ShopFeedParam shopFeedParam;
        Integer tabType;
        String name = ECShopFeedActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.__res_0x7f01012a, R.anim.__res_0x7f010130);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0e44);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("shop_feed_param", intent.getSerializableExtra("shop_feed_param"));
        bundle2.putLong("router_start_time", intent.getLongExtra("router_start_time", 0L));
        Serializable serializableExtra = intent.getSerializableExtra("shop_feed_param");
        if ((serializableExtra instanceof ShopFeedParam) && (shopFeedParam = (ShopFeedParam) serializableExtra) != null && (tabType = shopFeedParam.getTabType()) != null) {
            type = tabType.intValue();
        } else {
            type = TabEnum.SHOP_FLOW_PAGE.getType();
        }
        if (type == TabEnum.SHOP_FLOW_PAGE.getType()) {
            absShopFeedFragment = new AbsShopFeedFragment() { // from class: X.0Ndt
                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/bytedance/android/shopping/store/shopfeed/fragment/ECShopFlowFragment";
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "ECShopFlowFragment";
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment
                public final String vV() {
                    return "a1.b98025";
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment
                public final Class<ECShopFlowRootModule> wV() {
                    return ECShopFlowRootModule.class;
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment
                public final int uV() {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DFE1EE");
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment
                public final QUIModule xV(View rootView) {
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    return new ECShopFlowRootModule(this, rootView);
                }
            };
            absShopFeedFragment.setArguments(bundle2);
        } else if (type == TabEnum.SHOP_MOMENT_FLOW_PAGE.getType()) {
            absShopFeedFragment = new AbsShopFeedFragment() { // from class: X.0Ndv
                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/bytedance/android/shopping/store/shopfeed/fragment/ECShopMomentFlowFragment";
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "ECShopMomentFlowFragment";
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment
                public final int uV() {
                    return ViewCompat.MEASURED_STATE_MASK;
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment
                public final String vV() {
                    return "a1.b687415";
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment
                public final Class<ECShopMomentFlowRootModule> wV() {
                    return ECShopMomentFlowRootModule.class;
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment
                public final QUIModule xV(View rootView) {
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    return new ECShopMomentFlowRootModule(this, rootView);
                }
            };
            absShopFeedFragment.setArguments(bundle2);
        } else {
            absShopFeedFragment = new AbsShopFeedFragment() { // from class: X.0Ndt
                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/bytedance/android/shopping/store/shopfeed/fragment/ECShopFlowFragment";
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "ECShopFlowFragment";
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment
                public final String vV() {
                    return "a1.b98025";
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment
                public final Class<ECShopFlowRootModule> wV() {
                    return ECShopFlowRootModule.class;
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment
                public final int uV() {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DFE1EE");
                }

                @Override // com.bytedance.android.shopping.store.shopfeed.fragment.AbsShopFeedFragment
                public final QUIModule xV(View rootView) {
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    return new ECShopFlowRootModule(this, rootView);
                }
            };
            absShopFeedFragment.setArguments(bundle2);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(R.id.g3o, absShopFeedFragment);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        ECUIExtensionsKt.makeStatusBarTransparent(window);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) | 2 | 512);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECShopFeedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
