package com.ss.android.ugc.aweme.search.vision.result.v1;

import android.view.View;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment$initSortFilterView$3", f = "PhotoSearchResultV1Fragment.kt", i = {}, l = {1864}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PhotoSearchResultV1Fragment$initSortFilterView$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FilterViewModel $filterViewModel;
    public int label;
    public final /* synthetic */ PhotoSearchResultV1Fragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoSearchResultV1Fragment$initSortFilterView$3(PhotoSearchResultV1Fragment photoSearchResultV1Fragment, FilterViewModel filterViewModel, Continuation<? super PhotoSearchResultV1Fragment$initSortFilterView$3> continuation) {
        super(2, continuation);
        this.this$0 = photoSearchResultV1Fragment;
        this.$filterViewModel = filterViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhotoSearchResultV1Fragment$initSortFilterView$3(this.this$0, this.$filterViewModel, continuation);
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
            final PhotoSearchResultV1Fragment photoSearchResultV1Fragment = this.this$0;
            PhotoSearchModelV1 photoSearchModelV1 = photoSearchResultV1Fragment.g;
            if (photoSearchModelV1 != null && (sharedFlow = photoSearchModelV1.z) != null) {
                final FilterViewModel filterViewModel = this.$filterViewModel;
                FlowCollector<? super Unit> flowCollector = new FlowCollector() { // from class: X.0h4C
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        photoSearchResultV1Fragment.AV(false);
                        filterViewModel.Yk1();
                        C1188100guj c1188100guj = photoSearchResultV1Fragment.A;
                        if (c1188100guj != null) {
                            c1188100guj.LIZ(null);
                        }
                        Function1<? super View, Unit> function1 = C1188180gur.LIZ(photoSearchResultV1Fragment).d;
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
