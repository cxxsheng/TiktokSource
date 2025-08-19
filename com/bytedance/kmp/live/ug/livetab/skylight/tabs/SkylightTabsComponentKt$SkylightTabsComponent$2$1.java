package com.bytedance.kmp.live.ug.livetab.skylight.tabs;

import X.C384600Evn;
import X.InterfaceC384620Evp;
import androidx.compose.foundation.lazy.LazyListState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$2$1", f = "SkylightTabsComponent.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SkylightTabsComponentKt$SkylightTabsComponent$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LazyListState $listState;
    public final /* synthetic */ SkylightTabsViewModel $viewModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkylightTabsComponentKt$SkylightTabsComponent$2$1(SkylightTabsViewModel skylightTabsViewModel, LazyListState lazyListState, Continuation<? super SkylightTabsComponentKt$SkylightTabsComponent$2$1> continuation) {
        super(2, continuation);
        this.$viewModel = skylightTabsViewModel;
        this.$listState = lazyListState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkylightTabsComponentKt$SkylightTabsComponent$2$1(this.$viewModel, this.$listState, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (this.$viewModel.LJI.LIZIZ >= CollectionsKt__CollectionsKt.getLastIndex(this.$listState.LJIIIIZZ().LIZ())) {
                LazyListState lazyListState = this.$listState;
                int i2 = this.$viewModel.LJI.LIZIZ;
                this.label = 1;
                if (lazyListState.LJIIJ(i2, 0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        List<InterfaceC384620Evp> listLIZ = this.$listState.LJIIIIZZ().LIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(Boxing.boxInt(((InterfaceC384620Evp) it.next()).getIndex()));
        }
        C384600Evn c384600Evn = this.$viewModel.LJI;
        c384600Evn.getClass();
        c384600Evn.LJ = arrayList;
        this.$viewModel.LJII();
        return Unit.INSTANCE;
    }
}
