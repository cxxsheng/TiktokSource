package com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker;

import X.C0LUF;
import X.C0MRR;
import X.C1754270vdu;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IncentiveGroupRecommendDataSource extends C0MRR<IMContact> {
    public final GetGroupNormalRecommendResponse.RecommendNormalGroupStruct LIZ;
    public List<? extends IMContact> LIZIZ;

    public IncentiveGroupRecommendDataSource(GetGroupNormalRecommendResponse.RecommendNormalGroupStruct recommendStruct) {
        Intrinsics.checkNotNullParameter(recommendStruct, "recommendStruct");
        this.LIZ = recommendStruct;
        this.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    @Override // X.C0MRR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$onLoad$1
            if (r0 == 0) goto L3c
            r4 = r6
            com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$onLoad$1 r4 = (com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$onLoad$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3c
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L28
            if (r0 != r1) goto L42
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            java.util.List r3 = (java.util.List) r3
        L24:
            kotlin.Result.m1866constructorimpl(r3)
            return r3
        L28:
            kotlin.ResultKt.throwOnFailure(r3)
            java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r3 = r5.LIZIZ
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L24
            r4.label = r1
            java.lang.Object r3 = r5.LJII(r4)
            if (r3 != r2) goto L22
            return r2
        L3c:
            com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$onLoad$1 r4 = new com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$onLoad$1
            r4.<init>(r5, r6)
            goto L12
        L42:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource.LJI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$prepareIMContact$1
            if (r0 == 0) goto L57
            r5 = r7
            com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$prepareIMContact$1 r5 = (com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$prepareIMContact$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L57
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L31
            if (r0 != r3) goto L5d
            java.lang.Object r1 = r5.L$1
            com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource r1 = (com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource) r1
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource r0 = (com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource) r0
            kotlin.ResultKt.throwOnFailure(r2)
        L2a:
            java.util.List r2 = (java.util.List) r2
            r1.LIZIZ = r2
            java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r0 = r0.LIZIZ
            return r0
        L31:
            kotlin.ResultKt.throwOnFailure(r2)
            com.bd.im.model.group.join.GetGroupNormalRecommendResponse$RecommendNormalGroupStruct r0 = r6.LIZ
            java.util.List r2 = r0.getRecommendUserIds()
            if (r2 != 0) goto L41
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L41:
            com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$prepareIMContact$2 r1 = new com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$prepareIMContact$2
            r0 = 0
            r1.<init>(r2, r0)
            r5.L$0 = r6
            r5.L$1 = r6
            r5.label = r3
            java.lang.Object r2 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r1, r5)
            if (r2 != r4) goto L54
            return r4
        L54:
            r0 = r6
            r1 = r6
            goto L2a
        L57:
            com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$prepareIMContact$1 r5 = new com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$prepareIMContact$1
            r5.<init>(r6, r7)
            goto L12
        L5d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource.LJII(kotlin.coroutines.Continuation):java.lang.Object");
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
