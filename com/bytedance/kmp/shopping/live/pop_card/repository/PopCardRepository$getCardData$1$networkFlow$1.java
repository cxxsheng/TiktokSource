package com.bytedance.kmp.shopping.live.pop_card.repository;

import X.C0FGB;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene;
import com.bytedance.kmp.shopping.live.model.ECPopProductInfo;
import com.bytedance.kmp.shopping.live.room.LiveRoomInfo;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository$getCardData$1$networkFlow$1", f = "PopCardRepository.kt", i = {0, 0, 1, 1, 1}, l = {58, 66, 95}, m = "invokeSuspend", n = {"$this$callbackFlow", "requestStartTime", "$this$callbackFlow", "response", "requestStartTime"}, s = {"L$0", "J$0", "L$0", "L$1", "J$0"})
/* loaded from: classes54.dex */
public final class PopCardRepository$getCardData$1$networkFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super Result<? extends C0FGB>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $cardId;
    public final /* synthetic */ CardScene $cardScene;
    public final /* synthetic */ String $forcePath;
    public final /* synthetic */ Map<String, String> $params;
    public final /* synthetic */ ECPopProductInfo $productInfo;
    public final /* synthetic */ LiveRoomInfo $roomInfo;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ PopCardRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopCardRepository$getCardData$1$networkFlow$1(String str, PopCardRepository popCardRepository, CardScene cardScene, LiveRoomInfo liveRoomInfo, String str2, ECPopProductInfo eCPopProductInfo, Map<String, String> map, Continuation<? super PopCardRepository$getCardData$1$networkFlow$1> continuation) {
        super(2, continuation);
        this.$cardId = str;
        this.this$0 = popCardRepository;
        this.$cardScene = cardScene;
        this.$roomInfo = liveRoomInfo;
        this.$forcePath = str2;
        this.$productInfo = eCPopProductInfo;
        this.$params = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PopCardRepository$getCardData$1$networkFlow$1 popCardRepository$getCardData$1$networkFlow$1 = new PopCardRepository$getCardData$1$networkFlow$1(this.$cardId, this.this$0, this.$cardScene, this.$roomInfo, this.$forcePath, this.$productInfo, this.$params, continuation);
        popCardRepository$getCardData$1$networkFlow$1.L$0 = obj;
        return popCardRepository$getCardData$1$networkFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super Result<? extends C0FGB>> producerScope, Continuation<? super Unit> continuation) {
        return invoke2((ProducerScope<? super Result<C0FGB>>) producerScope, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProducerScope<? super Result<C0FGB>> producerScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0213 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0127  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository$getCardData$1$networkFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
