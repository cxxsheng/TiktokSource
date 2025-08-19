package com.ss.android.ugc.aweme.social.modelparser;

import X.C0GU1;
import X.C1G59;
import X.C530450KkS;
import X.C542000L7j;
import Y.AActionS575S0100000_9;
import Y.AConsumerS97S0100000_9;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.social.util.SourceUtils;
import com.ss.ugc.aweme.mv.PhotoMv;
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
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$composeIntent$2$1$prepareMvSourceAsync$1", f = "EditComposerModelParser.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditComposerModelParser$composeIntent$2$1$prepareMvSourceAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ EditComposerModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditComposerModelParser$composeIntent$2$1$prepareMvSourceAsync$1(EditComposerModelParser editComposerModelParser, Continuation<? super EditComposerModelParser$composeIntent$2$1$prepareMvSourceAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = editComposerModelParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerModelParser$composeIntent$2$1$prepareMvSourceAsync$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PhotoMv photoMvLIZ;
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
            this.label = 1;
            editComposerModelParser.getClass();
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            C1G59.LIZJ(c530450KkS, "VideoComposerAdapter -> prepareMvSource: start");
            C542000L7j c542000L7j = editComposerModelParser.LIZIZ.LJIIZILJ;
            if (c542000L7j != null && (photoMvLIZ = c542000L7j.LIZ()) != null && !TextUtils.isEmpty(photoMvLIZ.getMvResId())) {
                C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(editComposerModelParser.LIZ, true, null);
                String mvResId = photoMvLIZ.getMvResId();
                Intrinsics.checkNotNull(mvResId);
                SourceUtils.LJ(c0gu1LIZIZ, mvResId).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(editComposerModelParser, 617), 62), new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(396), 62), new AActionS575S0100000_9(safeContinuation, 5));
            } else {
                C1G59.LIZJ(c530450KkS, "VideoComposerAdapter -> prepareMvSource: resume without mv");
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                safeContinuation.resumeWith(unit);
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
