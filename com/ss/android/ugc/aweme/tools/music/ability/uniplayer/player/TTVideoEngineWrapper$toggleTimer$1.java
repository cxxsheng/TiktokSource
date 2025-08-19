package com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player;

import X.C14J1;
import X.C20285714Iy;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player.TTVideoEngineWrapper$toggleTimer$1", f = "TTVideoEngineWrapper.kt", i = {0}, l = {249}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes36.dex */
public final class TTVideoEngineWrapper$toggleTimer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C20285714Iy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TTVideoEngineWrapper$toggleTimer$1(C20285714Iy c20285714Iy, Continuation<? super TTVideoEngineWrapper$toggleTimer$1> continuation) {
        super(2, continuation);
        this.this$0 = c20285714Iy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TTVideoEngineWrapper$toggleTimer$1 tTVideoEngineWrapper$toggleTimer$1 = new TTVideoEngineWrapper$toggleTimer$1(this.this$0, continuation);
        tTVideoEngineWrapper$toggleTimer$1.L$0 = obj;
        return tTVideoEngineWrapper$toggleTimer$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        C14J1 c14j1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
        }
        while (CoroutineScopeKt.isActive(coroutineScope)) {
            C20285714Iy c20285714Iy = this.this$0;
            int currentPlaybackTime = c20285714Iy.LIZ().getCurrentPlaybackTime();
            if (currentPlaybackTime != c20285714Iy.LIZJ.get()) {
                AtomicReference<C14J1> atomicReference = c20285714Iy.LIZIZ;
                if (atomicReference != null && (c14j1 = atomicReference.get()) != null) {
                    c14j1.LIZLLL(currentPlaybackTime);
                }
                c20285714Iy.LIZJ.set(currentPlaybackTime);
            }
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
