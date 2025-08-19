package com.ss.android.ugc.aweme.search.visualsearch.fragment;

import X.C1189880gxb;
import X.C1189990gxm;
import X.C510990JuA;
import X.C881040YaZ;
import X.InterfaceC1189960gxj;
import Y.AContinuationS674S0100000_26;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.search.visualsearch.model.MobParams;
import com.ss.android.ugc.aweme.search.visualsearch.model.SugPageConfig;
import com.ss.android.ugc.aweme.search.visualsearch.model.SuggestWord;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextSearchEnterParams;
import java.util.List;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class VisualSearchSugFragment extends Fragment implements SceneInterface {
    public final String c = "VisualSearchSugFragment";
    public C1189990gxm d;
    public FrameLayout e;
    public RecyclerView f;
    public C1189880gxb g;
    public boolean h;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/visualsearch/fragment/VisualSearchSugFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisualSearchSugFragment";
    }

    public final void uV() {
        String groupId;
        VisualTextSearchEnterParams visualTextSearchEnterParams;
        MobParams mobParams;
        if (this.h) {
            return;
        }
        VisualSuggestWordsApi.LIZ.getClass();
        Object objCreate = ((IRetrofit) SearchApi.LJI.getValue()).create(VisualSuggestWordsApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        VisualSuggestWordsApi visualSuggestWordsApi = (VisualSuggestWordsApi) objCreate;
        C1189990gxm c1189990gxm = this.d;
        if (c1189990gxm != null && (visualTextSearchEnterParams = c1189990gxm.a) != null && (mobParams = visualTextSearchEnterParams.getMobParams()) != null) {
            groupId = mobParams.getGroupId();
        } else {
            groupId = null;
        }
        visualSuggestWordsApi.getSuggestWords("30154", groupId, "video_deconstruct_search", "video_deconstruct_search").continueWith(new AContinuationS674S0100000_26(this, 13), Task.UI_THREAD_EXECUTOR);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        VisualTextSearchEnterParams visualTextSearchEnterParams;
        SugPageConfig sugPageConfig;
        List<SuggestWord> list;
        VisualTextSearchEnterParams visualTextSearchEnterParams2;
        SugPageConfig sugPageConfig2;
        MutableLiveData<String> mutableLiveData;
        String value;
        super.onHiddenChanged(z);
        if (!z) {
            C1189990gxm c1189990gxm = this.d;
            if (c1189990gxm != null && (visualTextSearchEnterParams2 = c1189990gxm.a) != null && (sugPageConfig2 = visualTextSearchEnterParams2.getSugPageConfig()) != null && sugPageConfig2.getHideAfterInput()) {
                C1189990gxm c1189990gxm2 = this.d;
                if (c1189990gxm2 != null && (mutableLiveData = c1189990gxm2.d) != null && (value = mutableLiveData.getValue()) != null && (!StringsKt__StringsKt.isBlank(value))) {
                    RecyclerView recyclerView = this.f;
                    if (recyclerView != null) {
                        recyclerView.setVisibility(4);
                    }
                } else {
                    RecyclerView recyclerView2 = this.f;
                    if (recyclerView2 != null) {
                        recyclerView2.setVisibility(0);
                    }
                }
            }
            C1189990gxm c1189990gxm3 = this.d;
            if (c1189990gxm3 != null && (visualTextSearchEnterParams = c1189990gxm3.a) != null && (sugPageConfig = visualTextSearchEnterParams.getSugPageConfig()) != null && sugPageConfig.getRequestOnce()) {
                C1189880gxb c1189880gxb = this.g;
                if (c1189880gxb != null && (list = c1189880gxb.h) != null) {
                    c1189880gxb.LLLLIL(list);
                    return;
                }
                return;
            }
            uV();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1189990gxm c1189990gxmLIZ;
        C1189990gxm c1189990gxm;
        VisualTextSearchEnterParams visualTextSearchEnterParams;
        SugPageConfig sugPageConfig;
        List<SuggestWord> recommendWords;
        C1189880gxb c1189880gxb;
        InterfaceC1189960gxj interfaceC1189960gxj;
        VisualTextSearchEnterParams visualTextSearchEnterParams2;
        SugPageConfig sugPageConfig2;
        VisualTextSearchEnterParams visualTextSearchEnterParams3;
        SugPageConfig sugPageConfig3;
        C1189990gxm c1189990gxm2;
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            c1189990gxmLIZ = C881040YaZ.LIZ(activity);
        } else {
            c1189990gxmLIZ = null;
        }
        this.d = c1189990gxmLIZ;
        if (c1189990gxmLIZ != null && (visualTextSearchEnterParams3 = c1189990gxmLIZ.a) != null && (sugPageConfig3 = visualTextSearchEnterParams3.getSugPageConfig()) != null && sugPageConfig3.getHideAfterInput() && (c1189990gxm2 = this.d) != null && (mutableLiveData = c1189990gxm2.d) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C510990JuA(new ALambdaS896S0100000_12(this, 762)));
        }
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        }
        C1189880gxb c1189880gxb2 = new C1189880gxb(this);
        this.g = c1189880gxb2;
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c1189880gxb2);
        }
        C1189990gxm c1189990gxm3 = this.d;
        if (c1189990gxm3 != null && (visualTextSearchEnterParams2 = c1189990gxm3.a) != null && (sugPageConfig2 = visualTextSearchEnterParams2.getSugPageConfig()) != null && sugPageConfig2.getUseNetworkRequest()) {
            uV();
        } else if (!this.h && (c1189990gxm = this.d) != null && (visualTextSearchEnterParams = c1189990gxm.a) != null && (sugPageConfig = visualTextSearchEnterParams.getSugPageConfig()) != null && (recommendWords = sugPageConfig.getRecommendWords()) != null && (c1189880gxb = this.g) != null) {
            c1189880gxb.LLLLIL(recommendWords);
        }
        C1189990gxm c1189990gxm4 = this.d;
        if (c1189990gxm4 != null && (interfaceC1189960gxj = c1189990gxm4.g) != null) {
            interfaceC1189960gxj.LIZIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Context context;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            this.e = frameLayout;
            RecyclerView recyclerView = new RecyclerView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.LayoutParams(-1, -1));
            this.f = recyclerView;
            FrameLayout frameLayout2 = this.e;
            if (frameLayout2 != null) {
                frameLayout2.addView(recyclerView);
            }
            return this.e;
        }
        return null;
    }
}
