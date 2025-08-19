package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods;

import X.C1181120gjT;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.utils.SearchCommonTools;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ExtensionKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(293));

    public static final List<SearchAggregateCommodity> LIZIZ(FeedModel feedModel) {
        Intrinsics.checkNotNullParameter(feedModel, "<this>");
        List<FeedStructModel> flatList = feedModel.getFlatList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = flatList.iterator();
        while (it.hasNext()) {
            BusinessDataItem businessDataItem = ((FeedStructModel) it.next()).getBusinessDataItem();
            Object data = null;
            if (businessDataItem != null) {
                data = businessDataItem.getData();
            }
            if ((data instanceof SearchAggregateCommodity) && data != null) {
                arrayList.add(data);
            }
        }
        return arrayList;
    }

    public static final SearchAggregateCommodity LIZ(FeedStructModel feedStructModel) {
        Object data;
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        if (businessDataItem != null && businessDataItem.getData() != null) {
            BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
            if (businessDataItem2 != null) {
                data = businessDataItem2.getData();
            } else {
                data = null;
            }
            if (!(data instanceof SearchAggregateCommodity)) {
                return null;
            }
            return (SearchAggregateCommodity) data;
        }
        Lazy lazy = SearchCommonTools.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("businessDataItem has error : ");
        sb.append(feedStructModel.getBusinessDataItem());
        Exception exc = new Exception(StringBuilderCache.release(sb));
        C1181120gjT.LIZJ("SearchCustomCrash", "SearchCommonCustomCrash", exc);
        Ensure.ensureNotReachHere(exc, "SearchCommonCustomCrash");
        return null;
    }
}
