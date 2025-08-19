package com.bytedance.android.shopping.store.arch;

import X.AbstractC603220NeX;
import X.C0NV7;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C599400NWd;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.shopping.store.lifecycle.ECStorePerfMonitor;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.common.profilesdk.ProfileManager;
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
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECStoreActivity extends FragmentActivity {
    public static final /* synthetic */ int c = 0;
    public AbstractC603220NeX a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS845S0100000_14(this, 357));

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        C599400NWd c599400NWd;
        super.onPause();
        ECStorePerfMonitor eCStorePerfMonitor = (ECStorePerfMonitor) this.b.getValue();
        if (eCStorePerfMonitor != null && (c599400NWd = eCStorePerfMonitor.LJIIJ) != null) {
            c599400NWd.LIZIZ();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        C599400NWd c599400NWd;
        ECStorePerfMonitor eCStorePerfMonitor;
        C599400NWd c599400NWd2;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        ECStorePerfMonitor eCStorePerfMonitor2 = (ECStorePerfMonitor) this.b.getValue();
        if (eCStorePerfMonitor2 != null && (c599400NWd = eCStorePerfMonitor2.LJIIJ) != null && c599400NWd.LIZIZ && (eCStorePerfMonitor = (ECStorePerfMonitor) this.b.getValue()) != null && (c599400NWd2 = eCStorePerfMonitor.LJIIJ) != null) {
            c599400NWd2.LIZJ(6, null);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.arc.ECStoreActivity", "com_bytedance_android_shopping_store_arch_ECStoreActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.arc.ECStoreActivity", "com_bytedance_android_shopping_store_arch_ECStoreActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AbstractC603220NeX abstractC603220NeX;
        Class cls;
        Constructor declaredConstructor;
        C599400NWd c599400NWd;
        String name = ECStoreActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onCreate(bundle);
        ECStorePerfMonitor eCStorePerfMonitor = (ECStorePerfMonitor) this.b.getValue();
        if (eCStorePerfMonitor != null && (c599400NWd = eCStorePerfMonitor.LJIIJ) != null) {
            c599400NWd.LIZJ(3, Long.valueOf(jCurrentTimeMillis));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0ed6);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("tabkit_fragment");
        AbstractC603220NeX abstractC603220NeX2 = null;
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
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECStoreActivity.class.getName(), null);
        }
        if (i == 4) {
            AbstractC603220NeX abstractC603220NeX = this.a;
            if (abstractC603220NeX != null) {
                abstractC603220NeX.uV();
                return true;
            }
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }
}
