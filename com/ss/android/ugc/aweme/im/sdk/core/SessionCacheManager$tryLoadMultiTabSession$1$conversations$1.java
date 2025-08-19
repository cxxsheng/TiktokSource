package com.ss.android.ugc.aweme.im.sdk.core;

import X.C1861730yRE;
import X.C20433614qh;
import com.bytedance.im.core.model.Conversation;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager$tryLoadMultiTabSession$1$conversations$1", f = "SessionCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SessionCacheManager$tryLoadMultiTabSession$1$conversations$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Conversation>>, Object> {
    public int label;

    public SessionCacheManager$tryLoadMultiTabSession$1$conversations$1(Continuation<? super SessionCacheManager$tryLoadMultiTabSession$1$conversations$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionCacheManager$tryLoadMultiTabSession$1$conversations$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Conversation>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1861730yRE.LIZ().getClass();
            return C20433614qh.LJIILIIL().LJJIIZ(20, Long.MAX_VALUE);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
