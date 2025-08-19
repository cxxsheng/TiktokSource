package com.ss.android.ugc.aweme.album.ilasdk;

import X.C099G;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$sendValue$1;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.AlbumOptiScan;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$initObserver$2", f = "ILAScanLogicComponent.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILAScanLogicComponent$initObserver$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ILAScanLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAScanLogicComponent$initObserver$2(ILAScanLogicComponent iLAScanLogicComponent, Continuation<? super ILAScanLogicComponent$initObserver$2> continuation) {
        super(2, continuation);
        this.this$0 = iLAScanLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAScanLogicComponent$initObserver$2(this.this$0, continuation);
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
            MutableSharedFlow<List<C099G>> mutableSharedFlow = this.this$0.s0().f;
            final ILAScanLogicComponent iLAScanLogicComponent = this.this$0;
            FlowCollector<? super List<C099G>> flowCollector = new FlowCollector() { // from class: X.097r
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    T next;
                    List<MyMediaModel> listEmptyList;
                    ILAScanLogicComponent iLAScanLogicComponent2 = iLAScanLogicComponent;
                    iLAScanLogicComponent2.getClass();
                    Iterator<T> it = ((List) obj2).iterator();
                    if (!it.hasNext()) {
                        next = (T) null;
                    } else {
                        next = it.next();
                        if (it.hasNext()) {
                            int iLIZ = ((C099G) next).LIZ();
                            do {
                                T next2 = it.next();
                                int iLIZ2 = ((C099G) next2).LIZ();
                                if (iLIZ < iLIZ2) {
                                    next = next2;
                                    iLIZ = iLIZ2;
                                }
                            } while (it.hasNext());
                        }
                    }
                    C099G c099g = next;
                    if (c099g == null || (listEmptyList = c099g.LIZIZ) == null) {
                        C526060KdN value = iLAScanLogicComponent2.s0().k.getValue();
                        if (value != null) {
                            listEmptyList = value.LIZ;
                        } else {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                    }
                    C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
                    listEmptyList.size();
                    c1776240wDL.LIZJ();
                    if (!listEmptyList.isEmpty()) {
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(iLAScanLogicComponent2), Dispatchers.getMain().getImmediate(), null, new ILAScanLogicComponent$sendValue$1((MutableSharedFlow) iLAScanLogicComponent2.d.getValue(), listEmptyList, null), 2, null);
                        if (!AlbumOptiScan.LIZ()) {
                            iLAScanLogicComponent2.Az0();
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
