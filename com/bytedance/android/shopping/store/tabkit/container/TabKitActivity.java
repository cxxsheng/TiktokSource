package com.bytedance.android.shopping.store.tabkit.container;

import X.AbstractC603220NeX;
import X.C0NLE;
import X.C0NV7;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1E7K;
import X.C603240NeZ;
import X.C604190Ng6;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.tabkit.TabKitAbilityConfig;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFirstFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFramePref;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.ActivityTransUtils;
import com.bytedance.ies.uikit.base.SSActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TabKitActivity extends FragmentActivity implements C1E7K {
    public static final /* synthetic */ int e = 0;
    public AbstractC603220NeX a;
    public TabKitRouterParams b;
    public final boolean c = true;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 535));

    @Override // X.C1E7K
    public final boolean isBaseOnWidth() {
        return this.c;
    }

    @Override // X.C1E7K
    public final float getSizeInDp() {
        return ((Number) this.d.getValue()).floatValue();
    }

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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Activity
    public final void finish() {
        String pageExitAnim;
        super.finish();
        TabKitRouterParams tabKitRouterParams = this.b;
        if (tabKitRouterParams != null) {
            pageExitAnim = tabKitRouterParams.getPageExitAnim();
        } else {
            pageExitAnim = null;
        }
        if (Intrinsics.areEqual(pageExitAnim, "fade")) {
            if (this instanceof SSActivity) {
                ((SSActivity) this).superOverridePendingTransition(R.anim.__res_0x7f010124, R.anim.__res_0x7f010125);
                return;
            } else {
                overridePendingTransition(R.anim.__res_0x7f010124, R.anim.__res_0x7f010125);
                return;
            }
        }
        ActivityTransUtils.finishActivityAnim(this, 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ECLogService.INSTANCE.tag("TabKitActivity").i("TabKitActivity onDestroy");
        super.onDestroy();
        try {
            ShoppingAsyncInflater.Companion.destroy(this);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.con.tab18", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.con.tab18", "com_bytedance_android_shopping_store_tabkit_container_TabKitActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.tab1.con.tab18", "com_bytedance_android_shopping_store_tabkit_container_TabKitActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Boolean boolValueOf;
        Resources resources;
        Configuration configuration;
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        super.attachBaseContext(context);
        if (context != null) {
            Intent intent = getIntent();
            if (intent != null && (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "biz_arguments")) != null) {
                boolValueOf = Boolean.valueOf(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getBoolean("is_store"));
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && ECShopABSettings.LJ() == 1 && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
                configuration.fontScale = C0NV7.LIZ;
                applyOverrideConfiguration(configuration);
            }
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object obj;
        TabKitRouterParams tabKitRouterParams;
        TabkitFirstFramePref tabkitFirstFramePrefLIZ;
        String pageEnterAnim;
        AbstractC603220NeX abstractC603220NeX;
        Class cls;
        Constructor declaredConstructor;
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        String string;
        TabKitRouterParams tabKitRouterParams2;
        IECAnnieXHostService eCAnnieXHostService;
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra2;
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra3;
        String name = TabKitActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        ECLogService.INSTANCE.tag("TabKitActivity").i("TabKitActivity create");
        if (C0NLE.LIZ() > 1) {
            C604190Ng6.LIZ(this);
        }
        Intent intent = getIntent();
        AbstractC603220NeX abstractC603220NeX2 = null;
        if (intent != null && (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra3 = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "biz_arguments")) != null) {
            obj = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra3.get("tabkit_router_params");
        } else {
            obj = null;
        }
        if (obj instanceof TabKitRouterParams) {
            tabKitRouterParams = (TabKitRouterParams) obj;
        } else {
            tabKitRouterParams = null;
        }
        this.b = tabKitRouterParams;
        Intent intent2 = getIntent();
        if (intent2 != null && (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra2 = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent2, "biz_arguments")) != null) {
            tabkitFirstFramePrefLIZ = C603240NeZ.LIZ(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra2.getLong("tabkit_monitor"));
        } else {
            tabkitFirstFramePrefLIZ = null;
        }
        if (tabkitFirstFramePrefLIZ != null) {
            TabkitFramePref.recordTime$default(tabkitFirstFramePrefLIZ, "t_on_create_activity", null, 2, null);
        }
        Intent intent3 = getIntent();
        if (intent3 != null && (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent3, "biz_arguments")) != null && (string = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("pre_create_anniex_uid")) != null && (tabKitRouterParams2 = this.b) != null) {
            TabKitAbilityConfig tabKitAbilityConfig = new TabKitAbilityConfig(tabKitRouterParams2);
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
        super.onCreate(bundle);
        if (C0NLE.LIZ() <= 1) {
            C604190Ng6.LIZ(this);
        }
        TabKitRouterParams tabKitRouterParams3 = this.b;
        if (tabKitRouterParams3 != null) {
            pageEnterAnim = tabKitRouterParams3.getPageEnterAnim();
        } else {
            pageEnterAnim = null;
        }
        if (Intrinsics.areEqual(pageEnterAnim, "fade")) {
            if (this instanceof SSActivity) {
                ((SSActivity) this).superOverridePendingTransition(R.anim.__res_0x7f010124, R.anim.__res_0x7f010125);
            } else {
                overridePendingTransition(R.anim.__res_0x7f010124, R.anim.__res_0x7f010125);
            }
        } else {
            ActivityTransUtils.startActivityAnim(this, 0);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0ed6);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("tabkit_fragment");
        if (fragmentFindFragmentByTag instanceof AbstractC603220NeX) {
            abstractC603220NeX = (AbstractC603220NeX) fragmentFindFragmentByTag;
        } else {
            abstractC603220NeX = null;
        }
        this.a = abstractC603220NeX;
        if (abstractC603220NeX == null) {
            Serializable serializableExtra = getIntent().getSerializableExtra("tabkit_fragment_clazz");
            if ((serializableExtra instanceof Class) && (cls = (Class) serializableExtra) != null && (declaredConstructor = cls.getDeclaredConstructor(new Class[0])) != null) {
                abstractC603220NeX2 = (AbstractC603220NeX) declaredConstructor.newInstance(new Object[0]);
            }
            this.a = abstractC603220NeX2;
            if (abstractC603220NeX2 != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putAll(GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "biz_arguments"));
                abstractC603220NeX2.setArguments(bundle2);
            }
            AbstractC603220NeX abstractC603220NeX3 = this.a;
            if (abstractC603220NeX3 != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.add(R.id.zwa, abstractC603220NeX3, "tabkit_fragment");
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        }
        AbstractC603220NeX abstractC603220NeX4 = this.a;
        if (abstractC603220NeX4 != null) {
            abstractC603220NeX4.d = getWindow();
        }
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        ECUIExtensionsKt.makeStatusBarTransparent(window);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        AbstractC603220NeX abstractC603220NeX;
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TabKitActivity.class.getName(), null);
        }
        if (i == 4) {
            if (!((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getHandleBackToOtherAppIfNeed(this) && (abstractC603220NeX = this.a) != null) {
                abstractC603220NeX.uV();
                return true;
            }
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }
}
