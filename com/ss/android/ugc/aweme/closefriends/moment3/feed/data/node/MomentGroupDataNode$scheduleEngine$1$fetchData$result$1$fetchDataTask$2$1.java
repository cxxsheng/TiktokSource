package com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node;

import X.AbstractC1405510mZO;
import X.AbstractC1405970ma8;
import X.C1402430mUQ;
import X.C1405530mZQ;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.MomentGroupDataNode$scheduleEngine$1$fetchData$result$1$fetchDataTask$2$1", f = "MomentGroupDataNode.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class MomentGroupDataNode$scheduleEngine$1$fetchData$result$1$fetchDataTask$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AbstractC1405970ma8<C1402430mUQ>>, Object> {
    public final /* synthetic */ AbstractC1405510mZO<C1405530mZQ, C1402430mUQ> $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentGroupDataNode$scheduleEngine$1$fetchData$result$1$fetchDataTask$2$1(AbstractC1405510mZO<C1405530mZQ, C1402430mUQ> abstractC1405510mZO, Continuation<? super MomentGroupDataNode$scheduleEngine$1$fetchData$result$1$fetchDataTask$2$1> continuation) {
        super(2, continuation);
        this.$it = abstractC1405510mZO;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentGroupDataNode$scheduleEngine$1$fetchData$result$1$fetchDataTask$2$1(this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AbstractC1405970ma8<C1402430mUQ>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
            AbstractC1405510mZO<C1405530mZQ, C1402430mUQ> abstractC1405510mZO = this.$it;
            if (abstractC1405510mZO != null) {
                this.label = 1;
                obj = abstractC1405510mZO.LJJII(true, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return null;
            }
        }
        return obj;
    }
}
