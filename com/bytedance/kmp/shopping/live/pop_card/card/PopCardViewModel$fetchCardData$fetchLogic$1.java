package com.bytedance.kmp.shopping.live.pop_card.card;

import X.C0FGB;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene;
import com.bytedance.kmp.shopping.live.model.ECPopProductInfo;
import com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.JsonElement;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$fetchCardData$fetchLogic$1", f = "PopCardViewModel.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PopCardViewModel$fetchCardData$fetchLogic$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ CardScene $cardScene;
    public final /* synthetic */ Function3<Integer, String, Continuation<? super Unit>, Object> $fail;
    public final /* synthetic */ String $forcePath;
    public final /* synthetic */ Map<String, String> $params;
    public final /* synthetic */ ECPopProductInfo $productInfo;
    public final /* synthetic */ Function2<C0FGB, Continuation<? super Unit>, Object> $success;
    public final /* synthetic */ Map<String, JsonElement> $uiUnrefreshable;
    public int label;
    public final /* synthetic */ PopCardViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PopCardViewModel$fetchCardData$fetchLogic$1(PopCardViewModel popCardViewModel, CardScene cardScene, ECPopProductInfo eCPopProductInfo, String str, Map<String, String> map, Map<String, ? extends JsonElement> map2, Function2<? super C0FGB, ? super Continuation<? super Unit>, ? extends Object> function2, Function3<? super Integer, ? super String, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super PopCardViewModel$fetchCardData$fetchLogic$1> continuation) {
        super(1, continuation);
        this.this$0 = popCardViewModel;
        this.$cardScene = cardScene;
        this.$productInfo = eCPopProductInfo;
        this.$forcePath = str;
        this.$params = map;
        this.$uiUnrefreshable = map2;
        this.$success = function2;
        this.$fail = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PopCardViewModel$fetchCardData$fetchLogic$1(this.this$0, this.$cardScene, this.$productInfo, this.$forcePath, this.$params, this.$uiUnrefreshable, this.$success, this.$fail, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            PopCardViewModel popCardViewModel = this.this$0;
            CardScene cardScene = this.$cardScene;
            ECPopProductInfo eCPopProductInfo = this.$productInfo;
            String str = this.$forcePath;
            Map<String, String> map = this.$params;
            Map<String, JsonElement> map2 = this.$uiUnrefreshable;
            Function2<C0FGB, Continuation<? super Unit>, Object> function2 = this.$success;
            Function3<Integer, String, Continuation<? super Unit>, Object> function3 = this.$fail;
            this.label = 1;
            Object objCollect = PopCardRepository.LIZIZ(popCardViewModel.LJI, null, popCardViewModel.LIZIZ, cardScene, eCPopProductInfo, false, str, map, 16).collect(new PopCardViewModel$fetchCardDataInternal$2(function2, map2, function3), this);
            if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCollect = Unit.INSTANCE;
            }
            if (objCollect == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
