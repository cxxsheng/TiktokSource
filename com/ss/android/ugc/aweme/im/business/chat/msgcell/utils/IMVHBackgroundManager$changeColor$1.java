package com.ss.android.ugc.aweme.im.business.chat.msgcell.utils;

import X.C1722340uoP;
import X.C1722370uoS;
import X.C1723450uqC;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.IMVHBackgroundManager$changeColor$1", f = "IMVHBackgroundManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class IMVHBackgroundManager$changeColor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C1722370uoS this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMVHBackgroundManager$changeColor$1(C1722370uoS c1722370uoS, Continuation<? super IMVHBackgroundManager$changeColor$1> continuation) {
        super(2, continuation);
        this.this$0 = c1722370uoS;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMVHBackgroundManager$changeColor$1(this.this$0, continuation);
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
            C1722370uoS c1722370uoS = this.this$0;
            c1722370uoS.getClass();
            boolean zLJLZ = ConversationExtKt.LJLZ(C1723450uqC.LIZ().LJII(c1722370uoS.LIZ.getConversationId()));
            C1722370uoS c1722370uoS2 = this.this$0;
            if (zLJLZ == c1722370uoS2.LIZLLL) {
                return Unit.INSTANCE;
            }
            c1722370uoS2.LIZIZ = C1722370uoS.LIZ(zLJLZ);
            C1722370uoS c1722370uoS3 = this.this$0;
            c1722370uoS3.LIZLLL = zLJLZ;
            Iterator it = ((ArrayList) c1722370uoS3.LIZJ).iterator();
            while (it.hasNext()) {
                C1722340uoP c1722340uoP = (C1722340uoP) it.next();
                if (c1722340uoP instanceof C1722340uoP) {
                    c1722340uoP.LIZ(c1722370uoS3.LIZIZ);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
