package com.bytedance.kmp.shopping.live.pop_card.intent;

import X.C0FGA;
import X.C0FGB;
import X.C1F8P;
import X.C384920EwJ;
import Y.AObjectS185S0200000_8;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene;
import com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.JsonElement;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.intent.AuctionIntentHandler$handleIntent$2$1", f = "AuctionIntentHandler.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AuctionIntentHandler$handleIntent$2$1 extends SuspendLambda implements Function3<Long, Function0<? extends Unit>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Long $endTime;
    public final /* synthetic */ Map<String, JsonElement> $it;
    public final /* synthetic */ Long $startTime;
    public /* synthetic */ long J$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AuctionIntentHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AuctionIntentHandler$handleIntent$2$1(AuctionIntentHandler auctionIntentHandler, Long l, Long l2, Map<String, ? extends JsonElement> map, Continuation<? super AuctionIntentHandler$handleIntent$2$1> continuation) {
        super(3, continuation);
        this.this$0 = auctionIntentHandler;
        this.$endTime = l;
        this.$startTime = l2;
        this.$it = map;
    }

    public final Object invoke(long j, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        AuctionIntentHandler$handleIntent$2$1 auctionIntentHandler$handleIntent$2$1 = new AuctionIntentHandler$handleIntent$2$1(this.this$0, this.$endTime, this.$startTime, this.$it, continuation);
        auctionIntentHandler$handleIntent$2$1.J$0 = j;
        auctionIntentHandler$handleIntent$2$1.L$0 = function0;
        return auctionIntentHandler$handleIntent$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Long l, Function0<? extends Unit> function0, Continuation<? super Unit> continuation) {
        return invoke(l.longValue(), (Function0<Unit>) function0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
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
            long j = this.J$0;
            Function0 function0 = (Function0) this.L$0;
            long j2 = 1000;
            if (j / j2 == 10 && this.this$0.LIZ.LIZLLL.getValue().LIZ != null) {
                function0.invoke();
                AuctionIntentHandler auctionIntentHandler = this.this$0;
                long jLongValue = this.$endTime.longValue() - this.$startTime.longValue();
                auctionIntentHandler.getClass();
                long epochSecond = C1F8P.LIZ().a.getEpochSecond();
                if (epochSecond - auctionIntentHandler.LIZLLL >= 2 && jLongValue / j2 != 10) {
                    auctionIntentHandler.LIZLLL = epochSecond;
                    auctionIntentHandler.LIZ.LJ(new C384920EwJ());
                }
                PopCardViewModel popCardViewModel = this.this$0.LIZ;
                C0FGB c0fgb = popCardViewModel.LIZLLL.getValue().LIZ;
                if (c0fgb != null) {
                    str = c0fgb.LIZ;
                } else {
                    str = null;
                }
                CardScene cardScene = CardScene.ACTION;
                AObjectS185S0200000_8 aObjectS185S0200000_8 = new AObjectS185S0200000_8(this.this$0, this.$it, 2);
                this.label = 1;
                if (PopCardViewModel.LIZLLL(popCardViewModel, str, cardScene, null, aObjectS185S0200000_8, this, 20) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit lambda$semisugar$invokeSuspend$lambda$0$0(AuctionIntentHandler auctionIntentHandler, Map map, C0FGB c0fgb) {
        auctionIntentHandler.LIZ.LIZ(new C0FGA(c0fgb, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("modify_time", MapsKt__MapsKt.minus((Map<? extends int, ? extends V>) ((Map<? extends Object, ? extends V>) map), 10000).toString()))));
        return Unit.INSTANCE;
    }
}
