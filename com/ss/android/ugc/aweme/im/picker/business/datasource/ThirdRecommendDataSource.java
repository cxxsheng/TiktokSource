package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C1754270vdu;
import X.C1841200xu7;
import X.C1841960xvL;
import X.C1842020xvR;
import X.InterfaceC1841700xuv;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImShareCandidateReduceExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ThirdRecommendDataSource extends NoSupportPageDataSource<C1842020xvR> implements InterfaceC1841700xuv {
    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        C1842020xvR item = (C1842020xvR) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        return C1841960xvL.LJ(item, null);
    }

    @Override // X.InterfaceC1841700xuv
    public final void LIZJ(List<? extends IMContact> contact) {
        float fFloatValue;
        Map<String, Float> map;
        Float f;
        Intrinsics.checkNotNullParameter(contact, "contact");
        for (IMContact iMContact : contact) {
            iMContact.putExtra("insert_type", "3sides");
            C1841200xu7 c1841200xu7 = this.LIZIZ;
            if (c1841200xu7 != null && (map = c1841200xu7.LJIILIIL) != null && (f = map.get(iMContact.getSecUid())) != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            iMContact.putExtra("3_sides_prob", Float.valueOf(fFloatValue));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    public final Object LJIIJJI(Continuation<? super List<? extends C1842020xvR>> continuation) {
        Map<String, Float> map;
        C1841200xu7 c1841200xu7 = this.LIZIZ;
        ArrayList arrayList = null;
        if (c1841200xu7 != null && (map = c1841200xu7.LJIILIIL) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Float> entry : map.entrySet()) {
                if (entry.getValue().floatValue() > AbImShareCandidateReduceExp.LIZ().LJFF()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            arrayList = new ArrayList(linkedHashMap.size());
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getKey());
            }
        }
        List<IMUser> listLIZLLL = C1754270vdu.LJIIIIZZ().LIZLLL(arrayList);
        if (listLIZLLL != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
            for (IMContact user : listLIZLLL) {
                Intrinsics.checkNotNullParameter(user, "user");
                C1842020xvR c1842020xvR = new C1842020xvR();
                c1842020xvR.LIZJ(user.getSecUid());
                arrayList2.add(c1842020xvR);
            }
            return arrayList2;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1841700xuv
    public final boolean LIZIZ(int i, List curList) {
        Intrinsics.checkNotNullParameter(curList, "curList");
        if ((AbImShareCandidateReduceExp.LIZ().LIZ() && curList.size() <= 2) || i > curList.size() || i < 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource, X.AbstractC1836530xma
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(int r6, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.picker.business.datasource.ThirdRecommendDataSource$getData$1
            if (r0 == 0) goto L54
            r4 = r7
            com.ss.android.ugc.aweme.im.picker.business.datasource.ThirdRecommendDataSource$getData$1 r4 = (com.ss.android.ugc.aweme.im.picker.business.datasource.ThirdRecommendDataSource$getData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L54
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L3f
            if (r1 != r0) goto L5a
            int r6 = r4.I$0
            java.lang.Object r0 = r4.L$1
            X.0xti r0 = (X.AbstractC1840950xti) r0
            java.lang.Object r2 = r4.L$0
            X.0xti r2 = (X.AbstractC1840950xti) r2
            kotlin.ResultKt.throwOnFailure(r3)
        L2c:
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r3)
            r0.LJIIIIZZ(r1)
            r0 = 0
            kotlin.Pair r0 = r2.LJIIIZ(r6, r0, r1)
            java.lang.Object r0 = r0.getSecond()
            return r0
        L3f:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.L$1 = r5
            r4.I$0 = r6
            r4.label = r0
            java.lang.Object r3 = r5.LJIIJJI(r4)
            if (r3 != r2) goto L51
            return r2
        L51:
            r2 = r5
            r0 = r5
            goto L2c
        L54:
            com.ss.android.ugc.aweme.im.picker.business.datasource.ThirdRecommendDataSource$getData$1 r4 = new com.ss.android.ugc.aweme.im.picker.business.datasource.ThirdRecommendDataSource$getData$1
            r4.<init>(r5, r7)
            goto L12
        L5a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.business.datasource.ThirdRecommendDataSource.LIZLLL(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
