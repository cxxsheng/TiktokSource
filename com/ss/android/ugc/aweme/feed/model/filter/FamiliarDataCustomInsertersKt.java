package com.ss.android.ugc.aweme.feed.model.filter;

import X.C1020750cYo;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes17.dex */
public final class FamiliarDataCustomInsertersKt {
    public static final /* synthetic */ int LIZ = 0;
    public static final List<Function2<InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>>, Continuation<? super Boolean>, Object>> familiarDataCustomInserters = CollectionsKt__CollectionsKt.mutableListOf(FamiliarDataCustomInsertersKt$familiarDataCustomInserters$1.INSTANCE, FamiliarDataCustomInsertersKt$familiarDataCustomInserters$2.INSTANCE, FamiliarDataCustomInsertersKt$familiarDataCustomInserters$3.INSTANCE, FamiliarDataCustomInsertersKt$familiarDataCustomInserters$4.INSTANCE);

    public static final List<Function2<InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>>, Continuation<? super Boolean>, Object>> LIZ() {
        return familiarDataCustomInserters;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList>, com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel<X.InterfaceC1020390cYE>> r12, kotlin.coroutines.Continuation<? super java.lang.Boolean> r13) {
        /*
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertersKt$tryInsertMateRecCard$1
            if (r0 == 0) goto Ld5
            r7 = r13
            com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertersKt$tryInsertMateRecCard$1 r7 = (com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertersKt$tryInsertMateRecCard$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Ld5
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r8 = 2
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L2b
            if (r0 == r4) goto L9e
            if (r0 != r8) goto Ldc
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r0
        L2b:
            kotlin.ResultKt.throwOnFailure(r1)
            X.10iI r1 = X.C19362310iI.LIZIZ
            boolean r0 = r1.LIZ()
            r11 = 0
            if (r0 != 0) goto L42
            boolean r0 = r1.LIZIZ()
            if (r0 != 0) goto L42
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r11)
            return r0
        L42:
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter r10 = com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter.LIZ
            java.lang.Object r0 = r12.LIZIZ()
            X.0G80 r0 = (X.C0G80) r0
            java.lang.Object r0 = r0.getData()
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r0 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList) r0
            if (r0 == 0) goto L9c
            java.util.List r9 = r0.getItems()
        L56:
            X.0cXK r3 = new X.0cXK
            java.lang.Object r0 = r12.request()
            X.0cYo r0 = (X.C1020750cYo) r0
            DATA r0 = r0.LIZ
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r0 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList) r0
            if (r0 == 0) goto L9a
            java.util.List r2 = r0.getItems()
        L68:
            java.lang.Object r0 = r12.LIZIZ()
            X.0cdB r0 = (X.AbstractC1023460cdB) r0
            int r0 = r0.getListQueryType()
            if (r0 != r4) goto L98
            r1 = 1
        L75:
            java.lang.Object r0 = r12.LIZIZ()
            X.0G80 r0 = (X.C0G80) r0
            java.lang.Object r0 = r0.getData()
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r0 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList) r0
            if (r0 == 0) goto L8a
            int r0 = r0.getHasMore()
            if (r0 != r4) goto L8a
            r11 = 1
        L8a:
            r3.<init>(r2, r1, r11)
            r7.L$0 = r12
            r7.label = r4
            java.lang.Object r1 = com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter.LIZIZ(r10, r9, r3, r7)
            if (r1 != r6) goto La5
            return r6
        L98:
            r1 = 0
            goto L75
        L9a:
            r2 = r5
            goto L68
        L9c:
            r9 = r5
            goto L56
        L9e:
            java.lang.Object r12 = r7.L$0
            X.0cY9 r12 = (X.InterfaceC1020340cY9) r12
            kotlin.ResultKt.throwOnFailure(r1)
        La5:
            X.0cdd r1 = (X.AbstractC1023740cdd) r1
            boolean r0 = r1 instanceof X.C1023730cdc
            if (r0 == 0) goto L26
            java.lang.Object r0 = r12.LIZIZ()
            X.0G80 r0 = (X.C0G80) r0
            java.lang.Object r3 = r0.getData()
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r3 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList) r3
            if (r3 == 0) goto Lca
            X.0cdc r1 = (X.C1023730cdc) r1
            int r2 = r1.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r1.LIZ
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeed r0 = new com.ss.android.ugc.aweme.feed.bean.FamiliarFeed
            r0.<init>()
            r0.setAweme(r1)
            r3.LJJLIIIJLJLI(r2, r0)
        Lca:
            r7.L$0 = r5
            r7.label = r8
            java.lang.Object r0 = LIZIZ(r12, r7)
            if (r0 != r6) goto L26
            return r6
        Ld5:
            com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertersKt$tryInsertMateRecCard$1 r7 = new com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertersKt$tryInsertMateRecCard$1
            r7.<init>(r13)
            goto L12
        Ldc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertersKt.LIZIZ(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
