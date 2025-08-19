package com.ss.android.ugc.aweme.localize.service.storage.read;

import X.C377430EkE;
import X.C378090ElI;
import com.ss.android.ugc.aweme.localize.service.storage.read.query.MultiTableJoinQueryTask;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.service.storage.read.LocalizeJoinTableQueryRunnable$commitSuspend$2", f = "LocalizePrimaryTableReadRunnable.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeJoinTableQueryRunnable$commitSuspend$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C378090ElI<List<? extends C377430EkE>>>, Object> {
    public int label;
    public final /* synthetic */ LocalizeJoinTableQueryRunnable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeJoinTableQueryRunnable$commitSuspend$2(LocalizeJoinTableQueryRunnable localizeJoinTableQueryRunnable, Continuation<? super LocalizeJoinTableQueryRunnable$commitSuspend$2> continuation) {
        super(2, continuation);
        this.this$0 = localizeJoinTableQueryRunnable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeJoinTableQueryRunnable$commitSuspend$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super C378090ElI<List<? extends C377430EkE>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super C378090ElI<List<C377430EkE>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super C378090ElI<List<C377430EkE>>> continuation) {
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
            LocalizeJoinTableQueryRunnable localizeJoinTableQueryRunnable = this.this$0;
            MultiTableJoinQueryTask multiTableJoinQueryTask = new MultiTableJoinQueryTask(localizeJoinTableQueryRunnable.LIZ, localizeJoinTableQueryRunnable.LIZIZ);
            this.label = 1;
            obj = multiTableJoinQueryTask.LIZJ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
