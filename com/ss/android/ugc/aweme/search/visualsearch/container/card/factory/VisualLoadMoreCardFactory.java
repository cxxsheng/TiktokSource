package com.ss.android.ugc.aweme.search.visualsearch.container.card.factory;

import X.AbstractC878530YRs;
import X.C777802u5;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.card.ClickToLoadMoreCard;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.aweme.search.mob.LoadMoreIconClickEvent;
import com.ss.android.ugc.aweme.search.mob.LoadMoreIconShowEvent;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class VisualLoadMoreCardFactory extends AbstractC878530YRs<C777802u5> {
    public static volatile VisualLoadMoreCardFactory LIZJ;
    public final String LIZIZ = "895615";

    public static VisualLoadMoreCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (VisualLoadMoreCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new VisualLoadMoreCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getViewType(CachalotContext cachalotContext, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        return "895615";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ClickToLoadMoreCard(parent, cachalotContext) { // from class: X.0Z4t
            @Override // com.ss.android.ugc.aweme.search.card.ClickToLoadMoreCard
            public final void LJJLIIIJJIZ(boolean z) {
                BaseSearchMobEvent loadMoreIconClickEvent;
                String searchId;
                String searchId2;
                MutableLiveData<String> mutableLiveData;
                Object objLIZLLL = getContext().LIZLLL(C0ZHL.class);
                Intrinsics.checkNotNull(objLIZLLL);
                C0ZHL c0zhl = (C0ZHL) objLIZLLL;
                VisualSearchResultViewModel visualSearchResultViewModelLIZ = C837900WnB.LIZ(c0zhl.LIZJ);
                if (z) {
                    loadMoreIconClickEvent = new LoadMoreIconShowEvent();
                } else {
                    loadMoreIconClickEvent = new LoadMoreIconClickEvent();
                }
                SearchData searchDataLJII = C897930Z4i.LJII(c0zhl);
                loadMoreIconClickEvent.LJJIJIIJI("general_search_scan");
                String value = null;
                if (searchDataLJII != null) {
                    searchId = searchDataLJII.getSearchId();
                } else {
                    searchId = null;
                }
                loadMoreIconClickEvent.LJJLL(searchId);
                if (searchDataLJII != null) {
                    searchId2 = searchDataLJII.getSearchId();
                } else {
                    searchId2 = null;
                }
                loadMoreIconClickEvent.LJJLIIIJ(searchId2);
                if (visualSearchResultViewModelLIZ != null && (mutableLiveData = visualSearchResultViewModelLIZ.d) != null) {
                    value = mutableLiveData.getValue();
                }
                loadMoreIconClickEvent.LJJI("raw_pic", value);
                loadMoreIconClickEvent.LJJI("button_type", MiPushMessage.KEY_CONTENT);
                loadMoreIconClickEvent.LJJIII(c0zhl.LIZIZ, "c346579.d0");
                loadMoreIconClickEvent.post();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(parent, cachalotContext);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext, "context");
            }
        };
    }
}
