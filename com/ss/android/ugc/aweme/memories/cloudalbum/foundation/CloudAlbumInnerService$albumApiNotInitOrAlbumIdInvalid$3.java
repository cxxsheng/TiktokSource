package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$3", f = "CloudAlbumInnerService.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$3 extends SuspendLambda implements Function2<Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Throwable, Continuation<? super Unit>, Object> $onFailure;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$3(Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$3> continuation) {
        super(2, continuation);
        this.$onFailure = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$3 cloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$3 = new CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$3(this.$onFailure, continuation);
        cloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$3.L$0 = obj;
        return cloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Throwable th, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(th, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            Object obj2 = this.L$0;
            Function2<Throwable, Continuation<? super Unit>, Object> function2 = this.$onFailure;
            this.label = 1;
            if (function2.invoke(obj2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
