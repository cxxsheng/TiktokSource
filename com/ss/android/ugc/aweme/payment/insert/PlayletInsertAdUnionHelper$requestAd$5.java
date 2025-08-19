package com.ss.android.ugc.aweme.payment.insert;

import X.C20028713Ic;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$5", f = "PlayletInsertAdUnionHelper.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PlayletInsertAdUnionHelper$requestAd$5 extends SuspendLambda implements Function3<FlowCollector<? super Aweme>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $currentAweme;
    public final /* synthetic */ C20028713Ic $param;
    public final /* synthetic */ Ref.LongRef $productId;
    public final /* synthetic */ Ref.IntRef $retryTime;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInsertAdUnionHelper$requestAd$5(C20028713Ic c20028713Ic, Ref.LongRef longRef, Ref.IntRef intRef, Aweme aweme, Continuation<? super PlayletInsertAdUnionHelper$requestAd$5> continuation) {
        super(3, continuation);
        this.$param = c20028713Ic;
        this.$productId = longRef;
        this.$retryTime = intRef;
        this.$currentAweme = aweme;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Aweme> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        PlayletInsertAdUnionHelper$requestAd$5 playletInsertAdUnionHelper$requestAd$5 = new PlayletInsertAdUnionHelper$requestAd$5(this.$param, this.$productId, this.$retryTime, this.$currentAweme, continuation);
        playletInsertAdUnionHelper$requestAd$5.L$0 = flowCollector;
        playletInsertAdUnionHelper$requestAd$5.L$1 = th;
        return playletInsertAdUnionHelper$requestAd$5.invokeSuspend(Unit.INSTANCE);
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
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Throwable th = (Throwable) this.L$1;
            PlayletInsertAdUnionHelper playletInsertAdUnionHelper = PlayletInsertAdUnionHelper.LIZ;
            C20028713Ic c20028713Ic = this.$param;
            long j = this.$productId.element;
            int i2 = this.$retryTime.element;
            Aweme aweme = this.$currentAweme;
            playletInsertAdUnionHelper.getClass();
            PlayletInsertAdUnionHelper.LIZJ(th, c20028713Ic, j, i2, aweme);
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
