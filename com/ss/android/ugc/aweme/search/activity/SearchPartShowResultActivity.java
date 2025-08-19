package com.ss.android.ugc.aweme.search.activity;

import X.C1178010geS;
import X.C1178020geT;
import X.C1178080geZ;
import X.InterfaceC1001910c4Q;
import X.InterfaceC1178070geY;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.partshow.helper.delegate.SearchPartShowManagerDelegate;
import com.ss.android.ugc.aweme.partshow.widget.AnimationType;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper;
import com.ss.android.ugc.aweme.search.abtest.SearchPartShowResultClickOptEnable;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class SearchPartShowResultActivity extends SearchResultActivity {
    public SearchPartShowManagerDelegate N;

    /* renamed from: O, reason: collision with root package name */
    public SearchPartShowLayout f11986O;
    public boolean P;
    public SearchEnterParam Q;
    public InterfaceC1178070geY R;
    public JSONObject S;
    public Float T;
    public final C1178080geZ U = new InterfaceC1001910c4Q() { // from class: X.0geZ
        @Override // X.InterfaceC1001910c4Q
        public final View getAnimView() {
            return null;
        }

        @Override // X.InterfaceC1001910c4Q
        public final boolean needPreCapture() {
            return false;
        }

        @Override // X.InterfaceC1001910c4Q
        public final NearbyHalfType getHalfType() {
            return NearbyHalfType.SEARCH_HALF;
        }

        @Override // X.InterfaceC1001910c4Q
        public final void actualClose() {
            this.a.finish();
        }

        @Override // X.InterfaceC1001910c4Q
        public final View getContainer() {
            this.a.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getContainer: ");
            View viewFindViewById = this.a.findViewById(R.id.xdn);
            if (!(viewFindViewById instanceof View)) {
                viewFindViewById = null;
            }
            sb.append(viewFindViewById);
            StringBuilderCache.release(sb);
            return this.a.findViewById(R.id.xdn);
        }

        @Override // X.InterfaceC1001910c4Q
        public final View getContentView() {
            this.a.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getContentView: ");
            View viewFindViewById = this.a.findViewById(R.id.xdp);
            Integer numValueOf = null;
            if (!(viewFindViewById instanceof View)) {
                viewFindViewById = null;
            }
            sb.append(viewFindViewById);
            sb.append(" height ");
            View viewFindViewById2 = this.a.findViewById(R.id.xdp);
            if ((viewFindViewById2 instanceof View) && viewFindViewById2 != null) {
                numValueOf = Integer.valueOf(viewFindViewById2.getHeight());
            }
            sb.append(numValueOf);
            sb.append('}');
            StringBuilderCache.release(sb);
            return this.a.findViewById(R.id.xdp);
        }
    };

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity
    public final void B4(Intent intent, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity
    public final int getLayoutId() {
        if (this.N != null) {
            return R.layout.__res_0x7f0d2ec2;
        }
        return R.layout.__res_0x7f0d2ec1;
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        SearchPartShowManagerDelegate searchPartShowManagerDelegate = this.N;
        if (searchPartShowManagerDelegate != null) {
            searchPartShowManagerDelegate.onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        SearchPartShowManagerDelegate searchPartShowManagerDelegate = this.N;
        if (searchPartShowManagerDelegate != null) {
            searchPartShowManagerDelegate.onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        SearchPartShowManagerDelegate searchPartShowManagerDelegate = this.N;
        if (searchPartShowManagerDelegate != null) {
            searchPartShowManagerDelegate.onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        SearchPartShowManagerDelegate searchPartShowManagerDelegate = this.N;
        if (searchPartShowManagerDelegate != null) {
            searchPartShowManagerDelegate.onStart();
        }
    }

    public final void realFinish() {
        super.finish();
        SearchPartShowManagerDelegate searchPartShowManagerDelegate = this.N;
        if (searchPartShowManagerDelegate != null) {
            searchPartShowManagerDelegate.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        SearchPartShowManagerDelegate searchPartShowManagerDelegate = this.N;
        if (searchPartShowManagerDelegate != null) {
            searchPartShowManagerDelegate.LIZLLL();
        } else {
            super.setStatusBarColor();
        }
    }

    public final boolean L4() {
        NearbyOpenSubPageStruct nearbyOpenSubPageStructLJ;
        if (!SearchPartShowResultClickOptEnable.LIZ()) {
            return false;
        }
        InterfaceC1178070geY interfaceC1178070geY = this.R;
        if ((interfaceC1178070geY == null || (nearbyOpenSubPageStructLJ = interfaceC1178070geY.LJ()) == null || !nearbyOpenSubPageStructLJ.getNeedPreOpen()) && this.R != null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, X.AbstractActivityC336610D1k, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        SearchPartShowManagerDelegate searchPartShowManagerDelegate = this.N;
        if (searchPartShowManagerDelegate != null) {
            searchPartShowManagerDelegate.onStop();
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.act.SearchPartShowResultActivity", "com_ss_android_ugc_aweme_search_activity_SearchPartShowResultActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        C1178010geS searchPartShowGestureHandleManager;
        MutableLiveData<Boolean> mutableLiveData;
        C1178010geS searchPartShowGestureHandleManager2;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        SearchPartShowLayout searchPartShowLayout = this.f11986O;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (mutableLiveData = searchPartShowGestureHandleManager.LIZJ) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
            if (C1178020geT.LIZJ(this.S)) {
                realFinish();
                return;
            }
            SearchPartShowLayout searchPartShowLayout2 = this.f11986O;
            if (searchPartShowLayout2 == null || (searchPartShowGestureHandleManager2 = searchPartShowLayout2.getSearchPartShowGestureHandleManager()) == null || (searchPartShowScrollHelper = searchPartShowGestureHandleManager2.LIZLLL) == null) {
                return;
            }
            searchPartShowScrollHelper.LJ(AnimationType.ANIMATION_PAGE_EXIT, searchPartShowScrollHelper.LIZ.getTranslationX(), searchPartShowScrollHelper.LIZLLL, 400L);
            return;
        }
        realFinish();
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("has_created", this.P);
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Serializable serializableExtra;
        SearchEnterParam searchEnterParam;
        Object obj;
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        C1178010geS searchPartShowGestureHandleManager2;
        SearchPartShowScrollHelper searchPartShowScrollHelper2;
        Float f;
        C1178010geS c1178010geS;
        String pageUiConfig;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        super.B4(intent, bundle);
        Intent intent2 = getIntent();
        JSONObject jSONObject = null;
        if (intent2 != null) {
            serializableExtra = intent2.getSerializableExtra("search_enter_param");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof SearchEnterParam) {
            searchEnterParam = (SearchEnterParam) serializableExtra;
        } else {
            searchEnterParam = null;
        }
        this.Q = searchEnterParam;
        if (searchEnterParam != null && searchEnterParam.isLife7Page() == 1) {
            SearchEnterParam searchEnterParam2 = this.Q;
            if (searchEnterParam2 != null && (pageUiConfig = searchEnterParam2.getPageUiConfig()) != null) {
                jSONObject = new JSONObject(pageUiConfig);
            }
            this.S = jSONObject;
            this.T = C1178020geT.LIZIZ(jSONObject);
        }
        this.N = new SearchPartShowManagerDelegate(this, this.Q);
        super.onCreate(bundle);
        this.f11986O = (SearchPartShowLayout) findViewById(R.id.xdp);
        SearchEnterParam searchEnterParam3 = this.Q;
        if (searchEnterParam3 != null && searchEnterParam3.isLife7Page() == 1 && (f = this.T) != null) {
            float fFloatValue = f.floatValue();
            SearchPartShowLayout searchPartShowLayout = this.f11986O;
            if (searchPartShowLayout != null && (c1178010geS = searchPartShowLayout.a) != null) {
                SearchPartShowScrollHelper searchPartShowScrollHelper3 = c1178010geS.LIZLLL;
                searchPartShowScrollHelper3.LIZIZ = fFloatValue;
                int i = searchPartShowScrollHelper3.LIZLLL;
                float f2 = i;
                searchPartShowScrollHelper3.LJ = ((int) ((1 - fFloatValue) * f2)) - 1;
                int i2 = (int) (f2 * fFloatValue);
                searchPartShowScrollHelper3.LJI = i2;
                searchPartShowScrollHelper3.LJII = i - i2;
            }
        }
        if (bundle == null || (obj = bundle.get("has_created")) == null) {
            obj = Boolean.FALSE;
        }
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            SearchPartShowLayout searchPartShowLayout2 = this.f11986O;
            if (searchPartShowLayout2 != null && (searchPartShowGestureHandleManager2 = searchPartShowLayout2.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper2 = searchPartShowGestureHandleManager2.LIZLLL) != null) {
                searchPartShowScrollHelper2.LJ(AnimationType.ANIMATION_TO_FIX_FULL, searchPartShowScrollHelper2.LIZ.getTranslationX(), 0.0f, 260L);
            }
        } else {
            SearchPartShowLayout searchPartShowLayout3 = this.f11986O;
            if (searchPartShowLayout3 != null && (searchPartShowGestureHandleManager = searchPartShowLayout3.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
                searchPartShowScrollHelper.LIZ.setTranslationY(searchPartShowScrollHelper.LIZLLL);
                searchPartShowScrollHelper.LJ(AnimationType.ANIMATION_PAGE_ENTER, searchPartShowScrollHelper.LIZ.getTranslationX(), searchPartShowScrollHelper.LJII, 500L);
            }
        }
        this.P = true;
        SearchPartShowManagerDelegate searchPartShowManagerDelegate = this.N;
        if (searchPartShowManagerDelegate != null) {
            searchPartShowManagerDelegate.onCreate(bundle);
        }
    }
}
