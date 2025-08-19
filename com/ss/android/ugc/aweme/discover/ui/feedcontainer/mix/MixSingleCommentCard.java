package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.C09CR;
import X.C0YOC;
import X.C0ZHL;
import X.C1184410gom;
import X.C860570Xie;
import X.C864380Xon;
import X.C868440XvL;
import X.C869840Xxb;
import X.C887790YlS;
import X.C897930Z4i;
import X.InterfaceC862100Xl7;
import X.InterfaceC869200XwZ;
import X.InterfaceC897950Z4k;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.base.card.SearchSingleCommentVH;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mob.SearchPageConfigSettings;
import com.ss.android.ugc.aweme.discover.model.MixCommentInfo;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.util.SearchMixFeedMobHelper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class MixSingleCommentCard extends SearchCommonCard<SearchMixFeed> {
    public final SearchCardParams A;
    public final Lazy B;
    public final Lazy C;
    public final ViewGroup z;

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return LJLJJL();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final View LJJLIIJ() {
        View itemView = LJLJJL().itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final SearchSingleCommentVH LJLJJL() {
        return (SearchSingleCommentVH) this.B.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        super.onDetachedFromWindow();
        CardLifeCycle cardLifeCycle = (CardLifeCycle) C09CR.LIZ(LJLJJL().d, CardLifeCycle.class);
        if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.setValue(CardLifeCycle.CARD_LIFE_STATE.CARD_DETACH);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() throws JSONException {
        super.onViewRecycled();
        SearchSingleCommentVH searchSingleCommentVHLJLJJL = LJLJJL();
        searchSingleCommentVHLJLJJL.d.unbind(searchSingleCommentVHLJLJJL.e.getClass());
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        super.onAttachedToWindow();
        SearchSingleCommentVH searchSingleCommentVHLJLJJL = LJLJJL();
        CardLifeCycle cardLifeCycle = (CardLifeCycle) C09CR.LIZ(searchSingleCommentVHLJLJJL.d, CardLifeCycle.class);
        if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.setValue(CardLifeCycle.CARD_LIFE_STATE.CARD_ATTACH);
        }
        C868440XvL c868440XvLLIZ = C860570Xie.LIZ(searchSingleCommentVHLJLJJL.d);
        if (c868440XvLLIZ != null) {
            c868440XvLLIZ.Zk1();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixSingleCommentCard(ViewGroup parent, CachalotContext context) {
        C0ZHL c0zhlLJJLJ;
        String strLJI;
        super(parent, context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = parent;
        SearchCardParams searchCardParams = new SearchCardParams(new InterfaceC862100Xl7() { // from class: X.0XrO
            @Override // X.InterfaceC862100Xl7
            public final C874120YAt LIZ() {
                return this.LIZ.LJJLL();
            }

            @Override // X.InterfaceC862100Xl7
            public final InterfaceC872300Y3t LJIJI() {
                return this.LIZ.i;
            }

            @Override // X.InterfaceC862100Xl7
            public final InterfaceC871420Y0j LJIJJ() {
                return this.LIZ.LJJZ();
            }

            @Override // X.InterfaceC862100Xl7
            public final MixItemInteractListener LJIJJLI() {
                return this.LIZ.l;
            }

            @Override // X.InterfaceC862100Xl7
            public final C0ZHL LJIL() {
                return this.LIZ.LJJLJ();
            }

            @Override // X.InterfaceC862100Xl7
            public final int getDisplayPosition() {
                return this.LIZ.getBindPosition();
            }

            @Override // X.InterfaceC862100Xl7
            public final a0 getScrollStateManager() {
                return this.LIZ.j;
            }

            @Override // X.InterfaceC862100Xl7
            public final C1074360dxH LJIJ() {
                return (C1074360dxH) this.LIZ.C.getValue();
            }

            @Override // X.InterfaceC862100Xl7
            public final Fragment fragment() {
                return this.LIZ.LJJLJ().LIZIZ;
            }

            @Override // X.InterfaceC862100Xl7
            public final AbstractC1023460cdB<?, ?> LJIIZILJ() {
                Object obj;
                Object next;
                AbstractC1023460cdB<?, ?> abstractC1023460cdBLJIIZILJ;
                Iterator<T> it = this.LIZ.LJJLJ().LIZLLL.LIZIZ().iterator();
                while (true) {
                    obj = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC862090Xl6) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC862090Xl6) {
                    obj = next;
                }
                InterfaceC862090Xl6 interfaceC862090Xl6 = (InterfaceC862090Xl6) obj;
                if (interfaceC862090Xl6 == null || (abstractC1023460cdBLJIIZILJ = interfaceC862090Xl6.LJIIZILJ()) == null) {
                    return new C411620FyH();
                }
                return abstractC1023460cdBLJIIZILJ;
            }
        });
        searchCardParams.c = 9;
        searchCardParams.d = (!SearchPageConfigSettings.INSTANCE.getIS_OPEN() || (c0zhlLJJLJ = LJJLJ()) == null || (strLJI = C897930Z4i.LJI(c0zhlLJJLJ)) == null) ? "general_search" : strLJI;
        this.A = searchCardParams;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 584));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 583));
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        SearchResultParam searchResultParamLJJ;
        Comment commentLIZ;
        InterfaceC897950Z4k interfaceC897950Z4k;
        SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
        if (searchMixFeed != null) {
            SearchCardParams searchCardParams = this.A;
            searchCardParams.v = this.k;
            ActivityResultCaller activityResultCaller = LJJLJ().LIZIZ;
            String strLIZIZ = null;
            if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null) {
                searchResultParamLJJ = interfaceC897950Z4k.LJJ();
            } else {
                searchResultParamLJJ = null;
            }
            searchCardParams.f = searchResultParamLJJ;
            this.A.LJII(SearchCommonCard.LJLJI(this, searchMixFeed, getBindPosition(), null, 12));
            SearchCardParams searchCardParams2 = this.A;
            String feedbackUrl = searchMixFeed.getFeedbackUrl();
            C869840Xxb c869840Xxb = SearchCardUiInfo.Companion;
            SearchCardUiInfo searchCardUiInfo = searchMixFeed.getSearchCardUiInfo();
            c869840Xxb.getClass();
            boolean zLIZ = C869840Xxb.LIZ(searchCardUiInfo);
            String strLIZ = C0YOC.LIZ(searchMixFeed);
            InterfaceC869200XwZ searchCardInfo_ = searchMixFeed.getSearchCardInfo_();
            if (searchCardInfo_ != null) {
                strLIZIZ = ((C887790YlS) searchCardInfo_).LIZIZ();
            }
            searchCardParams2.S = new C864380Xon(feedbackUrl, zLIZ, strLIZIZ, strLIZ);
            SearchSingleCommentVH searchSingleCommentVHLJLJJL = LJLJJL();
            ItemMobParam itemMobParamLIZJ = this.A.LIZJ();
            Intrinsics.checkNotNull(itemMobParamLIZJ);
            searchSingleCommentVHLJLJJL.LJJII(itemMobParamLIZJ);
            int iHashCode = LJJLJ().LIZJ.hashCode();
            int bindPosition = getBindPosition();
            ItemMobParam itemMobParam = this.q;
            Intrinsics.checkNotNull(itemMobParam);
            SearchMixFeedMobHelper.LIZIZ(iHashCode, bindPosition, itemMobParam);
            C1184410gom.LIZIZ(LJJLIIJ(), LJJJIL());
            SearchSingleCommentVH searchSingleCommentVHLJLJJL2 = LJLJJL();
            int bindPosition2 = getBindPosition();
            searchSingleCommentVHLJLJJL2.getClass();
            System.currentTimeMillis();
            C868440XvL c868440XvLLIZ = C860570Xie.LIZ(searchSingleCommentVHLJLJJL2.d);
            if (c868440XvLLIZ != null) {
                ((HashSet) c868440XvLLIZ.c).clear();
            }
            searchSingleCommentVHLJLJJL2.a.f8618t.LIZ.clear();
            MixCommentInfo commentInfo = searchMixFeed.getCommentInfo();
            if (commentInfo != null && (commentLIZ = commentInfo.LIZ()) != null) {
                searchSingleCommentVHLJLJJL2.a.n = CollectionsKt__CollectionsKt.mutableListOf(commentLIZ);
            }
            searchSingleCommentVHLJLJJL2.a.LJI(searchMixFeed.getAweme());
            SearchCardParams searchCardParams3 = searchSingleCommentVHLJLJJL2.a;
            searchCardParams3.p = bindPosition2;
            searchCardParams3.z = Integer.valueOf(searchMixFeed.getDocType());
            searchSingleCommentVHLJLJJL2.d.bind(searchSingleCommentVHLJLJJL2.e.getClass(), searchSingleCommentVHLJLJJL2.a);
        }
    }
}
