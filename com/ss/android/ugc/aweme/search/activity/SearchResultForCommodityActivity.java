package com.ss.android.ugc.aweme.search.activity;

import X.C1178630gfS;
import X.C1214260hav;
import X.C895310Yxa;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.api.SuspensionItemsSection;
import com.ss.android.ugc.aweme.discover.commodity.experiment.ECSearchAmbientOptAB;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.ISearchEcomInfoView;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.SearchTransitionAnimationTypeSettings;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchResultForCommodityActivity extends SearchResultWithAssignUiModeActivity {

    /* renamed from: O, reason: collision with root package name */
    public SuspensionItemsSection f11991O;
    public boolean P;

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        M4("onStart");
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            ecommerceServiceLIZIZ.LJJJLZIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ISearchEcomInfoView.DefaultImpls.hideSearchEcomInfoView$default(LocalTest.get().getSearchEcomInfoView(), this, false, 2, null);
        M4("onPause");
        ECSearchAmbientOptAB.LIZ.setECSearch(false, "onPause");
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        M4("onResume");
        super.onResume();
        ISearchEcomInfoView.DefaultImpls.showSearchEcomInfoView$default(LocalTest.get().getSearchEcomInfoView(), this, false, 2, null);
        ECSearchAmbientOptAB.LIZ.setECSearch(true, "onResume");
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultWithAssignUiModeActivity, com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, X.AbstractActivityC336610D1k, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.act.SearchResultForCommodityActivity", "com_ss_android_ugc_aweme_search_activity_SearchResultForCommodityActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity
    public final void J4() {
        SearchEnterParam searchEnterParamL4;
        if (SearchTransitionAnimationTypeSettings.LIZ() && (searchEnterParamL4 = l4()) != null && searchEnterParamL4.getTransitionAnimationType() == 1) {
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        } else {
            super.J4();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void M4(String str) {
        switch (str.hashCode()) {
            case -1340212393:
                if (str.equals("onPause")) {
                    this.P = false;
                    C1214260hav.LIZ(this, "commodity_center", false);
                    break;
                }
                break;
            case -1336895037:
                if (str.equals("onStart") && !this.P) {
                    C1214260hav.LIZ(this, "commodity_center", true);
                    this.P = true;
                    break;
                }
                break;
            case 1046116283:
                if (str.equals("onCreate")) {
                    C1214260hav.LIZ(this, "commodity_center", true);
                    this.P = true;
                    break;
                }
                break;
            case 1463983852:
                if (str.equals("onResume") && !this.P) {
                    C1214260hav.LIZ(this, "commodity_center", true);
                    this.P = true;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultWithAssignUiModeActivity, com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int iHashCode;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate invoke, savedInstanceState = ");
        if (bundle != null) {
            iHashCode = bundle.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        Logger.d("MemoryMonitor", StringBuilderCache.release(sb));
        M4("onCreate");
        ECSearchAmbientOptAB.LIZ.setECSearch(true, "onCreate");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        super.onCreate(bundle);
        ISearchEcomInfoView searchEcomInfoView = LocalTest.get().getSearchEcomInfoView();
        if (searchEcomInfoView != null) {
            View viewFindViewById = findViewById(R.id.f_);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            searchEcomInfoView.addSearchEcomInfoView(this, (ViewGroup) viewFindViewById, new ISearchEcomInfoView.Provider() { // from class: X.0gfR
                @Override // com.ss.android.ugc.aweme.local_test.services.ISearchEcomInfoView.Provider
                public final String getSearchExtra() {
                    SearchEnterParam searchEnterParamL4 = this.LIZ.l4();
                    if (searchEnterParamL4 != null) {
                        return searchEnterParamL4.getExtra();
                    }
                    return null;
                }
            });
        }
        SearchResultParam searchResultParamQ4 = q4();
        if (searchResultParamQ4 != null) {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null) {
                ecommerceServiceLIZIZ.LJI(searchResultParamQ4);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity
    public final void H4(Intent intent, SearchEnterParam searchEnterParam) {
        SearchResultParam searchResultParamQ4;
        SearchEnterParam searchEnterParam2;
        if (SearchTransitionAnimationTypeSettings.LIZ() && (searchResultParamQ4 = q4()) != null && (searchEnterParam2 = searchResultParamQ4.getSearchEnterParam()) != null && searchEnterParam2.getTransitionAnimationType() >= 1) {
            C1178630gfS.LIZ(this, searchEnterParam.getTransitionAnimationType());
        } else {
            super.H4(intent, searchEnterParam);
        }
    }
}
