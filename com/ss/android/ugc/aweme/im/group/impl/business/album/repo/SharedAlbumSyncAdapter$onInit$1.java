package com.ss.android.ugc.aweme.im.group.impl.business.album.repo;

import X.C0LT0;
import X.C0LT2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.album.repo.SharedAlbumSyncAdapter$onInit$1", f = "SharedAlbumSyncAdapter.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SharedAlbumSyncAdapter$onInit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0LT0 $view;
    public int label;
    public final /* synthetic */ C0LT2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumSyncAdapter$onInit$1(C0LT2 c0lt2, C0LT0 c0lt0, Continuation<? super SharedAlbumSyncAdapter$onInit$1> continuation) {
        super(2, continuation);
        this.this$0 = c0lt2;
        this.$view = c0lt0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedAlbumSyncAdapter$onInit$1(this.this$0, this.$view, continuation);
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
            Flow flowDrop = FlowKt.drop(this.this$0.a.Nh0(), 1);
            final C0LT0 c0lt0 = this.$view;
            final C0LT2 c0lt2 = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0LT1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    C0LT6 c0lt6 = (C0LT6) obj2;
                    if (c0lt6 == null) {
                        return Unit.INSTANCE;
                    }
                    if ((c0lt6 instanceof C0LT5) && ((C0LT5) c0lt6).LIZJ) {
                        c0lt0.onLoadMoreResult(c0lt2.getAwemeList(), c0lt2.hasMore());
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowDrop.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
