package com.bytedance.android.window.shop.innerflow;

import X.ActivityC612480NtT;
import X.C0NZP;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C613140NuX;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.bytedance.android.window.shop.innerflow.module.ECWindowInnerFlowRootModule;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowActivity extends ActivityC612480NtT implements QViewModelOwner {
    public static final /* synthetic */ int f = 0;
    public ImmersionBar c;
    public final Lazy d;
    public final ViewModelLazy e;

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(ECWindowInnerFlowActivity.class, "a1.b76473", true);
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
        if (this.c == null) {
            this.c = ImmersionBar.with(this);
        }
        ImmersionBar immersionBar = this.c;
        if (immersionBar != null) {
            immersionBar.statusBarDarkFont(true);
            immersionBar.init();
        }
    }

    public ECWindowInnerFlowActivity() {
        super(0);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(486));
        this.e = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ECWindowInnerFlowViewModel.class), new ALambdaS845S0100000_14((FragmentActivity) this, 757), new ALambdaS845S0100000_14(this, 758));
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        ((QUIManager) this.d.getValue()).unbind(ECWindowInnerFlowRootModule.class);
        ECWindowInnerFlowViewModel eCWindowInnerFlowViewModel = (ECWindowInnerFlowViewModel) this.e.getValue();
        eCWindowInnerFlowViewModel.getClass();
        eCWindowInnerFlowViewModel.e.LIZ();
        C613140NuX c613140NuX = eCWindowInnerFlowViewModel.b;
        c613140NuX.getClass();
        c613140NuX.LIZ.removeObservers(this);
        c613140NuX.LIZIZ.removeObservers(this);
        ImmersionBar immersionBar = this.c;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        super.onDestroy();
    }

    @Override // X.ActivityC612480NtT, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.wi.sho1.inn5.ECWindowInnerFlowActivity", "com_bytedance_android_window_shop_innerflow_ECWindowInnerFlowActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.wi.sho1.inn5.ECWindowInnerFlowActivity", "com_bytedance_android_window_shop_innerflow_ECWindowInnerFlowActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Map map;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        Serializable serializable = outState.getSerializable("ec_shop_inner_flow_key_schema_params");
        Serializable serializableExtra = null;
        if ((serializable instanceof Map) && serializable != null) {
            return;
        }
        Intent intent = getIntent();
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("ec_shop_inner_flow_key_schema_params");
        }
        if ((serializableExtra instanceof Map) && (map = (Map) serializableExtra) != null) {
            outState.putSerializable("ec_shop_inner_flow_key_schema_params", (Serializable) map);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Serializable serializableExtra;
        Map map;
        String str;
        int iIntValue;
        Integer intOrNull;
        String name = ECWindowInnerFlowActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (bundle == null || (serializableExtra = bundle.getSerializable("ec_shop_inner_flow_key_schema_params")) == null) {
            Intent intent = getIntent();
            if (intent != null) {
                serializableExtra = intent.getSerializableExtra("ec_shop_inner_flow_key_schema_params");
            } else {
                serializableExtra = null;
            }
        }
        if (serializableExtra instanceof Map) {
            map = (Map) serializableExtra;
        } else {
            map = null;
        }
        if (map != null) {
            ECWindowInnerFlowViewModel eCWindowInnerFlowViewModel = (ECWindowInnerFlowViewModel) this.e.getValue();
            String str2 = (String) map.get("sec_uid");
            if (str2 == null) {
                str2 = "";
            }
            String str3 = (String) map.get("inner_flow_type");
            if (str3 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 1;
            }
            C0NZP c0nzp = new C0NZP(iIntValue, str2, map);
            eCWindowInnerFlowViewModel.getClass();
            eCWindowInnerFlowViewModel.a = c0nzp;
        } else {
            map = null;
        }
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        if (map != null) {
            str = (String) map.get("source_btm_token");
        } else {
            str = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b76473", str);
        ((QUIManager) this.d.getValue()).init(new ECWindowInnerFlowRootModule(IAsyncInflater.DefaultImpls.getView$default(W3(), R.layout.__res_0x7f0d0c53, null, false, 6, null)), this);
        ((QUIManager) this.d.getValue()).bind(ECWindowInnerFlowRootModule.class, null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, ((QUIManager) this.d.getValue()).rootView());
        if (((ECWindowInnerFlowViewModel) this.e.getValue()).a.LIZJ == 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        }
        InflateTransaction inflateTransactionAsyncInflate = W3().asyncInflate();
        Iterator<T> it = ((ECWindowInnerFlowViewModel) this.e.getValue()).g.iterator();
        while (it.hasNext()) {
            Triple triple = (Triple) it.next();
            inflateTransactionAsyncInflate.addTarget(((Number) triple.getFirst()).intValue(), ((Number) triple.getSecond()).intValue(), (String) triple.getThird());
        }
        inflateTransactionAsyncInflate.commit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECWindowInnerFlowActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
