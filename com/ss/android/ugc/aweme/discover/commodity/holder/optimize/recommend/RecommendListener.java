package com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend;

import com.ss.android.ugc.aweme.discover.model.MarketRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchWord;
import com.ss.android.ugc.aweme.discover.model.ShopInfo;
import java.util.List;

/* loaded from: classes15.dex */
public interface RecommendListener {
    void LIZ(SearchWord searchWord, int i);

    void LIZIZ(MarketRecommendInfo marketRecommendInfo);

    void LIZJ(ShopInfo shopInfo);

    void LIZLLL(ShopInfo shopInfo);

    void LJ();

    void LJFF();

    void LJI(String str);

    void LJII(List<String> list);

    void LJIIIIZZ(ShopInfo shopInfo);

    void LJIIIZ(ShopInfo shopInfo);

    void LJIIJ(List<String> list);

    void LJIIJJI(SearchWord searchWord, int i);

    void onIconRecommendAreaShopClick(String str);

    void onIconRecommendAreaShopShow();
}
