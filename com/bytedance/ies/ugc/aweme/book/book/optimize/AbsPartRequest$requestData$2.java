package com.bytedance.ies.ugc.aweme.book.book.optimize;

import X.C09I5;
import X.C105Y;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.book.book.optimize.AbsPartRequest$requestData$2", f = "AbsPartRequest.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {"$this$launch", "start"}, s = {"L$0", "J$0"})
/* loaded from: classes33.dex */
public final class AbsPartRequest$requestData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Observer<C09I5<Object>> $observer;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AbsPartRequest<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsPartRequest$requestData$2(AbsPartRequest<Object> absPartRequest, Observer<C09I5<Object>> observer, Continuation<? super AbsPartRequest$requestData$2> continuation) {
        super(2, continuation);
        this.this$0 = absPartRequest;
        this.$observer = observer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AbsPartRequest$requestData$2 absPartRequest$requestData$2 = new AbsPartRequest$requestData$2(this.this$0, this.$observer, continuation);
        absPartRequest$requestData$2.L$0 = obj;
        return absPartRequest$requestData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        long jCurrentTimeMillis;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            obj2 = this.L$0;
            jCurrentTimeMillis = System.currentTimeMillis();
            AbsPartRequest<Object> absPartRequest = this.this$0;
            this.L$0 = obj2;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            obj = absPartRequest.LIZIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C09I5<Object> c09i5 = (C09I5) obj;
        AbsPartRequest<Object> absPartRequest2 = this.this$0;
        absPartRequest2.LIZLLL = c09i5;
        absPartRequest2.LJ = false;
        absPartRequest2.LIZLLL();
        this.$observer.onNext(c09i5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.this$0.LIZJ());
        sb.append(" result ");
        sb.append(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJ(c09i5));
        sb.append(": ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(" +  ");
        sb.append(ThreadMethodProxy.currentThread());
        C105Y.LIZ(obj2, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
