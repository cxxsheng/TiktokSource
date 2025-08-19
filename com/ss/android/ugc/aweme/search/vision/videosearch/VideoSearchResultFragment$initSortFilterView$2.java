package com.ss.android.ugc.aweme.search.vision.videosearch;

import X.C1197400h9j;
import X.C1197420h9l;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.vision.videosearch.VideoSearchResultFragment$initSortFilterView$2", f = "VideoSearchResultFragment.kt", i = {}, l = {1652}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class VideoSearchResultFragment$initSortFilterView$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FilterViewModel $filterViewModel;
    public int label;
    public final /* synthetic */ C1197400h9j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoSearchResultFragment$initSortFilterView$2(C1197400h9j c1197400h9j, FilterViewModel filterViewModel, Continuation<? super VideoSearchResultFragment$initSortFilterView$2> continuation) {
        super(2, continuation);
        this.this$0 = c1197400h9j;
        this.$filterViewModel = filterViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoSearchResultFragment$initSortFilterView$2(this.this$0, this.$filterViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SharedFlow<Unit> sharedFlow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            final C1197400h9j c1197400h9j = this.this$0;
            C1197420h9l c1197420h9l = c1197400h9j.f;
            if (c1197420h9l != null && (sharedFlow = c1197420h9l.s) != null) {
                final FilterViewModel filterViewModel = this.$filterViewModel;
                FlowCollector<? super Unit> flowCollector = new FlowCollector() { // from class: X.0h4B
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        c1197400h9j.xV(false);
                        filterViewModel.Yk1();
                        C1188100guj c1188100guj = c1197400h9j.w;
                        if (c1188100guj != null) {
                            c1188100guj.LIZ(null);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }
}
