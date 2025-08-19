package com.ss.android.ugc.aweme.trends.viewModel;

import X.C0G0D;
import X.C513260Jxp;
import X.C774880ULb;
import X.InterfaceC2264641Ddj;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import com.ss.android.ugc.aweme.trends.network.TrendsAwemeList;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailFeedParam;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailNetworkState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TrendsDetailAwemeSharedExtension extends DetailFeedDataExtension<TrendsDetailFeedParam, TrendsDetailAwemeViewModel> {
    public TrendsDetailAwemeDataExtension fallbackExtension;
    public boolean hasMore = true;
    public Request curRequest = Request.NONE;

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Request {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Request[] $VALUES;
        public static final Request LOADMORE;
        public static final Request NONE;
        public static final Request REFRESH;

        public static EnumEntries<Request> getEntries() {
            return $ENTRIES;
        }

        public static Request[] values() {
            return (Request[]) $VALUES.clone();
        }

        static {
            Request request = new Request("NONE", 0);
            NONE = request;
            Request request2 = new Request("REFRESH", 1);
            REFRESH = request2;
            Request request3 = new Request("LOADMORE", 2);
            LOADMORE = request3;
            Request[] requestArr = {request, request2, request3};
            $VALUES = requestArr;
            $ENTRIES = EnumEntriesKt.enumEntries(requestArr);
        }

        public static Request valueOf(String str) {
            return (Request) Enum.valueOf(Request.class, str);
        }

        public Request(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        Boolean boolValueOf;
        if (getInjectData() != null) {
            return this.hasMore;
        }
        TrendsDetailAwemeDataExtension trendsDetailAwemeDataExtension = this.fallbackExtension;
        if (trendsDetailAwemeDataExtension != null) {
            boolValueOf = Boolean.valueOf(trendsDetailAwemeDataExtension.hasMore());
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        TrendsDetailAwemeViewModel injectData = getInjectData();
        if (injectData != null) {
            if (isLoadingMore()) {
                return;
            }
            this.curRequest = Request.LOADMORE;
            injectData.cl1(true);
            return;
        }
        TrendsDetailAwemeDataExtension trendsDetailAwemeDataExtension = this.fallbackExtension;
        if (trendsDetailAwemeDataExtension != null) {
            trendsDetailAwemeDataExtension.loadMore();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
        TrendsDetailAwemeViewModel injectData = getInjectData();
        if (injectData != null) {
            if (isRefreshing()) {
                return;
            }
            this.curRequest = Request.REFRESH;
            injectData.cl1(false);
            return;
        }
        TrendsDetailAwemeDataExtension trendsDetailAwemeDataExtension = this.fallbackExtension;
        if (trendsDetailAwemeDataExtension != null) {
            trendsDetailAwemeDataExtension.refresh();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        Boolean boolValueOf;
        TrendsDetailAwemeViewModel injectData = getInjectData();
        if (injectData != null) {
            if (this.curRequest == Request.LOADMORE && injectData.f.getValue() == TrendsDetailNetworkState.Loading) {
                return true;
            }
            return false;
        }
        TrendsDetailAwemeDataExtension trendsDetailAwemeDataExtension = this.fallbackExtension;
        if (trendsDetailAwemeDataExtension != null) {
            boolValueOf = Boolean.valueOf(trendsDetailAwemeDataExtension.isLoadingMore());
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        Boolean boolValueOf;
        TrendsDetailAwemeViewModel injectData = getInjectData();
        if (injectData != null) {
            if (this.curRequest == Request.REFRESH && injectData.f.getValue() == TrendsDetailNetworkState.Loading) {
                return true;
            }
            return false;
        }
        TrendsDetailAwemeDataExtension trendsDetailAwemeDataExtension = this.fallbackExtension;
        if (trendsDetailAwemeDataExtension != null) {
            boolValueOf = Boolean.valueOf(trendsDetailAwemeDataExtension.isRefreshing());
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    public final void onRequestError() {
        int i = C774880ULb.LIZ[this.curRequest.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    getDetailPageView().showLoadMoreError(null);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            getDetailPageView().showLoadError(null);
        }
    }

    public final void onRequestLoading() {
        int i = C774880ULb.LIZ[this.curRequest.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    getDetailPageView().showLoadMoreLoading();
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            getDetailPageView().showLoading();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        List<FlashMobItem> items;
        TrendsDetailAwemeViewModel injectData = getInjectData();
        ArrayList arrayList = null;
        if (injectData != null) {
            TrendsAwemeList value = injectData.e.getValue();
            if (value != null && (items = value.getItems()) != null) {
                arrayList = new ArrayList();
                Iterator<T> it = items.iterator();
                while (it.hasNext()) {
                    Aweme aweme = ((FlashMobItem) it.next()).getAweme();
                    if (aweme != null) {
                        arrayList.add(aweme);
                    }
                }
            }
            return arrayList;
        }
        TrendsDetailAwemeDataExtension trendsDetailAwemeDataExtension = this.fallbackExtension;
        if (trendsDetailAwemeDataExtension == null) {
            return null;
        }
        return trendsDetailAwemeDataExtension.initData();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        TrendsDetailAwemeViewModel injectData = getInjectData();
        if (injectData != null) {
            injectData.e.observe(getDetailPageView().getFragment(), new C513260Jxp(new ALambdaS903S0100000_19(this, 659)));
            injectData.f.observe(getDetailPageView().getFragment(), new C513260Jxp(new ALambdaS912S0100000_28(this, 626)));
            return true;
        }
        TrendsDetailAwemeDataExtension trendsDetailAwemeDataExtension = new TrendsDetailAwemeDataExtension();
        trendsDetailAwemeDataExtension.setContext(getDetailFeedContext());
        trendsDetailAwemeDataExtension.onInit(view);
        this.fallbackExtension = trendsDetailAwemeDataExtension;
        return true;
    }

    public final void onLoadMoreSuccess(TrendsAwemeList trendsAwemeList) {
        ArrayList arrayList;
        List<FlashMobItem> items;
        Boolean boolValueOf = null;
        if (trendsAwemeList != null && (items = trendsAwemeList.getItems()) != null) {
            arrayList = new ArrayList();
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((FlashMobItem) it.next()).getAweme();
                if (aweme != null) {
                    arrayList.add(aweme);
                }
            }
        } else {
            arrayList = null;
            if (trendsAwemeList != null) {
            }
            this.hasMore = C0G0D.LIZLLL(boolValueOf);
            getDetailPageView().onLoadMoreResult(arrayList, this.hasMore);
        }
        boolValueOf = Boolean.valueOf(trendsAwemeList.isHasMore());
        this.hasMore = C0G0D.LIZLLL(boolValueOf);
        getDetailPageView().onLoadMoreResult(arrayList, this.hasMore);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRefreshSuccess(com.ss.android.ugc.aweme.trends.network.TrendsAwemeList r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 == 0) goto L28
            java.util.List r0 = r5.getItems()
            if (r0 == 0) goto L28
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r0.iterator()
        L12:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem r0 = (com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L12
            r2.add(r0)
            goto L12
        L28:
            r2 = r3
        L29:
            r1 = 1
            if (r2 == 0) goto L5a
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L36:
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 == 0) goto L58
            if (r5 == 0) goto L46
            boolean r0 = r5.isHasMore()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        L46:
            boolean r0 = X.C0G0D.LIZLLL(r3)
            if (r0 == 0) goto L58
        L4c:
            r4.hasMore = r1
            X.1Ddj r1 = r4.getDetailPageView()
            boolean r0 = r4.hasMore
            r1.onRefreshResult(r2, r0)
            return
        L58:
            r1 = 0
            goto L4c
        L5a:
            r0 = r3
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeSharedExtension.onRefreshSuccess(com.ss.android.ugc.aweme.trends.network.TrendsAwemeList):void");
    }
}
