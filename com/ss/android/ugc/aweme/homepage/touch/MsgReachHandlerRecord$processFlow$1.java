package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC547520LSp;
import X.C0LXB;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord$processFlow$1", f = "MFMsgReachComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MsgReachHandlerRecord$processFlow$1 extends SuspendLambda implements Function3<AbstractC547520LSp, AbstractC547520LSp, Continuation<? super AbstractC547520LSp>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public MsgReachHandlerRecord$processFlow$1(Continuation<? super MsgReachHandlerRecord$processFlow$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(AbstractC547520LSp abstractC547520LSp, AbstractC547520LSp abstractC547520LSp2, Continuation<? super AbstractC547520LSp> continuation) {
        MsgReachHandlerRecord$processFlow$1 msgReachHandlerRecord$processFlow$1 = new MsgReachHandlerRecord$processFlow$1(continuation);
        msgReachHandlerRecord$processFlow$1.L$0 = abstractC547520LSp;
        msgReachHandlerRecord$processFlow$1.L$1 = abstractC547520LSp2;
        return msgReachHandlerRecord$processFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            Object obj3 = this.L$1;
            if (obj2 != null && (obj3 instanceof C0LXB)) {
                return null;
            }
            return obj3;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
