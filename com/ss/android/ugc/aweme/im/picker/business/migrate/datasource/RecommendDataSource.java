package com.ss.android.ugc.aweme.im.picker.business.migrate.datasource;

import X.C0LUF;
import X.C0MRR;
import X.C1754270vdu;
import X.C1841960xvL;
import X.C1842020xvR;
import X.C1849480y7T;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class RecommendDataSource extends C0MRR<IMContact> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(403));

    @Override // X.C0MRR
    public final Object LJI(Continuation<? super Result<? extends List<? extends IMContact>>> continuation) {
        List<C1842020xvR> listEmptyList;
        C1849480y7T c1849480y7T = (C1849480y7T) this.LIZ.getValue();
        if (c1849480y7T == null || (listEmptyList = c1849480y7T.LIZJ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listEmptyList.iterator();
        while (it.hasNext()) {
            IMContact iMContactLJ = C1841960xvL.LJ((C1842020xvR) it.next(), "ShareContactList-RecommendDataSource");
            if (iMContactLJ != null) {
                arrayList.add(iMContactLJ);
            }
        }
        Result.m1866constructorimpl(arrayList);
        return arrayList;
    }

    @Override // X.C0MRR, X.C0LU6
    public final Object LJ(String str, List<? extends IMContact> list, Continuation<? super C0LUF<IMContact>> continuation) {
        List listLIZLLL = C1754270vdu.LIZJ().LIZLLL(str, list);
        if (listLIZLLL == null) {
            listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C0LUF(str, listLIZLLL, false, 0L);
    }
}
