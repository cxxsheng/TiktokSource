package com.ss.android.ugc.aweme.album.als.search;

import X.C099G;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$onCreate$3$1$1$1;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$onCreate$3$1", f = "AlbumSearchComponent.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AlbumSearchComponent$onCreate$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MutableSharedFlow<List<C099G>> $event;
    public int label;
    public final /* synthetic */ AlbumSearchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSearchComponent$onCreate$3$1(MutableSharedFlow<List<C099G>> mutableSharedFlow, AlbumSearchComponent albumSearchComponent, Continuation<? super AlbumSearchComponent$onCreate$3$1> continuation) {
        super(2, continuation);
        this.$event = mutableSharedFlow;
        this.this$0 = albumSearchComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlbumSearchComponent$onCreate$3$1(this.$event, this.this$0, continuation);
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
            MutableSharedFlow<List<C099G>> mutableSharedFlow = this.$event;
            final AlbumSearchComponent albumSearchComponent = this.this$0;
            FlowCollector<? super List<C099G>> flowCollector = new FlowCollector() { // from class: X.097s
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    T next;
                    List<MyMediaModel> listEmptyList;
                    MutableLiveData<C526060KdN> mutableLiveData;
                    C526060KdN value;
                    List list = (List) obj2;
                    if (!((Boolean) albumSearchComponent.f8556t.getValue()).booleanValue()) {
                        albumSearchComponent.E0();
                    }
                    Iterator<T> it = list.iterator();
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
                        ChooseMediaViewModel chooseMediaViewModelA0 = albumSearchComponent.A0();
                        if (chooseMediaViewModelA0 != null && (mutableLiveData = chooseMediaViewModelA0.k) != null && (value = mutableLiveData.getValue()) != null) {
                            listEmptyList = value.LIZ;
                        } else {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                    }
                    Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new AlbumSearchComponent$onCreate$3$1$1$1(listEmptyList, albumSearchComponent, null), continuation);
                    if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return Unit.INSTANCE;
                    }
                    return objWithContext;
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
