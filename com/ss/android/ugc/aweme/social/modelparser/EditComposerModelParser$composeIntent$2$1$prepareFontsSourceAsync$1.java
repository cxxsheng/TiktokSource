package com.ss.android.ugc.aweme.social.modelparser;

import X.C1G59;
import X.C530450KkS;
import Y.AActionS575S0100000_9;
import Y.AConsumerS97S0100000_9;
import com.ss.android.ugc.aweme.social.util.SourceUtils;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$composeIntent$2$1$prepareFontsSourceAsync$1", f = "EditComposerModelParser.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditComposerModelParser$composeIntent$2$1$prepareFontsSourceAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $fontsRelated;
    public int label;
    public final /* synthetic */ EditComposerModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditComposerModelParser$composeIntent$2$1$prepareFontsSourceAsync$1(EditComposerModelParser editComposerModelParser, List<String> list, Continuation<? super EditComposerModelParser$composeIntent$2$1$prepareFontsSourceAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = editComposerModelParser;
        this.$fontsRelated = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerModelParser$composeIntent$2$1$prepareFontsSourceAsync$1(this.this$0, this.$fontsRelated, continuation);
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
            List<String> list = this.$fontsRelated;
            this.label = 1;
            editComposerModelParser.getClass();
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            C1G59.LIZJ(c530450KkS, "VideoComposerAdapter -> prepareFontsSource: start");
            if (list.isEmpty()) {
                C1G59.LIZJ(c530450KkS, "VideoComposerAdapter -> prepareFontsSource: resume without fontsList");
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                safeContinuation.resumeWith(unit);
            } else {
                SourceUtils.LIZIZ(editComposerModelParser.LIZ, list).subscribe(new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(394), 62), new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(395), 62), new AActionS575S0100000_9(safeContinuation, 4));
            }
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
