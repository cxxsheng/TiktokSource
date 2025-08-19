package com.ss.android.ugc.aweme.search.visualsearch.container.card.factory;

import X.AbstractC878530YRs;
import X.C0YI6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class AlbumCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile AlbumCardFactory LIZJ;
    public final String LIZIZ = "4287360";

    public static AlbumCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (AlbumCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new AlbumCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0YI6<SearchMixFeed>(parent, cachalotContext) { // from class: X.0Y5Z
            public final VisualSearchViewModel g;
            public final Fragment h;
            public final C872640Y5b i;
            public final C1074360dxH j;
            public final C08LN k;
            public final String l;

            /* renamed from: m, reason: collision with root package name */
            public final C870520Xyh f2498m;
            public final C08LN n;
            public final /* synthetic */ CachalotContext o;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final View getView() {
                return this.n;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onViewRecycled() {
                super.onViewRecycled();
                C870520Xyh c870520Xyh = this.f2498m;
                if ((c870520Xyh instanceof C870520Xyh) && c870520Xyh != null) {
                    c870520Xyh.m2();
                    c870520Xyh.r.clear();
                }
            }

            @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onAttachedToWindow() {
                int size;
                String aid;
                DcmInfo dcmInfo;
                List<ImageUrlStruct> list;
                super.onAttachedToWindow();
                C870520Xyh c870520Xyh = this.f2498m;
                Long l = null;
                if ((c870520Xyh instanceof C870520Xyh) && c870520Xyh != null) {
                    ItemMobParam itemMobParamLJJJIL = c870520Xyh.LJJJIL();
                    String str2 = itemMobParamLJJJIL.LJIILLIIL;
                    SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(c870520Xyh.LJJJIL());
                    searchResultShowMobEvent.LJJIJIIJI(itemMobParamLJJJIL.LJII);
                    searchResultShowMobEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
                    searchResultShowMobEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
                    searchResultShowMobEvent.LJJLIIIJL(str2);
                    searchResultShowMobEvent.LJLLI("0");
                    searchResultShowMobEvent.LJJIJIL(C16EO.LIZIZ(c870520Xyh.p));
                    searchResultShowMobEvent.LJJLIIJ(Integer.valueOf(itemMobParamLJJJIL.LJIIZILJ));
                    searchResultShowMobEvent.LJZ("aweme_image");
                    Aweme aweme = c870520Xyh.p;
                    if (aweme != null && (list = aweme.images) != null) {
                        size = list.size();
                    } else {
                        size = 0;
                    }
                    searchResultShowMobEvent.LJJIZ(Integer.valueOf(size));
                    Aweme aweme2 = c870520Xyh.p;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    searchResultShowMobEvent.LJLI(aid);
                    searchResultShowMobEvent.LJJIIZI("dual");
                    searchResultShowMobEvent.LJJIIJZLJL(EventTrackingUtils.getBtmMobParam("c524280.d0", c870520Xyh.itemView));
                    Aweme aweme3 = c870520Xyh.p;
                    if (aweme3 != null) {
                        dcmInfo = aweme3.getDcmInfo();
                    } else {
                        dcmInfo = null;
                    }
                    searchResultShowMobEvent.LJJIJ(dcmInfo, false);
                    searchResultShowMobEvent.appendExtraParams(C0YR2.LIZLLL(c870520Xyh.p, "search_result_show", "general_search"));
                    Aweme aweme4 = c870520Xyh.p;
                    if (aweme4 != null) {
                        l = aweme4.authorUserId;
                    }
                    String strValueOf = String.valueOf(l);
                    searchResultShowMobEvent.getClass();
                    searchResultShowMobEvent.LJ("author_id", strValueOf, InterfaceC1992507kW.LIZ);
                    searchResultShowMobEvent.post();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                FragmentActivity fragmentActivity;
                FragmentActivity fragmentActivity2;
                String scanType;
                NextLiveData<VisualSearchParams> nextLiveDataAl1;
                VisualSearchParams value;
                NextLiveData<VisualSearchParams> nextLiveDataAl12;
                VisualSearchParams value2;
                super(cachalotContext);
                this.o = cachalotContext;
                Context context = parent.getContext();
                String enterFromSecond = null;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                VisualSearchViewModel visualSearchViewModelLIZ = C1194790h5W.LIZ(fragmentActivity);
                this.g = visualSearchViewModelLIZ;
                Context context2 = parent.getContext();
                if (context2 instanceof FragmentActivity) {
                    fragmentActivity2 = (FragmentActivity) context2;
                } else {
                    fragmentActivity2 = null;
                }
                C837900WnB.LIZ(fragmentActivity2);
                Object objLIZLLL = getContext().LIZLLL(Fragment.class);
                Intrinsics.checkNotNull(objLIZLLL, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                Fragment fragment = (Fragment) objLIZLLL;
                this.h = fragment;
                this.i = new C872640Y5b();
                C1074360dxH c1074360dxH = new C1074360dxH("general_search_scan", -1);
                this.j = c1074360dxH;
                Context context3 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                C08LN c08ln = new C08LN(context3);
                this.k = c08ln;
                if (visualSearchViewModelLIZ != null && (nextLiveDataAl12 = visualSearchViewModelLIZ.al1()) != null && (value2 = nextLiveDataAl12.getValue()) != null) {
                    scanType = value2.getScanType();
                } else {
                    scanType = null;
                }
                String str2 = Intrinsics.areEqual(scanType, "question") ? "search_question_scan" : "general_search_scan";
                this.l = str2;
                int i = C870520Xyh.v;
                if (visualSearchViewModelLIZ != null && (nextLiveDataAl1 = visualSearchViewModelLIZ.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
                    enterFromSecond = value.getEnterFromSecond();
                }
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.f2498m = new C870520Xyh(c08ln, fragment, c1074360dxH, str2, enterFromSecond);
                this.n = c08ln;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onBindData(Object obj, JSONObject jSONObject) {
                String asString;
                String asString2;
                String searchFrom;
                AbstractC901320ZHj<?> abstractC901320ZHj;
                AbstractC884590YgI abstractC884590YgI;
                IModule iModuleLIZ;
                AbstractC1023460cdB<?, ?> abstractC1023460cdBLJIIZILJ;
                InterfaceC862090Xl6 interfaceC862090Xl6;
                NextLiveData<VisualSearchParams> nextLiveDataAl1;
                VisualSearchParams value;
                JsonElement jsonElement;
                JsonElement jsonElement2;
                BaseFlowFeed baseFlowFeed = (BaseFlowFeed) obj;
                if (baseFlowFeed != null) {
                    int bindPosition = getBindPosition();
                    FeedModel feedModel = getModel().getFeedModel();
                    LogPbBean logPb = feedModel.getLogPb();
                    if (logPb == null) {
                        logPb = new LogPbBean();
                    }
                    JsonObject log = feedModel.getLog();
                    if (log == null || (jsonElement2 = log.get("search_id")) == null || (asString = jsonElement2.getAsString()) == null) {
                        asString = "";
                    }
                    JsonObject log2 = feedModel.getLog();
                    if (log2 == null || (jsonElement = log2.get("impr_id")) == null || (asString2 = jsonElement.getAsString()) == null) {
                        asString2 = "";
                    }
                    ItemMobParam.LJLIL.getClass();
                    ItemMobParam itemMobParam = new ItemMobParam();
                    itemMobParam.LJIIIZ(this.l);
                    VisualSearchViewModel visualSearchViewModel = this.g;
                    if (visualSearchViewModel == null || (nextLiveDataAl1 = visualSearchViewModel.al1()) == null || (value = nextLiveDataAl1.getValue()) == null || (searchFrom = value.getSearchFrom()) == null) {
                        searchFrom = "";
                    }
                    itemMobParam.LJIIIIZZ = searchFrom;
                    itemMobParam.LJIIL = asString;
                    itemMobParam.LJIILJJIL = asString2;
                    itemMobParam.LJIILL = logPb;
                    String strLJFF = C1972707hK.LIZ.LJFF(logPb.getImprId());
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getLogPbString(...)");
                    itemMobParam.LJIILL(strLJFF);
                    itemMobParam.LJJJLL = "dual";
                    itemMobParam.LJFF = "";
                    itemMobParam.LJIIZILJ = bindPosition;
                    itemMobParam.LJIJJLI(AFLambdaS353S0000000_1.get$arr$(391));
                    C870520Xyh c870520Xyh = this.f2498m;
                    Intrinsics.checkNotNull(c870520Xyh, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder");
                    c870520Xyh.LJJII(itemMobParam);
                    Aweme aweme = baseFlowFeed.getAweme();
                    this.i.c = itemMobParam;
                    if (Intrinsics.areEqual(this.o.LIZIZ, "deconstruct")) {
                        C874120YAt c874120YAt = (C874120YAt) this.o.LIZLLL(C874120YAt.class);
                        if (c874120YAt != null) {
                            iModuleLIZ = c874120YAt.LIZ("jumpDetail");
                        } else {
                            iModuleLIZ = null;
                        }
                        if ((iModuleLIZ instanceof InterfaceC862090Xl6) && (interfaceC862090Xl6 = (InterfaceC862090Xl6) iModuleLIZ) != null) {
                            abstractC1023460cdBLJIIZILJ = interfaceC862090Xl6.LJIIZILJ();
                        } else {
                            abstractC1023460cdBLJIIZILJ = null;
                        }
                        C872640Y5b c872640Y5b = this.i;
                        Fragment fragment = this.h;
                        String str2 = this.l;
                        c872640Y5b.getClass();
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        c872640Y5b.a = abstractC1023460cdBLJIIZILJ;
                        c872640Y5b.b = str2;
                    } else {
                        C872640Y5b c872640Y5b2 = this.i;
                        Fragment fragment2 = this.h;
                        InterfaceC884600YgJ<?> interfaceC884600YgJ = this.f;
                        if ((interfaceC884600YgJ instanceof C875990YHy) && (abstractC884590YgI = (AbstractC884590YgI) interfaceC884600YgJ) != null) {
                            abstractC901320ZHj = abstractC884590YgI.e;
                        } else {
                            abstractC901320ZHj = null;
                        }
                        String str3 = this.l;
                        c872640Y5b2.getClass();
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        c872640Y5b2.a = abstractC901320ZHj;
                        c872640Y5b2.b = str3;
                    }
                    this.j.bindModel(new C1074380dxJ());
                    this.j.LJJ(this.k);
                    C870520Xyh c870520Xyh2 = this.f2498m;
                    if ((c870520Xyh2 instanceof C870520Xyh) && c870520Xyh2 != null) {
                        c870520Xyh2.i2(aweme, this.i, null, getBindPosition());
                    }
                }
            }
        };
    }
}
