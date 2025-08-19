package com.ss.android.ugc.aweme.detail.operators;

import X.C0M0H;
import X.C14D9;
import X.C895470Yxq;
import X.InterfaceC2264641Ddj;
import X.InterfaceC410620Fwf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension;
import com.ss.android.ugc.aweme.detail.model.SearchCommonDetailModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SearchMixCommerceExtension extends MVPDataExtension<FeedParam, SearchCommonDetailModel> {
    public final C14D9 notifyListener = new InterfaceC410620Fwf() { // from class: X.14D9
        @Override // X.InterfaceC410620Fwf
        public final void onSuccess() {
            LIZ();
        }

        public final void LIZ() {
            List<Aweme> listEmptyList;
            boolean zIsHasMore;
            SearchCommonDetailModel model = this.a.getModel();
            if (model == null || (listEmptyList = model.getItems()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            InterfaceC2264641Ddj detailPageView = this.a.getDetailPageView();
            SearchCommonDetailModel model2 = this.a.getModel();
            if (model2 != null) {
                zIsHasMore = model2.isHasMore();
            } else {
                zIsHasMore = false;
            }
            detailPageView.onLoadMoreResult(listEmptyList, zIsHasMore);
        }

        @Override // X.InterfaceC410620Fwf
        public final void onFailed(Exception exc) {
            LIZ();
        }
    };
    public final Lazy mConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(180));
    public final C895470Yxq presenter = new BaseListPresenter<SearchCommonDetailModel>() { // from class: X.0Yxq
        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.C2244551CmQ
        public final boolean isLoading() {
            SearchCommonDetailModel searchCommonDetailModel = (SearchCommonDetailModel) getModel();
            if (searchCommonDetailModel != null) {
                return searchCommonDetailModel.LJJZZI();
            }
            return false;
        }
    };

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension
    public SearchCommonDetailModel createModel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension
    public BaseListPresenter<SearchCommonDetailModel> createPresenter() {
        return this.presenter;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        return getMConfig();
    }

    private final C0M0H getMConfig() {
        return (C0M0H) this.mConfig$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        super.onDestroy();
        SearchCommonDetailModel model = getModel();
        if (model != null) {
            model.clearNotifyListener(this.notifyListener);
        }
    }

    public final SearchCommonDetailModel getModel() {
        try {
            return getMModel();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ope6.sea188", "gmod", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        sendRequest(4);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getFeedParam().setPageType(9);
        boolean zOnInit = super.onInit(view);
        SearchCommonDetailModel model = getModel();
        if (model != null) {
            model.addNotifyListener(this.notifyListener);
        }
        return zOnInit;
    }
}
