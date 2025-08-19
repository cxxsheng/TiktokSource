package com.bytedance.android.shopping.store.aggregate;

import X.ActivityC612490NtU;
import X.C0D5C;
import X.C0E4T;
import X.C0NVD;
import X.C0NYP;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.arch.viewmodel.ActivityViewModelLazyKt;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.shopping.store.aggregate.module.StoreAggregatePageGroupModule;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ShopAggregatePageActivity extends ActivityC612490NtU implements QViewModelOwner {
    public static final /* synthetic */ int f = 0;
    public final QUIManager c;
    public final Lazy d;
    public ImmersionBar e;

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f01012b);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        ImmersionBar immersionBar = this.e;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        this.c.unbind(StoreAggregatePageGroupModule.class);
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
        this.e = immersionBarWith;
        if (immersionBarWith != null) {
            immersionBarWith.statusBarDarkFont(true);
            immersionBarWith.init();
        }
    }

    public ShopAggregatePageActivity() {
        super(0);
        this.c = new QUIManager();
        this.d = ActivityViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C0NVD.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((FragmentActivity) this, 347), (Function0<Unit>) 348), new ALambdaS845S0100000_14(this, 349));
    }

    @Override // X.ActivityC612490NtU, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.agg.ShopAggregatePageActivity", "com_bytedance_android_shopping_store_aggregate_ShopAggregatePageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.agg.ShopAggregatePageActivity", "com_bytedance_android_shopping_store_aggregate_ShopAggregatePageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (((C0NVD) this.d.getValue()).a != null) {
            ShopAggregateParam shopAggregateParamYk1 = ((C0NVD) this.d.getValue()).Yk1();
            if (Intrinsics.areEqual(shopAggregateParamYk1.getPageType(), AggregatePageTypes.CLASSIFICATION.getType())) {
                ((BaseViewModel) this.d.getValue()).doEventAction("classification_secondary_page_show", TuplesKt.to("page_name", shopAggregateParamYk1.getTabLabel()), TuplesKt.to("entrance_location", shopAggregateParamYk1.getEntranceLocation()), TuplesKt.to("product_cnt", String.valueOf(shopAggregateParamYk1.getProductCnt())));
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        Serializable serializableExtra;
        ShopAggregateParam shopAggregateParam;
        String name = ShopAggregatePageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.__res_0x7f01012a, R.anim.__res_0x7f010130);
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("store_param");
        } else {
            serializableExtra = null;
        }
        if ((serializableExtra instanceof ShopAggregateParam) && (shopAggregateParam = (ShopAggregateParam) serializableExtra) != null) {
            if (Intrinsics.areEqual(shopAggregateParam.getPageType(), AggregatePageTypes.CLASSIFICATION.getType())) {
                C0E4T.LIZIZ("ec_perf_duration_shop_classification");
                C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_classification", "initial");
            }
            C0NVD.Zk1((C0NVD) this.d.getValue(), shopAggregateParam, C0NYP.LJ(this));
            QUIManager qUIManager = this.c;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), R.layout.__res_0x7f0d0f3d, null, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            qUIManager.init(new StoreAggregatePageGroupModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate), this);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, this.c.rootView());
            this.c.bind(StoreAggregatePageGroupModule.class, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.zm5), new ACListenerS40S0100000_2(this, 916));
            String shopId = ((C0NVD) this.d.getValue()).Yk1().getShopId();
            if (shopId != null && shopId.length() > 0 && ECShopABSettings.LJIIIIZZ() > 0) {
                C0D5C.LIZ();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShopAggregatePageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
