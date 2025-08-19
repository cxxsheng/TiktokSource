package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C1841960xvL;
import X.C1842020xvR;
import X.C1849480y7T;
import X.InterfaceC1841700xuv;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImShareCandidateReduceExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RecommendGroupDataSource extends NoSupportPageDataSource<IMContact> implements InterfaceC1841700xuv {
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(401));

    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        IMContact item = (IMContact) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        return item;
    }

    @Override // X.InterfaceC1841700xuv
    public final void LIZJ(List<? extends IMContact> contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Iterator<T> it = contact.iterator();
        while (it.hasNext()) {
            ((IMContact) it.next()).putExtra("insert_type", "recommend_group");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    public final Object LJIIJJI(Continuation<? super List<? extends IMContact>> continuation) {
        List<C1842020xvR> listEmptyList;
        C1849480y7T c1849480y7T = (C1849480y7T) this.LJFF.getValue();
        if (c1849480y7T == null || (listEmptyList = c1849480y7T.LIZJ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEmptyList) {
            C1842020xvR c1842020xvR = (C1842020xvR) obj;
            String strLIZIZ = c1842020xvR.LIZIZ();
            if (strLIZIZ == null || strLIZIZ.length() == 0) {
                if (c1842020xvR.LIZ() != null) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IMContact iMContactLJ = C1841960xvL.LJ((C1842020xvR) it.next(), null);
            if (iMContactLJ != null) {
                arrayList2.add(iMContactLJ);
            }
        }
        return arrayList2;
    }

    @Override // X.InterfaceC1841700xuv
    public final boolean LIZIZ(int i, List curList) {
        Intrinsics.checkNotNullParameter(curList, "curList");
        if ((AbImShareCandidateReduceExp.LIZ().LIZ() && curList.size() <= 2) || i > curList.size() || i < 0) {
            return false;
        }
        return true;
    }
}
