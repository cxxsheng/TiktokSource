package com.ss.android.ugc.aweme.social.modelparser;

import X.C0G9A;
import X.C0GU1;
import com.ss.android.ugc.aweme.social.util.SourceUtils;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$prepareStickersSource$2$1$1$1", f = "EditComposerModelParser.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditComposerModelParser$prepareStickersSource$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GU1 $effectPlatform;
    public final /* synthetic */ C0G9A $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditComposerModelParser$prepareStickersSource$2$1$1$1(C0GU1 c0gu1, C0G9A c0g9a, Continuation<? super EditComposerModelParser$prepareStickersSource$2$1$1$1> continuation) {
        super(2, continuation);
        this.$effectPlatform = c0gu1;
        this.$it = c0g9a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerModelParser$prepareStickersSource$2$1$1$1(this.$effectPlatform, this.$it, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            final C0GU1 c0gu1 = this.$effectPlatform;
            final C0G9A c0g9a = this.$it;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            c0gu1.LJIIJJI(c0g9a.LJI.getEffectIdentifer(), null, new IFetchEffectListener() { // from class: X.0G98
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    if (effect2 == null) {
                        Continuation<Unit> continuation = safeContinuation;
                        Unit unit = Unit.INSTANCE;
                        Result.m1866constructorimpl(unit);
                        continuation.resumeWith(unit);
                        return;
                    }
                    C0GU1 c0gu12 = c0gu1;
                    SourceUtils.LIZ(c0gu12, effect2, new ALambdaS232S0300000_9((Continuation) safeContinuation, (Continuation<? super Unit>) c0g9a, (C0G9A) c0gu12, (C0GU1) 53));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Continuation<Unit> continuation = safeContinuation;
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    continuation.resumeWith(unit);
                }
            });
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                orThrow = Unit.INSTANCE;
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
