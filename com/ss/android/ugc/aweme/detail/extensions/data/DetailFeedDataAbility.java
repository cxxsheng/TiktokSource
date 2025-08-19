package com.ss.android.ugc.aweme.detail.extensions.data;

import X.C0LMC;
import X.C0LMG;
import X.C0LO6;
import X.C0M0G;
import X.C0M0H;
import X.C0M38;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DetailFeedDataAbility implements C0LMG {
    public final FragmentActivity a;
    public final DetailFeedContext b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    public final DetailFeedDataExtension<?, ?> LIZ() {
        return (DetailFeedDataExtension) this.c.getValue();
    }

    @Override // X.C0LMG
    public final boolean LIZJ() {
        DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ = LIZ();
        Intrinsics.checkNotNull(detailFeedDataExtensionLIZ);
        return detailFeedDataExtensionLIZ.hasLatest();
    }

    @Override // X.C0LMG
    public final void LJ() {
        DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ = LIZ();
        Intrinsics.checkNotNull(detailFeedDataExtensionLIZ);
        detailFeedDataExtensionLIZ.loadLatest();
    }

    @Override // X.C0LMG
    public final C0M0H LJIIL() {
        return (C0M0H) this.e.getValue();
    }

    @Override // X.C0LMG
    public final boolean LJJIJ() {
        DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ = LIZ();
        if (detailFeedDataExtensionLIZ != null) {
            return detailFeedDataExtensionLIZ.enableWhenNoNet();
        }
        return false;
    }

    @Override // X.C0LMG
    public final void LJJIJL() {
        DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ = LIZ();
        Intrinsics.checkNotNull(detailFeedDataExtensionLIZ);
        detailFeedDataExtensionLIZ.onDestroy();
    }

    @Override // X.C0LMG
    public final boolean LJJJLIIL() {
        if (LIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0LMG
    public final List<Aweme> getInitData() {
        DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ = LIZ();
        Intrinsics.checkNotNull(detailFeedDataExtensionLIZ);
        return detailFeedDataExtensionLIZ.initData();
    }

    @Override // X.C0LMG
    public final boolean hasMore() {
        DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ = LIZ();
        Intrinsics.checkNotNull(detailFeedDataExtensionLIZ);
        return detailFeedDataExtensionLIZ.hasMore();
    }

    @Override // X.C0LMG
    public final void loadMore() {
        DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ = LIZ();
        Intrinsics.checkNotNull(detailFeedDataExtensionLIZ);
        detailFeedDataExtensionLIZ.loadMore();
    }

    @Override // X.C0LMG
    public final void refresh() {
        DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ = LIZ();
        Intrinsics.checkNotNull(detailFeedDataExtensionLIZ);
        detailFeedDataExtensionLIZ.refresh();
    }

    @Override // X.C0LMG
    public final void LJIILL() {
        IDetailDataContext iDetailDataContextDataContext = this.b.dataContext();
        Intrinsics.checkNotNull(iDetailDataContextDataContext, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.extensions.data.DetailDataContext");
        ((C0M0G) iDetailDataContextDataContext).LJ.postValue(Long.valueOf(System.currentTimeMillis()));
    }

    @Override // X.C0LMG
    public final void LJJJLL() {
        DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ = LIZ();
        Intrinsics.checkNotNull(detailFeedDataExtensionLIZ);
        detailFeedDataExtensionLIZ.setInjectDataInner(LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) this.a, "key_detail_feed_data_inject", 22)).getValue());
    }

    @Override // X.C0LMG
    public final boolean LJJJJLL(C0LO6 detailDeleteParam) {
        Intrinsics.checkNotNullParameter(detailDeleteParam, "detailDeleteParam");
        return LJIIIIZZ(detailDeleteParam, "default");
    }

    @Override // X.C0LMG
    public final List<Aweme> LJJLIIIIJ(List<? extends Aweme> list) {
        DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ = LIZ();
        Intrinsics.checkNotNull(detailFeedDataExtensionLIZ);
        return detailFeedDataExtensionLIZ.rebuildData(list);
    }

    @Override // X.C0LMG
    public final boolean LJJJJZ(C0LMC view) {
        Intrinsics.checkNotNullParameter(view, "view");
        DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ = LIZ();
        Intrinsics.checkNotNull(detailFeedDataExtensionLIZ);
        return detailFeedDataExtensionLIZ.onInit(view);
    }

    @Override // X.C0LMG
    public final void LJIILJJIL(List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        IDetailDataContext iDetailDataContextDataContext = this.b.dataContext();
        Intrinsics.checkNotNull(iDetailDataContextDataContext, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.extensions.data.DetailDataContext");
        C0M0G c0m0g = (C0M0G) iDetailDataContextDataContext;
        boolean zHasMore = hasMore();
        boolean zLIZJ = LIZJ();
        c0m0g.getClass();
        DetailDataEvent detailDataEvent = new DetailDataEvent(data, DetailRequestType.LOAD_LATEST, zHasMore, zLIZJ);
        c0m0g.LIZIZ = detailDataEvent;
        c0m0g.LIZJ.tryEmit(detailDataEvent);
        c0m0g.LIZLLL.setValue(c0m0g.LIZIZ);
    }

    @Override // X.C0LMG
    public final void onLoadMoreResult(List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        IDetailDataContext iDetailDataContextDataContext = this.b.dataContext();
        Intrinsics.checkNotNull(iDetailDataContextDataContext, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.extensions.data.DetailDataContext");
        C0M0G c0m0g = (C0M0G) iDetailDataContextDataContext;
        boolean zHasMore = hasMore();
        boolean zLIZJ = LIZJ();
        c0m0g.getClass();
        DetailDataEvent detailDataEvent = new DetailDataEvent(data, DetailRequestType.LOAD_MORE, zHasMore, zLIZJ);
        c0m0g.LIZIZ = detailDataEvent;
        c0m0g.LIZJ.tryEmit(detailDataEvent);
        c0m0g.LIZLLL.setValue(c0m0g.LIZIZ);
    }

    @Override // X.C0LMG
    public final void onRefreshResult(List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        IDetailDataContext iDetailDataContextDataContext = this.b.dataContext();
        Intrinsics.checkNotNull(iDetailDataContextDataContext, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.extensions.data.DetailDataContext");
        C0M0G c0m0g = (C0M0G) iDetailDataContextDataContext;
        boolean zHasMore = hasMore();
        boolean zLIZJ = LIZJ();
        c0m0g.getClass();
        DetailDataEvent detailDataEvent = new DetailDataEvent(data, DetailRequestType.REFRESH, zHasMore, zLIZJ);
        c0m0g.LIZIZ = detailDataEvent;
        c0m0g.LIZJ.tryEmit(detailDataEvent);
        c0m0g.LIZLLL.setValue(c0m0g.LIZIZ);
    }

    @Override // X.C0LMG
    public final boolean LJIJJLI(int i) {
        DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ = LIZ();
        Intrinsics.checkNotNull(detailFeedDataExtensionLIZ);
        if (!detailFeedDataExtensionLIZ.supportMultiRequest()) {
            DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ2 = LIZ();
            Intrinsics.checkNotNull(detailFeedDataExtensionLIZ2);
            if (!detailFeedDataExtensionLIZ2.isRefreshing()) {
                DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ3 = LIZ();
                Intrinsics.checkNotNull(detailFeedDataExtensionLIZ3);
                if (!detailFeedDataExtensionLIZ3.isLoadingMore()) {
                    DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ4 = LIZ();
                    Intrinsics.checkNotNull(detailFeedDataExtensionLIZ4);
                    if (!detailFeedDataExtensionLIZ4.isLoadingLatest()) {
                        return false;
                    }
                }
            }
            return true;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 4 && i != 7) {
                    return false;
                }
                DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ5 = LIZ();
                Intrinsics.checkNotNull(detailFeedDataExtensionLIZ5);
                return detailFeedDataExtensionLIZ5.isLoadingMore();
            }
            DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ6 = LIZ();
            Intrinsics.checkNotNull(detailFeedDataExtensionLIZ6);
            return detailFeedDataExtensionLIZ6.isLoadingLatest();
        }
        DetailFeedDataExtension<?, ?> detailFeedDataExtensionLIZ7 = LIZ();
        Intrinsics.checkNotNull(detailFeedDataExtensionLIZ7);
        return detailFeedDataExtensionLIZ7.isRefreshing();
    }

    @Override // X.C0LMG
    public final boolean LJIIIIZZ(C0LO6 detailDeleteParam, String sourceKey) {
        Intrinsics.checkNotNullParameter(detailDeleteParam, "detailDeleteParam");
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        C0M38 c0m38 = (C0M38) this.d.getValue();
        if (c0m38 != null) {
            return c0m38.LIZIZ(detailDeleteParam, sourceKey);
        }
        return false;
    }

    public DetailFeedDataAbility(FragmentActivity detailActivity, DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailActivity, "detailActivity");
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = detailActivity;
        this.b = detailFeedContext;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(detailActivity, detailFeedContext, 9));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 176));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 175));
    }

    @Override // X.C0LMG
    public final boolean LJIILIIL(int i, String sourceKey, List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        C0M38 c0m38 = (C0M38) this.d.getValue();
        if (c0m38 != null) {
            return c0m38.LIZJ(i, sourceKey, awemeList);
        }
        return false;
    }

    @Override // X.C0LMG
    public final boolean LJJIII(int i, String sourceKey, List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        C0M38 c0m38 = (C0M38) this.d.getValue();
        if (c0m38 != null) {
            return c0m38.LIZ(i, sourceKey, awemeList);
        }
        return false;
    }
}
