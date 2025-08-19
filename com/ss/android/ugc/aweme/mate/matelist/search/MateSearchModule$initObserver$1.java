package com.ss.android.ugc.aweme.mate.matelist.search;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchEvent;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchResultState;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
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
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.search.MateSearchModule$initObserver$1", f = "MateSearchModule.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateSearchModule$initObserver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateSearchModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSearchModule$initObserver$1(MateSearchModule mateSearchModule, Continuation<? super MateSearchModule$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = mateSearchModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateSearchModule$initObserver$1(this.this$0, continuation);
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
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            SharedFlow sharedFlow = (SharedFlow) this.this$0.LIZIZ().f.getValue();
            final MateSearchModule mateSearchModule = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0EZC
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    boolean z;
                    C0EZB c0ezb = (C0EZB) obj2;
                    if (c0ezb == null) {
                        return Unit.INSTANCE;
                    }
                    MateSearchResultState mateSearchResultState = c0ezb.LIZ;
                    MateSearchResultState mateSearchResultState2 = MateSearchResultState.NotEmpty;
                    boolean z2 = true;
                    if (mateSearchResultState == mateSearchResultState2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    RecyclerView recyclerView = mateSearchModule.LJFF;
                    if (recyclerView != null) {
                        ViewExtentionKt.LIZIZ(recyclerView, z);
                    }
                    View view = mateSearchModule.LJ;
                    if (view != null) {
                        if (mateSearchResultState != MateSearchResultState.Empty) {
                            z2 = false;
                        }
                        ViewExtentionKt.LIZIZ(view, z2);
                    }
                    if (c0ezb.LIZIZ) {
                        if (mateSearchResultState != mateSearchResultState2 && mateSearchResultState != MateSearchResultState.Empty) {
                            if (mateSearchResultState == MateSearchResultState.Idle) {
                                Object objLIZ = mateSearchModule.LIZ(MateSearchEvent.HideSearchResult, continuation);
                                if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    return objLIZ;
                                }
                                return Unit.INSTANCE;
                            }
                        } else {
                            Object objLIZ2 = mateSearchModule.LIZ(MateSearchEvent.ShowSearchResult, continuation);
                            if (objLIZ2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objLIZ2;
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
