package com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic;

import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher$fetchDataInner$2", f = "EcAlbumModelFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EcAlbumModelFetcher$fetchDataInner$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $onFailure;
    public final /* synthetic */ Function1<EcAlbumResult, Unit> $onSuccess;
    public final /* synthetic */ EcAlbumResult $result;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EcAlbumModelFetcher$fetchDataInner$2(EcAlbumResult ecAlbumResult, Function0<Unit> function0, Function1<? super EcAlbumResult, Unit> function1, Continuation<? super EcAlbumModelFetcher$fetchDataInner$2> continuation) {
        super(2, continuation);
        this.$result = ecAlbumResult;
        this.$onFailure = function0;
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcAlbumModelFetcher$fetchDataInner$2(this.$result, this.$onFailure, this.$onSuccess, continuation);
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
            EcAlbumResult ecAlbumResult = this.$result;
            if (ecAlbumResult == null) {
                this.$onFailure.invoke();
            } else {
                this.$onSuccess.invoke(ecAlbumResult);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
