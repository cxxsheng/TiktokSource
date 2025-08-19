package com.bytedance.kmp.shopping.live.pop_card.repository;

import X.C0FGD;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene;
import com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse;
import com.bytedance.kmp.shopping.live.model.ECPopProductInfo;
import com.bytedance.kmp.shopping.live.room.LiveRoomInfo;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository$getCardData$1$networkFlow$1$response$1", f = "PopCardRepository.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PopCardRepository$getCardData$1$networkFlow$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PopCardResponse>, Object> {
    public final /* synthetic */ CardScene $cardScene;
    public final /* synthetic */ String $forcePath;
    public final /* synthetic */ Map<String, String> $params;
    public final /* synthetic */ ECPopProductInfo $productInfo;
    public final /* synthetic */ LiveRoomInfo $roomInfo;
    public int label;
    public final /* synthetic */ PopCardRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopCardRepository$getCardData$1$networkFlow$1$response$1(PopCardRepository popCardRepository, LiveRoomInfo liveRoomInfo, CardScene cardScene, String str, ECPopProductInfo eCPopProductInfo, Map<String, String> map, Continuation<? super PopCardRepository$getCardData$1$networkFlow$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = popCardRepository;
        this.$roomInfo = liveRoomInfo;
        this.$cardScene = cardScene;
        this.$forcePath = str;
        this.$productInfo = eCPopProductInfo;
        this.$params = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopCardRepository$getCardData$1$networkFlow$1$response$1(this.this$0, this.$roomInfo, this.$cardScene, this.$forcePath, this.$productInfo, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PopCardResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C0FGD c0fgd = this.this$0.LIZ;
            LiveRoomInfo liveRoomInfo = this.$roomInfo;
            CardScene cardScene = this.$cardScene;
            String str = this.$forcePath;
            ECPopProductInfo eCPopProductInfo = this.$productInfo;
            Map<String, String> map = this.$params;
            this.label = 1;
            obj = c0fgd.LIZ(liveRoomInfo, cardScene, str, eCPopProductInfo, map, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
