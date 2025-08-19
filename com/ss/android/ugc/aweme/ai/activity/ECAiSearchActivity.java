package com.ss.android.ugc.aweme.ai.activity;

import O.O;
import X.AbstractC621880OKp;
import X.C02V1;
import X.C06UG;
import X.C0WHO;
import X.C1178630gfS;
import X.C1180900gj7;
import X.C1180910gj8;
import X.C1193210h2y;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1E8I;
import X.InterfaceC1180920gj9;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ai.ab.ECAiSearchEnableRecreatePage;
import com.ss.android.ugc.aweme.ai.ab.ECAiSearchRecycleOptEnable;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.ai.recreate.AiRecreateDataCache;
import com.ss.android.ugc.aweme.ai.recreate.AiSearchRecreateParam;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ECAiSearchActivity extends AmeSSActivity implements C06UG, C1E8I {
    public ECAiSearchResultFragment a;
    public ECSearchParam b;
    public AiSearchRecreateParam c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy((ECAiSearchActivity$sActivities$2) new Function0<Map<Object, ? extends Object>>() { // from class: com.ss.android.ugc.aweme.ai.activity.ECAiSearchActivity$sActivities$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<Object, ? extends Object> invoke() {
            return C02V1.LIZ();
        }
    });
    public final Lazy e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS884S0100000_53(this, 39));

    @Override // X.C1E8I
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        ECSearchParam eCSearchParam = this.b;
        if (eCSearchParam != null && eCSearchParam.getTransitionAnimationType() == 1) {
            C0WHO.LIZ(this, 3);
        } else {
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ai.act.ECAiSearchActivity", "com_ss_android_ugc_aweme_ai_activity_ECAiSearchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ai.act.ECAiSearchActivity", "com_ss_android_ugc_aweme_ai_activity_ECAiSearchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context newBase) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ((InterfaceC1180920gj9) this.e.getValue()).LIZJ(newBase);
        super.attachBaseContext(((InterfaceC1180920gj9) this.e.getValue()).LIZIZ(newBase));
        ((InterfaceC1180920gj9) this.e.getValue()).LIZ(newBase);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.C06UG
    public final void back(boolean z) {
        String enterFrom;
        String enterMethod;
        String str;
        AbstractC621880OKp<C1180910gj8> abstractC621880OKp = new AbstractC621880OKp<C1180910gj8>() { // from class: X.0gj8
        };
        ECSearchParam eCSearchParam = this.b;
        String originAiProductInfo = null;
        if (eCSearchParam != null) {
            enterFrom = eCSearchParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        abstractC621880OKp.LIZJ("enter_from", enterFrom);
        ECSearchParam eCSearchParam2 = this.b;
        if (eCSearchParam2 != null) {
            enterMethod = eCSearchParam2.getEnterMethod();
        } else {
            enterMethod = null;
        }
        abstractC621880OKp.LIZJ("enter_method", enterMethod);
        ECSearchParam eCSearchParam3 = this.b;
        if (eCSearchParam3 != null) {
            originAiProductInfo = eCSearchParam3.getOriginAiProductInfo();
        }
        if (StringExtKt.isNotNullOrEmpty(originAiProductInfo)) {
            str = "product_inquiry";
        } else {
            str = "normal_search";
        }
        abstractC621880OKp.LIZJ("ai_search_type", str);
        abstractC621880OKp.LIZLLL();
        finish();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        int iHashCode = 0;
        if (Build.VERSION.SDK_INT >= 30 && ((Number) ECAiSearchRecycleOptEnable.LIZ.getValue()).intValue() == 1) {
            C02V1.LIZIZ(this, (Map) this.d.getValue());
        }
        super.onSaveInstanceState(outState);
        try {
            Bundle bundle = new Bundle();
            bundle.putSerializable("search_param", this.b);
            ECAiSearchResultFragment eCAiSearchResultFragment = this.a;
            if (eCAiSearchResultFragment != null) {
                iHashCode = eCAiSearchResultFragment.hashCode();
            }
            bundle.putInt("page_hash_code", iHashCode);
            outState.putBundle("page_recreate", bundle);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ai.act.ECAiSearchActivity", "osains1sta1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String enterFrom;
        String enterMethod;
        String str;
        Serializable serializable;
        ECSearchParam eCSearchParam;
        String keyword;
        String searchSource;
        String str2;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2fb1);
        if (bundle == null) {
            Lazy lazy = AiRecreateDataCache.LIZ;
            Task.callInBackground(new Callable() { // from class: X.02JS
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Object objCreateFailure;
                    try {
                        if (AiRecreateDataCache.LIZ().getInt("ai_search_response_count", 0) >= 3) {
                            AiRecreateDataCache.LIZ().clear();
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ai.recreate.AiRecreateDataCache$clearRepoWhenOversize$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    return Result.m1865boximpl(objCreateFailure);
                }
            });
        }
        ECSearchParam.Builder builder = new ECSearchParam.Builder();
        builder.setKeyword(getIntent().getStringExtra("query"));
        builder.setOriginAiProductInfo(getIntent().getStringExtra("product_info"));
        String stringExtra = getIntent().getStringExtra("enter_from");
        String str3 = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        builder.setEnterFrom(stringExtra);
        String stringExtra2 = getIntent().getStringExtra("enter_method");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        builder.setEnterMethod(stringExtra2);
        String stringExtra3 = getIntent().getStringExtra("enter_from_second");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        builder.setEnterFromSecond(stringExtra3);
        String stringExtra4 = getIntent().getStringExtra("source_btm_token");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        builder.setSourceBtmToken(stringExtra4);
        String stringExtra5 = getIntent().getStringExtra("previous_page");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        builder.setPreviousPage(stringExtra5);
        String stringExtra6 = getIntent().getStringExtra("ecom_scene_id");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        builder.setEcomSceneId(stringExtra6);
        int i = 0;
        builder.setTransitionAnimationType(getIntent().getIntExtra("transition_type", 0));
        String stringExtra7 = getIntent().getStringExtra("extra_request_params_str");
        if (stringExtra7 != null) {
            str3 = stringExtra7;
        }
        if (StringExtKt.isNotNullOrEmpty(str3)) {
            try {
                builder.setExtraRequestParams((Map) new Gson().fromJson(str3, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01T8
                }.getType()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.act.ECAiSearchActivity", "inp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        ECSearchParam eCSearchParamBuild = builder.build();
        this.b = eCSearchParamBuild;
        if (eCSearchParamBuild != null && eCSearchParamBuild.getTransitionAnimationType() == 1) {
            C0WHO.LIZIZ(this, 3);
        } else {
            C1178630gfS.LIZ(this, 1);
        }
        String originAiProductInfo = null;
        if (ECAiSearchEnableRecreatePage.LIZ() && bundle != null) {
            try {
                Bundle bundle2 = bundle.getBundle("page_recreate");
                if (bundle2 != null) {
                    serializable = bundle2.getSerializable("search_param");
                } else {
                    serializable = null;
                }
                if (serializable instanceof ECSearchParam) {
                    eCSearchParam = (ECSearchParam) serializable;
                } else {
                    eCSearchParam = null;
                }
                if (bundle2 != null) {
                    i = bundle2.getInt("page_hash_code");
                }
                boolean zContains = AiRecreateDataCache.LIZ().contains(AiRecreateDataCache.LIZIZ(i));
                if (eCSearchParam != null && zContains) {
                    SearchResultParam searchResultParam = eCSearchParam.getSearchResultParam();
                    if (searchResultParam != null) {
                        keyword = searchResultParam.getKeyword();
                    } else {
                        keyword = null;
                    }
                    Logger.d("ECSearchRequest", O.C("recreate keyword = ", keyword));
                    SearchResultParam searchResultParam2 = eCSearchParam.getSearchResultParam();
                    if (searchResultParam2 != null) {
                        searchSource = searchResultParam2.getSearchSource();
                    } else {
                        searchSource = null;
                    }
                    Logger.d("ECSearchRequest", O.C("recreate searchSource = ", searchSource));
                    SearchResultParam searchResultParam3 = eCSearchParam.getSearchResultParam();
                    if (searchResultParam3 != null) {
                        str2 = searchResultParam3.targetTab;
                    } else {
                        str2 = null;
                    }
                    Logger.d("ECSearchRequest", O.C("recreate tabType = ", str2));
                    this.c = new AiSearchRecreateParam(i);
                    this.b = eCSearchParam;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ai.act.ECAiSearchActivity", "handleSavedInstanceState", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e2, "ec_recreate_parse_error");
                getIntent().getSerializableExtra("search_param");
            }
        }
        try {
            this.a = C1193210h2y.LIZ();
            Bundle bundle3 = new Bundle();
            bundle3.putSerializable("search_key", this.b);
            ECAiSearchResultFragment eCAiSearchResultFragment = this.a;
            if (eCAiSearchResultFragment != null) {
                eCAiSearchResultFragment.setArguments(bundle3);
            }
            ECAiSearchResultFragment eCAiSearchResultFragment2 = this.a;
            if (eCAiSearchResultFragment2 != null) {
                eCAiSearchResultFragment2.r = this.c;
                eCAiSearchResultFragment2.w = this;
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            ECAiSearchResultFragment eCAiSearchResultFragment3 = this.a;
            Intrinsics.checkNotNull(eCAiSearchResultFragment3);
            fragmentTransactionBeginTransaction.replace(R.id.gx5, eCAiSearchResultFragment3);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ai.act.ECAiSearchActivity", "attfr", "java/lang/Exception", ProfileManager.VERSION);
            finish();
        }
        AbstractC621880OKp<C1180900gj7> abstractC621880OKp = new AbstractC621880OKp<C1180900gj7>() { // from class: X.0gj7
        };
        ECSearchParam eCSearchParam2 = this.b;
        if (eCSearchParam2 != null) {
            enterFrom = eCSearchParam2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        abstractC621880OKp.LIZJ("enter_from", enterFrom);
        ECSearchParam eCSearchParam3 = this.b;
        if (eCSearchParam3 != null) {
            enterMethod = eCSearchParam3.getEnterMethod();
        } else {
            enterMethod = null;
        }
        abstractC621880OKp.LIZJ("enter_method", enterMethod);
        ECSearchParam eCSearchParam4 = this.b;
        if (eCSearchParam4 != null) {
            originAiProductInfo = eCSearchParam4.getOriginAiProductInfo();
        }
        if (StringExtKt.isNotNullOrEmpty(originAiProductInfo)) {
            str = "product_inquiry";
        } else {
            str = "normal_search";
        }
        abstractC621880OKp.LIZJ("ai_search_type", str);
        abstractC621880OKp.LIZLLL();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
