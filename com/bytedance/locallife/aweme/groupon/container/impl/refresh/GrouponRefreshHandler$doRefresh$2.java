package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import X.C973600bKl;
import X.InterfaceC972330bIi;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import java.util.EnumMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshHandler$doRefresh$2", f = "GrouponRefreshEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class GrouponRefreshHandler$doRefresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: Incorrect field signature: TData; */
    public final /* synthetic */ InterfaceC972330bIi $data;
    public final /* synthetic */ C973600bKl $event;
    public int label;
    public final /* synthetic */ GrouponRefreshHandler<Data, ReqParams> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (Lcom/bytedance/locallife/aweme/groupon/container/impl/refresh/GrouponRefreshHandler<TData;TReqParams;>;LX/0bKl;TData;Lkotlin/coroutines/Continuation<-Lcom/bytedance/locallife/aweme/groupon/container/impl/refresh/GrouponRefreshHandler$doRefresh$2;>;)V */
    public GrouponRefreshHandler$doRefresh$2(GrouponRefreshHandler grouponRefreshHandler, C973600bKl c973600bKl, InterfaceC972330bIi interfaceC972330bIi, Continuation continuation) {
        super(2, continuation);
        this.this$0 = grouponRefreshHandler;
        this.$event = c973600bKl;
        this.$data = interfaceC972330bIi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrouponRefreshHandler$doRefresh$2(this.this$0, this.$event, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            GrouponRefreshHandler<Data, ReqParams> grouponRefreshHandler = this.this$0;
            RefreshScene refreshScene = this.$event.LIZ;
            grouponRefreshHandler.getClass();
            if (refreshScene != RefreshScene.NOW && !((CopyOnWriteArraySet) grouponRefreshHandler.LJII).contains(refreshScene)) {
                ((EnumMap) this.this$0.LJIIIIZZ).put((EnumMap) this.$event.LIZ, (RefreshScene) this.$data);
            } else {
                ((EnumMap) this.this$0.LJIIIIZZ).remove(this.$event.LIZ);
                this.this$0.LIZ.LIZIZ.LLIILII(this.$data);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
