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
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.search.SearchSingleImage;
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
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class PictureCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile PictureCardFactory LIZJ;
    public final String LIZIZ = "2335360";

    public static PictureCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (PictureCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new PictureCardFactory();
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
        return new C0YI6<SearchMixFeed>(parent, cachalotContext) { // from class: X.0Y5Y
            public final VisualSearchViewModel g;
            public final String h;
            public final C869860Xxd i;
            public final C08LN j;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final View getView() {
                return this.j;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onViewRecycled() {
                super.onViewRecycled();
                C869860Xxd c869860Xxd = this.i;
                c869860Xxd.m2();
                c869860Xxd.r.clear();
            }

            @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onAttachedToWindow() {
                String aid;
                String aid2;
                DcmInfo dcmInfo;
                Long l;
                SearchSingleImage searchSingleImage;
                Map<String, Object> imageDetailParams;
                Object obj;
                super.onAttachedToWindow();
                C869860Xxd c869860Xxd = this.i;
                ItemMobParam itemMobParamLJJJIL = c869860Xxd.LJJJIL();
                String str2 = itemMobParamLJJJIL.LJIILLIIL;
                SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(c869860Xxd.LJJJIL());
                searchResultShowMobEvent.LJJIJIIJI(itemMobParamLJJJIL.LJII);
                searchResultShowMobEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
                searchResultShowMobEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
                searchResultShowMobEvent.LJJLIIIJL(str2);
                searchResultShowMobEvent.LJLLI("0");
                Aweme aweme = c869860Xxd.p;
                String string = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                searchResultShowMobEvent.LJJIJIL(aid);
                searchResultShowMobEvent.LJJLIIJ(Integer.valueOf(itemMobParamLJJJIL.LJIIZILJ));
                searchResultShowMobEvent.LJZ("aweme_visual_image_card");
                searchResultShowMobEvent.LJJIZ(1);
                Aweme aweme2 = c869860Xxd.p;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                searchResultShowMobEvent.LJLI(aid2);
                searchResultShowMobEvent.LJJIIZI("dual");
                searchResultShowMobEvent.LJJIIJZLJL(EventTrackingUtils.getBtmMobParam("c893949.d0", c869860Xxd.itemView));
                Aweme aweme3 = c869860Xxd.p;
                if (aweme3 != null) {
                    dcmInfo = aweme3.getDcmInfo();
                } else {
                    dcmInfo = null;
                }
                searchResultShowMobEvent.LJJIJ(dcmInfo, false);
                searchResultShowMobEvent.appendExtraParams(C0YR2.LIZLLL(c869860Xxd.p, "search_result_show", "general_search"));
                Aweme aweme4 = c869860Xxd.p;
                if (aweme4 != null) {
                    l = aweme4.authorUserId;
                } else {
                    l = null;
                }
                String strValueOf = String.valueOf(l);
                searchResultShowMobEvent.getClass();
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                searchResultShowMobEvent.LJ("author_id", strValueOf, c8398039t);
                Aweme aweme5 = c869860Xxd.p;
                if (aweme5 != null && (searchSingleImage = aweme5.singleImage) != null && (imageDetailParams = searchSingleImage.getImageDetailParams()) != null && (obj = imageDetailParams.get("source_type")) != null) {
                    string = obj.toString();
                }
                searchResultShowMobEvent.LJ("source_type", string, c8398039t);
                searchResultShowMobEvent.post();
            }

            {
                FragmentActivity fragmentActivity;
                String scanType;
                String str2;
                NextLiveData<VisualSearchParams> nextLiveDataAl1;
                VisualSearchParams value;
                NextLiveData<VisualSearchParams> nextLiveDataAl12;
                VisualSearchParams value2;
                super(cachalotContext);
                Context context = parent.getContext();
                String enterFromSecond = null;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                VisualSearchViewModel visualSearchViewModelLIZ = C1194790h5W.LIZ(fragmentActivity);
                this.g = visualSearchViewModelLIZ;
                Object objLIZLLL = getContext().LIZLLL(Fragment.class);
                Intrinsics.checkNotNull(objLIZLLL, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                Fragment fragment = (Fragment) objLIZLLL;
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C08LN c08ln = new C08LN(context2);
                if (visualSearchViewModelLIZ != null && (nextLiveDataAl12 = visualSearchViewModelLIZ.al1()) != null && (value2 = nextLiveDataAl12.getValue()) != null) {
                    scanType = value2.getScanType();
                } else {
                    scanType = null;
                }
                if (Intrinsics.areEqual(scanType, "question")) {
                    str2 = "search_question_scan";
                } else {
                    str2 = "general_search_scan";
                }
                this.h = str2;
                int i = C869860Xxd.v;
                if (visualSearchViewModelLIZ != null && (nextLiveDataAl1 = visualSearchViewModelLIZ.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
                    enterFromSecond = value.getEnterFromSecond();
                }
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.i = new C869860Xxd(c08ln, fragment, str2, enterFromSecond);
                this.j = c08ln;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onBindData(Object obj, JSONObject jSONObject) {
                String asString;
                String asString2;
                String searchFrom;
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
                    itemMobParam.LJIIIZ(this.h);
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
                    itemMobParam.LJIJJLI(AFLambdaS353S0000000_1.get$arr$(392));
                    this.i.LJJII(itemMobParam);
                    this.i.i2(baseFlowFeed.getAweme(), null, null, getBindPosition());
                }
            }
        };
    }
}
