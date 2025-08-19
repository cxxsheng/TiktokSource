package com.ss.android.ugc.aweme.wavepublish;

import X.C0GGK;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS5S1010000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.CompileTask$updateDraft$1", f = "CompileTask.kt", i = {}, l = {728}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CompileTask$updateDraft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $publishPhaseIsAfterSynthesis;
    public final /* synthetic */ String $queryKey;
    public final /* synthetic */ String $synthesisProductHash;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompileTask$updateDraft$1(String str, boolean z, String str2, Continuation<? super CompileTask$updateDraft$1> continuation) {
        super(2, continuation);
        this.$queryKey = str;
        this.$publishPhaseIsAfterSynthesis = z;
        this.$synthesisProductHash = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CompileTask$updateDraft$1(this.$queryKey, this.$publishPhaseIsAfterSynthesis, this.$synthesisProductHash, continuation);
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
                ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            String str = this.$queryKey;
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.UPDATE_SYS, new ALambdaS5S1010000_9(this.$publishPhaseIsAfterSynthesis, this.$synthesisProductHash, 2));
            this.label = 1;
            if (draftSaveService.mo962updateDraft0E7RQCE(str, saveRequestSave, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
