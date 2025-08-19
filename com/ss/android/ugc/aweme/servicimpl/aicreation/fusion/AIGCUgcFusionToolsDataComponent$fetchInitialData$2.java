package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C0M8W;
import X.InterfaceC567750M8k;
import X.InterfaceC568000M9j;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.IGroupItem;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$fetchInitialData$2", f = "AIGCUgcFusionToolsDataComponent.kt", i = {0}, l = {838, 838}, m = "invokeSuspend", n = {"materialListDeferred"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class AIGCUgcFusionToolsDataComponent$fetchInitialData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Set<? extends Long>, ? extends List<? extends InterfaceC568000M9j>>>, Object> {
    public final /* synthetic */ int $count;
    public final /* synthetic */ C0M8W<IGroupItem, Class<? extends InterfaceC567750M8k>> $groupIterator;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsDataComponent$fetchInitialData$2(AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent, int i, C0M8W<IGroupItem, Class<? extends InterfaceC567750M8k>> c0m8w, Continuation<? super AIGCUgcFusionToolsDataComponent$fetchInitialData$2> continuation) {
        super(2, continuation);
        this.this$0 = aIGCUgcFusionToolsDataComponent;
        this.$count = i;
        this.$groupIterator = c0m8w;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCUgcFusionToolsDataComponent$fetchInitialData$2 aIGCUgcFusionToolsDataComponent$fetchInitialData$2 = new AIGCUgcFusionToolsDataComponent$fetchInitialData$2(this.this$0, this.$count, this.$groupIterator, continuation);
        aIGCUgcFusionToolsDataComponent$fetchInitialData$2.L$0 = obj;
        return aIGCUgcFusionToolsDataComponent$fetchInitialData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Set<? extends Long>, ? extends List<? extends InterfaceC568000M9j>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<? extends Set<Long>, ? extends List<? extends InterfaceC568000M9j>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Set<Long>, ? extends List<? extends InterfaceC568000M9j>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        Object obj2;
        Object objAwait = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    obj2 = this.L$0;
                    ResultKt.throwOnFailure(objAwait);
                    return TuplesKt.to(obj2, objAwait);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            deferredAsync$default = (Deferred) this.L$0;
            ResultKt.throwOnFailure(objAwait);
        } else {
            ResultKt.throwOnFailure(objAwait);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AIGCUgcFusionToolsDataComponent$fetchInitialData$2$screenshotsDeferred$1(this.this$0, null), 3, null);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIGCUgcFusionToolsDataComponent$fetchInitialData$2$materialListDeferred$1(this.$count, this.$groupIterator, null), 2, null);
            this.L$0 = deferredAsync$default;
            this.label = 1;
            objAwait = deferredAsync$default2.await(this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.L$0 = objAwait;
        this.label = 2;
        Object objAwait2 = deferredAsync$default.await(this);
        if (objAwait2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        obj2 = objAwait;
        objAwait = objAwait2;
        return TuplesKt.to(obj2, objAwait);
    }
}
