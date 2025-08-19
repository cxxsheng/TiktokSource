package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.AbstractC525390KcI;
import X.C529720KjH;
import X.InterfaceC525370KcG;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$executeHandleEffect$2$1", f = "MemorySyncHelper.kt", i = {}, l = {467, 468}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemorySyncHelper$executeHandleEffect$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C529720KjH $syncEvent;
    public int label;
    public final /* synthetic */ MemorySyncHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemorySyncHelper$executeHandleEffect$2$1(MemorySyncHelper memorySyncHelper, C529720KjH c529720KjH, Continuation<? super MemorySyncHelper$executeHandleEffect$2$1> continuation) {
        super(2, continuation);
        this.this$0 = memorySyncHelper;
        this.$syncEvent = c529720KjH;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemorySyncHelper$executeHandleEffect$2$1(this.this$0, this.$syncEvent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        InterfaceC525370KcG interfaceC525370KcG = this.this$0.LIZ;
        C529720KjH c529720KjH = this.$syncEvent;
        long j = c529720KjH.LJIIIIZZ;
        String str = c529720KjH.LJIIJ;
        Intrinsics.checkNotNullExpressionValue(str, "<get-convId>(...)");
        AbstractC525390KcI abstractC525390KcI = new AbstractC525390KcI(j, str) { // from class: X.0KcK
            {
                Intrinsics.checkNotNullParameter(str, "convId");
            }
        };
        this.label = 2;
        if (interfaceC525370KcG.LIZIZ(abstractC525390KcI, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
