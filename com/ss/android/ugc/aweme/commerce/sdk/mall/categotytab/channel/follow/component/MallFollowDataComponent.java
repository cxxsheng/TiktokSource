package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component;

import X.C02GW;
import X.C039G;
import X.C0N6K;
import X.C0N6L;
import X.C0N6P;
import X.C0N6U;
import X.C0N6X;
import X.C0N8D;
import X.C0N94;
import X.C0O4K;
import X.C3231017a;
import X.C409740FvF;
import X.C508740JqX;
import X.C592630N6c;
import X.C592650N6e;
import X.C592700N6j;
import X.C592720N6l;
import X.C592730N6m;
import X.C592760N6p;
import X.InterfaceC592740N6n;
import X.InterfaceC592800N6t;
import Y.ACallableS401S0100000_14;
import Y.ASListenerS7S0100000_14;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.shopping.api.mall.MallLoadMoreStatus;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallIndustryMultiTabConfigModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.MallFollowContext;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowDataComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.FollowFeedDigest;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.FollowTabModelBffModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.SkylightCard;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.TabLoadModule;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.event.EventActionImpl;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallFollowDataComponent extends MallBaseViewComponent<C0N6L, MallFollowContext> {
    public static final C592760N6p n;
    public static final Lazy<Integer> o;
    public static final /* synthetic */ Collection p;
    public BffBizInfo e;
    public long h;
    public boolean k;
    public String d = "";
    public final C592630N6c f = new C592630N6c(0);
    public final C592630N6c g = new C592630N6c(0);
    public List<String> i = CollectionsKt__CollectionsKt.emptyList();
    public List<String> j = CollectionsKt__CollectionsKt.emptyList();
    public final ASListenerS7S0100000_14 l = new ASListenerS7S0100000_14(this, 27);

    /* renamed from: m, reason: collision with root package name */
    public final C0N6U f9094m = new C0N6U(this);

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return p;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MallFollowDataComponent";
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0N6p] */
    static {
        ArrayList arrayList = new ArrayList(3);
        p = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, MallPageState.VISIBILITY_CHANGED, false, "onPageVisibilityChanged"));
        n = new Object() { // from class: X.0N6p
        };
        o = LazyKt__LazyJVMKt.lazy((MallFollowDataComponent$Companion$PAGE_COUNT$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowDataComponent$Companion$PAGE_COUNT$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(C3231017a.LIZ().getRequestPageCountOfFollowTab());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII() {
        InterfaceC592800N6t value = ((C0N6L) getViewModel()).h.getValue();
        C592730N6m c592730N6m = C592730N6m.LIZ;
        if (Intrinsics.areEqual(value, C592730N6m.LIZ)) {
            MutableLiveData<InterfaceC592800N6t> mutableLiveData = ((C0N6L) getViewModel()).h;
            C592720N6l c592720N6l = C592720N6l.LIZ;
            mutableLiveData.setValue(C592720N6l.LIZ);
        } else if (Intrinsics.areEqual(((C0N6L) getViewModel()).h.getValue(), C592730N6m.LIZIZ)) {
            MutableLiveData<InterfaceC592800N6t> mutableLiveData2 = ((C0N6L) getViewModel()).h;
            C592720N6l c592720N6l2 = C592720N6l.LIZ;
            mutableLiveData2.setValue(C592720N6l.LIZIZ);
        } else {
            if (!Intrinsics.areEqual(((C0N6L) getViewModel()).h.getValue(), C592730N6m.LIZJ)) {
                return;
            }
            MutableLiveData<InterfaceC592800N6t> mutableLiveData3 = ((C0N6L) getViewModel()).h;
            C592720N6l c592720N6l3 = C592720N6l.LIZ;
            mutableLiveData3.setValue(C592720N6l.LIZJ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(final boolean z, boolean z2) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start fetchInitAPI, isRefresh=");
        sb.append(z);
        sb.append(", isAutoRefresh=");
        sb.append(z2);
        sb.append('.');
        C02GW.LIZIZ("MallFollowDataComponent", StringBuilderCache.release(sb));
        if (this.d.length() == 0) {
            if (z) {
                str = "refresh";
            } else {
                str = "init";
            }
            this.d = str;
            if (((MallIndustryMultiTabConfigModel) ((MallFollowContext) LIZLLL()).LJIILJJIL.getValue()).getClearIndustryFollowFiltersWhileRefresh()) {
                C0N6P c0n6p = ((MallFollowContext) LIZLLL()).LJIIL;
                C592650N6e<String> c592650N6e = c0n6p.LIZ;
                c592650N6e.LIZIZ.clear();
                c592650N6e.LIZJ.clear();
                C592650N6e<String> c592650N6e2 = c0n6p.LIZIZ;
                c592650N6e2.LIZIZ.clear();
                c592650N6e2.LIZJ.clear();
                this.i = CollectionsKt__CollectionsKt.emptyList();
                this.j = CollectionsKt__CollectionsKt.emptyList();
            }
            C592630N6c c592630N6c = this.f;
            c592630N6c.LIZ.clear();
            c592630N6c.LIZIZ = 1;
            c592630N6c.LIZJ = 0;
            c592630N6c.LIZLLL = null;
            C592630N6c c592630N6c2 = this.g;
            c592630N6c2.LIZ.clear();
            c592630N6c2.LIZIZ = 1;
            c592630N6c2.LIZJ = 0;
            c592630N6c2.LIZLLL = null;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetchInitAPI request, isRefresh=");
            sb2.append(z);
            sb2.append('.');
            C02GW.LIZIZ("MallFollowDataComponent", StringBuilderCache.release(sb2));
            LJFF(new TabLoadModule(true, true, false), null, new InterfaceC592740N6n<C592700N6j, C409740FvF>() { // from class: X.0N6Z
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC592740N6n
                public final void LIZ(C409740FvF error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    MallFollowDataComponent mallFollowDataComponent = this.LIZ;
                    mallFollowDataComponent.d = "";
                    if (((C0N6L) mallFollowDataComponent.getViewModel()).d.getValue() == null) {
                        ((C0N6L) this.LIZ.getViewModel()).c.setValue("error");
                    }
                    this.LIZ.LJII();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fetchInitAPI response, isRefresh=");
                    sb3.append(z);
                    sb3.append(", ");
                    sb3.append(error.LIZ());
                    C02GW.LIZ("MallFollowDataComponent", StringBuilderCache.release(sb3));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC592740N6n
                public final void onSuccess(C592700N6j c592700N6j) {
                    ECHybridListDTO feed;
                    boolean zAreEqual;
                    List<ECHybridListSectionDTO> sections;
                    ECHybridListSectionDTO eCHybridListSectionDTO;
                    ArrayList<ECHybridListItemDTO> items;
                    EventActionImpl eventActionImpl;
                    String tabId;
                    String name;
                    FollowFeedDigest feedDigest;
                    String str2;
                    ECHybridListSectionDTO eCHybridListSectionDTO2;
                    ArrayList<ECHybridListItemDTO> items2;
                    SkylightCard skylightCard;
                    BffBizInfo bizInfo;
                    C592700N6j model = c592700N6j;
                    Intrinsics.checkNotNullParameter(model, "model");
                    MallFollowDataComponent mallFollowDataComponent = this.LIZ;
                    mallFollowDataComponent.d = "";
                    mallFollowDataComponent.k = true;
                    ((C0N6L) mallFollowDataComponent.getViewModel()).b = false;
                    FollowTabModelBffModel bff = model.LIZ.getBff();
                    if (bff != null && (bizInfo = bff.getBizInfo()) != null) {
                        MallFollowDataComponent mallFollowDataComponent2 = this.LIZ;
                        mallFollowDataComponent2.e = bizInfo;
                        List<String> filters = bizInfo.getFilters();
                        if (filters != null) {
                            mallFollowDataComponent2.i = filters;
                        }
                        List<String> followTabShopFilters = bizInfo.getFollowTabShopFilters();
                        if (followTabShopFilters != null) {
                            mallFollowDataComponent2.j = followTabShopFilters;
                        }
                    }
                    FollowTabModelBffModel bff2 = model.LIZ.getBff();
                    Integer numValueOf = null;
                    if (bff2 != null && (skylightCard = bff2.getSkylightCard()) != null) {
                        ((C0N6L) this.LIZ.getViewModel()).f.setValue(skylightCard);
                    }
                    FollowTabModelBffModel bff3 = model.LIZ.getBff();
                    if (bff3 != null) {
                        feed = bff3.getFeed();
                        if (feed != null) {
                            this.LIZ.f.LIZJ = feed.getCursor();
                            this.LIZ.f.LIZ.add(feed);
                            C592630N6c c592630N6c3 = this.LIZ.f;
                            Map<String, String> extra = feed.getExtra();
                            if (extra != null) {
                                str2 = extra.get("post_back");
                            } else {
                                str2 = null;
                            }
                            c592630N6c3.LIZLLL = str2;
                            ECHybridListDTO.Companion.getClass();
                            ECHybridListVO eCHybridListVOLIZLLL = ECHybridListDTO.Companion.LIZLLL(feed, false, null);
                            List<ECHybridListSectionDTO> sections2 = feed.getSections();
                            if (sections2 != null && (eCHybridListSectionDTO2 = (ECHybridListSectionDTO) CollectionsKt___CollectionsKt.firstOrNull((List) sections2)) != null && (items2 = eCHybridListSectionDTO2.getItems()) != null && (!items2.isEmpty())) {
                                ((C0N6L) this.LIZ.getViewModel()).d.setValue(eCHybridListVOLIZLLL);
                                this.LIZ.f.LIZIZ++;
                                Keva keva = C0N6X.LIZ;
                                FollowTabModelBffModel realData = model.LIZ.getBff();
                                Intrinsics.checkNotNullParameter(realData, "realData");
                                Single.fromCallable(new ACallableS401S0100000_14(realData, 10)).subscribeOn(Schedulers.io()).subscribe();
                            }
                        }
                    } else {
                        feed = null;
                    }
                    FollowTabModelBffModel bff4 = model.LIZ.getBff();
                    if (bff4 != null && (feedDigest = bff4.getFeedDigest()) != null) {
                        zAreEqual = Intrinsics.areEqual(feedDigest.getNeedFetchNextRecommendFeed(), Boolean.TRUE);
                    } else {
                        zAreEqual = false;
                    }
                    if (zAreEqual) {
                        this.LIZ.LJIIIIZZ(true, true);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("fetchInitAPI response, needFetchNextRecommendFeed ,isRefresh=");
                        sb3.append(z);
                        sb3.append(", logId=");
                        sb3.append(model.LIZIZ);
                        sb3.append('.');
                        C02GW.LIZIZ("MallFollowDataComponent", StringBuilderCache.release(sb3));
                        MCTFMiddleware mCTFMiddleware = ((MallFollowContext) this.LIZ.LIZLLL()).LIZJ;
                        if (mCTFMiddleware != null && (eventActionImpl = mCTFMiddleware.LJIILJJIL) != null) {
                            Pair[] pairArr = new Pair[3];
                            pairArr[0] = TuplesKt.to("btm", "c0.d0");
                            MallCategoryTab value = ((MallFollowContext) this.LIZ.LIZLLL()).LJII.getValue();
                            if (value != null) {
                                tabId = value.getTabId();
                            } else {
                                tabId = null;
                            }
                            pairArr[1] = TuplesKt.to("tab_id", String.valueOf(tabId));
                            MallCategoryTab value2 = ((MallFollowContext) this.LIZ.LIZLLL()).LJII.getValue();
                            if (value2 != null) {
                                name = value2.getName();
                            } else {
                                name = null;
                            }
                            pairArr[2] = TuplesKt.to("tab_name", String.valueOf(name));
                            eventActionImpl.LIZ("multi_mall_tab_follow_empty_request", MapsKt__MapsKt.mapOf(pairArr), true);
                        }
                    }
                    this.LIZ.LJII();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("fetchInitAPI response, card count=");
                    if (feed != null && (sections = feed.getSections()) != null && (eCHybridListSectionDTO = (ECHybridListSectionDTO) CollectionsKt___CollectionsKt.firstOrNull((List) sections)) != null && (items = eCHybridListSectionDTO.getItems()) != null) {
                        numValueOf = Integer.valueOf(items.size());
                    }
                    sb4.append(numValueOf);
                    sb4.append(", isRefresh=");
                    sb4.append(z);
                    sb4.append(", logId=");
                    sb4.append(model.LIZIZ);
                    sb4.append('.');
                    C02GW.LIZIZ("MallFollowDataComponent", StringBuilderCache.release(sb4));
                }
            });
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("fetchInitAPI, isRefresh=");
        sb3.append(z);
        sb3.append(", locked=");
        sb3.append(this.d);
        sb3.append(", return.");
        C02GW.LIZIZ("MallFollowDataComponent", StringBuilderCache.release(sb3));
        if (Intrinsics.areEqual(this.d, "loadMore")) {
            LJII();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(final boolean z, final boolean z2) {
        final TabLoadModule tabLoadModule;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start load more, isFirstScreenData=");
        sb.append(z);
        sb.append(", autoStart=");
        sb.append(z2);
        sb.append('.');
        C02GW.LIZIZ("MallFollowDataComponent", StringBuilderCache.release(sb));
        if (this.d.length() == 0) {
            this.d = "loadMore";
            ECHybridListDTO eCHybridListDTO = (ECHybridListDTO) CollectionsKt___CollectionsKt.lastOrNull((List) this.f.LIZ);
            if (eCHybridListDTO != null && eCHybridListDTO.getHasMore()) {
                tabLoadModule = new TabLoadModule(false, true, false);
            } else {
                tabLoadModule = new TabLoadModule(false, false, true);
            }
            LJFF(tabLoadModule, null, new InterfaceC592740N6n<C592700N6j, C409740FvF>() { // from class: X.0N6a
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC592740N6n
                public final void LIZ(C409740FvF error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    MallFollowDataComponent mallFollowDataComponent = this.LIZ;
                    mallFollowDataComponent.d = "";
                    ((C0N6L) mallFollowDataComponent.getViewModel()).g.setValue(MallLoadMoreStatus.FINISH_LOAD_MORE);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load more response, isFirstScreenData=");
                    sb2.append(z);
                    sb2.append(", autoStart=");
                    sb2.append(z2);
                    sb2.append(", tabLoadModule: ");
                    sb2.append(tabLoadModule);
                    sb2.append(", ");
                    sb2.append(error.LIZ());
                    C02GW.LIZ("MallFollowDataComponent", StringBuilderCache.release(sb2));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC592740N6n
                public final void onSuccess(C592700N6j c592700N6j) {
                    ECHybridListDTO feed;
                    int size;
                    ECHybridListSectionDTO eCHybridListSectionDTO;
                    ArrayList<ECHybridListItemDTO> items;
                    C592700N6j model = c592700N6j;
                    Intrinsics.checkNotNullParameter(model, "model");
                    this.LIZ.d = "";
                    FollowTabModelBffModel bff = model.LIZ.getBff();
                    if (bff != null && (feed = bff.getFeed()) != null) {
                        this.LIZ.k = true;
                        String str = null;
                        if (tabLoadModule.getNeedRecommendFeed()) {
                            this.LIZ.g.LIZ.add(feed);
                            this.LIZ.g.LIZJ = feed.getCursor();
                            C592630N6c c592630N6c = this.LIZ.g;
                            Map<String, String> extra = feed.getExtra();
                            if (extra != null) {
                                str = extra.get("post_back");
                            }
                            c592630N6c.LIZLLL = str;
                        } else if (tabLoadModule.getNeedFollowFeed()) {
                            this.LIZ.f.LIZ.add(feed);
                            this.LIZ.f.LIZJ = feed.getCursor();
                            C592630N6c c592630N6c2 = this.LIZ.f;
                            Map<String, String> extra2 = feed.getExtra();
                            if (extra2 != null) {
                                str = extra2.get("post_back");
                            }
                            c592630N6c2.LIZLLL = str;
                        }
                        List<ECHybridListSectionDTO> sections = feed.getSections();
                        if (sections != null && (eCHybridListSectionDTO = (ECHybridListSectionDTO) CollectionsKt___CollectionsKt.firstOrNull((List) sections)) != null && (items = eCHybridListSectionDTO.getItems()) != null) {
                            size = items.size();
                        } else {
                            size = 0;
                        }
                        ECHybridListDTO.Companion.getClass();
                        ECHybridListVO eCHybridListVOLIZLLL = ECHybridListDTO.Companion.LIZLLL(feed, false, null);
                        if (!this.LIZ.f.LIZ() && z) {
                            ((C0N6L) this.LIZ.getViewModel()).d.setValue(eCHybridListVOLIZLLL);
                            Keva keva = C0N6X.LIZ;
                            FollowTabModelBffModel realData = model.LIZ.getBff();
                            Intrinsics.checkNotNullParameter(realData, "realData");
                            Single.fromCallable(new ACallableS401S0100000_14(realData, 10)).subscribeOn(Schedulers.io()).subscribe();
                        } else {
                            ((C0N6L) this.LIZ.getViewModel()).e.setValue(eCHybridListVOLIZLLL);
                        }
                        if (size > 0) {
                            if (tabLoadModule.getNeedRecommendFeed()) {
                                this.LIZ.g.LIZIZ++;
                            } else if (tabLoadModule.getNeedFollowFeed()) {
                                this.LIZ.f.LIZIZ++;
                            }
                            BffBizInfo bizInfo = model.LIZ.getBff().getBizInfo();
                            if (bizInfo != null) {
                                MallFollowDataComponent mallFollowDataComponent = this.LIZ;
                                mallFollowDataComponent.e = bizInfo;
                                List<String> filters = bizInfo.getFilters();
                                if (filters != null) {
                                    mallFollowDataComponent.i = filters;
                                }
                                List<String> followTabShopFilters = bizInfo.getFollowTabShopFilters();
                                if (followTabShopFilters != null) {
                                    mallFollowDataComponent.j = followTabShopFilters;
                                }
                            }
                            ((C0N6L) this.LIZ.getViewModel()).g.setValue(MallLoadMoreStatus.FINISH_LOAD_MORE);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("load more response, isFirstScreenData=");
                            sb2.append(z);
                            sb2.append(", logId=");
                            sb2.append(model.LIZIZ);
                            sb2.append(", autoStart=");
                            sb2.append(z2);
                            sb2.append(", tabLoadModule: ");
                            sb2.append(tabLoadModule);
                            sb2.append(", has item card.");
                            C02GW.LIZIZ("MallFollowDataComponent", StringBuilderCache.release(sb2));
                            return;
                        }
                        if (!feed.getHasMore()) {
                            if (tabLoadModule.getNeedRecommendFeed()) {
                                ((C0N6L) this.LIZ.getViewModel()).g.setValue(MallLoadMoreStatus.NO_MORE);
                            } else if (tabLoadModule.getNeedFollowFeed()) {
                                this.LIZ.LJIIIIZZ(false, true);
                            }
                        } else {
                            this.LIZ.LJIIIIZZ(false, true);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("load more response, logId=");
                        sb3.append(model.LIZIZ);
                        sb3.append(", isFirstScreenData=");
                        sb3.append(z);
                        sb3.append(", autoStart=");
                        sb3.append(z2);
                        sb3.append(", tabLoadModule: ");
                        sb3.append(tabLoadModule);
                        sb3.append(", no item card, hasMore: ");
                        sb3.append(feed.getHasMore());
                        sb3.append('.');
                        C02GW.LIZIZ("MallFollowDataComponent", StringBuilderCache.release(sb3));
                    }
                }
            });
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load more request, isFirstScreenData=");
            sb2.append(z);
            sb2.append(", autoStart=");
            sb2.append(z2);
            sb2.append(", tabLoadModule: ");
            sb2.append(tabLoadModule);
            C02GW.LIZIZ("MallFollowDataComponent", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loadMore, isFirstScreenData=");
        sb3.append(z);
        sb3.append(", autoStart=");
        sb3.append(z2);
        sb3.append(", locked=");
        sb3.append(this.d);
        sb3.append(", return.");
        C02GW.LIZIZ("MallFollowDataComponent", StringBuilderCache.release(sb3));
        if (Intrinsics.areEqual(this.d, "init") || Intrinsics.areEqual(this.d, "refresh")) {
            ((C0N6L) getViewModel()).g.setValue(MallLoadMoreStatus.FINISH_LOAD_MORE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        C0N6K c0n6k;
        if (i == 201) {
            LJI(false, false);
            ((ArrayList) ((MallFollowContext) LIZLLL()).LJIIIZ).add(this.l);
            ((C0N6L) getViewModel()).c.setValue("loading");
            ((C0N6L) getViewModel()).h.observe(LIZJ(), new C508740JqX(new ALambdaS898S0100000_14(this, 522)));
            ((C0N6L) getViewModel()).g.observe(LIZJ(), new C508740JqX(new ALambdaS898S0100000_14(this, 523)));
            ((C0N6L) getViewModel()).k.observe(LIZJ(), new C508740JqX(new ALambdaS898S0100000_14(this, 524)));
            ((C0N6L) getViewModel()).j.observe(LIZJ(), new C508740JqX(new ALambdaS898S0100000_14(this, 525)));
            Keva keva = C0N6X.LIZ;
            C0N6U callback = this.f9094m;
            Intrinsics.checkNotNullParameter(callback, "callback");
            Single.fromCallable(new ACallableS401S0100000_14(callback, 9)).subscribeOn(Schedulers.io()).subscribe();
            return;
        }
        if (i == 202) {
            this.f9094m.LIZIZ();
            return;
        }
        if (i == 203 && (c039g instanceof C0N6K) && (c0n6k = (C0N6K) c039g) != null) {
            C0N94 c0n94 = c0n6k.LIZIZ;
            boolean z = c0n6k.LIZ;
            if (!(c0n94 instanceof C0N8D)) {
                if (z) {
                    if (this.h > 0 && (System.currentTimeMillis() - this.h) / 1000 >= ((MallIndustryMultiTabConfigModel) ((MallFollowContext) LIZLLL()).LJIILJJIL.getValue()).getSubTabTotalRefreshTs()) {
                        LJI(true, true);
                        return;
                    }
                    return;
                }
                this.h = System.currentTimeMillis();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.TabLoadModule r24, java.util.List<com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.FollowCardRefreshModel> r25, X.InterfaceC592740N6n<X.C592700N6j, X.C409740FvF> r26) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowDataComponent.LJFF(com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.TabLoadModule, java.util.List, X.0N6n):void");
    }
}
