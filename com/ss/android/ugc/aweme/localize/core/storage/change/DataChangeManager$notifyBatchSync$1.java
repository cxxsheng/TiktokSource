package com.ss.android.ugc.aweme.localize.core.storage.change;

import X.C376880EjL;
import X.C376950EjS;
import X.C377170Ejo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$notifyBatchSync$1", f = "DataChangeManager.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DataChangeManager$notifyBatchSync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C377170Ejo $event;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataChangeManager$notifyBatchSync$1(C377170Ejo c377170Ejo, Continuation<? super DataChangeManager$notifyBatchSync$1> continuation) {
        super(2, continuation);
        this.$event = c377170Ejo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DataChangeManager$notifyBatchSync$1(this.$event, continuation);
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
            C376950EjS c376950EjSLIZ = LocalizeLog.LIZ();
            C376880EjL c376880EjL = C376880EjL.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyBatchSync ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.$event.LIZJ, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(247), 31, null));
            c376950EjSLIZ.LIZ(c376880EjL, StringBuilderCache.release(sb));
            MutableSharedFlow<C377170Ejo> mutableSharedFlow = DataChangeManager.LIZ;
            C377170Ejo c377170Ejo = this.$event;
            this.label = 1;
            if (mutableSharedFlow.emit(c377170Ejo, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
