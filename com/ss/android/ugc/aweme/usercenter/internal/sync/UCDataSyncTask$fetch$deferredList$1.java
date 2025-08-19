package com.ss.android.ugc.aweme.usercenter.internal.sync;

import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataSyncTask$fetch$deferredList$1", f = "UCDataSyncTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UCDataSyncTask$fetch$deferredList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Deferred<? extends Boolean>>>, Object> {
    public final /* synthetic */ List<UCTable> $tables;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ UCDataSyncTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UCDataSyncTask$fetch$deferredList$1(List<? extends UCTable> list, UCDataSyncTask uCDataSyncTask, Continuation<? super UCDataSyncTask$fetch$deferredList$1> continuation) {
        super(2, continuation);
        this.$tables = list;
        this.this$0 = uCDataSyncTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UCDataSyncTask$fetch$deferredList$1 uCDataSyncTask$fetch$deferredList$1 = new UCDataSyncTask$fetch$deferredList$1(this.$tables, this.this$0, continuation);
        uCDataSyncTask$fetch$deferredList$1.L$0 = obj;
        return uCDataSyncTask$fetch$deferredList$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Deferred<? extends Boolean>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<? extends Deferred<Boolean>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<? extends Deferred<Boolean>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            List<UCTable> list = this.$tables;
            UCDataSyncTask uCDataSyncTask = this.this$0;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new UCDataSyncTask$fetch$deferredList$1$1$1((UCTable) it.next(), uCDataSyncTask, null), 3, null));
            }
            return arrayList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
