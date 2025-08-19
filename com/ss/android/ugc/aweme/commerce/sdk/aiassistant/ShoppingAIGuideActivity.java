package com.ss.android.ugc.aweme.commerce.sdk.aiassistant;

import X.AbstractC20844716ao;
import X.AbstractC673860QOn;
import X.C0QLV;
import X.C1180380giH;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C20844516am;
import X.C20844916aq;
import X.C2324781FsX;
import X.C2324991Fss;
import X.C2325971FuS;
import X.C2326511FvK;
import X.C2326521FvL;
import X.C673850QOm;
import X.InterfaceC1017790cU2;
import X.InterfaceC20739115ys;
import X.InterfaceC2325711Fu2;
import X.InterfaceC2326571FvQ;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ainflate.StrongGcAsyncInflater;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.ShoppingAIGuideActivity;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.SliceHelper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShoppingAIGuideActivity extends AbsActivity implements InterfaceC2326571FvQ, C0QLV {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 131));
    public InterfaceC20739115ys b;
    public final String c;
    public StrongGcAsyncInflater d;
    public Bundle e;
    public final Lazy f;

    @Override // X.InterfaceC2326571FvQ
    public final Keva f() {
        return (Keva) this.a.getValue();
    }

    @Override // X.InterfaceC2326571FvQ
    public final C2326511FvK f0() {
        return C2326521FvL.LIZ((Keva) this.a.getValue());
    }

    @Override // X.InterfaceC2326571FvQ
    public final Bundle getArguments() {
        return getIntent().getExtras();
    }

    @Override // X.C0QLV
    public final InterfaceC1017790cU2 getInflater() {
        StrongGcAsyncInflater strongGcAsyncInflater = this.d;
        if (strongGcAsyncInflater == null) {
            StrongGcAsyncInflater strongGcAsyncInflater2 = new StrongGcAsyncInflater(this);
            this.d = strongGcAsyncInflater2;
            return strongGcAsyncInflater2;
        }
        return strongGcAsyncInflater;
    }

    @Override // X.InterfaceC2326571FvQ
    public final Bundle kc() {
        Bundle bundle = this.e;
        if (bundle != null) {
            return bundle.getBundle("llm_fragment_saved_instance_state_key");
        }
        return null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        InterfaceC20739115ys interfaceC20739115ys = this.b;
        if (interfaceC20739115ys != null && interfaceC20739115ys.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
    }

    @Override // X.InterfaceC2326571FvQ
    public final AbstractC20844716ao V1() {
        AbstractC20844716ao abstractC20844716aoLIZ = C20844516am.LIZ(getIntent().getStringExtra("agent_name"));
        if (abstractC20844716aoLIZ == null) {
            return C20844916aq.LJIIIZ;
        }
        return abstractC20844716aoLIZ;
    }

    @Override // X.InterfaceC2326571FvQ
    public final InterfaceC2325711Fu2 c2() {
        AbstractC20844716ao abstractC20844716aoV1 = V1();
        return abstractC20844716aoV1.LIZIZ(getIntent().getStringExtra("param_extra"), abstractC20844716aoV1.LJ, getIntent().getStringExtra("biz_query_param"), this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        ((C1180380giH) getInflater()).LJFF();
        C2324781FsX.LIZ("ShoppingAIGuideActivity", "onDestroy");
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

    public ShoppingAIGuideActivity() {
        String strLIZ = C2325971FuS.LIZ("ec_perf_duration_shopping_guide_ai_bot");
        this.c = strLIZ;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 393));
        C2325971FuS.LJFF(strLIZ, "initial");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.aia.sho136", "com_ss_android_ugc_aweme_commerce_sdk_aiassistant_ShoppingAIGuideActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.aia.sho136", "com_ss_android_ugc_aweme_commerce_sdk_aiassistant_ShoppingAIGuideActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        Bundle bundle = new Bundle();
        InterfaceC20739115ys interfaceC20739115ys = this.b;
        if (interfaceC20739115ys != null) {
            interfaceC20739115ys.LLILIL(bundle);
        }
        outState.putBundle("llm_fragment_saved_instance_state_key", bundle);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object objCreateFailure;
        String name = ShoppingAIGuideActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        SliceHelper.LIZIZ();
        super.onCreate(bundle);
        this.e = bundle;
        try {
            C2324991Fss.LJFF();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.aia.sho136", "com_ss_android_ugc_aweme_commerce_sdk_aiassistant_ShoppingAIGuideActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        C673850QOm c673850QOmLJ = ((AbstractC673860QOn) getInflater()).LJ();
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d078d, 1);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d078b, 5);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d078c, 5);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d0778, 1);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d0777, 1);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d0772, 10);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d0788, 20);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d078a, 1);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d0771, 3);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d0779, 10);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d077a, 3);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d0773, 5);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d0774, 5);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d0786, 1);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d0776, 5);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d0789, 5);
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d0746, 2);
        c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 1500L);
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        if (zIsLogin) {
            overridePendingTransition(R.anim.__res_0x7f0100ba, R.anim.__res_0x7f0100bb);
        } else {
            overridePendingTransition(0, 0);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d070c);
        if (!zIsLogin) {
            AccountProxyService.showLogin(this, "shopping_guide_ai_bot", "shopping_guide_ai_bot", null, new AccountProxyService.OnLoginCallback() { // from class: X.16ap
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    ShoppingAIGuideActivity.W3(this.a);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle2) {
                    this.a.finish();
                }
            });
        } else {
            W3(this);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|(1:4)|5|(2:29|6)|(4:33|7|(1:9)|10)|15|27|16|31|17|(1:19)|20|25|26|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(17:0|2|(1:4)|5|29|6|(4:33|7|(1:9)|10)|15|27|16|31|17|(1:19)|20|25|26|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00f2, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00f4, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00f5, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.s.a.u.aw.com2.sd.ass1.uti.ImageUtil", "getCOMMERCE_LLM_SHOPPING_TOP_ICON_WEBP", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ed A[Catch: Exception -> 0x00f2, TryCatch #2 {Exception -> 0x00f2, blocks: (B:17:0x00e1, B:19:0x00ed), top: B:31:0x00e1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void W3(com.ss.android.ugc.aweme.commerce.sdk.aiassistant.ShoppingAIGuideActivity r26) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.ShoppingAIGuideActivity.W3(com.ss.android.ugc.aweme.commerce.sdk.aiassistant.ShoppingAIGuideActivity):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShoppingAIGuideActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
