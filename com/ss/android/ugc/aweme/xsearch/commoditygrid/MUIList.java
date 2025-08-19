package com.ss.android.ugc.aweme.xsearch.commoditygrid;

import X.C2288841Ebf;
import X.C962760b3H;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.abmock.SettingsManager;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.settings.SearchCommodityRewriteRecyclerviewConfig;
import com.ss.android.ugc.aweme.xsearch.base.list.SearchBaseList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class MUIList extends SearchBaseList {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MUIList(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList
    public RecyclerView createRecyclerView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SettingsManager settingsManager = SettingsManager.getInstance();
        SearchCommodityRewriteRecyclerviewConfig searchCommodityRewriteRecyclerviewConfig = C962760b3H.LIZ;
        SearchCommodityRewriteRecyclerviewConfig searchCommodityRewriteRecyclerviewConfig2 = (SearchCommodityRewriteRecyclerviewConfig) settingsManager.getValueSafely("search_commodity_card_rewrite_recyclerview_settings", SearchCommodityRewriteRecyclerviewConfig.class, searchCommodityRewriteRecyclerviewConfig);
        if (searchCommodityRewriteRecyclerviewConfig2 != null) {
            searchCommodityRewriteRecyclerviewConfig = searchCommodityRewriteRecyclerviewConfig2;
        }
        if (searchCommodityRewriteRecyclerviewConfig.getEnable()) {
            return new C2288841Ebf(context, this);
        }
        RecyclerView recyclerViewCreateRecyclerView = super.createRecyclerView(context);
        Intrinsics.checkNotNullExpressionValue(recyclerViewCreateRecyclerView, "createRecyclerView(...)");
        return recyclerViewCreateRecyclerView;
    }
}
