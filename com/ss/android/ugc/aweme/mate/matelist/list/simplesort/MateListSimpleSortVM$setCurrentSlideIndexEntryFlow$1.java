package com.ss.android.ugc.aweme.mate.matelist.list.simplesort;

import X.C370730EYq;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1$1$1;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1", f = "MateListSimpleSortVM.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<MutableStateFlow<C370730EYq>> $flowProvider;
    public int label;
    public final /* synthetic */ MateListSimpleSortVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1(Function0<? extends MutableStateFlow<C370730EYq>> function0, MateListSimpleSortVM mateListSimpleSortVM, Continuation<? super MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1> continuation) {
        super(2, continuation);
        this.$flowProvider = function0;
        this.this$0 = mateListSimpleSortVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1(this.$flowProvider, this.this$0, continuation);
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
            MutableStateFlow<C370730EYq> mutableStateFlowInvoke = this.$flowProvider.invoke();
            final MateListSimpleSortVM mateListSimpleSortVM = this.this$0;
            FlowCollector<? super C370730EYq> flowCollector = new FlowCollector() { // from class: X.0EYp
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    List<InterfaceC375120EgV> listGL0;
                    List list;
                    C370730EYq c370730EYq = (C370730EYq) obj2;
                    if (c370730EYq != null && c370730EYq.LIZIZ) {
                        C370820EYz c370820EYz = c370730EYq.LIZ;
                        InterfaceC370710EYo interfaceC370710EYo = mateListSimpleSortVM.d;
                        if (interfaceC370710EYo != null && (listGL0 = interfaceC370710EYo.GL0()) != null && (list = CollectionsKt___CollectionsKt.toList(listGL0)) != null) {
                            Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1$1$1(list, c370820EYz, mateListSimpleSortVM, null), continuation);
                            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return Unit.INSTANCE;
                            }
                            return objWithContext;
                        }
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableStateFlowInvoke.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
