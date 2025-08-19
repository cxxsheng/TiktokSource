package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$initSdkIfNeeded$2$1$1", f = "CloudAlbumInnerService.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CloudAlbumInnerService$initSdkIfNeeded$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<Unit> $it;
    public final /* synthetic */ IExternalService $this_execute;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CloudAlbumInnerService$initSdkIfNeeded$2$1$1(IExternalService iExternalService, Continuation<? super Unit> continuation, Continuation<? super CloudAlbumInnerService$initSdkIfNeeded$2$1$1> continuation2) {
        super(2, continuation2);
        this.$this_execute = iExternalService;
        this.$it = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudAlbumInnerService$initSdkIfNeeded$2$1$1(this.$this_execute, this.$it, continuation);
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
            ICloudAlbumService iCloudAlbumServiceCloudAlbumService = this.$this_execute.cloudAlbumService();
            this.label = 1;
            if (iCloudAlbumServiceCloudAlbumService.initAlbumSdk(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Continuation<Unit> continuation = this.$it;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
        return unit;
    }
}
