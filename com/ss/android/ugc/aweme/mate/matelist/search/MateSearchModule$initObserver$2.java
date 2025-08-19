package com.ss.android.ugc.aweme.mate.matelist.search;

import com.bytedance.dux.searchbar.DuxSearchBar;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchEvent;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchModule;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.search.MateSearchModule$initObserver$2", f = "MateSearchModule.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateSearchModule$initObserver$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateSearchModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSearchModule$initObserver$2(MateSearchModule mateSearchModule, Continuation<? super MateSearchModule$initObserver$2> continuation) {
        super(2, continuation);
        this.this$0 = mateSearchModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateSearchModule$initObserver$2(this.this$0, continuation);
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
            final MateSearchModule mateSearchModule = this.this$0;
            MutableStateFlow<MateSearchEvent> mutableStateFlow = mateSearchModule.LJIIIZ;
            FlowCollector<? super MateSearchEvent> flowCollector = new FlowCollector() { // from class: X.0Eax
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    if (C371660Eav.LIZ[((MateSearchEvent) obj2).ordinal()] == 1) {
                        MateSearchModule mateSearchModule2 = mateSearchModule;
                        AFLambdaS360S0000000_8 aFLambdaS360S0000000_8 = AFLambdaS360S0000000_8.get$arr$(274);
                        DuxSearchBar duxSearchBar = mateSearchModule2.LIZLLL;
                        if (duxSearchBar != null) {
                            DuxSearchBar.Config config = duxSearchBar.getConfig();
                            aFLambdaS360S0000000_8.invoke(config);
                            duxSearchBar.E1(config);
                        }
                        mateSearchModule.LIZIZ().getClass();
                        MateSearchVM.el1("");
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
