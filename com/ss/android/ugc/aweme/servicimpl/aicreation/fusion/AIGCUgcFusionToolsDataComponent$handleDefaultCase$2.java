package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.InterfaceC568000M9j;
import com.ss.android.ugc.aweme.aicreation.homepage.FetchTaskStatus;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleDefaultCase$2", f = "AIGCUgcFusionToolsDataComponent.kt", i = {0}, l = {703, 703}, m = "invokeSuspend", n = {"albumDeferred"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class AIGCUgcFusionToolsDataComponent$handleDefaultCase$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends AiPortraitModelListResponse, ? extends Pair<? extends FetchTaskStatus, ? extends List<? extends InterfaceC568000M9j>>>>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsDataComponent$handleDefaultCase$2(AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent, Continuation<? super AIGCUgcFusionToolsDataComponent$handleDefaultCase$2> continuation) {
        super(2, continuation);
        this.this$0 = aIGCUgcFusionToolsDataComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCUgcFusionToolsDataComponent$handleDefaultCase$2 aIGCUgcFusionToolsDataComponent$handleDefaultCase$2 = new AIGCUgcFusionToolsDataComponent$handleDefaultCase$2(this.this$0, continuation);
        aIGCUgcFusionToolsDataComponent$handleDefaultCase$2.L$0 = obj;
        return aIGCUgcFusionToolsDataComponent$handleDefaultCase$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends AiPortraitModelListResponse, ? extends Pair<? extends FetchTaskStatus, ? extends List<? extends InterfaceC568000M9j>>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<AiPortraitModelListResponse, ? extends Pair<? extends FetchTaskStatus, ? extends List<? extends InterfaceC568000M9j>>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<AiPortraitModelListResponse, ? extends Pair<? extends FetchTaskStatus, ? extends List<? extends InterfaceC568000M9j>>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    obj2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    return TuplesKt.to(obj2, obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            deferredAsync$default = (Deferred) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AIGCUgcFusionToolsDataComponent$handleDefaultCase$2$modelDeferred$1(this.this$0, null), 3, null);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AIGCUgcFusionToolsDataComponent$handleDefaultCase$2$albumDeferred$1(this.this$0, null), 3, null);
            this.L$0 = deferredAsync$default;
            this.label = 1;
            obj = deferredAsync$default2.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.L$0 = obj;
        this.label = 2;
        Object objAwait = deferredAsync$default.await(this);
        if (objAwait == coroutine_suspended) {
            return coroutine_suspended;
        }
        obj2 = obj;
        obj = objAwait;
        return TuplesKt.to(obj2, obj);
    }
}
