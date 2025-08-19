package com.ss.android.ugc.aweme.social.modelparser;

import X.C0GU1;
import com.ss.android.ugc.aweme.social.music.MusicVideoEditGenerator;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.List;
import java.util.Map;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$prepareStickersSource$2$1$2$2", f = "EditComposerModelParser.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditComposerModelParser$prepareStickersSource$2$1$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GU1 $effectPlatform;
    public final /* synthetic */ Map<String, Effect> $lyricFontMap;
    public int label;
    public final /* synthetic */ EditComposerModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditComposerModelParser$prepareStickersSource$2$1$2$2(EditComposerModelParser editComposerModelParser, C0GU1 c0gu1, Map<String, Effect> map, Continuation<? super EditComposerModelParser$prepareStickersSource$2$1$2$2> continuation) {
        super(2, continuation);
        this.this$0 = editComposerModelParser;
        this.$effectPlatform = c0gu1;
        this.$lyricFontMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerModelParser$prepareStickersSource$2$1$2$2(this.this$0, this.$effectPlatform, this.$lyricFontMap, continuation);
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
            EditComposerModelParser editComposerModelParser = this.this$0;
            C0GU1 c0gu1 = this.$effectPlatform;
            final Map<String, Effect> map = this.$lyricFontMap;
            this.label = 1;
            editComposerModelParser.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            c0gu1.LJIILL("lyricstylefont", true, new IFetchEffectChannelListener() { // from class: X.0G2Y
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                public final void onFail(ExceptionResult exceptionResult) {
                    Continuation<Unit> continuation = safeContinuation;
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    continuation.resumeWith(unit);
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                    List<Effect> allCategoryEffects;
                    EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                    if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null && (!allCategoryEffects.isEmpty())) {
                        Map<String, Effect> map2 = map;
                        for (Effect effect : allCategoryEffects) {
                            String str = MusicVideoEditGenerator.LJIIIZ;
                            map2.put(C0G2Z.LIZ(effect.getExtra()), effect);
                        }
                    }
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
