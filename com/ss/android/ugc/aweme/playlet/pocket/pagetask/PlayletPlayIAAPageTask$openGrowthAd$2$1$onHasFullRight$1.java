package com.ss.android.ugc.aweme.playlet.pocket.pagetask;

import X.C1681230tk6;
import X.C1693640u47;
import X.C1694220u53;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.pocket.pagetask.PlayletPlayIAAPageTask$openGrowthAd$2$1$onHasFullRight$1", f = "PlayletPlayIAAPageTask.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PlayletPlayIAAPageTask$openGrowthAd$2$1$onHasFullRight$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1694220u53 $params;
    public final /* synthetic */ C1693640u47 $result;
    public int label;
    public final /* synthetic */ PlayletPlayIAAPageTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletPlayIAAPageTask$openGrowthAd$2$1$onHasFullRight$1(PlayletPlayIAAPageTask playletPlayIAAPageTask, C1693640u47 c1693640u47, C1694220u53 c1694220u53, Continuation<? super PlayletPlayIAAPageTask$openGrowthAd$2$1$onHasFullRight$1> continuation) {
        super(2, continuation);
        this.this$0 = playletPlayIAAPageTask;
        this.$result = c1693640u47;
        this.$params = c1694220u53;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletPlayIAAPageTask$openGrowthAd$2$1$onHasFullRight$1(this.this$0, this.$result, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableSharedFlow<C1693640u47> mutableSharedFlow;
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
            PlayletPlayIAAPageTask playletPlayIAAPageTask = this.this$0;
            C1681230tk6 c1681230tk6 = playletPlayIAAPageTask.LIZ;
            if (c1681230tk6 != null && (mutableSharedFlow = c1681230tk6.a) != null) {
                C1693640u47 c1693640u47 = this.$result;
                C1694220u53 c1694220u53 = this.$params;
                String str = playletPlayIAAPageTask.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("请求发放奖励成功 ");
                sb.append(c1694220u53);
                Log.i(str, StringBuilderCache.release(sb));
                this.label = 1;
                if (mutableSharedFlow.emit(c1693640u47, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
