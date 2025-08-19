package com.ss.android.ugc.aweme.discover.ui.feedcontainer.challenge;

import X.C0Y5X;
import X.C0YET;
import X.C0YEU;
import X.C0Z1K;
import X.C1165780gKj;
import X.C1178580gfN;
import X.C1347120l3D;
import X.C1972707hK;
import X.C899580ZAr;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.SearchChallenge;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchChallengeCard extends AbstractCachalotCard<SearchChallenge> {
    public final C1347120l3D e;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        View itemView = this.e.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchChallengeCard(ViewGroup parent, CachalotContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1347120l3D c1347120l3DT2 = C1347120l3D.t2(parent, null);
        Intrinsics.checkNotNullExpressionValue(c1347120l3DT2, "create(...)");
        this.e = c1347120l3DT2;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        String str;
        String str2;
        C899580ZAr keyword;
        String str3;
        SearchChallenge searchChallenge = (SearchChallenge) obj;
        if (searchChallenge != null) {
            C1347120l3D c1347120l3D = this.e;
            c1347120l3D.o = "search_result";
            int bindPosition = getBindPosition();
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            int iLIZIZ = C1165780gKj.LIZIZ("hashtag");
            String str4 = "";
            if (iSearchCommonMobParamProviderLIZ == null) {
                str = "";
                str2 = "";
            } else {
                str2 = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZ;
                str = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZIZ;
            }
            LogPbBean logPbBean = searchChallenge.logPbBean;
            if (logPbBean == null) {
                logPbBean = new LogPbBean();
                logPbBean.setImprId("");
            }
            String imprId = logPbBean.getImprId();
            String strLJFF = C1972707hK.LIZ.LJFF(imprId);
            C0Y5X.LIZ.getClass();
            String strLIZ = C0YEU.LIZ(2);
            ISearchContext.LIZ.getClass();
            String strLIZ2 = C0YET.LIZ(2);
            ItemMobParam.LJLIL.getClass();
            ItemMobParam itemMobParam = new ItemMobParam();
            itemMobParam.LJII = "search_result";
            itemMobParam.LIZ = false;
            itemMobParam.LJIIZILJ(str2);
            Intrinsics.checkNotNull(imprId);
            itemMobParam.LJIIJ(imprId);
            Intrinsics.checkNotNull(strLJFF);
            itemMobParam.LJIILL(strLJFF);
            itemMobParam.LJIILL = logPbBean;
            itemMobParam.LJIIZILJ = bindPosition;
            itemMobParam.LJIJ(str);
            itemMobParam.LIZIZ = 2;
            itemMobParam.LJJ(strLIZ);
            itemMobParam.LJIJI(strLIZ2);
            c1347120l3D.LJJII(itemMobParam);
            this.e.q = getBindPosition();
            ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter = (ISearchKeywordContract$IKeywordPresenter) getContext().LIZLLL(ISearchKeywordContract$IKeywordPresenter.class);
            if (iSearchKeywordContract$IKeywordPresenter != null && (keyword = iSearchKeywordContract$IKeywordPresenter.getKeyword()) != null && (str3 = keyword.LIZ) != null) {
                str4 = str3;
            }
            this.e.s2(searchChallenge, str4);
        }
    }

    public static final class Factory extends C0Z1K<SearchChallenge> {
        public static volatile Factory LIZIZ;

        public static Factory LIZ() {
            if (LIZIZ == null) {
                synchronized (Factory.class) {
                    if (LIZIZ == null) {
                        LIZIZ = new Factory();
                    }
                }
            }
            return LIZIZ;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
        public final String getCardType() {
            return "379520";
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
        public final CachalotCard<?> createRenderableCard(CachalotContext context, ViewGroup parent, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new SearchChallengeCard(parent, context);
        }
    }
}
