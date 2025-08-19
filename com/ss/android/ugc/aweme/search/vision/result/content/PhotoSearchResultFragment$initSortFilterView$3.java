package com.ss.android.ugc.aweme.search.vision.result.content;

import android.view.View;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment$initSortFilterView$3", f = "PhotoSearchResultFragment.kt", i = {}, l = {2286}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class PhotoSearchResultFragment$initSortFilterView$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FilterViewModel $filterViewModel;
    public int label;
    public final /* synthetic */ PhotoSearchResultFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoSearchResultFragment$initSortFilterView$3(PhotoSearchResultFragment photoSearchResultFragment, FilterViewModel filterViewModel, Continuation<? super PhotoSearchResultFragment$initSortFilterView$3> continuation) {
        super(2, continuation);
        this.this$0 = photoSearchResultFragment;
        this.$filterViewModel = filterViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhotoSearchResultFragment$initSortFilterView$3(this.this$0, this.$filterViewModel, continuation);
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
            final PhotoSearchResultFragment photoSearchResultFragment = this.this$0;
            PhotoSearchModel photoSearchModel = photoSearchResultFragment.g;
            if (photoSearchModel != null && (sharedFlow = photoSearchModel.G) != null) {
                final FilterViewModel filterViewModel = this.$filterViewModel;
                FlowCollector<? super Unit> flowCollector = new FlowCollector() { // from class: X.0h4D
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        photoSearchResultFragment.AV(false);
                        filterViewModel.Yk1();
                        C1188100guj c1188100guj = photoSearchResultFragment.B;
                        if (c1188100guj != null) {
                            c1188100guj.LIZ(null);
                        }
                        Function1<? super View, Unit> function1 = C1188180gur.LIZ(photoSearchResultFragment).d;
                        if (function1 != null) {
                            function1.invoke(null);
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
