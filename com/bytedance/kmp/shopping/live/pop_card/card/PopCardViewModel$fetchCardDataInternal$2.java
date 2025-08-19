package com.bytedance.kmp.shopping.live.pop_card.card;

import X.C0FGB;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.serialization.json.JsonElement;

/* loaded from: classes54.dex */
public final class PopCardViewModel$fetchCardDataInternal$2<T> implements FlowCollector {
    public final /* synthetic */ Function2<C0FGB, Continuation<? super Unit>, Object> a;
    public final /* synthetic */ Map<String, JsonElement> b;
    public final /* synthetic */ Function3<Integer, String, Continuation<? super Unit>, Object> c;

    /* JADX WARN: Multi-variable type inference failed */
    public PopCardViewModel$fetchCardDataInternal$2(Function2<? super C0FGB, ? super Continuation<? super Unit>, ? extends Object> function2, Map<String, ? extends JsonElement> map, Function3<? super Integer, ? super String, ? super Continuation<? super Unit>, ? extends Object> function3) {
        this.a = function2;
        this.b = map;
        this.c = function3;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c4  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$fetchCardDataInternal$2$emit$1
            if (r0 == 0) goto Lc4
            r7 = r12
            com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$fetchCardDataInternal$2$emit$1 r7 = (com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$fetchCardDataInternal$2$emit$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lc4
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r8 = 2
            r5 = 1
            if (r0 == 0) goto L32
            if (r0 == r5) goto L28
            if (r0 != r8) goto Lcb
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r11 = r7.L$1
            java.lang.Object r0 = r7.L$0
            com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$fetchCardDataInternal$2 r0 = (com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$fetchCardDataInternal$2) r0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L82
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            r0 = r11
            kotlin.Result r0 = (kotlin.Result) r0
            java.lang.Object r4 = r0.m1875unboximpl()
            kotlin.jvm.functions.Function2<X.0FGB, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r10.a
            java.util.Map<java.lang.String, kotlinx.serialization.json.JsonElement> r9 = r10.b
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r4)
            if (r0 == 0) goto L81
            r2 = r4
            X.0FGB r2 = (X.C0FGB) r2
            com.bytedance.kmp.shopping.live.api.pop_card.model.Card r1 = r2.LIZIZ
            if (r1 == 0) goto L72
            if (r9 == 0) goto L5f
            boolean r0 = r9.isEmpty()
            if (r0 != 0) goto L5f
            java.util.Map<java.lang.String, kotlinx.serialization.json.JsonElement> r0 = r1.LIZJ
            r0.clear()
            java.util.Map<java.lang.String, kotlinx.serialization.json.JsonElement> r0 = r1.LIZJ
            r0.putAll(r9)
        L5f:
            java.util.Map<java.lang.String, kotlinx.serialization.json.JsonElement> r1 = r1.LIZIZ
            if (r1 == 0) goto L72
            com.bytedance.kmp.shopping.live.api.pop_card.model.Card r0 = r2.LIZIZ
            if (r0 == 0) goto L6b
            java.util.Map<java.lang.String, kotlinx.serialization.json.JsonElement> r0 = r0.LIZJ
            if (r0 != 0) goto L6f
        L6b:
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
        L6f:
            r1.putAll(r0)
        L72:
            r7.L$0 = r10
            r7.L$1 = r11
            r7.L$2 = r4
            r7.label = r5
            java.lang.Object r0 = r3.invoke(r2, r7)
            if (r0 != r6) goto L81
            return r6
        L81:
            r0 = r10
        L82:
            kotlin.Result r11 = (kotlin.Result) r11
            java.lang.Object r5 = r11.m1875unboximpl()
            kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r4 = r0.c
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r5)
            if (r3 == 0) goto L25
            java.lang.String r0 = r3.getMessage()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "getCardData"
            X.C389030F7a.LIZIZ(r0, r1)
            boolean r0 = r3 instanceof com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository.PopCardApiException
            r2 = 0
            if (r0 == 0) goto Lc1
            com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository$PopCardApiException r3 = (com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository.PopCardApiException) r3
            if (r3 == 0) goto Lc1
            int r0 = r3.getStatusCode()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.String r0 = r3.getMessage()
        Lb2:
            r7.L$0 = r5
            r7.L$1 = r2
            r7.L$2 = r2
            r7.label = r8
            java.lang.Object r0 = r4.invoke(r1, r0, r7)
            if (r0 != r6) goto L25
            return r6
        Lc1:
            r1 = r2
            r0 = r2
            goto Lb2
        Lc4:
            com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$fetchCardDataInternal$2$emit$1 r7 = new com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$fetchCardDataInternal$2$emit$1
            r7.<init>(r10, r12)
            goto L12
        Lcb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$fetchCardDataInternal$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
