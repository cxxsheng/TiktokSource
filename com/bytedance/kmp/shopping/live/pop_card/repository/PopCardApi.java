package com.bytedance.kmp.shopping.live.pop_card.repository;

import X.C0FGD;
import X.C0FGK;
import Y.AObjectS104S0000000_8;
import kotlinx.serialization.json.JsonKt;

/* loaded from: classes54.dex */
public final class PopCardApi implements C0FGD {
    public PopCardApi() {
        C0FGK.LIZIZ.getHost();
        JsonKt.Json$default(null, new AObjectS104S0000000_8(5), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    @Override // X.C0FGD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.bytedance.kmp.shopping.live.room.LiveRoomInfo r21, com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene r22, java.lang.String r23, com.bytedance.kmp.shopping.live.model.ECPopProductInfo r24, java.util.Map<java.lang.String, java.lang.String> r25, kotlin.coroutines.Continuation<? super com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse> r26) {
        /*
            r20 = this;
            r3 = r26
            boolean r0 = r3 instanceof com.bytedance.kmp.shopping.live.pop_card.repository.PopCardApi$fetchCardData$1
            if (r0 == 0) goto L23
            r4 = r3
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardApi$fetchCardData$1 r4 = (com.bytedance.kmp.shopping.live.pop_card.repository.PopCardApi$fetchCardData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L23
            int r2 = r2 - r1
            r4.label = r2
        L14:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r1 = 1
            if (r0 == 0) goto L37
            if (r0 != r1) goto L2f
            goto L2b
        L23:
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardApi$fetchCardData$1 r4 = new com.bytedance.kmp.shopping.live.pop_card.repository.PopCardApi$fetchCardData$1
            r0 = r20
            r4.<init>(r0, r3)
            goto L14
        L2b:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L6e
            return r3
        L2f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L37:
            kotlin.ResultKt.throwOnFailure(r3)
            X.0FGJ r6 = X.C0FGJ.LIZ     // Catch: java.lang.Exception -> L6e
            r3 = r21
            java.lang.String r8 = r3.LIZJ     // Catch: java.lang.Exception -> L6e
            java.lang.String r9 = r3.LIZLLL     // Catch: java.lang.Exception -> L6e
            java.lang.String r10 = r3.LIZ     // Catch: java.lang.Exception -> L6e
            java.lang.String r11 = r3.LIZIZ     // Catch: java.lang.Exception -> L6e
            java.lang.String r0 = r3.LJI     // Catch: java.lang.Exception -> L6e
            if (r0 == 0) goto L57
            java.lang.Long r17 = kotlin.text.StringsKt.toLongOrNull(r0)     // Catch: java.lang.Exception -> L6e
        L4e:
            java.lang.String r12 = r3.LJ     // Catch: java.lang.Exception -> L6e
            java.lang.String r13 = "3"
            java.lang.String r0 = r3.LJII     // Catch: java.lang.Exception -> L6e
            r4.label = r1     // Catch: java.lang.Exception -> L6e
            goto L5a
        L57:
            r17 = r5
            goto L4e
        L5a:
            r18 = r25
            r14 = r24
            r15 = r23
            r7 = r22
            r19 = r4
            r16 = r0
            java.lang.Object r3 = r6.LIZ(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Exception -> L70
            if (r3 != r2) goto L6d
            return r2
        L6d:
            return r3
        L6e:
            r4 = move-exception
            goto L71
        L70:
            r4 = move-exception
        L71:
            java.lang.String r3 = "c.b.km.sh.l.pop_card.rep.PopCardApi"
            java.lang.String r2 = "fetchCardData"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = r4.getMessage()
            if (r1 != 0) goto L84
            java.lang.String r1 = ""
        L84:
            X.0FGP r0 = X.C0FGP.LIZ
            r0.LJIIIIZZ(r1, r5, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.pop_card.repository.PopCardApi.LIZ(com.bytedance.kmp.shopping.live.room.LiveRoomInfo, com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene, java.lang.String, com.bytedance.kmp.shopping.live.model.ECPopProductInfo, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
