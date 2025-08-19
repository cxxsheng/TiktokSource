package com.ss.android.ugc.aweme.detail.operators;

import X.InterfaceC553750Lgw;
import bolts.Task;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.PoiNewsFeedResponse;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.api.PoiNewsApi;
import com.ss.android.ugc.aweme.poi.coi.model.PoiCoiRequestParams;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeList;
import com.ss.android.ugc.aweme.poi.model.PoiCityAwemeListModel;
import com.ss.android.ugc.aweme.poi.model.PoiFTaskModel;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateLabelStruct;
import com.ss.android.ugc.aweme.poi.rate.model.PoiRateFlowFeedRequestParams;
import com.ss.android.ugc.aweme.poi.rate.model.PoiSpuRateAwemeModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PoiDetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile PoiDetailPageOperatorServiceImpl LIZ;

    public static PoiDetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (PoiDetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PoiDetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("poi_multi_colums", new InterfaceC553750Lgw() { // from class: X.0lEK
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                C08HP.LIZ("PoiDetailPageOperatorServiceImpl poi_multi_colums");
                return new C16CY(abstractC1023460cdB);
            }
        });
        map.put("poi_detail_talent", new InterfaceC553750Lgw() { // from class: X.0lEJ
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C16CY(abstractC1023460cdB);
            }
        });
        map.put("from_poi_spu_rate_aweme_rn", new InterfaceC553750Lgw() { // from class: X.0lEM
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                C08HP.LIZ("PoiDetailPageOperatorServiceImpl from_poi_spu_rate_aweme_rn");
                String spuId = param.getSpuId();
                Intrinsics.checkNotNullExpressionValue(spuId, "getSpuId(...)");
                int pageSize = param.getPageSize();
                String poiId = param.getPoiId();
                Intrinsics.checkNotNullExpressionValue(poiId, "getPoiId(...)");
                return new C0Z3R<PoiSpuRateAwemeModel, BaseListPresenter<PoiSpuRateAwemeModel>>(spuId, pageSize, poiId, param.getRateType(), abstractC1023460cdB) { // from class: X.0GsS
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 10;
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        this.mPresenter.sendRequest(Integer.valueOf(i));
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        Intrinsics.checkNotNullParameter(spuId, "spuId");
                        Intrinsics.checkNotNullParameter(poiId, "poiId");
                        this.mModel = (abstractC1023460cdB == null || !(abstractC1023460cdB instanceof PoiSpuRateAwemeModel)) ? new PoiSpuRateAwemeModel(spuId, pageSize, poiId, i) : abstractC1023460cdB;
                        this.mPresenter = new BaseListPresenter();
                    }
                };
            }
        });
        map.put("poi_city_aweme", new InterfaceC553750Lgw() { // from class: X.0lEN
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                C08HP.LIZ("PoiDetailPageOperatorServiceImpl poi_city_aweme");
                String poiId = param.getPoiFeedParam().getPoiId();
                if (poiId == null) {
                    poiId = "";
                }
                return new C0Z3R<PoiCityAwemeListModel, BaseListPresenter<PoiCityAwemeListModel>>(abstractC1023460cdB, poiId) { // from class: X.0GsV
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 10;
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        Intrinsics.checkNotNullParameter(poiId, "poiId");
                        this.mModel = (abstractC1023460cdB == null || !(abstractC1023460cdB instanceof PoiCityAwemeListModel)) ? new PoiCityAwemeListModel(poiId) : abstractC1023460cdB;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        this.mPresenter.sendRequest(Integer.valueOf(i));
                    }
                };
            }
        });
        map.put("poi_rate_list", new InterfaceC553750Lgw() { // from class: X.0Z3W
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                C08HP.LIZ("PoiDetailPageOperatorServiceImpl poi_rate_list");
                return new C0Z3R<C410910Fx8, BaseListPresenter<C410910Fx8>>(abstractC1023460cdB) { // from class: X.0Gsf
                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        Intrinsics.checkNotNull(abstractC1023460cdB, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiRateListJediBridgeListModel");
                        this.mModel = abstractC1023460cdB;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        this.mPresenter.sendRequest(Integer.valueOf(i));
                    }
                };
            }
        });
        map.put("from_poi", new InterfaceC553750Lgw() { // from class: X.0Z3X
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                C08HP.LIZ("PoiDetailPageOperatorServiceImpl from_poi");
                return new C0Z3R<C410380FwH, BaseListPresenter<C410380FwH>>(abstractC1023460cdB) { // from class: X.0GsZ
                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        this.mModel = abstractC1023460cdB instanceof C410380FwH ? abstractC1023460cdB : new AbstractC1023460cdB<Aweme, PoiAwemeList>() { // from class: X.0FwH
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC1023460cdB
                            public final boolean isHasMore() {
                                T t2 = this.mData;
                                if (t2 != 0 && ((PoiAwemeList) t2).c == 1) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC1023460cdB
                            public final List<Aweme> getItems() {
                                T t2 = this.mData;
                                if (t2 == 0) {
                                    return null;
                                }
                                List<Aweme> list = ((PoiAwemeList) t2).b;
                                if (list != null) {
                                    return list;
                                }
                                return new ArrayList();
                            }

                            @Override // X.C0G80
                            public final boolean checkParams(Object... objArr) {
                                if (objArr != null && objArr.length == 4) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.AbstractC1023460cdB
                            public final boolean deleteItem(Aweme aweme) {
                                return C21629519e6.LIZIZ(getItems(), aweme, this.mNotifyListeners);
                            }

                            @Override // X.AbstractC1023460cdB
                            public final void refreshList(Object... objArr) {
                                C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC410770Fwu((String) objArr[1], 0, ((Integer) objArr[2]).intValue()), 0);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.poi.model.PoiAwemeList] */
                            @Override // X.AbstractC1023460cdB
                            public final void setItems(List<Aweme> list) {
                                if (this.mData == 0) {
                                    this.mData = new PoiAwemeList();
                                }
                                T t2 = this.mData;
                                ((PoiAwemeList) t2).c = 1;
                                ((PoiAwemeList) t2).b = list;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC1023460cdB
                            public final void loadMoreList(Object... objArr) {
                                int i;
                                String str = (String) objArr[1];
                                if (isDataEmpty()) {
                                    i = 0;
                                } else {
                                    i = ((PoiAwemeList) this.mData).d;
                                }
                                C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC410770Fwu(str, i, ((Integer) objArr[2]).intValue()), 0);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
                            @Override // X.C0G80
                            /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void handleData(com.ss.android.ugc.aweme.poi.model.PoiAwemeList r7) {
                                /*
                                    r6 = this;
                                    r5 = 1
                                    r4 = 0
                                    if (r7 == 0) goto L41
                                    java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r7.b
                                    if (r0 != 0) goto Ld
                                    java.util.ArrayList r0 = new java.util.ArrayList
                                    r0.<init>()
                                Ld:
                                    boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
                                    if (r0 != 0) goto L41
                                    r0 = 0
                                L14:
                                    r6.mIsNewDataEmpty = r0
                                    if (r0 != 0) goto L76
                                    java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r3 = r7.b
                                    if (r3 != 0) goto L21
                                    java.util.ArrayList r3 = new java.util.ArrayList
                                    r3.<init>()
                                L21:
                                    boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r3)
                                    if (r0 != 0) goto L43
                                    int r2 = r3.size()
                                L2b:
                                    if (r4 >= r2) goto L43
                                    com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r1 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
                                    java.lang.Object r0 = r3.get(r4)
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LLIIIZ(r0)
                                    r3.set(r4, r0)
                                    int r4 = r4 + 1
                                    goto L2b
                                L41:
                                    r0 = 1
                                    goto L14
                                L43:
                                    int r1 = r6.mListQueryType
                                    if (r1 == r5) goto L73
                                    r0 = 4
                                    if (r1 != r0) goto L7e
                                    T r0 = r6.mData
                                    com.ss.android.ugc.aweme.poi.model.PoiAwemeList r0 = (com.ss.android.ugc.aweme.poi.model.PoiAwemeList) r0
                                    java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r0.b
                                    if (r1 != 0) goto L57
                                    java.util.ArrayList r1 = new java.util.ArrayList
                                    r1.<init>()
                                L57:
                                    java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r7.b
                                    if (r0 != 0) goto L60
                                    java.util.ArrayList r0 = new java.util.ArrayList
                                    r0.<init>()
                                L60:
                                    r1.addAll(r0)
                                    T r2 = r6.mData
                                    com.ss.android.ugc.aweme.poi.model.PoiAwemeList r2 = (com.ss.android.ugc.aweme.poi.model.PoiAwemeList) r2
                                    int r1 = r2.c
                                    int r0 = r7.c
                                    r1 = r1 & r0
                                    r2.c = r1
                                    int r0 = r7.d
                                    r2.d = r0
                                    return
                                L73:
                                    r6.mData = r7
                                    return
                                L76:
                                    T r0 = r6.mData
                                    if (r0 == 0) goto L7e
                                    com.ss.android.ugc.aweme.poi.model.PoiAwemeList r0 = (com.ss.android.ugc.aweme.poi.model.PoiAwemeList) r0
                                    r0.c = r4
                                L7e:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C410380FwH.handleData(com.ss.android.ugc.aweme.poi.model.PoiAwemeList):void");
                            }
                        };
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        this.mPresenter.sendRequest(Integer.valueOf(i), feedParam.getPoiId(), Integer.valueOf(i2), Boolean.FALSE);
                    }
                };
            }
        });
        map.put("from_poi_detail", new InterfaceC553750Lgw() { // from class: X.0hoh
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                C08HP.LIZ("PoiDetailPageOperatorServiceImpl from_poi_detail");
                return new C16CZ(abstractC1023460cdB);
            }
        });
        map.put("rn_rank_list", new InterfaceC553750Lgw() { // from class: X.0lED
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C16CX(abstractC1023460cdB, param);
            }
        });
        map.put("poi_leaderboard", new InterfaceC553750Lgw() { // from class: X.0Z3T
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                C08HP.LIZ("PoiDetailPageOperatorServiceImpl poi_leaderboard");
                return new C0Z3E(abstractC1023460cdB);
            }
        });
        map.put("poi_page", new InterfaceC553750Lgw() { // from class: X.0lEG
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C16CY(abstractC1023460cdB);
            }
        });
        map.put("poi_rate", new InterfaceC553750Lgw() { // from class: X.0hof
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                C08HP.LIZ("PoiDetailPageOperatorServiceImpl poi_rate");
                return new C20777316Ca(abstractC1023460cdB);
            }
        });
        map.put("poi_map", new InterfaceC553750Lgw() { // from class: X.0Lh2
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<C0G2S, BaseListPresenter<C0G2S>>(abstractC1023460cdB) { // from class: X.0GsY
                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        this.mModel = abstractC1023460cdB instanceof C0G2S ? abstractC1023460cdB : null;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        this.mPresenter.sendRequest(Integer.valueOf(i));
                    }
                };
            }
        });
        map.put("poi_bottom_map", new InterfaceC553750Lgw() { // from class: X.0Lh3
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<C0G2R, BaseListPresenter<C0G2R>>(abstractC1023460cdB) { // from class: X.0Gsp
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 10;
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        this.mModel = abstractC1023460cdB instanceof C0G2R ? abstractC1023460cdB : new C0G2R();
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        PRESENTER presenter = this.mPresenter;
                        Object[] objArr = new Object[2];
                        objArr[0] = 4;
                        Object pagePoiId = feedParam.getPagePoiId();
                        if (pagePoiId == null) {
                            pagePoiId = "";
                        }
                        objArr[1] = pagePoiId;
                        presenter.sendRequest(objArr);
                    }
                };
            }
        });
        map.put("poi_new_page", new InterfaceC553750Lgw() { // from class: X.0Z3U
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                C08HP.LIZ("PoiDetailPageOperatorServiceImpl poi_new_page");
                return new C0Z3R<C410250Fw4, C897420Z2j>() { // from class: X.0Gso
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 10;
                    }

                    {
                        this.mModel = new C0Z3G<Aweme, PoiNewsFeedResponse>() { // from class: X.0Fw4
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC1023460cdB
                            public final List<Aweme> getItems() {
                                T t2 = this.mData;
                                if (t2 != 0) {
                                    return ((PoiNewsFeedResponse) t2).LJFF();
                                }
                                return null;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC1023460cdB
                            public final boolean isHasMore() {
                                if (((PoiNewsFeedResponse) this.mData).LIZLLL() == 1) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C0G80
                            public final boolean checkParams(Object... params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                if (params.length >= 2) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC1023460cdB
                            public final void loadMoreList(Object... params) {
                                int iLIZJ;
                                Intrinsics.checkNotNullParameter(params, "params");
                                T t2 = this.mData;
                                if (t2 == 0) {
                                    iLIZJ = 0;
                                } else {
                                    iLIZJ = ((PoiNewsFeedResponse) t2).LIZJ();
                                }
                                Object obj = params[1];
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                                PoiNewsApi.PoiNewsRetrofitApi poiNewsRetrofitApi = PoiNewsApi.LIZ;
                                boolean zIsLocationEnabled = SimpleLocationHelper.isLocationEnabled();
                                PoiNewsApi.LIZ.getPoiNewsList(zIsLocationEnabled ? 1 : 0, (String) obj, iLIZJ, 20).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC1023460cdB
                            public final void refreshList(Object... params) {
                                int iLIZJ;
                                Intrinsics.checkNotNullParameter(params, "params");
                                T t2 = this.mData;
                                if (t2 == 0) {
                                    iLIZJ = 0;
                                } else {
                                    iLIZJ = ((PoiNewsFeedResponse) t2).LIZJ();
                                }
                                Object obj = params[1];
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                                PoiNewsApi.PoiNewsRetrofitApi poiNewsRetrofitApi = PoiNewsApi.LIZ;
                                boolean zIsLocationEnabled = SimpleLocationHelper.isLocationEnabled();
                                PoiNewsApi.LIZ.getPoiNewsList(zIsLocationEnabled ? 1 : 0, (String) obj, iLIZJ, 20).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v6, types: [T, com.ss.android.ugc.aweme.feed.model.poi.PoiNewsFeedResponse] */
                            /* JADX WARN: Type inference failed for: r7v1, types: [T, com.ss.android.ugc.aweme.feed.model.poi.PoiNewsFeedResponse] */
                            @Override // X.C0G80
                            public final void handleData(Object obj) {
                                List<Aweme> listLJFF;
                                ?? r7 = (PoiNewsFeedResponse) obj;
                                if (r7 != 0) {
                                    EventBusWrapper.post(new C410460FwP(r7.LIZIZ(), r7.LJ()));
                                    int i = this.mListQueryType;
                                    if (i != 1) {
                                        if (i != 4) {
                                            this.mData = r7;
                                            return;
                                        }
                                        PoiNewsFeedResponse poiNewsFeedResponse = (PoiNewsFeedResponse) this.mData;
                                        if (poiNewsFeedResponse == null || (listLJFF = poiNewsFeedResponse.LJFF()) == null) {
                                            return;
                                        }
                                        List<Aweme> listLJFF2 = r7.LJFF();
                                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                                        for (Aweme aweme : listLJFF) {
                                            if (aweme.getAid() != null && !CollectionsKt___CollectionsKt.contains(linkedHashSet, aweme.getAid())) {
                                                String aid = aweme.getAid();
                                                if (aid == null) {
                                                    aid = "";
                                                }
                                                linkedHashSet.add(aid);
                                            }
                                        }
                                        if (listLJFF2 != null) {
                                            for (Aweme aweme2 : listLJFF2) {
                                                if (aweme2.getAid() != null && !CollectionsKt___CollectionsKt.contains(linkedHashSet, aweme2.getAid())) {
                                                    String aid2 = aweme2.getAid();
                                                    Intrinsics.checkNotNull(aid2);
                                                    linkedHashSet.add(aid2);
                                                    listLJFF.add(aweme2);
                                                }
                                            }
                                        }
                                        this.mData = PoiNewsFeedResponse.LIZ(r7, listLJFF);
                                        return;
                                    }
                                    this.mData = r7;
                                }
                            }
                        };
                        this.mPresenter = new C0Z3F<C410250Fw4, Aweme>() { // from class: X.0Z2j
                            @Override // X.C0Z3F
                            public final List<Aweme> getAwemeList() {
                                AbstractC1023460cdB abstractC1023460cdB2 = (AbstractC1023460cdB) this.mModel;
                                if (abstractC1023460cdB2 != null) {
                                    return abstractC1023460cdB2.getItems();
                                }
                                return null;
                            }

                            @Override // X.C0Z3F
                            public final List<Aweme> getItems() {
                                AbstractC1023460cdB abstractC1023460cdB2 = (AbstractC1023460cdB) this.mModel;
                                if (abstractC1023460cdB2 != null) {
                                    return abstractC1023460cdB2.getItems();
                                }
                                return null;
                            }

                            @Override // X.C0Z3F
                            public final String LJJJLZIJ(Aweme aweme) {
                                Aweme aweme2 = aweme;
                                if (aweme2 == null) {
                                    return "";
                                }
                                String strLIZIZ = C16EO.LIZIZ(aweme2);
                                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAid(...)");
                                return strLIZIZ;
                            }
                        };
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        this.mPresenter.sendRequest(Integer.valueOf(i), feedParam.getCityCode());
                    }
                };
            }
        });
        map.put("from_fe_to_feed", new InterfaceC553750Lgw() { // from class: X.0lEL
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (!param.needCache()) {
                    return new C20777516Cc(param);
                }
                return new C20777716Ce(param);
            }
        });
        map.put("poi_rate_flow_feed", new InterfaceC553750Lgw() { // from class: X.0hog
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(final FeedParam param, final AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                C08HP.LIZ("PoiDetailPageOperatorServiceImpl poi_rate_flow_feed");
                return new C0Z3R<C207642166z, BaseListPresenter<C207642166z>>(abstractC1023460cdB, param) { // from class: X.16Cb
                    public final FeedParam a;

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 10;
                    }

                    /* JADX WARN: Type inference failed for: r0v3, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.a = param;
                        this.mModel = (!(abstractC1023460cdB instanceof C207642166z) || abstractC1023460cdB == null) ? new C207642166z(0) : abstractC1023460cdB;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        int type;
                        long id;
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        PoiFeedParam poiFeedParam = this.a.getPoiFeedParam();
                        Intrinsics.checkNotNullExpressionValue(poiFeedParam, "getPoiFeedParam(...)");
                        String poiId = poiFeedParam.getPoiId();
                        if (poiId == null) {
                            poiId = "";
                        }
                        PoiTagRateLabelStruct labelStruct = poiFeedParam.getLabelStruct();
                        if (labelStruct != null) {
                            type = labelStruct.getType();
                        } else {
                            type = 0;
                        }
                        PoiTagRateLabelStruct labelStruct2 = poiFeedParam.getLabelStruct();
                        if (labelStruct2 != null) {
                            id = labelStruct2.getId();
                        } else {
                            id = 0;
                        }
                        this.mPresenter.sendRequest(4, new PoiRateFlowFeedRequestParams(poiId, type, id));
                    }
                };
            }
        });
        map.put("poi_trade_goods_dou", new InterfaceC553750Lgw() { // from class: X.0lEO
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                PoiFeedParam poiFeedParam = param.getPoiFeedParam();
                Intrinsics.checkNotNullExpressionValue(poiFeedParam, "getPoiFeedParam(...)");
                String poiId = param.getPoiId();
                String str = "";
                if (poiId == null) {
                    poiId = "";
                }
                String awemeId = poiFeedParam.getAwemeId();
                if (awemeId == null) {
                    awemeId = "";
                }
                int sceneType = param.getSceneType();
                String douCityCode = param.getDouCityCode();
                if (douCityCode == null) {
                    douCityCode = "";
                }
                String rankCode = poiFeedParam.getRankCode();
                String extraParams = poiFeedParam.getExtraParams();
                if (extraParams == null) {
                    extraParams = "";
                }
                String mTradeSortRes = poiFeedParam.getMTradeSortRes();
                if (mTradeSortRes != null) {
                    str = mTradeSortRes;
                }
                return new C20777816Cf(poiId, awemeId, sceneType, douCityCode, rankCode, extraParams, str, abstractC1023460cdB);
            }
        });
        map.put("poi_coi_page", new InterfaceC553750Lgw() { // from class: X.0lEB
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(final FeedParam param, final AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<C166N, BaseListPresenter<C166N>>(abstractC1023460cdB, param) { // from class: X.0mYg
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 10;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.mModel = (!(abstractC1023460cdB instanceof C166N) || abstractC1023460cdB == null) ? new C166N() : abstractC1023460cdB;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        PoiFeedParam poiFeedParam = feedParam.getPoiFeedParam();
                        Intrinsics.checkNotNullExpressionValue(poiFeedParam, "getPoiFeedParam(...)");
                        PRESENTER presenter = this.mPresenter;
                        Object[] objArr = new Object[2];
                        objArr[0] = Integer.valueOf(i);
                        String poiId = poiFeedParam.getPoiId();
                        String str = "";
                        if (poiId == null) {
                            poiId = "";
                        }
                        String awemeId = poiFeedParam.getAwemeId();
                        if (awemeId != null) {
                            str = awemeId;
                        }
                        objArr[1] = new PoiCoiRequestParams(poiId, str);
                        presenter.sendRequest(objArr);
                    }
                };
            }
        });
        map.put("lifeservice_task_page", new InterfaceC553750Lgw() { // from class: X.0lEC
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(final FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<PoiFTaskModel, BaseListPresenter<PoiFTaskModel>>(param) { // from class: X.0mYh
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 10;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.mModel = new PoiFTaskModel();
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        this.mPresenter.sendRequest(Integer.valueOf(i), Boolean.valueOf(Intrinsics.areEqual(feedParam.getPoiFeedParam().getFTask(), "life_order")));
                    }
                };
            }
        });
        map.put("poi_ugc_flow_feed", new InterfaceC553750Lgw() { // from class: X.0lEH
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C16CY(abstractC1023460cdB);
            }
        });
        map.put("from_poi_collection_video_detail", new InterfaceC553750Lgw() { // from class: X.0Z3V
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                C08HP.LIZ("PoiDetailPageOperatorServiceImpl from_poi_collection_video_detail");
                return new C0Z3R<C410290Fw8, BaseListPresenter<C410290Fw8>>(abstractC1023460cdB, param) { // from class: X.0GsW
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 10;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.mModel = (!(abstractC1023460cdB instanceof C410290Fw8) || abstractC1023460cdB == null) ? new C0Z3G<Aweme, C207527162o>() { // from class: X.0Fw8
                            @Override // X.C0G80
                            public final boolean checkParams(Object... params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                return true;
                            }

                            @Override // X.AbstractC1023460cdB
                            public final boolean isHasMore() {
                                return false;
                            }

                            @Override // X.AbstractC1023460cdB
                            public final void loadMoreList(Object... params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.AbstractC1023460cdB
                            public final void refreshList(Object... params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC1023460cdB
                            public final List<Aweme> getItems() {
                                boolean z;
                                C207527162o c207527162o;
                                List<Aweme> listLIZIZ;
                                Aweme aweme;
                                List<Aweme> listLIZIZ2;
                                C207527162o c207527162o2 = (C207527162o) this.mData;
                                if (c207527162o2 != null && (listLIZIZ2 = c207527162o2.LIZIZ()) != null && (!listLIZIZ2.isEmpty())) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z || (c207527162o = (C207527162o) this.mData) == null || (listLIZIZ = c207527162o.LIZIZ()) == null || (aweme = listLIZIZ.get(0)) == null) {
                                    return null;
                                }
                                return CollectionsKt__CollectionsKt.mutableListOf(aweme);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.C0G80
                            public final void handleData(Object obj) {
                                List<Aweme> listLIZIZ;
                                C207527162o c207527162o;
                                List<Aweme> listLIZIZ2;
                                Aweme aweme;
                                super.handleData(obj);
                                C207527162o c207527162o2 = (C207527162o) this.mData;
                                if (c207527162o2 != null && (listLIZIZ = c207527162o2.LIZIZ()) != null && (!listLIZIZ.isEmpty()) && 1 != 0 && (c207527162o = (C207527162o) this.mData) != null && (listLIZIZ2 = c207527162o.LIZIZ()) != null && (aweme = listLIZIZ2.get(0)) != null) {
                                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(aweme.getAid());
                                    sb.append("10");
                                    iRequestIdServiceLJ.LIZJ(0, StringBuilderCache.release(sb), null);
                                }
                            }
                        } : abstractC1023460cdB;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        this.mPresenter.sendRequest(Integer.valueOf(i));
                    }
                };
            }
        });
        map.put("album_page", new InterfaceC553750Lgw() { // from class: X.0lEI
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C16CY(abstractC1023460cdB);
            }
        });
        return map;
    }
}
