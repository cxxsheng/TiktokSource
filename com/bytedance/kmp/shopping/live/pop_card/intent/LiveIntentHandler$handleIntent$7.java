package com.bytedance.kmp.shopping.live.pop_card.intent;

import X.C0FG6;
import X.C0FGB;
import X.C0FGG;
import X.C389030F7a;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene;
import com.bytedance.kmp.shopping.live.model.ECPopProductInfo;
import com.bytedance.kmp.shopping.live.model.KMPLivePopMessage;
import com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.intent.LiveIntentHandler$handleIntent$7", f = "LiveIntentHandler.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveIntentHandler$handleIntent$7 extends SuspendLambda implements Function3<Integer, String, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Pair<Long, Long> $delayPair;
    public final /* synthetic */ KMPLivePopMessage $message;
    public final /* synthetic */ ECPopProductInfo $productInfo;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LiveIntentHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveIntentHandler$handleIntent$7(LiveIntentHandler liveIntentHandler, ECPopProductInfo eCPopProductInfo, KMPLivePopMessage kMPLivePopMessage, Pair<Long, Long> pair, Continuation<? super LiveIntentHandler$handleIntent$7> continuation) {
        super(3, continuation);
        this.this$0 = liveIntentHandler;
        this.$productInfo = eCPopProductInfo;
        this.$message = kMPLivePopMessage;
        this.$delayPair = pair;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Integer num, String str, Continuation<? super Unit> continuation) {
        LiveIntentHandler$handleIntent$7 liveIntentHandler$handleIntent$7 = new LiveIntentHandler$handleIntent$7(this.this$0, this.$productInfo, this.$message, this.$delayPair, continuation);
        liveIntentHandler$handleIntent$7.L$0 = num;
        return liveIntentHandler$handleIntent$7.invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.intent.LiveIntentHandler$handleIntent$7$1", f = "LiveIntentHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.kmp.shopping.live.pop_card.intent.LiveIntentHandler$handleIntent$7$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C0FGB, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ LiveIntentHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LiveIntentHandler liveIntentHandler, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = liveIntentHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C0FGB c0fgb, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(c0fgb, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.LIZ.LIZ(new C0FGG((C0FGB) this.L$0));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            Integer num = (Integer) this.L$0;
            if (num != null && num.intValue() == 300010001) {
                C389030F7a.LIZ("retry fetch card data", null);
                PopCardViewModel popCardViewModel = this.this$0.LIZ;
                CardScene cardScene = CardScene.POP_MESSAGE;
                ECPopProductInfo eCPopProductInfo = this.$productInfo;
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_retry", "true"));
                C0FG6 c0fg6 = new C0FG6(String.valueOf(this.$message.LIZJ), this.$delayPair.getFirst().longValue(), this.$delayPair.getSecond().longValue());
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (PopCardViewModel.LIZIZ(popCardViewModel, cardScene, eCPopProductInfo, null, mapMapOf, null, c0fg6, anonymousClass1, null, this, 148) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
