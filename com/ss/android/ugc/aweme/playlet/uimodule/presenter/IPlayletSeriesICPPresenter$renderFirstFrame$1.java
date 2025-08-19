package com.ss.android.ugc.aweme.playlet.uimodule.presenter;

import com.ss.ugc.aweme.SeriesIcpStruct;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.uimodule.presenter.IPlayletSeriesICPPresenter$renderFirstFrame$1", f = "IPlayletSeriesICPPresenter.kt", i = {}, l = {48, 50}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes15.dex */
public final class IPlayletSeriesICPPresenter$renderFirstFrame$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ IPlayletSeriesICPPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IPlayletSeriesICPPresenter$renderFirstFrame$1(IPlayletSeriesICPPresenter iPlayletSeriesICPPresenter, Continuation<? super IPlayletSeriesICPPresenter$renderFirstFrame$1> continuation) {
        super(2, continuation);
        this.this$0 = iPlayletSeriesICPPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IPlayletSeriesICPPresenter$renderFirstFrame$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        long j2 = 0;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.LLIIJI();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            SeriesIcpStruct seriesIcpStructLLIILII = this.this$0.LLIILII();
            if (seriesIcpStructLLIILII != null) {
                j = seriesIcpStructLLIILII.startTimeSec;
            } else {
                j = 0;
            }
            this.label = 1;
            if (DelayKt.delay(j * 1000, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.i();
        SeriesIcpStruct seriesIcpStructLLIILII2 = this.this$0.LLIILII();
        if (seriesIcpStructLLIILII2 != null) {
            j2 = seriesIcpStructLLIILII2.disappearTimeSec;
        }
        this.label = 2;
        if (DelayKt.delay(j2 * 1000, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        this.this$0.LLIIJI();
        return Unit.INSTANCE;
    }
}
