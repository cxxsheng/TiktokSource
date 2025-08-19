package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import com.bytedance.common.jato.JatoXL;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewBoostExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.C2EntranceBoostComponent$onViewCreated$3", f = "C2EntranceBoostComponent.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class C2EntranceBoostComponent$onViewCreated$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C2EntranceBoostComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2EntranceBoostComponent$onViewCreated$3(C2EntranceBoostComponent c2EntranceBoostComponent, Continuation<? super C2EntranceBoostComponent$onViewCreated$3> continuation) {
        super(2, continuation);
        this.this$0 = c2EntranceBoostComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2EntranceBoostComponent$onViewCreated$3(this.this$0, continuation);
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
            C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) this.this$0.c.getValue();
            if (c2PreviewViewModel != null && (mutableStateFlow = c2PreviewViewModel.e) != null) {
                final C2EntranceBoostComponent c2EntranceBoostComponent = this.this$0;
                FlowCollector<? super PreviewState> flowCollector = new FlowCollector() { // from class: X.1BIv
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        if (Intrinsics.areEqual(obj2, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE) || Intrinsics.areEqual(obj2, PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE) || Intrinsics.areEqual(obj2, PreviewState.DOUBLE_PREVIEW_TO_SINGLE_NORMAL.INSTANCE) || Intrinsics.areEqual(obj2, PreviewState.DOUBLE_PREVIEW_TO_DOUBLE_NORMAL.INSTANCE) || Intrinsics.areEqual(obj2, PreviewState.SINGLE_PREVIEW_TO_SINGLE_NORMAL.INSTANCE) || Intrinsics.areEqual(obj2, PreviewState.SINGLE_PREVIEW_TO_DOUBLE_NORMAL.INSTANCE)) {
                            if (C2PreviewBoostExp.LIZ()) {
                                if (C2PreviewBoostExp.LIZ()) {
                                    long jLIZ = ((C1BJ6) C2PreviewBoostExp.LIZIZ.getValue()).LIZ();
                                    if (jLIZ > 0) {
                                        JatoXL.tryCpuBoost(jLIZ);
                                    }
                                }
                                if (C2PreviewBoostExp.LIZ()) {
                                    long jLIZLLL = ((C1BJ6) C2PreviewBoostExp.LIZIZ.getValue()).LIZLLL();
                                    if (jLIZLLL > 0) {
                                        JatoXL.tryGpuBoost(jLIZLLL);
                                    }
                                }
                                if (C2PreviewBoostExp.LIZ()) {
                                    long jLIZJ = ((C1BJ6) C2PreviewBoostExp.LIZIZ.getValue()).LIZJ();
                                    if (jLIZJ > 0) {
                                        JatoXL.requestBlockGc(jLIZJ);
                                    }
                                }
                                if (C2PreviewBoostExp.LIZ()) {
                                    long jLJ = ((C1BJ6) C2PreviewBoostExp.LIZIZ.getValue()).LJ();
                                    if (jLJ > 0) {
                                        JatoXL.lightJitBlockStart();
                                        ThreadUtils.LIZJ(jLJ, new Runnable() { // from class: X.1BJO
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                JatoXL.lightJitBlockStop();
                                            }
                                        });
                                    }
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("tryPreviewBoost, cause: ");
                            sb.append(obj2);
                            StringBuilderCache.release(sb);
                            Boxing.boxInt(0);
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
