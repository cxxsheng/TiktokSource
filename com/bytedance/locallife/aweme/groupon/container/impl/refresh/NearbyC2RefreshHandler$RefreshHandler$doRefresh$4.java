package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import X.C973600bKl;
import X.InterfaceC972330bIi;
import X.InterfaceC972370bIm;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler;
import com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond;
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

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler$RefreshHandler$doRefresh$4", f = "NearbyC2RefreshHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2RefreshHandler$RefreshHandler$doRefresh$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: Incorrect field signature: TData; */
    public final /* synthetic */ InterfaceC972330bIi $data;
    public final /* synthetic */ C973600bKl $event;
    public final /* synthetic */ long $requestEndTime;
    public int label;
    public final /* synthetic */ NearbyC2RefreshHandler.RefreshHandler<Data, ReqParams> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (LX/0bKl;Lcom/bytedance/locallife/aweme/groupon/container/impl/refresh/NearbyC2RefreshHandler$RefreshHandler<TData;TReqParams;>;JTData;Lkotlin/coroutines/Continuation<-Lcom/bytedance/locallife/aweme/groupon/container/impl/refresh/NearbyC2RefreshHandler$RefreshHandler$doRefresh$4;>;)V */
    public NearbyC2RefreshHandler$RefreshHandler$doRefresh$4(C973600bKl c973600bKl, NearbyC2RefreshHandler.RefreshHandler refreshHandler, long j, InterfaceC972330bIi interfaceC972330bIi, Continuation continuation) {
        super(2, continuation);
        this.$event = c973600bKl;
        this.this$0 = refreshHandler;
        this.$requestEndTime = j;
        this.$data = interfaceC972330bIi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2RefreshHandler$RefreshHandler$doRefresh$4(this.$event, this.this$0, this.$requestEndTime, this.$data, continuation);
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
            NearbyC2RefreshHandler.RefreshHandler<Data, ReqParams> refreshHandler = this.this$0;
            RefreshScene refreshScene = this.$event.LIZ;
            refreshHandler.getClass();
            if (refreshScene != RefreshScene.NOW && !((CopyOnWriteArraySet) refreshHandler.LJIIIIZZ).contains(refreshScene)) {
                ((EnumMap) this.this$0.LJIIIZ).put((EnumMap) this.$event.LIZ, (RefreshScene) this.$data);
            } else {
                ((EnumMap) this.this$0.LJIIIZ).remove(this.$event.LIZ);
                InterfaceC972370bIm<DATA, ReqParams> interfaceC972370bIm = this.this$0.LIZ.LIZIZ;
                boolean z = interfaceC972370bIm instanceof NearbyC2Diamond;
                interfaceC972370bIm.LJLJL(this.$data);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
