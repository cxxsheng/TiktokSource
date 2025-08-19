package com.ss.android.ugc.aweme.discover.ui;

import X.C013I;
import X.C0ZHI;
import X.C0ZHL;
import X.C1163020gGH;
import X.C1163880gHf;
import X.C1165660gKX;
import X.C1168140gOX;
import X.C890450Ypk;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.PoiSearchSecondPredictEnableExperiment;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.search.abtest.settings.LifeMallSearchSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchPoiPredictSettings;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.life.api.LifeMallConfig;
import com.ss.android.ugc.aweme.search.life.api.SugConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.GroupBuySearchResultPageBackToSugExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class SearchIntermediatePoiLifeMallFragment extends C1165660gKX {
    public final Lazy G = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 139));
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 140));
    public final Lazy I = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 141));

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final boolean dW() {
        return false;
    }

    @Override // X.C1165660gKX, com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/SearchIntermediatePoiLifeMallFragment";
    }

    @Override // X.C1165660gKX, com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchIntermediatePoiLifeMallFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final String IV() {
        FragmentActivity fragmentActivity;
        Context context = getContext();
        String enterSearchFrom = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
        if (searchEnterParamLJIJJLI != null) {
            enterSearchFrom = searchEnterParamLJIJJLI.getEnterSearchFrom();
        }
        if (!Intrinsics.areEqual(enterSearchFrom, "life_mall_channel") && !Intrinsics.areEqual(enterSearchFrom, "life_mall_channel_search")) {
            return "poi";
        }
        return enterSearchFrom;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final void zV() {
        C1163020gGH c1163020gGH = GroupBuySearchResultPageBackToSugExp.LIZ;
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        C1163020gGH c1163020gGH2 = (C1163020gGH) GroupBuySearchResultPageBackToSugExp.LIZIZ.getValue();
        if ((c1163020gGH2 != null && c1163020gGH2.LIZIZ() == 0) || !C1168140gOX.LJIILJJIL(searchEnterParam)) {
            super.zV();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final String JV() {
        FragmentActivity fragmentActivity;
        String enterSearchFrom;
        FragmentActivity fragmentActivity2;
        SugConfig sugConfig;
        String sugSource;
        Context context = getContext();
        FragmentActivity fragmentActivity3 = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
        if (searchEnterParamLJIJJLI != null) {
            enterSearchFrom = searchEnterParamLJIJJLI.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        Context context2 = getContext();
        if (context2 instanceof FragmentActivity) {
            fragmentActivity2 = (FragmentActivity) context2;
        } else {
            fragmentActivity2 = null;
        }
        SearchEnterParam searchEnterParamLJIJJLI2 = C1168140gOX.LJIJJLI(fragmentActivity2);
        if (searchEnterParamLJIJJLI2 != null) {
            searchEnterParamLJIJJLI2.getEnterFromSecond();
        }
        if ((Intrinsics.areEqual(enterSearchFrom, "life_mall_channel") || Intrinsics.areEqual(enterSearchFrom, "life_mall_channel_search")) && !C013I.LIZ) {
            return "poi_service";
        }
        LifeMallSearchSettings lifeMallSearchSettings = LifeMallSearchSettings.LIZ;
        Context context3 = getContext();
        if (context3 instanceof FragmentActivity) {
            fragmentActivity3 = (FragmentActivity) context3;
        }
        LifeMallConfig lifeMallConfigLIZ = lifeMallSearchSettings.LIZ(C1168140gOX.LJIJJLI(fragmentActivity3));
        if (lifeMallConfigLIZ == null || (sugConfig = lifeMallConfigLIZ.getSugConfig()) == null || (sugSource = sugConfig.getSugSource()) == null) {
            return "poi_service";
        }
        return sugSource;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final void fW(String sugKeyword) {
        Intrinsics.checkNotNullParameter(sugKeyword, "sugKeyword");
        C1163020gGH c1163020gGH = GroupBuySearchResultPageBackToSugExp.LIZ;
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        C1163020gGH c1163020gGH2 = (C1163020gGH) GroupBuySearchResultPageBackToSugExp.LIZIZ.getValue();
        if ((c1163020gGH2 != null && c1163020gGH2.LIZJ() == 1) || !C1168140gOX.LJIILJJIL(searchEnterParam) || !Intrinsics.areEqual(sugKeyword, this.D) || CV().ml1().getFirst().intValue() != 0) {
            super.fW(sugKeyword);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, X.C0BCT
    public final void Lg(SearchHistory history, int i) {
        Intrinsics.checkNotNullParameter(history, "history");
        if (((Boolean) this.I.getValue()).booleanValue()) {
            C1163880gHf.LIZIZ(history.LIZLLL(), "search_history", null, null);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            C1163880gHf.LIZ(fragmentActivityRequireActivity);
            return;
        }
        super.Lg(history, i);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final void aW(SearchEnterParam searchEnterParam, String sugKeyword) throws JSONException {
        Intrinsics.checkNotNullParameter(sugKeyword, "sugKeyword");
        C1163020gGH c1163020gGH = (C1163020gGH) GroupBuySearchResultPageBackToSugExp.LIZIZ.getValue();
        if ((c1163020gGH != null && c1163020gGH.LIZJ() == 1) || !C1168140gOX.LJIILJJIL(searchEnterParam) || !Intrinsics.areEqual(sugKeyword, this.D) || CV().ml1().getFirst().intValue() != 0) {
            super.aW(searchEnterParam, sugKeyword);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, X.InterfaceC1164900gJJ
    public final void xy(SearchSugEntity entity, String requestId, int i, String predictId, Function1<? super SearchResultParam, Unit> function1) throws JSONException {
        Fragment fragmentOW;
        C0ZHI c0zhi;
        SearchResultActivity searchResultActivity;
        SearchResultFragment searchResultFragmentO4;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(predictId, "predictId");
        if (SearchPoiPredictSettings.INSTANCE.isOpen()) {
            SearchResultParam searchResultParamWV = wV(entity, requestId, function1);
            C890450Ypk.LIZ(searchResultParamWV);
            searchResultParamWV.setUniquePredictId(predictId);
            searchResultParamWV.setPrefetchType("press");
            C0ZHL c0zhl = null;
            if (((Boolean) PoiSearchSecondPredictEnableExperiment.LIZ.getValue()).booleanValue()) {
                FragmentActivity activity = getActivity();
                if ((activity instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) activity) != null && (searchResultFragmentO4 = searchResultActivity.o4()) != null) {
                    fragmentOW = searchResultFragmentO4.OW();
                } else {
                    fragmentOW = null;
                }
                if ((fragmentOW instanceof TabSearchModuleFeedFragment) && (c0zhi = (C0ZHI) fragmentOW) != null) {
                    c0zhl = c0zhi.e;
                }
            }
            SearchFeedPrefetcher.LIZ.LIZLLL(searchResultParamWV, c0zhl);
            return;
        }
        super.xy(entity, requestId, i, predictId, function1);
    }

    @Override // X.C1165660gKX, com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, X.InterfaceC1164900gJJ
    public final void Tp(SearchSugEntity entity, String requestId, int i, Function1<? super SearchResultParam, Unit> function1, long j, View view) {
        View view2;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        ContainerIntermediateFragment containerIntermediateFragmentGW = gW();
        String id = null;
        if (containerIntermediateFragmentGW != null) {
            view2 = containerIntermediateFragmentGW.getView();
        } else {
            view2 = null;
        }
        BtmSDK.INSTANCE.createJumpSourceBtmToken("a1128.b7968.c919018", PageFinder.via(view2), null);
        if (((Boolean) this.I.getValue()).booleanValue()) {
            String str = entity.LIZIZ().get("impr_id");
            String strLIZ = entity.LIZ();
            Word wordLJI = entity.LJI();
            if (wordLJI != null) {
                id = wordLJI.getId();
            }
            C1163880gHf.LIZIZ(strLIZ, "search_sug", id, str);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            C1163880gHf.LIZ(fragmentActivityRequireActivity);
            return;
        }
        super.Tp(entity, requestId, i, function1, j, view);
    }
}
