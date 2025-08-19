package com.ss.android.ugc.aweme.search.common.activity;

import O.O;
import X.C014H;
import X.C02V1;
import X.C06UG;
import X.C0QLV;
import X.C0WHO;
import X.C1174260gYP;
import X.C1174380gYb;
import X.C1174460gYj;
import X.C1178630gfS;
import X.C1179530ggu;
import X.C1180390giI;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C161000cn;
import X.C1E8I;
import X.InterfaceC1017790cU2;
import X.InterfaceC1180920gj9;
import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.search.common.ECSearchFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.result.recreate.RecreateDataCache;
import com.ss.android.ugc.aweme.search.common.result.recreate.RecreateParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.SearchTransitionAnimationTypeSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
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
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ECSearchActivity extends AmeSSActivity implements C06UG, C1E8I, C0QLV {
    public ECSearchFragment a;
    public ECSearchParam b;
    public RecreateParam c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy((ECSearchActivity$sActivities$2) new Function0<Map<Object, ? extends Object>>() { // from class: com.ss.android.ugc.aweme.search.common.activity.ECSearchActivity$sActivities$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<Object, ? extends Object> invoke() {
            return C02V1.LIZ();
        }
    });
    public final Lazy e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS884S0100000_53(this, 58));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 791));

    @Override // X.C1E8I
    public final void LJIIL() {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ECSearchFragment eCSearchFragment = this.a;
        if (eCSearchFragment != null && eCSearchFragment.onBackClick()) {
            return;
        }
        super.onBackPressed();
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

    @Override // X.C0QLV
    public final InterfaceC1017790cU2 getInflater() {
        if (this.f.getValue() != null) {
            InterfaceC1017790cU2 interfaceC1017790cU2 = (InterfaceC1017790cU2) this.f.getValue();
            Intrinsics.checkNotNull(interfaceC1017790cU2);
            return interfaceC1017790cU2;
        }
        return C1180390giI.LIZ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, this);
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        ECSearchParam eCSearchParam = this.b;
        if (eCSearchParam != null) {
            if (SearchTransitionAnimationTypeSettings.LIZ() && eCSearchParam.getTransitionAnimationType() == 1) {
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            } else {
                C0WHO.LIZ(this, 1);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.act.ecs20", "com_ss_android_ugc_aweme_search_common_activity_ECSearchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.com.act.ecs20", "com_ss_android_ugc_aweme_search_common_activity_ECSearchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C06UG
    public final void back(boolean z) {
        finish();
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

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        ECSearchParam mSearchParam;
        String keyword;
        String searchSource;
        Intrinsics.checkNotNullParameter(outState, "outState");
        int iHashCode = 0;
        if (Build.VERSION.SDK_INT >= 30 && ABManager.getInstance().getIntValue(true, "ecom_search_srp_recycle_opt", 31744, 0) >= 2) {
            C02V1.LIZIZ(this, (Map) this.d.getValue());
        }
        super.onSaveInstanceState(outState);
        if (C014H.LIZIZ()) {
            try {
                ECSearchFragment eCSearchFragment = this.a;
                if (eCSearchFragment != null && (mSearchParam = eCSearchFragment.getMSearchParam()) != null) {
                    SearchResultParam searchResultParam = mSearchParam.getSearchResultParam();
                    String str = null;
                    if (searchResultParam != null) {
                        keyword = searchResultParam.getKeyword();
                    } else {
                        keyword = null;
                    }
                    Logger.d("ECSearchRequest", O.C("current keyword = ", keyword));
                    SearchResultParam searchResultParam2 = mSearchParam.getSearchResultParam();
                    if (searchResultParam2 != null) {
                        searchSource = searchResultParam2.getSearchSource();
                    } else {
                        searchSource = null;
                    }
                    Logger.d("ECSearchRequest", O.C("current searchSource = ", searchSource));
                    SearchResultParam searchResultParam3 = mSearchParam.getSearchResultParam();
                    if (searchResultParam3 != null) {
                        str = searchResultParam3.targetTab;
                    }
                    Logger.d("ECSearchRequest", O.C("current tabType = ", str));
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("search_param", mSearchParam);
                    ECSearchFragment eCSearchFragment2 = this.a;
                    if (eCSearchFragment2 != null) {
                        iHashCode = eCSearchFragment2.hashCode();
                    }
                    bundle.putInt("page_hash_code", iHashCode);
                    outState.putBundle("page_recreate", bundle);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.act.ecs20", "osains1sta1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ECSearchParam eCSearchParam;
        Serializable serializable;
        int i;
        String keyword;
        String searchSource;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2fb4);
        if (bundle == null) {
            Lazy lazy = RecreateDataCache.LIZ;
            if (C014H.LIZIZ()) {
                Task.callInBackground(new Callable() { // from class: X.0gj6
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Object objCreateFailure;
                        try {
                            if (RecreateDataCache.LIZ().getInt("response_count", 0) >= 3) {
                                RecreateDataCache.LIZ().clear();
                            }
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.recreate.RecreateDataCache$clearRepoWhenOversize$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        return Result.m1865boximpl(objCreateFailure);
                    }
                });
            }
        }
        if (getIntent() != null) {
            if (bundle != null && C014H.LIZIZ()) {
                try {
                    Bundle bundle2 = bundle.getBundle("page_recreate");
                    String str = null;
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
                    if (bundle2 == null) {
                        i = 0;
                    } else {
                        i = bundle2.getInt("page_hash_code");
                    }
                    boolean zContains = RecreateDataCache.LIZ().contains(RecreateDataCache.LIZIZ(i));
                    if (eCSearchParam != null && zContains) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("recreate keyword = ");
                        SearchResultParam searchResultParam = eCSearchParam.getSearchResultParam();
                        if (searchResultParam != null) {
                            keyword = searchResultParam.getKeyword();
                        } else {
                            keyword = null;
                        }
                        sb.append(keyword);
                        Logger.d("ECSearchRequest", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("recreate searchSource = ");
                        SearchResultParam searchResultParam2 = eCSearchParam.getSearchResultParam();
                        if (searchResultParam2 != null) {
                            searchSource = searchResultParam2.getSearchSource();
                        } else {
                            searchSource = null;
                        }
                        sb2.append(searchSource);
                        Logger.d("ECSearchRequest", StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("recreate tabType = ");
                        SearchResultParam searchResultParam3 = eCSearchParam.getSearchResultParam();
                        if (searchResultParam3 != null) {
                            str = searchResultParam3.targetTab;
                        }
                        sb3.append(str);
                        Logger.d("ECSearchRequest", StringBuilderCache.release(sb3));
                        Keva kevaLIZ = RecreateDataCache.LIZ();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(i);
                        sb4.append("_tab_type");
                        String string = kevaLIZ.getString(StringBuilderCache.release(sb4), "");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        this.c = new RecreateParam(i, string);
                    } else {
                        eCSearchParam = (ECSearchParam) getIntent().getSerializableExtra("search_param");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.act.ecs20", "hint2", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "ec_recreate_parse_error");
                    eCSearchParam = (ECSearchParam) getIntent().getSerializableExtra("search_param");
                }
            } else {
                eCSearchParam = (ECSearchParam) getIntent().getSerializableExtra("search_param");
            }
            this.b = eCSearchParam;
            if (eCSearchParam == null) {
                finish();
            } else {
                if (SearchTransitionAnimationTypeSettings.LIZ() && eCSearchParam.getTransitionAnimationType() >= 1) {
                    C1178630gfS.LIZ(this, eCSearchParam.getTransitionAnimationType());
                } else {
                    C0WHO.LIZIZ(this, 1);
                }
                ECSearchParam eCSearchParam2 = this.b;
                if (eCSearchParam2 != null) {
                    try {
                        ECSearchFragment.Companion.getClass();
                        ECSearchFragment eCSearchFragmentLIZ = C1174460gYj.LIZ(eCSearchParam2);
                        this.a = eCSearchFragmentLIZ;
                        eCSearchFragmentLIZ.setRecreateParam(this.c);
                        ECSearchFragment eCSearchFragment = this.a;
                        if (eCSearchFragment != null) {
                            eCSearchFragment.setSearchBackListener(this);
                        }
                        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                        ECSearchFragment eCSearchFragment2 = this.a;
                        Intrinsics.checkNotNull(eCSearchFragment2);
                        fragmentTransactionBeginTransaction.replace(R.id.gx5, eCSearchFragment2);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.act.ecs20", "attfr", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e2, "ec_common_search");
                        finish();
                    }
                }
            }
        } else {
            finish();
        }
        if (C161000cn.LIZ) {
            C1179530ggu.LIZ.post(new Runnable() { // from class: X.0QOl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1017790cU2 inflater = this.getInflater();
                    if (inflater instanceof AbstractC673860QOn) {
                        C673850QOm c673850QOmLJ = ((AbstractC673860QOn) inflater).LJ();
                        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2f71, 1);
                        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2f70, 20);
                        c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
                    }
                }
            });
        }
        C1174380gYb c1174380gYb = C1174260gYP.LIZ;
        if (c1174380gYb != null && c1174380gYb.LIZLLL()) {
            String simpleName = getClass().getSimpleName();
            List<String> listLIZJ = c1174380gYb.LIZJ();
            if (listLIZJ != null && listLIZJ.contains(simpleName)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis >= c1174380gYb.LIZIZ() && jCurrentTimeMillis <= c1174380gYb.LIZ() && (window = getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    Paint paint = new Paint();
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(0.0f);
                    paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setLayerType(2, paint);
                }
            }
        }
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
