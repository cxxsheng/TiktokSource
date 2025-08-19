package com.ss.android.ugc.aweme.localize.core.sync.single;

import X.C376740Ej7;
import X.C376820EjF;
import X.C377050Ejc;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.localize.core.sync.SyncQuantityMode;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode$startSync$3$ret$1", f = "SingleSyncNode.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SingleSyncNode$startSync$3$ret$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C377050Ejc>, Object> {
    public final /* synthetic */ C376820EjF $planNodeResp;
    public final /* synthetic */ C376740Ej7 $syncContext;
    public final /* synthetic */ String $table;
    public int label;
    public final /* synthetic */ SingleSyncNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSyncNode$startSync$3$ret$1(SingleSyncNode singleSyncNode, String str, C376740Ej7 c376740Ej7, C376820EjF c376820EjF, Continuation<? super SingleSyncNode$startSync$3$ret$1> continuation) {
        super(2, continuation);
        this.this$0 = singleSyncNode;
        this.$table = str;
        this.$syncContext = c376740Ej7;
        this.$planNodeResp = c376820EjF;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleSyncNode$startSync$3$ret$1(this.this$0, this.$table, this.$syncContext, this.$planNodeResp, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C377050Ejc> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SyncQuantityMode syncQuantityMode;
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
            SingleSyncNode singleSyncNode = this.this$0;
            String table = this.$table;
            C376740Ej7 c376740Ej7 = this.$syncContext;
            C376820EjF c376820EjF = this.$planNodeResp;
            c376820EjF.getClass();
            Intrinsics.checkNotNullParameter(table, "table");
            List<String> list = c376820EjF.LIZIZ;
            if (list == null) {
                syncQuantityMode = SyncQuantityMode.UNKNOWN;
            } else if (list.contains(table)) {
                syncQuantityMode = SyncQuantityMode.FULL;
            } else {
                syncQuantityMode = SyncQuantityMode.INCREASE;
            }
            this.label = 1;
            obj = singleSyncNode.LIZIZ(table, c376740Ej7, syncQuantityMode, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
