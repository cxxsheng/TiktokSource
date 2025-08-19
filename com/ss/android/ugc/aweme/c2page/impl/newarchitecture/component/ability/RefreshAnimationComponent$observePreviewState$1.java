package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.ability;

import X.C2204111B8c;
import X.C2205981BFh;
import X.C2205991BFi;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2AutoRefreshAnimFixSettings;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.ability.RefreshAnimationComponent$observePreviewState$1", f = "RefreshAnimationComponent.kt", i = {}, l = {268}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class RefreshAnimationComponent$observePreviewState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2205991BFi $mainWrapperNullable;
    public final /* synthetic */ C2204111B8c $newWrapperNullable;
    public final /* synthetic */ C2204111B8c $previewChangeWrapper;
    public final /* synthetic */ C2205981BFh $swipeChangeListenerWrapper;
    public int label;
    public final /* synthetic */ RefreshAnimationComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshAnimationComponent$observePreviewState$1(RefreshAnimationComponent refreshAnimationComponent, C2205981BFh c2205981BFh, C2205991BFi c2205991BFi, C2204111B8c c2204111B8c, C2204111B8c c2204111B8c2, Continuation<? super RefreshAnimationComponent$observePreviewState$1> continuation) {
        super(2, continuation);
        this.this$0 = refreshAnimationComponent;
        this.$swipeChangeListenerWrapper = c2205981BFh;
        this.$mainWrapperNullable = c2205991BFi;
        this.$newWrapperNullable = c2204111B8c;
        this.$previewChangeWrapper = c2204111B8c2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RefreshAnimationComponent$observePreviewState$1(this.this$0, this.$swipeChangeListenerWrapper, this.$mainWrapperNullable, this.$newWrapperNullable, this.$previewChangeWrapper, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow<PreviewState> mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) this.this$0.l.getValue();
            if (c2PreviewViewModel != null && (mutableStateFlow = c2PreviewViewModel.e) != null) {
                final RefreshAnimationComponent refreshAnimationComponent = this.this$0;
                final C2205981BFh c2205981BFh = this.$swipeChangeListenerWrapper;
                final C2205991BFi c2205991BFi = this.$mainWrapperNullable;
                final C2204111B8c c2204111B8c = this.$newWrapperNullable;
                final C2204111B8c c2204111B8c2 = this.$previewChangeWrapper;
                FlowCollector<? super PreviewState> flowCollector = new FlowCollector() { // from class: X.1BFe
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        C2PreviewViewModel c2PreviewViewModel2;
                        MutableLiveData<Boolean> mutableLiveData;
                        C2PreviewViewModel c2PreviewViewModel3;
                        MutableLiveData<Boolean> mutableLiveData2;
                        if (Intrinsics.areEqual(obj2, PreviewState.SINGLE_PREVIEW.INSTANCE)) {
                            if (((Boolean) C2AutoRefreshAnimFixSettings.LIZ.getValue()).booleanValue() && (c2PreviewViewModel3 = (C2PreviewViewModel) refreshAnimationComponent.l.getValue()) != null && (mutableLiveData2 = c2PreviewViewModel3.l) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boxing.boxBoolean(true))) {
                                return Unit.INSTANCE;
                            }
                            c2205981BFh.LIZJ(c2205991BFi);
                            c2205981BFh.LIZJ(c2204111B8c);
                            c2205981BFh.LIZIZ(c2204111B8c2);
                        } else if (Intrinsics.areEqual(obj2, PreviewState.NORMAL.INSTANCE)) {
                            if (((Boolean) C2AutoRefreshAnimFixSettings.LIZ.getValue()).booleanValue() && (c2PreviewViewModel2 = (C2PreviewViewModel) refreshAnimationComponent.l.getValue()) != null && (mutableLiveData = c2PreviewViewModel2.l) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boxing.boxBoolean(true))) {
                                return Unit.INSTANCE;
                            }
                            DoubleColorBallAnimationView doubleColorBallAnimationView = refreshAnimationComponent.h;
                            if (doubleColorBallAnimationView != null && doubleColorBallAnimationView.isAnimating()) {
                                refreshAnimationComponent.LJJIIJZLJL();
                            }
                            c2205981BFh.LIZJ(c2204111B8c2);
                            c2205981BFh.LIZIZ(c2205991BFi);
                            c2205981BFh.LIZIZ(c2204111B8c);
                        }
                        return Unit.INSTANCE;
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
