package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC887460Ykv;
import X.C0YBY;
import X.C0Z65;
import X.C0ZHL;
import X.C874120YAt;
import X.C882090YcG;
import X.C882720YdH;
import X.InterfaceC874300YBl;
import X.InterfaceC891850Ys0;
import X.InterfaceC897950Z4k;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchRecommendCellBCard extends AbstractC887460Ykv<SearchMixFeed> {
    public final ViewGroup e;
    public String f;
    public final Lazy g;

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return LJJLIIIJJIZ();
    }

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = LJJLIIIJJIZ().K;
        Intrinsics.checkNotNullExpressionValue(itemMobParam, "getItemMobParam(...)");
        return itemMobParam;
    }

    public final C0YBY LJJLIIIJJIZ() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C0YBY) value;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        View itemView = LJJLIIIJJIZ().itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0YBY c0ybyLJJLIIIJJIZ = LJJLIIIJJIZ();
        if ((c0ybyLJJLIIIJJIZ instanceof C0YBY) && c0ybyLJJLIIIJJIZ != null) {
            c0ybyLJJLIIIJJIZ.LJJIL();
            c0ybyLJJLIIIJJIZ.onViewAttachedToWindow();
        }
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0YBY c0ybyLJJLIIIJJIZ = LJJLIIIJJIZ();
        if ((c0ybyLJJLIIIJJIZ instanceof C0YBY) && c0ybyLJJLIIIJJIZ != null) {
            c0ybyLJJLIIIJJIZ.onViewDetachedFromWindow();
        }
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final Object onParseData(FeedStructModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        SearchMixFeed searchMixFeed = (SearchMixFeed) super.onParseData(model);
        if (searchMixFeed != null) {
            searchMixFeed.noDivider();
        }
        return searchMixFeed;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchRecommendCellBCard(ViewGroup parent, CachalotContext cachalotContext) {
        super(parent, cachalotContext);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.e = parent;
        this.f = "";
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 598));
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        String strOptString;
        String aid;
        String desc;
        ActivityResultCaller activityResultCaller;
        SearchResultParam searchResultParamLJJ;
        InterfaceC891850Ys0 interfaceC891850Ys0;
        CachalotFeedViewModule cachalotFeedViewModule;
        C0Z65 c0z65;
        FeedModel feedModelLJIJJLI;
        List<FeedStructModel> flatList;
        Object next;
        InterfaceC897950Z4k interfaceC897950Z4k;
        SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
        if (searchMixFeed != null) {
            if (jSONObject == null || (strOptString = jSONObject.optString("impr_id")) == null) {
                strOptString = "";
            }
            this.f = strOptString;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[bindViewHolder] searchId:");
            sb.append(this.f);
            sb.append(" aid:");
            Aweme aweme = searchMixFeed.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(" desc:");
            Aweme aweme2 = searchMixFeed.getAweme();
            if (aweme2 != null) {
                desc = aweme2.getDesc();
            } else {
                desc = null;
            }
            sb.append(desc);
            StringBuilderCache.release(sb);
            C0ZHL c0zhl = (C0ZHL) getContext().LIZLLL(C0ZHL.class);
            if (c0zhl != null) {
                activityResultCaller = c0zhl.LIZIZ;
            } else {
                activityResultCaller = null;
            }
            if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null) {
                searchResultParamLJJ = interfaceC897950Z4k.LJJ();
            } else {
                searchResultParamLJJ = null;
            }
            searchMixFeed.setRequestId(this.f);
            C874120YAt c874120YAt = (C874120YAt) getContext().LIZLLL(C874120YAt.class);
            if (c874120YAt != null) {
                Iterator<T> it = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC891850Ys0) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC891850Ys0)) {
                    next = null;
                }
                interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            } else {
                interfaceC891850Ys0 = null;
            }
            if (interfaceC891850Ys0 instanceof C882090YcG) {
                cachalotFeedViewModule = (CachalotFeedViewModule) interfaceC891850Ys0;
            } else {
                cachalotFeedViewModule = null;
            }
            final int bindPosition = getBindPosition();
            if (cachalotFeedViewModule != null && (c0z65 = cachalotFeedViewModule.f) != null && (feedModelLJIJJLI = c0z65.LJIJJLI()) != null && (flatList = feedModelLJIJJLI.getFlatList()) != null && !flatList.isEmpty()) {
                Iterator it2 = ((ArrayList) C882090YcG.b1(flatList)).iterator();
                int i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    BusinessDataItem businessDataItem = ((FeedStructModel) it2.next()).getBusinessDataItem();
                    if (businessDataItem != null && businessDataItem.getData() == searchMixFeed) {
                        if (i >= 0) {
                            bindPosition = i;
                        }
                    } else {
                        i++;
                    }
                }
            }
            LJJLIIIJJIZ().LJJII(C882720YdH.LLLZIIL(bindPosition, searchMixFeed, searchMixFeed.getServerLogData()));
            LJJLIIIJJIZ().L = new InterfaceC874300YBl() { // from class: X.0YIH
                @Override // X.InterfaceC874300YBl
                public final int LJIIZILJ() {
                    return bindPosition;
                }
            };
            LJJLIIIJJIZ().x2(searchResultParamLJJ, searchMixFeed.getAweme(), bindPosition, true);
        }
    }
}
