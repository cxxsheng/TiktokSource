package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import X.AbstractC878530YRs;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GuideSearchDataBindConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.GuideSearchData;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SearchGuideSearchCardFactory extends AbstractC878530YRs<GuideSearchData> {
    public static volatile SearchGuideSearchCardFactory LIZIZ;

    public static SearchGuideSearchCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchGuideSearchCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchGuideSearchCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "1037";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractCachalotCard<GuideSearchData>(cachalotContext) { // from class: X.0ghP
            public final CachalotContext e;
            public final C1179820ghN f;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final View getView() {
                return this.f;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext);
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
                this.e = cachalotContext;
                this.f = new C1179820ghN(cachalotContext);
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onBindData(Object obj, JSONObject jSONObject) {
                String str2;
                GuideSearchWordsExtra guideSearchWordsExtraLIZ;
                List<GuideSearchWord> listLIZLLL;
                List<GuideSearchWord> listLIZLLL2;
                C899580ZAr keyword;
                GuideSearchData guideSearchData = (GuideSearchData) obj;
                ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter = (ISearchKeywordContract$IKeywordPresenter) this.e.LIZLLL(ISearchKeywordContract$IKeywordPresenter.class);
                GuideSearchDataBindConfig guideSearchDataBindConfigLIZJ = null;
                if (iSearchKeywordContract$IKeywordPresenter != null && (keyword = iSearchKeywordContract$IKeywordPresenter.getKeyword()) != null) {
                    str2 = keyword.LIZ;
                } else {
                    str2 = null;
                }
                Intrinsics.checkNotNull(str2);
                String str3 = (String) this.e.LJ(String.class, "labelName");
                Object objLIZLLL = this.e.LIZLLL(Fragment.class);
                Intrinsics.checkNotNull(objLIZLLL);
                C1179880ghT c1179880ghTLIZ = C1179890ghU.LIZ((Fragment) objLIZLLL);
                Object objLIZLLL2 = this.e.LIZLLL(SearchResultParam.class);
                Intrinsics.checkNotNull(objLIZLLL2);
                SearchResultParam searchResultParam = (SearchResultParam) objLIZLLL2;
                if (Intrinsics.areEqual(c1179880ghTLIZ.c, guideSearchData) || (searchResultParam.isFromCommodityGuideSearch() && !Intrinsics.areEqual(searchResultParam.getEnterMethod(), "switch_tab") && !searchResultParam.isOpenNewSearchContainer())) {
                    searchResultParam.setOpenNewSearchContainer(false);
                    List<GuideSearchWord> list = c1179880ghTLIZ.a;
                    if (list != null) {
                        C1179820ghN c1179820ghN = this.f;
                        if (guideSearchData != null) {
                            guideSearchWordsExtraLIZ = guideSearchData.LIZ();
                            guideSearchDataBindConfigLIZJ = guideSearchData.LIZJ();
                        } else {
                            guideSearchWordsExtraLIZ = null;
                        }
                        c1179820ghN.LIZLLL(list, guideSearchWordsExtraLIZ, guideSearchDataBindConfigLIZJ, str2, str3, false, false);
                        return;
                    }
                }
                if (guideSearchData != null && (listLIZLLL2 = guideSearchData.LIZLLL()) != null && (!listLIZLLL2.isEmpty())) {
                    this.f.setSearchResultParam(searchResultParam);
                }
                C1179820ghN c1179820ghN2 = this.f;
                if (guideSearchData != null) {
                    listLIZLLL = guideSearchData.LIZLLL();
                } else {
                    listLIZLLL = null;
                }
                Intrinsics.checkNotNull(listLIZLLL);
                c1179820ghN2.LIZLLL(listLIZLLL, guideSearchData.LIZ(), guideSearchData.LIZJ(), str2, str3, false, false);
                c1179880ghTLIZ.a = null;
                c1179880ghTLIZ.b = 0;
                c1179880ghTLIZ.c = guideSearchData;
                c1179880ghTLIZ.a = guideSearchData.LIZLLL();
            }
        };
    }
}
