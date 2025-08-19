package com.bytedance.ies.ugc.aweme.evil;

import X.C0UPQ;
import X.C1868210ybg;
import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.OnReceiver$onReceive$1", f = "TempoScriptMethodModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class OnReceiver$onReceive$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0UPQ $messageEvent;
    public int label;
    public final /* synthetic */ OnReceiver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnReceiver$onReceive$1(OnReceiver onReceiver, C0UPQ c0upq, Continuation continuation) {
        super(1, continuation);
        this.this$0 = onReceiver;
        this.$messageEvent = c0upq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new OnReceiver$onReceive$1(this.this$0, this.$messageEvent, completion);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        FunctionToken functionToken;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1868210ybg c1868210ybg = this.this$0.LIZIZ.get();
            LinkedHashMap linkedHashMap = null;
            if (c1868210ybg != null) {
                obj2 = c1868210ybg.LJFF;
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof Card)) {
                obj2 = null;
            }
            Card card = (Card) obj2;
            if (card != null && card.LJI() && (functionToken = this.this$0.LIZ.get()) != null) {
                Object[] objArr = new Object[1];
                C0UPQ c0upq = this.$messageEvent;
                if (c0upq != null) {
                    linkedHashMap = new LinkedHashMap();
                    String str = c0upq.LIZ;
                    if (str != null) {
                        linkedHashMap.put("name", str);
                    }
                    Map<String, Object> map = c0upq.LIZIZ;
                    if (map != null) {
                        linkedHashMap.put("params", map);
                    }
                }
                objArr[0] = linkedHashMap;
                functionToken.invoke(objArr);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
