package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide;

import X.C1217490hg8;
import X.InterfaceC530380KkL;
import java.util.Iterator;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.FeedTabGuideManager$onFeedGuideButtonShowMessage$1", f = "FeedTabGuideManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FeedTabGuideManager$onFeedGuideButtonShowMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1217490hg8 $message;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedTabGuideManager$onFeedGuideButtonShowMessage$1(C1217490hg8 c1217490hg8, Continuation<? super FeedTabGuideManager$onFeedGuideButtonShowMessage$1> continuation) {
        super(2, continuation);
        this.$message = c1217490hg8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedTabGuideManager$onFeedGuideButtonShowMessage$1(this.$message, continuation);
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
            List<InterfaceC530380KkL> list = FeedTabGuideManager.LIZJ;
            C1217490hg8 c1217490hg8 = this.$message;
            Iterator<InterfaceC530380KkL> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().LIZ(c1217490hg8)) {
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
