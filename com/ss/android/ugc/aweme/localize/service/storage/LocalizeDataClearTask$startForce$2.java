package com.ss.android.ugc.aweme.localize.service.storage;

import X.C376760Ej9;
import X.C376790EjC;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.service.storage.LocalizeDataClearTask$startForce$2", f = "LocalizeDataClearTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeDataClearTask$startForce$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C376760Ej9> $needClearTables;
    public int label;
    public final /* synthetic */ LocalizeDataClearTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeDataClearTask$startForce$2(List<C376760Ej9> list, LocalizeDataClearTask localizeDataClearTask, Continuation<? super LocalizeDataClearTask$startForce$2> continuation) {
        super(2, continuation);
        this.$needClearTables = list;
        this.this$0 = localizeDataClearTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeDataClearTask$startForce$2(this.$needClearTables, this.this$0, continuation);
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
            C376790EjC.LIZ().storeLong("last_time_clear_table_rows", System.currentTimeMillis());
            List<C376760Ej9> list = this.$needClearTables;
            LocalizeDataClearTask localizeDataClearTask = this.this$0;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String str = ((C376760Ej9) it.next()).LIZ;
                localizeDataClearTask.getClass();
                LocalizeDataClearTask.LIZ(str);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
