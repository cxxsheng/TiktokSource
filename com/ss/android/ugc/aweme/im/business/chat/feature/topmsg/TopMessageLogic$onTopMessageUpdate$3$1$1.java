package com.ss.android.ugc.aweme.im.business.chat.feature.topmsg;

import X.C1733130v5o;
import com.bytedance.im.core.model.TopMessageModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMessageLogic$onTopMessageUpdate$3$1$1", f = "TopMessageLogic.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class TopMessageLogic$onTopMessageUpdate$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ TopMessageModel $it;
    public final /* synthetic */ List<C1733130v5o> $topMessageModelWrappers;
    public int label;
    public final /* synthetic */ TopMessageLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopMessageLogic$onTopMessageUpdate$3$1$1(TopMessageLogic topMessageLogic, TopMessageModel topMessageModel, List<C1733130v5o> list, Continuation<? super TopMessageLogic$onTopMessageUpdate$3$1$1> continuation) {
        super(2, continuation);
        this.this$0 = topMessageLogic;
        this.$it = topMessageModel;
        this.$topMessageModelWrappers = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TopMessageLogic$onTopMessageUpdate$3$1$1(this.this$0, this.$it, this.$topMessageModelWrappers, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            TopMessageLogic topMessageLogic = this.this$0;
            TopMessageModel topMessageModel = this.$it;
            this.label = 1;
            obj = topMessageLogic.convertTopMessageModel(topMessageModel, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj != null) {
            return Boxing.boxBoolean(this.$topMessageModelWrappers.add(obj));
        }
        return null;
    }
}
