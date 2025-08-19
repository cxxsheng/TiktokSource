package com.ss.android.ugc.aweme.usercenter.internal.sync;

import X.C376460Eif;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataSyncTask$syncWithTables$1", f = "UCDataSyncTask.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UCDataSyncTask$syncWithTables$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $tableNames;
    public int label;
    public final /* synthetic */ UCDataSyncTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCDataSyncTask$syncWithTables$1(List<String> list, UCDataSyncTask uCDataSyncTask, Continuation<? super UCDataSyncTask$syncWithTables$1> continuation) {
        super(2, continuation);
        this.$tableNames = list;
        this.this$0 = uCDataSyncTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UCDataSyncTask$syncWithTables$1(this.$tableNames, this.this$0, continuation);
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
            List<String> list = this.$tableNames;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                UCTable.Companion.getClass();
                UCTable uCTableLIZIZ = C376460Eif.LIZIZ((String) obj2);
                if (uCTableLIZIZ != null && uCTableLIZIZ.isSyncEnable()) {
                    arrayList.add(obj2);
                }
            }
            UCDataSyncTask uCDataSyncTask = this.this$0;
            this.label = 1;
            if (uCDataSyncTask.LIZIZ(arrayList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
