package com.ss.android.ugc.aweme.detail.extensions.data;

import X.AbstractC1023460cdB;
import X.C0M38;
import X.InterfaceC2264641Ddj;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class MVPDataExtension<PARAM extends FeedParam, T extends AbstractC1023460cdB<Aweme, ?>> extends DetailFeedDataExtension<PARAM, T> {
    public T mModel;
    public final Lazy mPresenter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 100));

    public abstract T createModel();

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public final boolean supportMultiRequest() {
        return false;
    }

    public BaseListPresenter<T> createPresenter() {
        return new BaseListPresenter<>();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M38 dataOperationInterceptor() {
        return new C0M38(this) { // from class: X.14D8
            public final /* synthetic */ MVPDataExtension<PARAM, T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.C0M38
            public final boolean LIZIZ(C0LO6 param, String sourceKey) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                if (param instanceof C0LO7) {
                    C0LO7 c0lo7 = (C0LO7) param;
                    if (!c0lo7.LIZIZ.isEmpty()) {
                        String str = c0lo7.LIZIZ.get(0);
                        MVPDataExtension<PARAM, T> mVPDataExtension = this.LIZ;
                        List<Aweme> items = mVPDataExtension.getMModel().getItems();
                        if (items != null) {
                            for (Aweme aweme : items) {
                                if (Intrinsics.areEqual(aweme.getAid(), str)) {
                                    mVPDataExtension.getMPresenter().LJJJJLL(aweme);
                                    return true;
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                    }
                }
                return false;
            }

            @Override // X.C0M38
            public final boolean LIZ(int i, String sourceKey, List awemeList) {
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                return false;
            }

            @Override // X.C0M38
            public final boolean LIZJ(int i, String sourceKey, List awemeList) {
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                return false;
            }
        };
    }

    public final T getMModel() {
        T t2 = this.mModel;
        if (t2 != null) {
            return t2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mModel");
        return null;
    }

    public final BaseListPresenter<T> getMPresenter() {
        return (BaseListPresenter) this.mPresenter$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return getMModel().isNewDataEmpty();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        T injectData = getInjectData();
        if (injectData != null) {
            return injectData.getItems();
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

    public final void setMModel(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<set-?>");
        this.mModel = t2;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        T injectData = getInjectData();
        if (injectData == false && !((injectData = (T) createModel()))) {
            return false;
        }
        setMModel(injectData);
        getMPresenter().LJJ(view);
        getMPresenter().LJJJJL(view);
        getMPresenter().bindModel(getMModel());
        return true;
    }
}
