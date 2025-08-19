package com.ss.android.ugc.aweme.im.share.sharelist.data;

import X.C1856490yIm;
import X.C1856690yJ6;
import com.ss.android.ugc.aweme.im.share.sharelist.fetch.GetShareListResponse;
import com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareSourceAttr;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class UpdateContactHelper {
    public static final UpdateContactHelper LIZ = new UpdateContactHelper();

    public static void LIZJ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C1856690yJ6.LIZLLL(new UpdateContactHelper$updateListFromRemoveOrRecover$1(list, null));
    }

    public static void LJ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C1856690yJ6.LIZLLL(new UpdateContactHelper$updateListFromShareComplete$1(list, null));
    }

    public static boolean LIZ(String str) {
        boolean z;
        Map<String, ShareSourceAttr> mapLJJLJLI;
        ShareSourceAttr shareSourceAttr;
        Integer numLIZIZ;
        GetShareListResponse getShareListResponseLIZIZ = C1856490yIm.LIZIZ();
        if (getShareListResponseLIZIZ != null && (mapLJJLJLI = getShareListResponseLIZIZ.LJJLJLI()) != null && (shareSourceAttr = mapLJJLJLI.get(str)) != null && (numLIZIZ = shareSourceAttr.LIZIZ()) != null && numLIZIZ.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<X.C560020Lr3> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper$updateAggregateRecentShareContactByReplace$1
            if (r0 == 0) goto L7c
            r6 = r9
            com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper$updateAggregateRecentShareContactByReplace$1 r6 = (com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper$updateAggregateRecentShareContactByReplace$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7c
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r2 = 2
            r1 = 1
            java.lang.String r3 = "aggregate_recent_share"
            if (r0 == 0) goto L4d
            if (r0 == r1) goto L8a
            if (r0 != r2) goto L82
            java.lang.Object r8 = r6.L$0
            java.util.List r8 = (java.util.List) r8
            kotlin.ResultKt.throwOnFailure(r5)
        L2b:
            X.0yIq r4 = new X.0yIq
            r0 = 0
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            long r0 = X.C1737530vCu.LIZJ()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "timestamp"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r4.<init>(r3, r8, r2, r0)
            X.C1856490yIm.LJ(r3, r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4d:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r0 = LIZ(r3)
            if (r0 != 0) goto L61
            r6.label = r1
            java.lang.String r0 = "updateShareContact key: aggregate_recent_share disallowed by server"
            kotlin.Unit r0 = X.C1856690yJ6.LIZ(r0, r6)
            if (r0 != r4) goto L8d
            return r4
        L61:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "CrossUpdateContactSource updateShareContact key: aggregate_recent_share, result: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.L$0 = r8
            r6.label = r2
            kotlin.Unit r0 = X.C1856690yJ6.LIZ(r0, r6)
            if (r0 != r4) goto L2b
            return r4
        L7c:
            com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper$updateAggregateRecentShareContactByReplace$1 r6 = new com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper$updateAggregateRecentShareContactByReplace$1
            r6.<init>(r7, r9)
            goto L12
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L8a:
            kotlin.ResultKt.throwOnFailure(r5)
        L8d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper.LIZIZ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0131  */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(java.util.List<X.C560020Lr3> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper.LJFF(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.lang.String r10, X.C1856530yIq r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper$updateListFromServer$1
            if (r0 == 0) goto Lb6
            r7 = r12
            com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper$updateListFromServer$1 r7 = (com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper$updateListFromServer$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb6
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r4 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r8 = 1
            if (r0 == 0) goto L38
            if (r0 != r8) goto Lbd
            long r0 = r7.J$1
            long r2 = r7.J$0
            java.lang.Object r11 = r7.L$1
            X.0yIq r11 = (X.C1856530yIq) r11
            java.lang.Object r10 = r7.L$0
            java.lang.String r10 = (java.lang.String) r10
            kotlin.ResultKt.throwOnFailure(r4)
        L2e:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L35
            X.C1856490yIm.LJ(r10, r11)
        L35:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L38:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.String r1 = "aggregate_recent_share"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r1)
            if (r0 == 0) goto Lb2
            X.0yIq r0 = X.C1856490yIm.LIZ(r1)
            java.lang.String r1 = "timestamp"
            if (r0 == 0) goto Laf
            java.util.Map r0 = r0.LIZJ()
            if (r0 == 0) goto Laf
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Laf
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto Laf
            long r2 = r0.longValue()
        L63:
            java.util.Map r0 = r11.LIZJ()
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lac
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto Lac
            long r0 = r0.longValue()
        L7b:
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r4 = "updateListFromServer: "
            r5.append(r4)
            r5.append(r10)
            java.lang.String r4 = ", oldTimeStamp: "
            r5.append(r4)
            r5.append(r2)
            java.lang.String r4 = ", newTimeStamp: "
            r5.append(r4)
            r5.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            r7.L$0 = r10
            r7.L$1 = r11
            r7.J$0 = r2
            r7.J$1 = r0
            r7.label = r8
            kotlin.Unit r4 = X.C1856690yJ6.LIZ(r4, r7)
            if (r4 != r6) goto L2e
            return r6
        Lac:
            r0 = 0
            goto L7b
        Laf:
            r2 = 0
            goto L63
        Lb2:
            X.C1856490yIm.LJ(r10, r11)
            goto L35
        Lb6:
            com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper$updateListFromServer$1 r7 = new com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper$updateListFromServer$1
            r7.<init>(r9, r12)
            goto L12
        Lbd:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper.LIZLLL(java.lang.String, X.0yIq, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
