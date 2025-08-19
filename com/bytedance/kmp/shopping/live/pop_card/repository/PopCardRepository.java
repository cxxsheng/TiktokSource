package com.bytedance.kmp.shopping.live.pop_card.repository;

import X.C0FGB;
import X.C0FGD;
import X.C1F8P;
import com.bytedance.kmp.shopping.live.api.pop_card.model.Card;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardControl;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardProduct;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene;
import com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardPromotion;
import com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse;
import com.bytedance.kmp.shopping.live.model.ECPopProductInfo;
import com.bytedance.kmp.shopping.live.room.LiveRoomInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes54.dex */
public final class PopCardRepository {
    public final C0FGD LIZ;
    public final PopCardCacheManager LIZIZ;

    public static final class PopCardApiException extends Exception {
        public static final int $stable = 0;
        public final int statusCode;

        public final int getStatusCode() {
            return this.statusCode;
        }

        public PopCardApiException(int i, String str) {
            super(str);
            this.statusCode = i;
        }
    }

    public PopCardRepository(PopCardApi cardApiService, PopCardCacheManager cardCache) {
        Intrinsics.checkNotNullParameter(cardApiService, "cardApiService");
        Intrinsics.checkNotNullParameter(cardCache, "cardCache");
        this.LIZ = cardApiService;
        this.LIZIZ = cardCache;
    }

    public static C0FGB LIZJ(PopCardResponse popCardResponse, CardScene cardScene, boolean z) {
        Card card;
        String str;
        Long lValueOf;
        CardProduct cardProduct;
        PopCardPromotion popCardPromotion = popCardResponse.LIZ;
        CardControl cardControl = null;
        if (popCardPromotion != null) {
            card = popCardPromotion.LIZ;
        } else {
            card = null;
        }
        if (card != null && (cardProduct = card.LJ) != null) {
            str = cardProduct.LIZIZ;
        } else {
            str = null;
        }
        if (z) {
            lValueOf = Long.valueOf(C1F8P.LIZ().LIZIZ());
        } else {
            lValueOf = popCardResponse.LJ;
        }
        if (card != null) {
            cardControl = card.LIZLLL;
        }
        return new C0FGB(str, card, lValueOf, cardControl, cardScene);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.bytedance.kmp.shopping.live.room.LiveRoomInfo r14, com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene r15, java.lang.String r16, com.bytedance.kmp.shopping.live.model.ECPopProductInfo r17, java.util.Map<java.lang.String, java.lang.String> r18, kotlin.coroutines.Continuation<? super com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse> r19) {
        /*
            r13 = this;
            r3 = r19
            boolean r0 = r3 instanceof com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository$fetchCardData$1
            if (r0 == 0) goto L6e
            r12 = r3
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository$fetchCardData$1 r12 = (com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository$fetchCardData$1) r12
            int r2 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6e
            int r2 = r2 - r1
            r12.label = r2
        L14:
            java.lang.Object r2 = r12.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r4 = 2
            r0 = 1
            if (r1 == 0) goto L32
            if (r1 == r0) goto L2a
            if (r1 != r4) goto L74
            java.lang.Object r3 = r12.L$0
            kotlin.ResultKt.throwOnFailure(r2)
        L29:
            return r3
        L2a:
            java.lang.Object r1 = r12.L$0
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository r1 = (com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository) r1
            kotlin.ResultKt.throwOnFailure(r2)
            goto L4b
        L32:
            kotlin.ResultKt.throwOnFailure(r2)
            X.0FGD r6 = r13.LIZ
            r12.L$0 = r13
            r12.label = r0
            r11 = r18
            r10 = r17
            r9 = r16
            r8 = r15
            r7 = r14
            java.lang.Object r2 = r6.LIZ(r7, r8, r9, r10, r11, r12)
            if (r2 != r5) goto L4a
            return r5
        L4a:
            r1 = r13
        L4b:
            r3 = r2
            com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse r3 = (com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse) r3
            if (r3 == 0) goto L7c
            java.lang.Integer r0 = r3.LIZJ
            if (r0 == 0) goto L7c
            int r0 = r0.intValue()
            if (r0 != 0) goto L7c
            com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardPromotion r0 = r3.LIZ
            if (r0 == 0) goto L29
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager r2 = r1.LIZIZ
            r12.L$0 = r3
            r12.label = r4
            r0 = 1800000(0x1b7740, double:8.89318E-318)
            java.lang.Object r0 = r2.LIZ(r3, r0, r12)
            if (r0 != r5) goto L29
            return r5
        L6e:
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository$fetchCardData$1 r12 = new com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository$fetchCardData$1
            r12.<init>(r13, r3)
            goto L14
        L74:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L7c:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository.LIZ(com.bytedance.kmp.shopping.live.room.LiveRoomInfo, com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene, java.lang.String, com.bytedance.kmp.shopping.live.model.ECPopProductInfo, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Flow LIZIZ(PopCardRepository popCardRepository, String str, LiveRoomInfo roomInfo, CardScene cardScene, ECPopProductInfo eCPopProductInfo, boolean z, String str2, Map map, int i) {
        String str3 = str2;
        boolean z2 = z;
        ECPopProductInfo eCPopProductInfo2 = eCPopProductInfo;
        Map map2 = null;
        if ((i & 8) != 0) {
            eCPopProductInfo2 = null;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        if ((i & 64) == 0) {
            map2 = map;
        }
        popCardRepository.getClass();
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(cardScene, "cardScene");
        return FlowKt.flow(new PopCardRepository$getCardData$1(z2, str, popCardRepository, cardScene, roomInfo, str3, eCPopProductInfo2, map2, null));
    }
}
