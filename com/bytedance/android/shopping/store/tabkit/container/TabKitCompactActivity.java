package com.bytedance.android.shopping.store.tabkit.container;

import X.C1261510ip8;
import X.C1261570ipE;
import Y.AConsumerS101S0100000_14;
import Y.AFunctionS447S0100000_14;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.datasource.ECStoreDataSource;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.ActivityTransUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TabKitCompactActivity extends FragmentActivity {
    public static final /* synthetic */ int b = 0;
    public ECStoreTabKitFragmentBase a;

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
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

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.con.TabKitCompactActivity", "com_bytedance_android_shopping_store_tabkit_container_TabKitCompactActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.tab1.con.TabKitCompactActivity", "com_bytedance_android_shopping_store_tabkit_container_TabKitCompactActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ECStoreParam eCStoreParam;
        Uri uri;
        String name = TabKitCompactActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        ActivityTransUtils.startActivityAnim(this, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0ed6);
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "biz_arguments");
        Object obj = null;
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null) {
            obj = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.get("store_param");
        }
        if ((obj instanceof ECStoreParam) && (eCStoreParam = (ECStoreParam) obj) != null && (uri = Uri.parse(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("schema"))) != null) {
            Observable<R> map = new ECStoreDataSource().LJI(eCStoreParam).map(new AFunctionS447S0100000_14(AFLambdaS368S0000000_14.get$arr$(178), 10));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            SchedulerUtilKt.io2main(map).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14(eCStoreParam, uri, this, 42), 76), new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14(this, eCStoreParam, uri, 43), 76));
            Window window = getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            ECUIExtensionsKt.makeStatusBarTransparent(window);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ECStoreTabKitFragmentBase eCStoreTabKitFragmentBase;
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TabKitCompactActivity.class.getName(), null);
        }
        if (i == 4 && this.a != null) {
            if (!((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getHandleBackToOtherAppIfNeed(this) && (eCStoreTabKitFragmentBase = this.a) != null) {
                eCStoreTabKitFragmentBase.uV();
                return true;
            }
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }
}
