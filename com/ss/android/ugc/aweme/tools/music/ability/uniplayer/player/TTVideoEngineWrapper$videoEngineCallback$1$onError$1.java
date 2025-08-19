package com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player;

import X.C14J1;
import X.C20285214It;
import X.C20285714Iy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.Error;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player.TTVideoEngineWrapper$videoEngineCallback$1$onError$1", f = "TTVideoEngineWrapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class TTVideoEngineWrapper$videoEngineCallback$1$onError$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ Error $error;
    public int label;
    public final /* synthetic */ C20285714Iy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TTVideoEngineWrapper$videoEngineCallback$1$onError$1(Error error, C20285714Iy c20285714Iy, Continuation<? super TTVideoEngineWrapper$videoEngineCallback$1$onError$1> continuation) {
        super(1, continuation);
        this.$error = error;
        this.this$0 = c20285714Iy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TTVideoEngineWrapper$videoEngineCallback$1$onError$1(this.$error, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C14J1 c14j1;
        Integer numBoxInt;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                C20285214It.LIZJ("onError code: " + this.$error);
                AtomicReference<C14J1> atomicReference = this.this$0.LIZIZ;
                if (atomicReference != null && (c14j1 = atomicReference.get()) != null) {
                    Error error = this.$error;
                    String str = null;
                    if (error != null) {
                        numBoxInt = Boxing.boxInt(error.code);
                    } else {
                        numBoxInt = null;
                    }
                    Error error2 = this.$error;
                    if (error2 != null) {
                        str = error2.description;
                    }
                    c14j1.onError(numBoxInt, str);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.abi.uniplayer.pl.TTVideoEngineWrapper$videoEngineCallback$1$onError$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                C20285214It.LIZIZ("onError error: " + e);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
