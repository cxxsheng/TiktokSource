package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import cn.ever.cloud.sdk.entity.EcTask;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$getAlbumStatus$1$1$1", f = "CloudAlbumServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CloudAlbumServiceImpl$getAlbumStatus$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ EcTask $it;
    public final /* synthetic */ Function2<String, EcState, Unit> $onChanged;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CloudAlbumServiceImpl$getAlbumStatus$1$1$1(Function2<? super String, ? super EcState, Unit> function2, EcTask ecTask, Continuation<? super CloudAlbumServiceImpl$getAlbumStatus$1$1$1> continuation) {
        super(2, continuation);
        this.$onChanged = function2;
        this.$it = ecTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudAlbumServiceImpl$getAlbumStatus$1$1$1(this.$onChanged, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EcState ecState;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Function2<String, EcState, Unit> function2 = this.$onChanged;
            String taskKey = this.$it.getTaskKey();
            int state = this.$it.getState();
            if (state != 1) {
                if (state != 2) {
                    if (state != 4) {
                        ecState = EcState.IDLE;
                    } else {
                        ecState = EcState.FAILED;
                    }
                } else {
                    ecState = EcState.PAUSED;
                }
            } else {
                ecState = EcState.RUNNING;
            }
            function2.invoke(taskKey, ecState);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
