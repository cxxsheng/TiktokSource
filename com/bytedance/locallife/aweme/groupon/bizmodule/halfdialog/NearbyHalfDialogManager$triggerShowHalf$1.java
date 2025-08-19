package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.RunnableC980680bWB;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager$triggerShowHalf$1", f = "NearbyHalfDialogManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class NearbyHalfDialogManager$triggerShowHalf$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $groupId;
    public final /* synthetic */ NearbyHalfScreenStruct $halfStruct;
    public final /* synthetic */ String $viewId;
    public int label;
    public final /* synthetic */ NearbyHalfDialogManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyHalfDialogManager$triggerShowHalf$1(NearbyHalfDialogManager nearbyHalfDialogManager, String str, String str2, NearbyHalfScreenStruct nearbyHalfScreenStruct, Continuation<? super NearbyHalfDialogManager$triggerShowHalf$1> continuation) {
        super(2, continuation);
        this.this$0 = nearbyHalfDialogManager;
        this.$groupId = str;
        this.$viewId = str2;
        this.$halfStruct = nearbyHalfScreenStruct;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyHalfDialogManager$triggerShowHalf$1(this.this$0, this.$groupId, this.$viewId, this.$halfStruct, continuation);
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
            NearbyHalfDialogManager nearbyHalfDialogManager = this.this$0;
            String str = this.$groupId;
            String str2 = this.$viewId;
            NearbyHalfScreenStruct nearbyHalfScreenStruct = this.$halfStruct;
            nearbyHalfDialogManager.getClass();
            new RunnableC980680bWB(nearbyHalfDialogManager, str2, str, nearbyHalfScreenStruct).run();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
