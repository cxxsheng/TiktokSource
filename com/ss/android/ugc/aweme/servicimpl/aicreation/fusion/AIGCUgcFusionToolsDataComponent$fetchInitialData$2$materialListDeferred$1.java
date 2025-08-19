package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C0M8W;
import X.InterfaceC567750M8k;
import X.InterfaceC568000M9j;
import com.bytedance.creativex.mediaimport.repository.api.IGroupItem;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$fetchInitialData$2$materialListDeferred$1", f = "AIGCUgcFusionToolsDataComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AIGCUgcFusionToolsDataComponent$fetchInitialData$2$materialListDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends InterfaceC568000M9j>>, Object> {
    public final /* synthetic */ int $count;
    public final /* synthetic */ C0M8W<IGroupItem, Class<? extends InterfaceC567750M8k>> $groupIterator;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsDataComponent$fetchInitialData$2$materialListDeferred$1(int i, C0M8W<IGroupItem, Class<? extends InterfaceC567750M8k>> c0m8w, Continuation<? super AIGCUgcFusionToolsDataComponent$fetchInitialData$2$materialListDeferred$1> continuation) {
        super(2, continuation);
        this.$count = i;
        this.$groupIterator = c0m8w;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsDataComponent$fetchInitialData$2$materialListDeferred$1(this.$count, this.$groupIterator, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends InterfaceC568000M9j>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        List<InterfaceC568000M9j> listNw;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<IGroupItem> listBlockingGet = this.$groupIterator.next(this.$count * 100).blockingGet();
            Intrinsics.checkNotNullExpressionValue(listBlockingGet, "blockingGet(...)");
            IGroupItem iGroupItem = (IGroupItem) CollectionsKt___CollectionsKt.firstOrNull((List) listBlockingGet);
            if (iGroupItem == null || (listNw = iGroupItem.nw()) == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return listNw;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
