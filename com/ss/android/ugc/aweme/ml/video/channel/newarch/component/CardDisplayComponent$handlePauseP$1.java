package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1688550tvu;
import X.C1B0L;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.strategy.RecommendByPlayProgressStrategy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.CardDisplayComponent$handlePauseP$1", f = "CardDisplayComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class CardDisplayComponent$handlePauseP$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Integer $param;
    public int label;
    public final /* synthetic */ CardDisplayComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardDisplayComponent$handlePauseP$1(Integer num, CardDisplayComponent cardDisplayComponent, Continuation<? super CardDisplayComponent$handlePauseP$1> continuation) {
        super(2, continuation);
        this.$param = num;
        this.this$0 = cardDisplayComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CardDisplayComponent$handlePauseP$1(this.$param, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1B0L.LIZJ();
            RecommendByPlayProgressStrategy.LJ();
            Integer num = this.$param;
            CardDisplayComponent cardDisplayComponent = this.this$0;
            Unit unit = null;
            if (num != null) {
                try {
                    int iIntValue = num.intValue();
                    if (iIntValue != 6 && iIntValue != 1 && iIntValue != -1) {
                        num.intValue();
                        C1688550tvu.LIZ(cardDisplayComponent.b.getValue()).LIZ.clear();
                        unit = Unit.INSTANCE;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.com3.CardDisplayComponent$handlePauseP$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
