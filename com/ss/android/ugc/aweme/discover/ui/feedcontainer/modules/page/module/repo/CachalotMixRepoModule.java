package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.repo;

import X.AbstractC887860YlZ;
import X.C898510Z6o;
import X.InterfaceC887610YlA;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CachalotMixRepoModule extends AbstractC887860YlZ<Object> implements InterfaceC887610YlA {
    @Override // X.InterfaceC887870Yla
    public final List<Object> LJJIIZ() {
        List<FeedStructModel> flatList;
        Object data;
        C898510Z6o c898510Z6oH = h();
        if (c898510Z6oH != null && (flatList = c898510Z6oH.getFlatList()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<FeedStructModel> it = flatList.iterator();
            while (it.hasNext()) {
                BusinessDataItem businessDataItem = it.next().getBusinessDataItem();
                if (businessDataItem != null && (data = businessDataItem.getData()) != null) {
                    arrayList.add(data);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC887610YlA
    public final List<FeedStructModel> y(Function1<? super FeedStructModel, Boolean> condition) {
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        Intrinsics.checkNotNullParameter(condition, "condition");
        ArrayList arrayList = new ArrayList();
        C898510Z6o c898510Z6oH = h();
        if (c898510Z6oH != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oH)) != null) {
            flatFeedModelToListHelperLJIIIIZZ.LIZLLL(new ALambdaS485S0200000_12(condition, (Function1<? super FeedStructModel, Boolean>) arrayList, (List<FeedStructModel>) 79));
        }
        return arrayList;
    }
}
