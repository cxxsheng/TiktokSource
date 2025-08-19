package com.bytedance.android.shopping.store.tabkit.container;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C599950NYg;
import X.C603240NeZ;
import X.C604190Ng6;
import X.C604520Ngd;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.store.tabkit.TabKitAbilityConfig;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFirstFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFramePref;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class BottomSheetTransparentActivity extends FragmentActivity {
    public static final /* synthetic */ int c = 0;
    public final C604520Ngd a = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0Ngd
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentDestroyed(fm, f);
            List<Fragment> fragments = fm.getFragments();
            if (fragments == null || fragments.isEmpty()) {
                this.a.finish();
            }
        }
    };
    public TabKitBottomSheetFragment b;

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.con.BottomSheetTransparentActivity", "com_bytedance_android_shopping_store_tabkit_container_BottomSheetTransparentActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.tab1.con.BottomSheetTransparentActivity", "com_bytedance_android_shopping_store_tabkit_container_BottomSheetTransparentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        TabkitFirstFramePref tabkitFirstFramePrefLIZ;
        TabKitBottomSheetFragment tabKitBottomSheetFragment;
        Class cls;
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        String string;
        Object obj;
        TabKitRouterParams tabKitRouterParams;
        IECAnnieXHostService eCAnnieXHostService;
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra2;
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra3;
        String name = BottomSheetTransparentActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        C604190Ng6.LIZ(this);
        Intent intent = getIntent();
        if (intent != null && (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra3 = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "biz_arguments")) != null) {
            tabkitFirstFramePrefLIZ = C603240NeZ.LIZ(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra3.getLong("tabkit_monitor"));
        } else {
            tabkitFirstFramePrefLIZ = null;
        }
        if (tabkitFirstFramePrefLIZ != null) {
            TabkitFramePref.recordTime$default(tabkitFirstFramePrefLIZ, "t_on_create_activity", null, 2, null);
        }
        Intent intent2 = getIntent();
        if (intent2 != null && (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent2, "biz_arguments")) != null && (string = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("pre_create_anniex_uid")) != null) {
            Intent intent3 = getIntent();
            if (intent3 != null && (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra2 = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent3, "biz_arguments")) != null) {
                obj = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra2.get("tabkit_router_params");
            } else {
                obj = null;
            }
            if ((obj instanceof TabKitRouterParams) && (tabKitRouterParams = (TabKitRouterParams) obj) != null) {
                TabKitAbilityConfig tabKitAbilityConfig = new TabKitAbilityConfig(tabKitRouterParams);
                if (tabKitAbilityConfig.LIZIZ("enable_anniex_async_create") && !tabKitAbilityConfig.LIZIZ("disable_anniex_container")) {
                    if (tabkitFirstFramePrefLIZ != null) {
                        TabkitFramePref.recordTime$default(tabkitFirstFramePrefLIZ, "t_start_pre_create_annie", null, 2, null);
                    }
                    IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                    if (iECHostService != null && (eCAnnieXHostService = iECHostService.getECAnnieXHostService()) != null) {
                        eCAnnieXHostService.createAnnieXWebComponentAsync(this, string);
                    }
                }
            }
        }
        super.onCreate(bundle);
        ECUIExtensionsKt.makeStatusBarTransparent(this);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("tabkit_bottom_sheet_fragment");
        if (fragmentFindFragmentByTag instanceof TabKitBottomSheetFragment) {
            tabKitBottomSheetFragment = (TabKitBottomSheetFragment) fragmentFindFragmentByTag;
        } else {
            tabKitBottomSheetFragment = null;
        }
        this.b = tabKitBottomSheetFragment;
        if (tabKitBottomSheetFragment == null) {
            Serializable serializableExtra = getIntent().getSerializableExtra("tabkit_fragment_clazz");
            if ((serializableExtra instanceof Class) && (cls = (Class) serializableExtra) != null) {
                C599950NYg c599950NYg = TabKitBottomSheetFragment.Companion;
                Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra4 = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "biz_arguments");
                c599950NYg.getClass();
                this.b = C599950NYg.LIZ(cls, bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra4);
            }
            TabKitBottomSheetFragment tabKitBottomSheetFragment2 = this.b;
            if (tabKitBottomSheetFragment2 != null) {
                tabKitBottomSheetFragment2.show(getSupportFragmentManager(), "tabkit_bottom_sheet_fragment");
            }
        }
        getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.a, false);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), BottomSheetTransparentActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
