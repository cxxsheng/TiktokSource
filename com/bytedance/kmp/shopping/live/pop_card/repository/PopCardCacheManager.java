package com.bytedance.kmp.shopping.live.pop_card.repository;

import X.C1920260zxd;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes47.dex */
public final class PopCardCacheManager {
    public static final /* synthetic */ int LIZJ = 0;
    public final Map<String, C1920260zxd> LIZ = new LinkedHashMap();
    public final Mutex LIZIZ = MutexKt.Mutex$default(false, 1, null);

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$invalidateCard$1
            if (r0 == 0) goto L2e
            r5 = r8
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$invalidateCard$1 r5 = (com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$invalidateCard$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2e
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 0
            r0 = 1
            if (r1 == 0) goto L3c
            if (r1 != r0) goto L34
            java.lang.Object r1 = r5.L$2
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r7 = r5.L$1
            java.lang.Object r0 = r5.L$0
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager r0 = (com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager) r0
            kotlin.ResultKt.throwOnFailure(r4)
            goto L51
        L2e:
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$invalidateCard$1 r5 = new com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$invalidateCard$1
            r5.<init>(r6, r8)
            goto L12
        L34:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3c:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.sync.Mutex r1 = r6.LIZIZ
            r5.L$0 = r6
            r5.L$1 = r7
            r5.L$2 = r1
            r5.label = r0
            java.lang.Object r0 = r1.lock(r2, r5)
            if (r0 != r3) goto L50
            return r3
        L50:
            r0 = r6
        L51:
            java.util.Map<java.lang.String, X.0zxd> r0 = r0.LIZ     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r0 = r0.remove(r7)     // Catch: java.lang.Throwable -> L5f
            X.0zxd r0 = (X.C1920260zxd) r0     // Catch: java.lang.Throwable -> L5f
            r1.unlock(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5f:
            r0 = move-exception
            r1.unlock(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager.LIZJ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.lang.String r10, kotlin.coroutines.Continuation<? super com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$getCard$1
            if (r0 == 0) goto L2e
            r4 = r11
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$getCard$1 r4 = (com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$getCard$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            r7 = 0
            if (r1 == 0) goto L3c
            if (r1 != r0) goto L34
            java.lang.Object r6 = r4.L$2
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            java.lang.Object r10 = r4.L$1
            java.lang.Object r8 = r4.L$0
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager r8 = (com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager) r8
            kotlin.ResultKt.throwOnFailure(r3)
            goto L51
        L2e:
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$getCard$1 r4 = new com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$getCard$1
            r4.<init>(r9, r11)
            goto L12
        L34:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3c:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlinx.coroutines.sync.Mutex r6 = r9.LIZIZ
            r4.L$0 = r9
            r4.L$1 = r10
            r4.L$2 = r6
            r4.label = r0
            java.lang.Object r0 = r6.lock(r7, r4)
            if (r0 != r2) goto L50
            return r2
        L50:
            r8 = r9
        L51:
            java.util.Map<java.lang.String, X.0zxd> r0 = r8.LIZ     // Catch: java.lang.Throwable -> L7c
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r5 = r0.get(r10)     // Catch: java.lang.Throwable -> L7c
            X.0zxd r5 = (X.C1920260zxd) r5     // Catch: java.lang.Throwable -> L7c
            if (r5 != 0) goto L61
            r6.unlock(r7)
            return r7
        L61:
            kotlinx.datetime.Instant r0 = X.C1F8P.LIZ()     // Catch: java.lang.Throwable -> L7c
            long r3 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L7c
            long r1 = r5.LIZIZ     // Catch: java.lang.Throwable -> L7c
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L72
            com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse r0 = r5.LIZ     // Catch: java.lang.Throwable -> L7c
            goto L78
        L72:
            java.util.Map<java.lang.String, X.0zxd> r0 = r8.LIZ     // Catch: java.lang.Throwable -> L7c
            r0.remove(r10)     // Catch: java.lang.Throwable -> L7c
            r0 = r7
        L78:
            r6.unlock(r7)
            return r0
        L7c:
            r0 = move-exception
            r6.unlock(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager.LIZIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse r9, long r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$cacheCard$1
            if (r0 == 0) goto L34
            r3 = r12
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$cacheCard$1 r3 = (com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$cacheCard$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L34
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r7 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r5 = 0
            r1 = 1
            if (r0 == 0) goto L42
            if (r0 != r1) goto L3a
            long r10 = r3.J$0
            java.lang.Object r6 = r3.L$3
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            java.lang.Object r4 = r3.L$2
            java.lang.Object r9 = r3.L$1
            com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse r9 = (com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse) r9
            java.lang.Object r3 = r3.L$0
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager r3 = (com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager) r3
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6b
        L34:
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$cacheCard$1 r3 = new com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager$cacheCard$1
            r3.<init>(r8, r12)
            goto L12
        L3a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L42:
            kotlin.ResultKt.throwOnFailure(r7)
            com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardPromotion r0 = r9.LIZ
            if (r0 == 0) goto L87
            com.bytedance.kmp.shopping.live.api.pop_card.model.Card r0 = r0.LIZ
            if (r0 == 0) goto L87
            com.bytedance.kmp.shopping.live.api.pop_card.model.CardProduct r0 = r0.LJ
            if (r0 == 0) goto L87
            java.lang.String r4 = r0.LIZIZ
            if (r4 == 0) goto L87
            kotlinx.coroutines.sync.Mutex r6 = r8.LIZIZ
            r3.L$0 = r8
            r3.L$1 = r9
            r3.L$2 = r4
            r3.L$3 = r6
            r3.J$0 = r10
            r3.label = r1
            java.lang.Object r0 = r6.lock(r5, r3)
            if (r0 != r2) goto L6a
            return r2
        L6a:
            r3 = r8
        L6b:
            kotlinx.datetime.Instant r0 = X.C1F8P.LIZ()     // Catch: java.lang.Throwable -> L7f
            long r1 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L7f
            long r1 = r1 + r10
            java.util.Map<java.lang.String, X.0zxd> r3 = r3.LIZ     // Catch: java.lang.Throwable -> L7f
            X.0zxd r0 = new X.0zxd     // Catch: java.lang.Throwable -> L7f
            r0.<init>(r9, r1)     // Catch: java.lang.Throwable -> L7f
            r3.put(r4, r0)     // Catch: java.lang.Throwable -> L7f
            goto L84
        L7f:
            r0 = move-exception
            r6.unlock(r5)
            throw r0
        L84:
            r6.unlock(r5)
        L87:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager.LIZ(com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
