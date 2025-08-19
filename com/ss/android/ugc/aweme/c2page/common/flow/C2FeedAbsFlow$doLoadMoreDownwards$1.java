package com.ss.android.ugc.aweme.c2page.common.flow;

import X.InterfaceC551120Lch;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow$doLoadMoreDownwards$1", f = "C2FeedAbsFlow.kt", i = {0}, l = {465}, m = "invokeSuspend", n = {"requestParams"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class C2FeedAbsFlow$doLoadMoreDownwards$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ HashMap<String, Object> $extras;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C2FeedAbsFlow<PARAM, RESP, K> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2FeedAbsFlow$doLoadMoreDownwards$1(C2FeedAbsFlow<PARAM, RESP, K> c2FeedAbsFlow, HashMap<String, Object> map, Continuation<? super C2FeedAbsFlow$doLoadMoreDownwards$1> continuation) {
        super(2, continuation);
        this.this$0 = c2FeedAbsFlow;
        this.$extras = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2FeedAbsFlow$doLoadMoreDownwards$1 c2FeedAbsFlow$doLoadMoreDownwards$1 = new C2FeedAbsFlow$doLoadMoreDownwards$1(this.this$0, this.$extras, continuation);
        c2FeedAbsFlow$doLoadMoreDownwards$1.L$0 = obj;
        return c2FeedAbsFlow$doLoadMoreDownwards$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC551120Lch interfaceC551120LchNl1;
        HashMap<String, Object> map;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                interfaceC551120LchNl1 = (InterfaceC551120Lch) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineContext.Element element = ((CoroutineScope) this.L$0).getCoroutineContext().get(Job.Key);
            if (element != null && (map = this.$extras) != null) {
                map.put("request_job", element);
            }
            interfaceC551120LchNl1 = this.this$0.Nl1(this.$extras);
            C2FeedAbsFlow<PARAM, RESP, K> c2FeedAbsFlow = this.this$0;
            this.L$0 = interfaceC551120LchNl1;
            this.label = 1;
            obj = c2FeedAbsFlow.Wl1(interfaceC551120LchNl1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj != null) {
            C2FeedAbsFlow<PARAM, RESP, K> c2FeedAbsFlow2 = this.this$0;
            c2FeedAbsFlow2.Ul1(interfaceC551120LchNl1, c2FeedAbsFlow2, obj);
            c2FeedAbsFlow2.Rl1(interfaceC551120LchNl1, obj);
        } else {
            this.this$0.xl1();
        }
        this.this$0.E = null;
        return Unit.INSTANCE;
    }
}
