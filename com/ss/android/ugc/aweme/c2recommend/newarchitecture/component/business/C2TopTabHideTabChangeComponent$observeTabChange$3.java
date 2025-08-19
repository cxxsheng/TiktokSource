package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.c2feed.helper.C2FrameworkHelper;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.C2TopTabHideTabChangeComponent$observeTabChange$3", f = "C2TopTabHideTabChangeComponent.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class C2TopTabHideTabChangeComponent$observeTabChange$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C2TopTabHideTabChangeComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2TopTabHideTabChangeComponent$observeTabChange$3(C2TopTabHideTabChangeComponent c2TopTabHideTabChangeComponent, Continuation<? super C2TopTabHideTabChangeComponent$observeTabChange$3> continuation) {
        super(2, continuation);
        this.this$0 = c2TopTabHideTabChangeComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2TopTabHideTabChangeComponent$observeTabChange$3(this.this$0, continuation);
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
            C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) this.this$0.e.getValue();
            if (c2PreviewViewModel != null && (mutableStateFlow = c2PreviewViewModel.e) != null) {
                final C2TopTabHideTabChangeComponent c2TopTabHideTabChangeComponent = this.this$0;
                FlowCollector<? super PreviewState> flowCollector = new FlowCollector() { // from class: X.1BIS
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        FragmentActivity activity;
                        if (Intrinsics.areEqual(obj2, PreviewState.SINGLE_PREVIEW_TO_DOUBLE_NORMAL.INSTANCE)) {
                            FragmentActivity activity2 = c2TopTabHideTabChangeComponent.LJIILIIL().getFragment().getActivity();
                            if (activity2 != null) {
                                C2FrameworkHelper.LIZIZ(activity2, "C2TopTabHideComponent_onViewCreated_observeTabChange", true);
                            }
                        } else if (Intrinsics.areEqual(obj2, PreviewState.DOUBLE_PREVIEW_TO_SINGLE_NORMAL.INSTANCE) && (activity = c2TopTabHideTabChangeComponent.LJIILIIL().getFragment().getActivity()) != null) {
                            C2FrameworkHelper.LIZIZ(activity, "C2TopTabHideComponent_onViewCreated_observeTabChange", false);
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
