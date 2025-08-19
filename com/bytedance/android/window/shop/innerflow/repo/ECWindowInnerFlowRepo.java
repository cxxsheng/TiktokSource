package com.bytedance.android.window.shop.innerflow.repo;

import X.AbstractC547270LRq;
import X.AbstractC608220Nmb;
import X.C0LU2;
import X.C0LU3;
import X.C0LU5;
import X.C264110AGo;
import X.C357750Dta;
import X.C612180Nsz;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes6.dex */
public final class ECWindowInnerFlowRepo {
    public final C0LU5<C264110AGo, AbstractC608220Nmb> LIZ = new C0LU5<>(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(602, new Pair(C612180Nsz.class, new ECWindowInnerFlowRepo$mixDataTransformer$1(C0LU3.LIZ)))));
    public final C0LU2 LIZIZ;
    public final ECWindowInnerFlowReqParam LIZJ;
    public final ECWindowInnerFlowRemoteDataSource LIZLLL;
    public final Mutex LJ;

    public ECWindowInnerFlowRepo() {
        ECWindowInnerFlowRemoteDataSource eCWindowInnerFlowRemoteDataSource = new ECWindowInnerFlowRemoteDataSource();
        this.LIZIZ = new C0LU2();
        this.LIZJ = new ECWindowInnerFlowReqParam();
        this.LIZLLL = eCWindowInnerFlowRemoteDataSource;
        this.LJ = MutexKt.Mutex$default(false, 1, null);
    }

    public final Object LIZ(Continuation<? super AbstractC547270LRq<List<AbstractC608220Nmb>>> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new ECWindowInnerFlowRepo$getInnerFlowData$2(this, null), continuation);
    }

    public final Object LIZJ(Continuation<? super C357750Dta> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new ECWindowInnerFlowRepo$getShopCartInfo$2(this, null), continuation);
    }

    public final void LIZLLL(List<? extends AbstractC608220Nmb> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends AbstractC608220Nmb> it = list.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().getClass();
            arrayList2.add(null);
        }
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        String customId = this.LIZJ.getCustomId();
        if (customId != null) {
            mutableList.add(customId);
            this.LIZJ.setCustomId(null);
            this.LIZJ.setPromotionId(null);
        }
        for (String strRelease : mutableList) {
            StringBuilder filterPromotionIds = this.LIZJ.getFilterPromotionIds();
            if (this.LIZJ.getFilterPromotionIds().length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(',');
                sb.append(strRelease);
                strRelease = StringBuilderCache.release(sb);
            }
            filterPromotionIds.append(strRelease);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowReqParam r9, kotlin.coroutines.Continuation<? super com.bytedance.android.window.shop.innerflow.entity.dto.ECShopInnerFlowDTO> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRepo$getInnerFlowDataSafely$1
            if (r0 == 0) goto L71
            r6 = r10
            com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRepo$getInnerFlowDataSafely$1 r6 = (com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRepo$getInnerFlowDataSafely$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L71
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r7 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 2
            r1 = 1
            if (r0 == 0) goto L32
            if (r0 == r1) goto L26
            if (r0 != r4) goto L77
            kotlin.ResultKt.throwOnFailure(r7)
        L25:
            return r7
        L26:
            java.lang.Object r9 = r6.L$1
            com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowReqParam r9 = (com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowReqParam) r9
            java.lang.Object r3 = r6.L$0
            com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRepo r3 = (com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRepo) r3
            kotlin.ResultKt.throwOnFailure(r7)
            goto L45
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource r0 = r8.LIZLLL
            r6.L$0 = r8
            r6.L$1 = r9
            r6.label = r1
            java.lang.Object r7 = r0.LIZ(r9, r6)
            if (r7 != r5) goto L44
            return r5
        L44:
            r3 = r8
        L45:
            com.bytedance.android.window.shop.innerflow.entity.dto.ECShopInnerFlowDTO r7 = (com.bytedance.android.window.shop.innerflow.entity.dto.ECShopInnerFlowDTO) r7
            r2 = 0
            if (r7 != 0) goto L4b
            return r2
        L4b:
            boolean r0 = r7.getHasMore()
            if (r0 == 0) goto L25
            java.util.List r0 = r7.getMixCards()
            if (r0 == 0) goto L5d
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L25
        L5d:
            long r0 = r7.getCursor()
            r9.setPageNum(r0)
            r6.L$0 = r2
            r6.L$1 = r2
            r6.label = r4
            java.lang.Object r7 = r3.LIZIZ(r9, r6)
            if (r7 != r5) goto L25
            return r5
        L71:
            com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRepo$getInnerFlowDataSafely$1 r6 = new com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRepo$getInnerFlowDataSafely$1
            r6.<init>(r8, r10)
            goto L12
        L77:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRepo.LIZIZ(com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowReqParam, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
