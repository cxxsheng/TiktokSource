package com.ss.android.ugc.aweme.detail.extensions.data;

import X.C0M0H;
import X.C0M38;
import X.C0M39;
import X.InterfaceC2264641Ddj;
import com.ss.android.ugc.aweme.detail.extensions.BaseDetailFeedExtension;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class DetailFeedDataExtension<PARAM extends FeedParam, T> extends BaseDetailFeedExtension<PARAM> {
    public static final C0M39 Companion = new Object() { // from class: X.0M39
    };
    public InterfaceC2264641Ddj detailPageView;
    public T injectData;

    public boolean enableWhenNoNet() {
        return false;
    }

    public abstract boolean hasLatest();

    public abstract boolean hasMore();

    public List<Aweme> initData() {
        return null;
    }

    public abstract boolean isLoadingLatest();

    public abstract boolean isLoadingMore();

    public abstract boolean isRefreshing();

    public abstract void loadLatest();

    public abstract void loadMore();

    public void onDestroy() {
    }

    public abstract void refresh();

    public boolean supportMultiRequest() {
        return false;
    }

    public final T getInjectData() {
        return this.injectData;
    }

    public C0M38 dataOperationInterceptor() {
        return new C0M38(this) { // from class: X.0LTF
            public final /* synthetic */ DetailFeedDataExtension<PARAM, T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.C0M38
            public final boolean LIZIZ(C0LO6 param, String sourceKey) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                return this.LIZ.getDetailPageView().E71(param);
            }

            @Override // X.C0M38
            public final boolean LIZ(int i, String sourceKey, List awemeList) {
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                return this.LIZ.getDetailPageView().hP(i, awemeList);
            }

            @Override // X.C0M38
            public final boolean LIZJ(int i, String sourceKey, List awemeList) {
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                return this.LIZ.getDetailPageView().gA(i, awemeList);
            }
        };
    }

    public C0M0H getDetailDataConfig() {
        return new C0M0H();
    }

    public final InterfaceC2264641Ddj getDetailPageView() {
        InterfaceC2264641Ddj interfaceC2264641Ddj = this.detailPageView;
        if (interfaceC2264641Ddj != null) {
            return interfaceC2264641Ddj;
        }
        Intrinsics.throwUninitializedPropertyAccessException("detailPageView");
        return null;
    }

    public final void setInjectData(T t2) {
        this.injectData = t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setInjectDataInner(Object obj) {
        this.injectData = obj;
    }

    public List<Aweme> rebuildData(List<? extends Aweme> list) {
        return initData();
    }

    public final void setDetailPageView(InterfaceC2264641Ddj interfaceC2264641Ddj) {
        Intrinsics.checkNotNullParameter(interfaceC2264641Ddj, "<set-?>");
        this.detailPageView = interfaceC2264641Ddj;
    }

    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        setDetailPageView(view);
        return true;
    }
}
