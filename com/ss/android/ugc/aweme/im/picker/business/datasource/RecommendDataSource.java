package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C1841960xvL;
import X.C1842020xvR;
import X.C1849480y7T;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RecommendDataSource extends NoSupportPageDataSource<C1842020xvR> {
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(400));

    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        C1842020xvR item = (C1842020xvR) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        return C1841960xvL.LJ(item, "ShareContactList-RecommendDataSource");
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    public final Object LJIIJJI(Continuation<? super List<? extends C1842020xvR>> continuation) {
        List<C1842020xvR> listLIZJ;
        C1849480y7T c1849480y7T = (C1849480y7T) this.LJFF.getValue();
        if (c1849480y7T == null || (listLIZJ = c1849480y7T.LIZJ()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZJ;
    }
}
