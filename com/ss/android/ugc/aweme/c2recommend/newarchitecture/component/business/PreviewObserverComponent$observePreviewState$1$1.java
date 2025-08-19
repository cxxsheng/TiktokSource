package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1373760lkB;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewWindowLayoutConfig;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.PreviewObserverComponent$observePreviewState$1$1", f = "PreviewObserverComponent.kt", i = {}, l = {470}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class PreviewObserverComponent$observePreviewState$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PreviewObserverComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewObserverComponent$observePreviewState$1$1(PreviewObserverComponent previewObserverComponent, Continuation<? super PreviewObserverComponent$observePreviewState$1$1> continuation) {
        super(2, continuation);
        this.this$0 = previewObserverComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreviewObserverComponent$observePreviewState$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow<PreviewState> mutableStateFlow;
        C2PreviewViewModel c2PreviewViewModelLJJIJIIJI;
        MutableLiveData<Float> mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            if (C2PreviewWindowLayoutConfig.LIZLLL() && (c2PreviewViewModelLJJIJIIJI = this.this$0.LJJIJIIJI()) != null && (mutableLiveData = c2PreviewViewModelLJJIJIIJI.f8792m) != null) {
                mutableLiveData.observe(this.this$0.LJIILIIL().getFragment(), new C1373760lkB(new ALambdaS913S0100000_29(this.this$0, 113)));
            }
            C2PreviewViewModel c2PreviewViewModelLJJIJIIJI2 = this.this$0.LJJIJIIJI();
            if (c2PreviewViewModelLJJIJIIJI2 != null && (mutableStateFlow = c2PreviewViewModelLJJIJIIJI2.e) != null) {
                final PreviewObserverComponent previewObserverComponent = this.this$0;
                FlowCollector<? super PreviewState> flowCollector = new FlowCollector() { // from class: X.1BFU
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:322:0x060b  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r30, kotlin.coroutines.Continuation r31) {
                        /*
                            Method dump skipped, instructions count: 1996
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1BFU.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }
}
