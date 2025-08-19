package com.ss.android.ugc.aweme.payment.adcharge;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.request.PlayletGoldTaskRequest;
import kotlin.Lazy;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.PlayletGoldTaskViewModel$requestTaskData$1", f = "PlayletGoldTaskViewModel.kt", i = {}, l = {54, 55}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PlayletGoldTaskViewModel$requestTaskData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PlayletGoldTaskViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletGoldTaskViewModel$requestTaskData$1(PlayletGoldTaskViewModel playletGoldTaskViewModel, Continuation<? super PlayletGoldTaskViewModel$requestTaskData$1> continuation) {
        super(2, continuation);
        this.this$0 = playletGoldTaskViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletGoldTaskViewModel$requestTaskData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = PlayletGoldTaskRequest.LIZ;
            PlayletGoldTaskViewModel playletGoldTaskViewModel = this.this$0;
            String str = playletGoldTaskViewModel.e;
            int i2 = playletGoldTaskViewModel.d;
            String str2 = playletGoldTaskViewModel.f;
            this.label = 1;
            obj = PlayletGoldTaskRequest.LIZIZ(i2, str, str2);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final PlayletGoldTaskViewModel playletGoldTaskViewModel2 = this.this$0;
        FlowCollector flowCollector = new FlowCollector() { // from class: X.0GeI
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                C1140280ffb c1140280ffb;
                C1140280ffb c1140280ffb2;
                Result result = (Result) obj2;
                if (Result.m1873isSuccessimpl(result.m1875unboximpl())) {
                    Object objM1875unboximpl = result.m1875unboximpl();
                    String str3 = null;
                    if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                        objM1875unboximpl = null;
                    }
                    C0GGM c0ggm = (C0GGM) objM1875unboximpl;
                    MutableLiveData<C1140280ffb> mutableLiveData = playletGoldTaskViewModel2.a;
                    if (c0ggm != null) {
                        c1140280ffb = c0ggm.LIZ;
                    } else {
                        c1140280ffb = null;
                    }
                    C094Z.LJFF(mutableLiveData, c1140280ffb);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("短剧激励金币任务首次请求完成 reqUniqueId=");
                    if (c0ggm != null && (c1140280ffb2 = c0ggm.LIZ) != null) {
                        str3 = c1140280ffb2.LJI;
                    }
                    sb.append(str3);
                    ALog.i("PlayletGoldTaskViewModel", StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        };
        this.label = 2;
        if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
