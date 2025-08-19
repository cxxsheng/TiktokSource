package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC1021500ca1;
import X.C1013470cN4;
import X.C972810bJU;
import androidx.core.view.MotionEventCompat;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier$collectComponentVerifyResultInMainThread$2", f = "MsgReachVerifier.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class MsgReachVerifier$collectComponentVerifyResultInMainThread$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C972810bJU>>, Object> {
    public final /* synthetic */ C1013470cN4 $data;
    public final /* synthetic */ String $tabId;
    public final /* synthetic */ AbstractC1021500ca1 $trigger;
    public int label;
    public final /* synthetic */ MsgReachVerifier this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachVerifier$collectComponentVerifyResultInMainThread$2(MsgReachVerifier msgReachVerifier, AbstractC1021500ca1 abstractC1021500ca1, String str, C1013470cN4 c1013470cN4, Continuation<? super MsgReachVerifier$collectComponentVerifyResultInMainThread$2> continuation) {
        super(2, continuation);
        this.this$0 = msgReachVerifier;
        this.$trigger = abstractC1021500ca1;
        this.$tabId = str;
        this.$data = c1013470cN4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MsgReachVerifier$collectComponentVerifyResultInMainThread$2(this.this$0, this.$trigger, this.$tabId, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C972810bJU>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C972810bJU>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C972810bJU>> continuation) {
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
            MsgReachVerifier msgReachVerifier = this.this$0;
            AbstractC1021500ca1 abstractC1021500ca1 = this.$trigger;
            String str = this.$tabId;
            C1013470cN4 c1013470cN4 = this.$data;
            this.label = 1;
            obj = msgReachVerifier.LIZIZ(abstractC1021500ca1, str, c1013470cN4, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
