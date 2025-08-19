package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C0M8W;
import X.C417920GKd;
import X.InterfaceC567750M8k;
import X.InterfaceC568000M9j;
import com.bytedance.creativex.mediaimport.repository.api.IGroupItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$loadAlbumPortraitData$2$3", f = "AIGCUgcFusionToolsDataComponent.kt", i = {0}, l = {791}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes54.dex */
public final class AIGCUgcFusionToolsDataComponent$loadAlbumPortraitData$2$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<List<? extends InterfaceC568000M9j>> $cont;
    public final /* synthetic */ int $count;
    public final /* synthetic */ C0M8W<IGroupItem, Class<? extends InterfaceC567750M8k>> $groupIterator;
    public long J$0;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AIGCUgcFusionToolsDataComponent$loadAlbumPortraitData$2$3(AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent, C0M8W<IGroupItem, Class<? extends InterfaceC567750M8k>> c0m8w, int i, CancellableContinuation<? super List<? extends InterfaceC568000M9j>> cancellableContinuation, Continuation<? super AIGCUgcFusionToolsDataComponent$loadAlbumPortraitData$2$3> continuation) {
        super(2, continuation);
        this.this$0 = aIGCUgcFusionToolsDataComponent;
        this.$groupIterator = c0m8w;
        this.$count = i;
        this.$cont = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsDataComponent$loadAlbumPortraitData$2$3(this.this$0, this.$groupIterator, this.$count, this.$cont, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        long jCurrentTimeMillis;
        List<InterfaceC568000M9j> listEmptyList;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent = this.this$0;
            C0M8W<IGroupItem, Class<? extends InterfaceC567750M8k>> c0m8w = this.$groupIterator;
            int i2 = this.$count;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            aIGCUgcFusionToolsDataComponent.getClass();
            obj = CoroutineScopeKt.coroutineScope(new AIGCUgcFusionToolsDataComponent$fetchInitialData$2(aIGCUgcFusionToolsDataComponent, i2, c0m8w, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Pair pair = (Pair) obj;
        Set set = (Set) pair.getFirst();
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.this$0.Q0(this.$count, (List) pair.getSecond(), set));
        int i3 = this.$count;
        int size = mutableList.size();
        while (true) {
            i3 -= size;
            if (i3 <= 0 || !this.$groupIterator.hasNext()) {
                break;
            }
            List<IGroupItem> listBlockingGet = this.$groupIterator.next(Math.min(i3, this.$count) * 100).blockingGet();
            Intrinsics.checkNotNullExpressionValue(listBlockingGet, "blockingGet(...)");
            IGroupItem iGroupItem = (IGroupItem) CollectionsKt___CollectionsKt.firstOrNull((List) listBlockingGet);
            if (iGroupItem == null || (listEmptyList = iGroupItem.nw()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            List listQ0 = this.this$0.Q0(i3, listEmptyList, set);
            CollectionsKt__MutableCollectionsKt.addAll(mutableList, listQ0);
            size = listQ0.size();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("screenshotsSet ");
        sb.append(set.size());
        sb.append(", result ");
        sb.append(mutableList.size());
        sb.append(", cost ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C417920GKd.LJI("FusionToolsPage", StringBuilderCache.release(sb));
        CancellableContinuation<List<? extends InterfaceC568000M9j>> cancellableContinuation = this.$cont;
        Result.m1866constructorimpl(mutableList);
        cancellableContinuation.resumeWith(mutableList);
        return Unit.INSTANCE;
    }
}
