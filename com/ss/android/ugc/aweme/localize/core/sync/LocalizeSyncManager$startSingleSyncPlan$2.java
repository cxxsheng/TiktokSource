package com.ss.android.ugc.aweme.localize.core.sync;

import X.C376740Ej7;
import X.C376780EjB;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.localize.core.sync.single.DynamicSingleSyncPlanNode;
import com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncDataLoadedHandler;
import com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager$startSingleSyncPlan$2", f = "LocalizeSyncManager.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeSyncManager$startSingleSyncPlan$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ C376740Ej7 $syncContext;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeSyncManager$startSingleSyncPlan$2(C376740Ej7 c376740Ej7, Continuation<? super LocalizeSyncManager$startSingleSyncPlan$2> continuation) {
        super(2, continuation);
        this.$syncContext = c376740Ej7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeSyncManager$startSingleSyncPlan$2(this.$syncContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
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
            C376740Ej7 c376740Ej7 = this.$syncContext;
            DynamicSingleSyncPlanNode dynamicSingleSyncPlanNode = new DynamicSingleSyncPlanNode();
            LocalizeSyncManager localizeSyncManager = LocalizeSyncManager.LIZ;
            C376740Ej7 c376740Ej72 = this.$syncContext;
            SingleSyncNode singleSyncNode = new SingleSyncNode();
            singleSyncNode.LIZ = new SingleSyncDataLoadedHandler(c376740Ej72);
            singleSyncNode.LIZIZ = new C376780EjB();
            SyncTask syncTask = new SyncTask(c376740Ej7, dynamicSingleSyncPlanNode, singleSyncNode);
            syncTask.LIZLLL = true;
            syncTask.LJ = true;
            this.label = 1;
            obj = syncTask.LIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
