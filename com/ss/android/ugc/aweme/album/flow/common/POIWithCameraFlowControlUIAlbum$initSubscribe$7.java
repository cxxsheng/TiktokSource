package com.ss.android.ugc.aweme.album.flow.common;

import X.C0QQP;
import com.ss.android.ugc.aweme.album.model.AvAlbumTab;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.flow.common.POIWithCameraFlowControlUIAlbum$initSubscribe$7", f = "POIWithCameraFlowControlUIAlbum.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class POIWithCameraFlowControlUIAlbum$initSubscribe$7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C0QQP this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public POIWithCameraFlowControlUIAlbum$initSubscribe$7(C0QQP c0qqp, Continuation<? super POIWithCameraFlowControlUIAlbum$initSubscribe$7> continuation) {
        super(2, continuation);
        this.this$0 = c0qqp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new POIWithCameraFlowControlUIAlbum$initSubscribe$7(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableSharedFlow<AvAlbumTab> mutableSharedFlow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            final C0QQP c0qqp = this.this$0;
            ChooseMediaViewModel chooseMediaViewModel = c0qqp.LIZJ;
            if (chooseMediaViewModel != null && (mutableSharedFlow = chooseMediaViewModel.g) != null) {
                FlowCollector<? super AvAlbumTab> flowCollector = new FlowCollector() { // from class: X.0GeH
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        c0qqp.LJIIIZ = (AvAlbumTab) obj2;
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }
}
