package com.ss.android.ugc.aweme.bizmodule.ugcfeed.extension;

import X.C03WC;
import X.C0M0H;
import X.C0M0O;
import X.C0M2M;
import X.C0UTE;
import X.C1009520cGh;
import X.C100Q;
import X.C161B;
import X.C2387451IRg;
import X.InterfaceC1659530tB6;
import X.InterfaceC2264641Ddj;
import Y.AActionS610S0100000_52;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.base.NearbyUgcDetailApi;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailCircleState;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailFeedParam;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailReqMode;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailReqScene;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankAwemeExtension;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class NearbyUgcDetailDataExtension extends DetailFeedDataExtension<DetailFeedParam, List<? extends Aweme>> implements C0M2M {
    public static final C2387451IRg Companion = new Object() { // from class: X.1IRg
    };
    public int cursor;
    public boolean cursorReset;
    public boolean expiredToastShowed;
    public boolean hasLatest;
    public Integer hotTotalCount;
    public int initCursor;
    public boolean isLoadingLatest;
    public boolean isLoadingMore;
    public boolean isRefreshing;
    public Disposable loadMoreDisposable;
    public int sceneType;
    public InterfaceC2264641Ddj view;
    public boolean hasMore = true;
    public int pageSize = 20;
    public String extraParams = "";
    public NearbyUgcDetailReqScene feedReqScene = NearbyUgcDetailReqScene.COMMON;
    public NearbyUgcDetailReqMode feedReqMode = NearbyUgcDetailReqMode.ONLINE;
    public List<Aweme> awemeList = new ArrayList();
    public List<Aweme> hotFirstAwemeList = new ArrayList();
    public String hotVersion = "";
    public String expiredToastStr = "热点内容已更新，返回后可刷新";
    public int preloadThresholdCnt = 3;
    public NearbyUgcDetailCircleState offlineCircleState = NearbyUgcDetailCircleState.INIT_STATE;
    public List<Aweme> offlineHeadList = new ArrayList();
    public List<Aweme> offlineBodyList = new ArrayList();
    public List<Aweme> offlineTailList = new ArrayList();

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return this.hasLatest;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMore;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        return this.isLoadingLatest;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        return this.isLoadingMore;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        return this.isRefreshing;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        int i = this.preloadThresholdCnt;
        c0m0h.LIZIZ = i;
        c0m0h.LIZ = i - 1;
        return c0m0h;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
        this.isLoadingLatest = true;
        InterfaceC2264641Ddj interfaceC2264641Ddj = null;
        if (this.feedReqMode == NearbyUgcDetailReqMode.OFFLINE) {
            syncCircleStateAndAwemeList();
            InterfaceC2264641Ddj interfaceC2264641Ddj2 = this.view;
            if (interfaceC2264641Ddj2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
            } else {
                interfaceC2264641Ddj = interfaceC2264641Ddj2;
            }
            interfaceC2264641Ddj.onLoadLatestResult(this.awemeList, this.hasLatest);
        } else {
            InterfaceC2264641Ddj interfaceC2264641Ddj3 = this.view;
            if (interfaceC2264641Ddj3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
            } else {
                interfaceC2264641Ddj = interfaceC2264641Ddj3;
            }
            interfaceC2264641Ddj.onLoadLatestResult(this.awemeList, this.hasLatest);
        }
        this.isLoadingLatest = false;
    }

    private final void initObservers() {
        C0M0O c0m0o;
        PublishSubject<C0UTE> publishSubjectLJJIL;
        Disposable disposableSubscribe;
        InterfaceC1659530tB6 feedContextNullable = getDetailFeedContext().getFeedContextNullable();
        if ((feedContextNullable instanceof C0M0O) && (c0m0o = (C0M0O) feedContextNullable) != null && (publishSubjectLJJIL = c0m0o.LJJIL()) != null && (disposableSubscribe = publishSubjectLJJIL.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 429), 114), new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(191), 114))) != null) {
            C03WC.LIZIZ(disposableSubscribe, getActivity());
        }
    }

    private final Disposable onlineLoadMoreInner() {
        NearbyUgcDetailApi.RetrofitApi value = NearbyUgcDetailApi.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Disposable disposableSubscribe = value.getPoiAwemeFeed(this.sceneType, this.cursor, Integer.valueOf(this.pageSize), this.extraParams, this.hotVersion).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS610S0100000_52(this, 0)).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS936S0100000_52(this, 116), 114), new AConsumerS106S0100000_19((Function1) new ALambdaS936S0100000_52(this, 117), 114));
        if (disposableSubscribe != null) {
            C03WC.LIZIZ(disposableSubscribe, getActivity());
        }
        return disposableSubscribe;
    }

    private final void syncCircleStateAndAwemeList() {
        int i = C100Q.LIZIZ[this.offlineCircleState.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                this.awemeList.clear();
                this.awemeList.addAll(this.offlineTailList);
                this.awemeList.addAll(this.offlineHeadList);
                this.awemeList.addAll(this.offlineBodyList);
                this.awemeList.addAll(this.offlineTailList);
                this.offlineCircleState = NearbyUgcDetailCircleState.A_STATE;
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        this.awemeList.clear();
        this.awemeList.addAll(this.offlineHeadList);
        this.awemeList.addAll(this.offlineBodyList);
        this.awemeList.addAll(this.offlineTailList);
        this.awemeList.addAll(this.offlineHeadList);
        this.offlineCircleState = NearbyUgcDetailCircleState.C_STATE;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        Disposable disposable;
        this.isLoadingMore = true;
        int i = C100Q.LIZ[this.feedReqMode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                syncCircleStateAndAwemeList();
                InterfaceC2264641Ddj interfaceC2264641Ddj = this.view;
                if (interfaceC2264641Ddj == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("view");
                    interfaceC2264641Ddj = null;
                }
                interfaceC2264641Ddj.onLoadMoreResult(this.awemeList, this.hasMore);
                this.isLoadingMore = false;
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (this.loadMoreDisposable != null && (!r0.isDisposed()) && (disposable = this.loadMoreDisposable) != null) {
            disposable.dispose();
        }
        this.loadMoreDisposable = onlineLoadMoreInner();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
        C0M0O c0m0o;
        DmtStatusView statusView;
        this.isRefreshing = true;
        InterfaceC2264641Ddj interfaceC2264641Ddj = this.view;
        if (interfaceC2264641Ddj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            interfaceC2264641Ddj = null;
        }
        if ((interfaceC2264641Ddj instanceof C0M0O) && (c0m0o = (C0M0O) interfaceC2264641Ddj) != null && (statusView = c0m0o.getStatusView()) != null) {
            statusView.showLoading();
        }
        NearbyUgcDetailApi.RetrofitApi value = NearbyUgcDetailApi.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Disposable disposableSubscribe = value.getPoiAwemeFeed(this.sceneType, this.cursor, Integer.valueOf(this.pageSize), this.extraParams, this.hotVersion).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS610S0100000_52(this, 1)).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS936S0100000_52(this, 118), 114), new AConsumerS106S0100000_19((Function1) new ALambdaS936S0100000_52(this, 119), 114));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C03WC.LIZIZ(disposableSubscribe, getActivity());
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void syncAwemeListIndex() {
        /*
            r12 = this;
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r12.awemeList
            java.util.Iterator r11 = r0.iterator()
            r10 = 0
            r6 = 0
            r9 = 0
            r7 = 0
        La:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L85
            java.lang.Object r1 = r11.next()
            int r8 = r6 + 1
            if (r6 >= 0) goto L1b
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L1b:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            if (r7 == 0) goto L6c
            com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct r0 = X.C161B.LIZIZ(r1)
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.poi.model.RankInfoStruct r0 = r0.getRankInfo()
            if (r0 == 0) goto L6a
            java.lang.String r0 = r0.getRankPosition()
        L2f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L6c
            int r9 = r9 + 1
        L37:
            com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct r5 = X.C161B.LIZIZ(r1)
            if (r5 == 0) goto L5b
            com.ss.android.ugc.aweme.poi.model.NearbyHotRankAwemeExtension r4 = new com.ss.android.ugc.aweme.poi.model.NearbyHotRankAwemeExtension
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r12.awemeList
            int r0 = r0.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            r0 = 0
            java.lang.Integer.valueOf(r10)
            r4.<init>(r3, r2, r1, r0)
            r5.setAwemeExtension(r4)
        L5b:
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r12.awemeList
            int r0 = r0.size()
            int r0 = r0 + (-1)
            if (r6 != r0) goto L68
            r12.reverseUpdateTotalInHot(r6)
        L68:
            r6 = r8
            goto La
        L6a:
            r0 = 0
            goto L2f
        L6c:
            com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct r0 = X.C161B.LIZIZ(r1)
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.poi.model.RankInfoStruct r0 = r0.getRankInfo()
            if (r0 == 0) goto L83
            java.lang.String r7 = r0.getRankPosition()
        L7c:
            int r0 = r6 + (-1)
            r12.reverseUpdateTotalInHot(r0)
            r9 = 0
            goto L37
        L83:
            r7 = 0
            goto L7c
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.ugcfeed.extension.NearbyUgcDetailDataExtension.syncAwemeListIndex():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        NearbyUgcDetailFeedParam nearbyUgcDetailFeedParam;
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        PARAM feedParam = getFeedParam();
        if ((feedParam instanceof NearbyUgcDetailFeedParam) && (nearbyUgcDetailFeedParam = (NearbyUgcDetailFeedParam) feedParam) != null) {
            this.feedReqScene = nearbyUgcDetailFeedParam.getReqScene();
            this.sceneType = nearbyUgcDetailFeedParam.getNearbySceneType();
            this.initCursor = nearbyUgcDetailFeedParam.getInitCursor();
            this.cursor = nearbyUgcDetailFeedParam.getInitCursor();
            this.pageSize = nearbyUgcDetailFeedParam.getNearbyPageSize();
            this.extraParams = nearbyUgcDetailFeedParam.getExtraParams();
        }
        initObservers();
        return super.onInit(view);
    }

    private final void reverseUpdateTotalInHot(int i) {
        int iIntValue;
        NearbyHotRankAwemeExtension awemeExtension;
        Integer awemeIndexInHot;
        NearbyHotRankAwemeExtension awemeExtension2;
        NearbyHotRankAwemeExtension awemeExtension3;
        Integer awemeIndexInHot2;
        if (i < 0) {
            return;
        }
        NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ = C161B.LIZIZ(this.awemeList.get(i));
        if (nearbyHotRankPoiStructLIZIZ != null && (awemeExtension3 = nearbyHotRankPoiStructLIZIZ.getAwemeExtension()) != null && (awemeIndexInHot2 = awemeExtension3.getAwemeIndexInHot()) != null) {
            iIntValue = awemeIndexInHot2.intValue();
        } else {
            iIntValue = 0;
        }
        int i2 = iIntValue + 1;
        do {
            Aweme aweme = this.awemeList.get(i);
            NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ2 = C161B.LIZIZ(aweme);
            if (nearbyHotRankPoiStructLIZIZ2 != null && (awemeExtension2 = nearbyHotRankPoiStructLIZIZ2.getAwemeExtension()) != null) {
                awemeExtension2.setAwemeTotalInHot(Integer.valueOf(i2));
            }
            NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ3 = C161B.LIZIZ(aweme);
            if (nearbyHotRankPoiStructLIZIZ3 != null && (awemeExtension = nearbyHotRankPoiStructLIZIZ3.getAwemeExtension()) != null && (awemeIndexInHot = awemeExtension.getAwemeIndexInHot()) != null && awemeIndexInHot.intValue() == 0) {
                return;
            } else {
                i--;
            }
        } while (i >= 0);
    }

    public final void doOnNetError(Throwable th) {
        InterfaceC2264641Ddj interfaceC2264641Ddj = null;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (expiredVersion(Integer.valueOf(apiServerException.getErrorCode()), apiServerException.getErrorMsg())) {
                InterfaceC2264641Ddj interfaceC2264641Ddj2 = this.view;
                if (interfaceC2264641Ddj2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("view");
                } else {
                    interfaceC2264641Ddj = interfaceC2264641Ddj2;
                }
                interfaceC2264641Ddj.onLoadMoreResult(this.awemeList, false);
                return;
            }
        }
        Context contextP = getFeedContext().getContextP();
        if (contextP == null) {
            return;
        }
        InterfaceC2264641Ddj interfaceC2264641Ddj3 = this.view;
        if (interfaceC2264641Ddj3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        } else {
            interfaceC2264641Ddj = interfaceC2264641Ddj3;
        }
        interfaceC2264641Ddj.onLoadMoreResult(this.awemeList, this.hasMore);
        DmtToast.makeNegativeToast(contextP, "网络异常，请重试", 0).show();
    }

    public final void modifyReqInfo(PoiAwemeFeedResponse poiAwemeFeedResponse) {
        boolean z = true;
        if (poiAwemeFeedResponse.getHasMore() == 0) {
            if (this.initCursor > 0) {
                this.cursor = 0;
                this.cursorReset = true;
                return;
            } else {
                initOffline(false);
                return;
            }
        }
        if (this.cursorReset && poiAwemeFeedResponse.getNextCursor() >= this.initCursor) {
            if (poiAwemeFeedResponse.getNextCursor() > this.initCursor) {
                List<Aweme> list = this.awemeList;
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (hashSet.add(((Aweme) obj).getAid())) {
                        arrayList.add(obj);
                    }
                }
                this.awemeList.clear();
                this.awemeList.addAll(arrayList);
                syncAwemeListIndex();
            }
            if (poiAwemeFeedResponse.getHasMore() != 1) {
                z = false;
            }
            initOffline(z);
            return;
        }
        this.cursor = poiAwemeFeedResponse.getNextCursor();
    }

    private final void initOffline(boolean z) {
        C0M0O c0m0o;
        if (this.awemeList.size() <= 2) {
            this.hasMore = z;
            this.feedReqMode = NearbyUgcDetailReqMode.ONLINE;
            return;
        }
        if (this.awemeList.size() < 6) {
            this.preloadThresholdCnt = this.awemeList.size() / 2;
        }
        syncAwemeListIndex();
        this.offlineHeadList.addAll(this.awemeList.subList(0, this.preloadThresholdCnt));
        List<Aweme> list = this.offlineBodyList;
        List<Aweme> list2 = this.awemeList;
        list.addAll(list2.subList(this.preloadThresholdCnt, list2.size() - this.preloadThresholdCnt));
        List<Aweme> list3 = this.offlineTailList;
        List<Aweme> list4 = this.awemeList;
        list3.addAll(list4.subList(list4.size() - this.preloadThresholdCnt, this.awemeList.size()));
        this.hasMore = true;
        this.hasLatest = true;
        InterfaceC2264641Ddj interfaceC2264641Ddj = this.view;
        if (interfaceC2264641Ddj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            interfaceC2264641Ddj = null;
        }
        if ((interfaceC2264641Ddj instanceof C0M0O) && (c0m0o = (C0M0O) interfaceC2264641Ddj) != null) {
            c0m0o.LJJLIIIJJI(this.hasLatest);
        }
        this.feedReqMode = NearbyUgcDetailReqMode.OFFLINE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refreshAndLoadMore(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.ugcfeed.extension.NearbyUgcDetailDataExtension.refreshAndLoadMore(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final boolean expiredVersion(Integer num, String str) {
        if (num == null || num.intValue() != 10001) {
            return false;
        }
        Context contextP = getFeedContext().getContextP();
        if (contextP != null) {
            this.expiredToastShowed = true;
            if (str != null && C1009520cGh.LIZ(str)) {
                this.expiredToastStr = str;
            }
            DmtToast.makeNegativeToast(contextP, this.expiredToastStr, 0).show();
        }
        return true;
    }
}
