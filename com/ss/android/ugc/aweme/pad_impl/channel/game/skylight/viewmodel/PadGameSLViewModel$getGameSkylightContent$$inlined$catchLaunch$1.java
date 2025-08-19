package com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.viewmodel;

import X.C0G9K;
import X.C109X;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.viewmodel.PadGameSLViewModel$getGameSkylightContent$$inlined$catchLaunch$1", f = "PadGameSLViewModel.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PadGameSLViewModel$getGameSkylightContent$$inlined$catchLaunch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C0G9K this$0;
    public final /* synthetic */ C0G9K this$0$inline_fun;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadGameSLViewModel$getGameSkylightContent$$inlined$catchLaunch$1(C0G9K c0g9k, Continuation continuation, C0G9K c0g9k2) {
        super(2, continuation);
        this.this$0$inline_fun = c0g9k;
        this.this$0 = c0g9k2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadGameSLViewModel$getGameSkylightContent$$inlined$catchLaunch$1(this.this$0$inline_fun, continuation, this.this$0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    this.this$0$inline_fun.d = true;
                    PadGameSLViewModel$getGameSkylightContent$1$1 padGameSLViewModel$getGameSkylightContent$1$1 = new PadGameSLViewModel$getGameSkylightContent$1$1(this.this$0, null);
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(padGameSLViewModel$getGameSkylightContent$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.sky.vie1.PadGameSLViewModel$getGameSkylightContent$$inlined$catchLaunch$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message != null) {
                    C109X.LIZIZ("PadGameSkyLightViewModel", message);
                }
            }
            this.this$0$inline_fun.d = false;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0$inline_fun.d = false;
            throw th;
        }
    }
}
