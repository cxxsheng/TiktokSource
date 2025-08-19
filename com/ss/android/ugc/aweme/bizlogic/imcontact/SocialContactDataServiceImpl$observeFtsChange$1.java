package com.ss.android.ugc.aweme.bizlogic.imcontact;

import X.C378230ElW;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.SocialContactDataServiceImpl$observeFtsChange$1", f = "SocialContactDataServiceImpl.kt", i = {}, l = {235}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SocialContactDataServiceImpl$observeFtsChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $onChange;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialContactDataServiceImpl$observeFtsChange$1(Function0<Unit> function0, Continuation<? super SocialContactDataServiceImpl$observeFtsChange$1> continuation) {
        super(2, continuation);
        this.$onChange = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocialContactDataServiceImpl$observeFtsChange$1(this.$onChange, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            LocalizeUserEntity.Companion.getClass();
            Flow flowLIZIZ = C378230ElW.LIZ().LIZIZ();
            final Function0<Unit> function0 = this.$onChange;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0ElV
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    function0.invoke();
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowLIZIZ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
