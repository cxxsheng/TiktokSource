package com.ss.android.ugc.aweme.base.module.player.extension;

import X.C897550Z2w;
import X.InterfaceC2264641Ddj;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchInnerReRankDataExtension extends DetailFeedDataExtension<SearchFeedParam, SearchInnerReRankModel> {
    public SearchInnerReRankModel mModel;
    public final Lazy mPresenter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 99));

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public final boolean supportMultiRequest() {
        return false;
    }

    public final SearchInnerReRankModel createModel() {
        return new SearchInnerReRankModel();
    }

    public C897550Z2w createPresenter() {
        return new C897550Z2w();
    }

    public final SearchInnerReRankModel getMModel() {
        SearchInnerReRankModel searchInnerReRankModel = this.mModel;
        if (searchInnerReRankModel != null) {
            return searchInnerReRankModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mModel");
        return null;
    }

    public final C897550Z2w getMPresenter() {
        return (C897550Z2w) this.mPresenter$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        SearchInnerReRankModel injectData = getInjectData();
        if (injectData != null) {
            return injectData.getAwemeList();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        return getMPresenter().isLoading();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        return getMPresenter().isLoading();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        return getMPresenter().isLoading();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        if (getMModel().isHasMore() && !getMModel().isNewDataEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
        getMPresenter().sendRequest(2);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        getMPresenter().sendRequest(4);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
        getMPresenter().sendRequest(1);
    }

    public final void setMModel(SearchInnerReRankModel searchInnerReRankModel) {
        Intrinsics.checkNotNullParameter(searchInnerReRankModel, "<set-?>");
        this.mModel = searchInnerReRankModel;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        SearchInnerReRankModel injectData = getInjectData();
        if (injectData == null && (injectData = createModel()) == null) {
            return false;
        }
        setMModel(injectData);
        getMPresenter().LJJ(view);
        getMPresenter().LJJJJL(view);
        getMPresenter().bindModel(getMModel());
        return true;
    }
}
