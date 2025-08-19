package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C03VR;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonDiskCacheComponent;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecPreviewDiskCacheExp;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.C2RecDiskCacheComponent;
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
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.C2RecDiskCacheComponent$onViewCreated$1", f = "C2RecDiskCacheComponent.kt", i = {}, l = {20}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class C2RecDiskCacheComponent$onViewCreated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C2RecDiskCacheComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2RecDiskCacheComponent$onViewCreated$1(C2RecDiskCacheComponent c2RecDiskCacheComponent, Continuation<? super C2RecDiskCacheComponent$onViewCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = c2RecDiskCacheComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2RecDiskCacheComponent$onViewCreated$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C2PreviewViewModel c2PreviewViewModelLIZ;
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
            FragmentActivity activity = this.this$0.LJIILIIL().getFragment().getActivity();
            if (activity != null && (c2PreviewViewModelLIZ = C03VR.LIZ(activity)) != null && (mutableStateFlow = c2PreviewViewModelLIZ.e) != null) {
                final C2RecDiskCacheComponent c2RecDiskCacheComponent = this.this$0;
                FlowCollector<? super PreviewState> flowCollector = new FlowCollector() { // from class: X.0lko
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        if (Intrinsics.areEqual(obj2, PreviewState.SINGLE_PREVIEW_TO_SINGLE_NORMAL_END.INSTANCE)) {
                            C2RecDiskCacheComponent c2RecDiskCacheComponent2 = c2RecDiskCacheComponent;
                            if (c2RecDiskCacheComponent2.b) {
                                CommonDiskCacheComponent commonDiskCacheComponent = (CommonDiskCacheComponent) c2RecDiskCacheComponent2.LJIILIIL().N20(Reflection.getOrCreateKotlinClass(CommonDiskCacheComponent.class));
                                if (((Number) C2RecPreviewDiskCacheExp.LIZ.getValue()).intValue() == 2) {
                                    commonDiskCacheComponent.LJJIJL();
                                } else {
                                    commonDiskCacheComponent.LJJIJIIJI();
                                }
                                c2RecDiskCacheComponent2.b = false;
                            }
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
