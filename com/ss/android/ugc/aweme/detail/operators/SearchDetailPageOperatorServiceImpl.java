package com.ss.android.ugc.aweme.detail.operators;

import X.C554480Li7;
import X.InterfaceC1351250l9s;
import X.InterfaceC553750Lgw;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.detail.experiment.SearchDetailRestoreFallbackExperiment;
import com.ss.android.ugc.aweme.detail.model.DetailCityCardModel;
import com.ss.android.ugc.aweme.detail.model.DetailSearchLynxUserModel;
import com.ss.android.ugc.aweme.detail.model.SearchPOIModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeedList;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedPresenter;
import com.ss.android.ugc.aweme.feed.helper.citycard.CityCardVideoMaskHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.legacy.api.IC2HubbleService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchDetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile SearchDetailPageOperatorServiceImpl LIZJ;
    public final HashSet<String> LIZ = (HashSet) SearchDetailRestoreFallbackExperiment.LIZ.getValue();
    public final C554480Li7 LIZIZ = new InterfaceC1351250l9s() { // from class: X.0Li7
        @Override // X.InterfaceC1351250l9s
        public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
            Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        }

        @Override // X.InterfaceC1351250l9s
        public final /* synthetic */ boolean cannotLoadLatest() {
            return false;
        }

        @Override // X.InterfaceC1351250l9s
        public final /* synthetic */ boolean cannotLoadMore() {
            return false;
        }

        @Override // X.InterfaceC1351250l9s
        public final boolean deleteItem(String aid) {
            Intrinsics.checkNotNullParameter(aid, "aid");
            return false;
        }

        @Override // X.InterfaceC1351250l9s
        public final /* synthetic */ boolean deleteItemByUid(String str) {
            return false;
        }

        @Override // X.InterfaceC1351250l9s
        public final int getPageType(int i) {
            return 0;
        }

        @Override // X.InterfaceC1351250l9s
        public final /* synthetic */ boolean inOriginState() {
            return true;
        }

        @Override // X.InterfaceC1351250l9s
        public final boolean init(Fragment owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return false;
        }

        @Override // X.InterfaceC1351250l9s
        public final boolean isDataEmpty() {
            return true;
        }

        @Override // X.InterfaceC1351250l9s
        public final /* synthetic */ boolean isHasMore() {
            return true;
        }

        @Override // X.InterfaceC1351250l9s
        public final /* synthetic */ boolean isLoadMoreWhileDelete() {
            return false;
        }

        @Override // X.InterfaceC1351250l9s
        public final boolean isLoading() {
            return false;
        }

        @Override // X.InterfaceC1351250l9s
        public final void request(int i, FeedParam feedParam, int i2, boolean z) {
            Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        }

        @Override // X.InterfaceC1351250l9s
        public final void unInit() {
        }

        @Override // X.InterfaceC1351250l9s
        public final Object getViewModel() {
            return 0;
        }
    };

    public static SearchDetailPageOperatorServiceImpl LIZIZ() {
        if (LIZJ == null) {
            synchronized (SearchDetailPageOperatorServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchDetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("from_search", new InterfaceC553750Lgw() { // from class: X.0Z2p
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, final AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (abstractC1023460cdB instanceof AbstractC888220Ym9) {
                    return new C888180Ym5((AbstractC888220Ym9) abstractC1023460cdB);
                }
                return new InterfaceC1351250l9s(abstractC1023460cdB) { // from class: X.0Z58
                    public final AbstractC1023460cdB a;
                    public final BaseListPresenter b;

                    @Override // X.InterfaceC1351250l9s
                    public final boolean cannotLoadLatest() {
                        return false;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final boolean cannotLoadMore() {
                        return false;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final boolean deleteItem(String str) {
                        return false;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final /* synthetic */ boolean deleteItemByUid(String str) {
                        return false;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 9;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final boolean inOriginState() {
                        return false;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final boolean init(Fragment fragment) {
                        return true;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final /* synthetic */ boolean isHasMore() {
                        return true;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final /* synthetic */ boolean isLoadMoreWhileDelete() {
                        return false;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final Object getViewModel() {
                        return this.a;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final boolean isDataEmpty() {
                        return this.a.isDataEmpty();
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final boolean isLoading() {
                        return this.b.isLoading();
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final void unInit() {
                        this.b.unBindView();
                        this.b.unBindModel();
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final void bindView(InterfaceC2264641Ddj interfaceC2264641Ddj) {
                        this.b.LJJ(interfaceC2264641Ddj);
                        this.b.LJJJJL(interfaceC2264641Ddj);
                        this.b.bindModel(this.a);
                    }

                    {
                        BaseListPresenter c0z59;
                        if (abstractC1023460cdB == null) {
                            this.a = new C0Z5S();
                            this.b = new C0Z57();
                            return;
                        }
                        this.a = abstractC1023460cdB;
                        if (abstractC1023460cdB instanceof C897160Z1j) {
                            c0z59 = new C0Z54();
                            c0z59.bindModel((AbstractC897200Z1n) abstractC1023460cdB);
                        } else {
                            C0Z59 c0z592 = new C0Z59();
                            if (abstractC1023460cdB instanceof C0Z5R) {
                                c0z592.bindModel(abstractC1023460cdB);
                            }
                            c0z59 = new C0Z59();
                        }
                        this.b = c0z59;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        if (this.b.getModel() instanceof AbstractC897200Z1n) {
                            ((AbstractC897200Z1n) this.b.getModel()).LJJJLZIJ(feedParam);
                        }
                        C0Z5K c0z5k = new C0Z5K(i);
                        c0z5k.LIZ.LJIIIZ = false;
                        Intrinsics.checkNotNull(c0z5k, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
                        C0Z5N c0z5n = c0z5k.LIZ;
                        BaseListPresenter baseListPresenter = this.b;
                        if (baseListPresenter instanceof C0Z57) {
                            ((C0Z57) baseListPresenter).LJJLIIIJJI(c0z5n);
                        } else if (baseListPresenter instanceof C0Z59) {
                            ((C0Z59) baseListPresenter).LJJLIIIJJI(c0z5n);
                        } else {
                            baseListPresenter.sendRequest(Integer.valueOf(i));
                        }
                    }
                };
            }
        });
        map.put("from_search_mix", new InterfaceC553750Lgw() { // from class: X.0Z2c
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (abstractC1023460cdB instanceof AbstractC888220Ym9) {
                    return new C888180Ym5((AbstractC888220Ym9) abstractC1023460cdB);
                }
                if (MixSearchReRankExperiment.LIZ() && (abstractC1023460cdB instanceof SearchInnerReRankModel)) {
                    return new C897330Z2a(abstractC1023460cdB);
                }
                if (abstractC1023460cdB instanceof C410040Fvj) {
                    return new C897330Z2a(abstractC1023460cdB);
                }
                return null;
            }
        });
        map.put("from_search_topic_list", new InterfaceC553750Lgw() { // from class: X.0Z2t
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3B(abstractC1023460cdB);
            }
        });
        map.put("from_search_live", new InterfaceC553750Lgw() { // from class: X.0Z2U
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (abstractC1023460cdB instanceof AbstractC888220Ym9) {
                    return new C888180Ym5((AbstractC888220Ym9) abstractC1023460cdB);
                }
                if (abstractC1023460cdB instanceof C888660Ymr) {
                    return new C0Z2P((C888660Ymr) abstractC1023460cdB);
                }
                return new C0Z2S(abstractC1023460cdB);
            }
        });
        map.put("from_search_poi", new InterfaceC553750Lgw() { // from class: X.0Z2u
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, final AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z33<SearchPOIModel, C0Z35>(abstractC1023460cdB) { // from class: X.0Z32
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 9;
                    }

                    {
                        this.mModel = abstractC1023460cdB instanceof SearchPOIModel ? abstractC1023460cdB : null;
                        this.mPresenter = new C0Z36<SearchPOIModel>() { // from class: X.0Z35
                        };
                    }
                };
            }
        });
        map.put("from_rn_search", new InterfaceC553750Lgw() { // from class: X.0Z2v
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3A(abstractC1023460cdB);
            }
        });
        map.put("from_search_commodity", new InterfaceC553750Lgw() { // from class: X.0Z2n
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (abstractC1023460cdB instanceof AbstractC901320ZHj) {
                    return new C901360ZHn((AbstractC901320ZHj) abstractC1023460cdB);
                }
                ECSearchHybridService.LIZ.getClass();
                ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
                if (eCSearchHybridServiceLIZ != null) {
                    return eCSearchHybridServiceLIZ.LJJIJ(abstractC1023460cdB);
                }
                return null;
            }
        });
        map.put("from_search_photo", new InterfaceC553750Lgw() { // from class: X.0Z2Y
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (abstractC1023460cdB instanceof C888660Ymr) {
                    return new C888690Ymu((C888660Ymr) abstractC1023460cdB);
                }
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ != null) {
                    return ecommerceServiceLIZIZ.LJJIJIIJIL(abstractC1023460cdB);
                }
                return null;
            }
        });
        map.put("from_search_module_detail", new InterfaceC553750Lgw() { // from class: X.0Z2m
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (abstractC1023460cdB instanceof AbstractC901320ZHj) {
                    return new C901360ZHn((AbstractC901320ZHj) abstractC1023460cdB);
                }
                if (abstractC1023460cdB instanceof AbstractC888220Ym9) {
                    return new C888180Ym5((AbstractC888220Ym9) abstractC1023460cdB);
                }
                return null;
            }
        });
        map.put("from_search_mix_live", new InterfaceC553750Lgw() { // from class: X.0Z2k
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C897400Z2h(abstractC1023460cdB);
            }
        });
        map.put("from_search_mix_user_bubble", new InterfaceC553750Lgw() { // from class: X.0Z2l
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C897390Z2g(abstractC1023460cdB);
            }
        });
        map.put("from_topic_detail", new InterfaceC553750Lgw() { // from class: X.0Z2V
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (abstractC1023460cdB instanceof C888660Ymr) {
                    return new C0Z2Q((C888660Ymr) abstractC1023460cdB) { // from class: X.0Z2O
                        @Override // X.InterfaceC1351250l9s
                        public final int getPageType(int i) {
                            return 5;
                        }

                        {
                            Intrinsics.checkNotNullParameter(model, "model");
                            this.a = model.a;
                            this.b = new SearchGeneralFeedPresenter<C882390Yck>(model.b) { // from class: X.0Z2N
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(context);
                                    Intrinsics.checkNotNullParameter(context, "context");
                                }
                            };
                        }

                        @Override // X.InterfaceC1351250l9s
                        public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                            Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                            SearchGeneralFeedPresenter searchGeneralFeedPresenter = this.b;
                            if (searchGeneralFeedPresenter != null) {
                                searchGeneralFeedPresenter.sendRequest(Integer.valueOf(i), feedParam);
                            }
                        }
                    };
                }
                return null;
            }
        });
        map.put("from_experience_detail", new InterfaceC553750Lgw() { // from class: X.0Z2o
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (abstractC1023460cdB instanceof AbstractC888220Ym9) {
                    return new C888180Ym5((AbstractC888220Ym9) abstractC1023460cdB);
                }
                return null;
            }
        });
        map.put("from_search_lynx_user", new InterfaceC553750Lgw() { // from class: X.0Z2q
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<DetailSearchLynxUserModel, C897410Z2i>(param.getIds()) { // from class: X.0Gsq
                    public final String a;

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 9;
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final boolean init(Fragment owner) {
                        Intrinsics.checkNotNullParameter(owner, "owner");
                        return true;
                    }

                    {
                        String strRelease;
                        if (TextUtils.isEmpty(str)) {
                            strRelease = "";
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('[');
                            sb.append(str);
                            sb.append(']');
                            strRelease = StringBuilderCache.release(sb);
                        }
                        this.a = strRelease;
                        this.mModel = new DetailSearchLynxUserModel();
                        this.mPresenter = new C0Z3F<DetailSearchLynxUserModel, Aweme>() { // from class: X.0Z2i
                            @Override // X.C0Z3F
                            public final List<Aweme> getItems() {
                                return getAwemeList();
                            }

                            @Override // X.C0Z3F
                            public final List<Aweme> getAwemeList() {
                                List items;
                                ArrayList arrayList = new ArrayList();
                                AbstractC1023460cdB abstractC1023460cdB2 = (AbstractC1023460cdB) this.mModel;
                                if (abstractC1023460cdB2 != null && (items = abstractC1023460cdB2.getItems()) != null && !items.isEmpty()) {
                                    arrayList.addAll(items);
                                }
                                return arrayList;
                            }

                            @Override // X.C0Z3F
                            public final String LJJJLZIJ(Aweme aweme) {
                                String strLIZIZ = C16EO.LIZIZ(aweme);
                                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAid(...)");
                                return strLIZIZ;
                            }
                        };
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        if (i == 1) {
                            this.mPresenter.sendRequest(Integer.valueOf(i), this.a, feedParam.getPushParams(), feedParam.getEventType());
                        }
                    }
                };
            }
        });
        map.put("from_city_card", new InterfaceC553750Lgw() { // from class: X.0Z2r
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, final AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z33<DetailCityCardModel, C0Z37>(abstractC1023460cdB) { // from class: X.0Z34
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 9;
                    }

                    {
                        CityCardVideoMaskHelper.LJIIIZ = null;
                        this.mModel = abstractC1023460cdB instanceof DetailCityCardModel ? abstractC1023460cdB : null;
                        this.mPresenter = new C0Z36<DetailCityCardModel>() { // from class: X.0Z37
                        };
                    }
                };
            }
        });
        map.put("from_search_compilation", new InterfaceC553750Lgw() { // from class: X.0Z2s
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3N(abstractC1023460cdB);
            }
        });
        map.put("from_search_ad_collect", new InterfaceC553750Lgw() { // from class: X.0Lh4
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<C410190Fvy, C433610Gse>(abstractC1023460cdB) { // from class: X.0Gsd
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 9;
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final boolean isDataEmpty() {
                        this.mModel.getClass();
                        return true;
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, X.0Gse] */
                    {
                        this.mModel = abstractC1023460cdB instanceof C410190Fvy ? abstractC1023460cdB : new AbstractC1023460cdB<Aweme, SearchAwemeFeedList>() { // from class: X.0Fvy
                            @Override // X.C0G80
                            public final boolean checkParams(Object... params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                return true;
                            }

                            @Override // X.AbstractC1023460cdB
                            public final boolean isDataEmpty() {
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

                            @Override // X.AbstractC1023460cdB
                            public final List<Aweme> getItems() {
                                return new ArrayList();
                            }
                        };
                        this.mPresenter = new BaseListPresenter<C410190Fvy>() { // from class: X.0Gse
                        };
                    }
                };
            }
        });
        map.put("from_search_common", new InterfaceC553750Lgw() { // from class: X.0Z2W
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C888170Ym4(param, abstractC1023460cdB);
            }
        });
        map.put("from_game_card", new InterfaceC553750Lgw() { // from class: X.0Z2X
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C888170Ym4(param, abstractC1023460cdB);
            }
        });
        map.put("from_search_double_list", new InterfaceC553750Lgw() { // from class: X.0hoV
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                IC2HubbleService.LIZ.getClass();
                IC2HubbleService iC2HubbleService = (IC2HubbleService) ServiceManagerExt.getOrNull(IC2HubbleService.class);
                if (iC2HubbleService != null) {
                    return iC2HubbleService.LIZ(abstractC1023460cdB);
                }
                return null;
            }
        });
        Set<Map.Entry> setEntrySet = map.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            if (this.LIZ.contains(entry.getKey())) {
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                final InterfaceC553750Lgw interfaceC553750Lgw = (InterfaceC553750Lgw) value;
                map.put(entry.getKey(), new InterfaceC553750Lgw() { // from class: X.0Li8
                    @Override // X.InterfaceC553750Lgw
                    public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        if (abstractC1023460cdB == null) {
                            return this.LIZ.LIZIZ;
                        }
                        return interfaceC553750Lgw.LIZ(param, abstractC1023460cdB, jediViewModel);
                    }
                });
            }
        }
        return map;
    }
}
