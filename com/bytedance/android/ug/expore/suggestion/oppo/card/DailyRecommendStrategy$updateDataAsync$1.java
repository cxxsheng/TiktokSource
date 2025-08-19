package com.bytedance.android.ug.expore.suggestion.oppo.card;

import X.C463730I0i;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.service.model.ServiceCard;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.ug.expore.suggestion.oppo.card.DailyRecommendStrategy$updateDataAsync$1", f = "DailyRecommendStrategy.kt", i = {0}, l = {106}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes3.dex */
public final class DailyRecommendStrategy$updateDataAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ JSONObject $data;
    public final /* synthetic */ ServiceCard $serviceCard;
    public long J$0;
    public int label;
    public final /* synthetic */ C463730I0i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyRecommendStrategy$updateDataAsync$1(C463730I0i c463730I0i, ServiceCard serviceCard, JSONObject jSONObject, Continuation<? super DailyRecommendStrategy$updateDataAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = c463730I0i;
        this.$serviceCard = serviceCard;
        this.$data = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DailyRecommendStrategy$updateDataAsync$1(this.this$0, this.$serviceCard, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            C463730I0i c463730I0i = this.this$0;
            ServiceCard serviceCard = this.$serviceCard;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            if (c463730I0i.LJIIJJI(serviceCard, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C463730I0i c463730I0i2 = this.this$0;
        ServiceCard serviceCard2 = this.$serviceCard;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch cost time: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append("ms");
        c463730I0i2.LIZIZ(serviceCard2, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
