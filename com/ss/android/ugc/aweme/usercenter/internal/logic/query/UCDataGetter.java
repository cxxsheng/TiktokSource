package com.ss.android.ugc.aweme.usercenter.internal.logic.query;

import X.AbstractC380560EpH;
import X.C379360EnL;
import X.C379370EnM;
import X.C379380EnN;
import X.C379460EnV;
import X.C379670Enq;
import X.C379880EoB;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UCDataGetter {
    public static final UCDataGetter LIZ = new UCDataGetter();

    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.usercenter.internal.model.UCTable r8, java.util.List<java.lang.String> r9, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse<java.util.List<X.C379630Enm>>> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.usercenter.internal.logic.query.UCDataGetter$getRowsFromRemote$1
            if (r0 == 0) goto L71
            r6 = r10
            com.ss.android.ugc.aweme.usercenter.internal.logic.query.UCDataGetter$getRowsFromRemote$1 r6 = (com.ss.android.ugc.aweme.usercenter.internal.logic.query.UCDataGetter$getRowsFromRemote$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L71
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L47
            if (r0 != r4) goto L81
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L33:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r0 = r1.next()
            X.0EnL r0 = (X.C379360EnL) r0
            X.0Enm r0 = X.C379880EoB.LIZLLL(r0)
            r2.add(r0)
            goto L33
        L47:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask r3 = new com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask
            r3.<init>(r8)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r9.iterator()
        L58:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r0 = r1.next()
            if (r0 == 0) goto L58
            r2.add(r0)
            goto L58
        L68:
            r6.label = r4
            java.lang.Object r1 = r3.LIZIZ(r8, r2, r6)
            if (r1 != r5) goto L22
            return r5
        L71:
            com.ss.android.ugc.aweme.usercenter.internal.logic.query.UCDataGetter$getRowsFromRemote$1 r6 = new com.ss.android.ugc.aweme.usercenter.internal.logic.query.UCDataGetter$getRowsFromRemote$1
            r6.<init>(r7, r10)
            goto L12
        L77:
            X.0Enq r0 = com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse r0 = X.C379670Enq.LIZIZ(r2)
            return r0
        L81:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.usercenter.internal.logic.query.UCDataGetter.LIZIZ(com.ss.android.ugc.aweme.usercenter.internal.model.UCTable, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v23, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    public static UserCenterResponse LIZ(UCTable table, C379460EnV param, Function1 function1) {
        ?? LIZ2;
        List<C379360EnL> list;
        ?? EmptyList;
        Object obj;
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(param, "param");
        C379370EnM c379370EnM = new C379370EnM();
        c379370EnM.LIZIZ = function1;
        List<C379360EnL> list2 = null;
        if (param.LIZ) {
            List<C379380EnN> joinTables = param.LIZJ;
            Intrinsics.checkNotNullParameter(joinTables, "joinTables");
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(joinTables, null, "[", "]", 0, null, AFLambdaS360S0000000_8.get$arr$(320), 25, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryWithPrimaryTable, ");
            sb.append(table);
            sb.append(", joinTables:");
            sb.append(strJoinToString$default);
            c379370EnM.LIZIZ(StringBuilderCache.release(sb));
            Object objLJIIJ = table.getStorage().LJI().LJIIJ();
            if (Result.m1872isFailureimpl(objLJIIJ)) {
                obj = null;
            } else {
                obj = objLJIIJ;
            }
            List<? extends AbstractC380560EpH> listEmptyList = (List) obj;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("queryWithPrimaryTable, result:");
            sb2.append(listEmptyList.size());
            c379370EnM.LIZIZ(StringBuilderCache.release(sb2));
            if (Result.m1872isFailureimpl(objLJIIJ)) {
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLJIIJ);
                if (thM1869exceptionOrNullimpl == null) {
                    thM1869exceptionOrNullimpl = new RuntimeException("queryAllWithResp");
                }
                ?? CreateFailure = ResultKt.createFailure(thM1869exceptionOrNullimpl);
                Result.m1866constructorimpl(CreateFailure);
                list = CreateFailure;
            } else {
                List<C379360EnL> listLIZ = c379370EnM.LIZ(table, listEmptyList, joinTables);
                Result.m1866constructorimpl(listLIZ);
                list = listLIZ;
            }
        } else {
            boolean z = param.LIZLLL;
            List<C379380EnN> joinTables2 = param.LIZJ;
            List<String> list3 = param.LIZIZ;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list3) {
                if (obj2 != null) {
                    arrayList.add(obj2);
                }
            }
            Intrinsics.checkNotNullParameter(joinTables2, "joinTables");
            String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(joinTables2, null, "[", "]", 0, null, AFLambdaS360S0000000_8.get$arr$(319), 25, null);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("queryWithIds, ");
            sb3.append(table);
            sb3.append(", jointTables:");
            sb3.append(strJoinToString$default2);
            sb3.append(", isPrimaryAllowNetGetMiss:");
            sb3.append(z);
            sb3.append(", ids count:");
            sb3.append(arrayList.size());
            c379370EnM.LIZIZ(StringBuilderCache.release(sb3));
            if (arrayList.isEmpty()) {
                List<C379360EnL> listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                Result.m1866constructorimpl(listEmptyList2);
                list = listEmptyList2;
            } else {
                SingleTableQueryTask singleTableQueryTask = new SingleTableQueryTask(table, !z, c379370EnM.LIZ);
                singleTableQueryTask.LJ = c379370EnM.LIZIZ;
                Object objLIZIZ = singleTableQueryTask.LIZIZ(arrayList, true);
                if (Result.m1872isFailureimpl(objLIZIZ)) {
                    Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objLIZIZ);
                    if (thM1869exceptionOrNullimpl2 == null) {
                        thM1869exceptionOrNullimpl2 = new RuntimeException("queryAndCacheNotExist");
                    }
                    ?? CreateFailure2 = ResultKt.createFailure(thM1869exceptionOrNullimpl2);
                    Result.m1866constructorimpl(CreateFailure2);
                    list = CreateFailure2;
                } else {
                    if (Result.m1872isFailureimpl(objLIZIZ)) {
                        objLIZIZ = null;
                    }
                    List<? extends AbstractC380560EpH> listEmptyList3 = (List) objLIZIZ;
                    if (listEmptyList3 == null) {
                        listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (joinTables2.isEmpty()) {
                        LIZ2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList3, 10));
                        for (Object obj3 : listEmptyList3) {
                            C379360EnL c379360EnL = new C379360EnL();
                            c379360EnL.LIZ.put(table, obj3);
                            LIZ2.add(c379360EnL);
                        }
                    } else {
                        LIZ2 = c379370EnM.LIZ(table, listEmptyList3, joinTables2);
                    }
                    c379370EnM.LIZIZ("queryWithIds, result:" + LIZ2.size());
                    Result.m1866constructorimpl(LIZ2);
                    list = LIZ2;
                }
            }
        }
        if (Result.m1872isFailureimpl(list)) {
            C379670Enq c379670Enq = UserCenterResponse.Companion;
            Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(list);
            if (thM1869exceptionOrNullimpl3 == null) {
                thM1869exceptionOrNullimpl3 = new RuntimeException("error");
            }
            c379670Enq.getClass();
            return C379670Enq.LIZ(thM1869exceptionOrNullimpl3);
        }
        if (!Result.m1872isFailureimpl(list)) {
            list2 = list;
        }
        List<C379360EnL> list4 = list2;
        if (list4 != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
            Iterator it = list4.iterator();
            while (it.hasNext()) {
                EmptyList.add(C379880EoB.LIZLLL((C379360EnL) it.next()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        UserCenterResponse.Companion.getClass();
        return C379670Enq.LIZIZ(EmptyList);
    }
}
