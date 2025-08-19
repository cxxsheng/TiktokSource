package com.ss.android.ugc.aweme.discover.ui.live;

import X.C874740YDd;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchCommodityTagInfo;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchLiveCommodityBottomBar {
    public final FrameLayout LIZ;
    public final View LIZIZ;
    public Aweme LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public static String LIZ(SearchMixFeed data) {
        List<SearchCommodityTagInfo> tagInfos;
        Intrinsics.checkNotNullParameter(data, "data");
        float f = C874740YDd.LIZ;
        int i = 0;
        if (data.commodityList.size() == 1) {
            Gson gson = GsonHolder.LIZIZ().getGson();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            SearchCommodityAwemeExtra searchCommodityAwemeExtra = data.commodityList.get(0);
            if (searchCommodityAwemeExtra != null && (tagInfos = searchCommodityAwemeExtra.getTagInfos()) != null) {
                for (Object obj : tagInfos) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("label");
                    sb.append(i2);
                    String strRelease = StringBuilderCache.release(sb);
                    String labelName = ((SearchCommodityTagInfo) obj).getLabelName();
                    if (labelName == null) {
                        labelName = "";
                    }
                    linkedHashMap.put(strRelease, labelName);
                    i = i2;
                }
            }
            return GsonProtectorUtils.toJson(gson, linkedHashMap);
        }
        return null;
    }

    public SearchLiveCommodityBottomBar(FrameLayout container, View itemView) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = container;
        this.LIZIZ = itemView;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 733));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 734));
    }
}
