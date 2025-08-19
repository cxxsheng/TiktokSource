package com.ss.android.ugc.aweme.draft;

import X.C0GGK;
import X.C2268221DjV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl$buildDraft$2$2$onIntentAction$1", f = "AIGCDraftServiceImpl.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCDraftServiceImpl$buildDraft$2$2$onIntentAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $baseLogStr;
    public final /* synthetic */ VideoPublishEditModel $model;
    public final /* synthetic */ Function0<Unit> $onDone;
    public final /* synthetic */ Function0<Unit> $onFailed;
    public final /* synthetic */ long $startTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCDraftServiceImpl$buildDraft$2$2$onIntentAction$1(VideoPublishEditModel videoPublishEditModel, String str, long j, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super AIGCDraftServiceImpl$buildDraft$2$2$onIntentAction$1> continuation) {
        super(2, continuation);
        this.$model = videoPublishEditModel;
        this.$baseLogStr = str;
        this.$startTime = j;
        this.$onDone = function0;
        this.$onFailed = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCDraftServiceImpl$buildDraft$2$2$onIntentAction$1(this.$model, this.$baseLogStr, this.$startTime, this.$onDone, this.$onFailed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo960saveDraft0E7RQCE;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objMo960saveDraft0E7RQCE = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            VideoPublishEditModel videoPublishEditModel = this.$model;
            VisibleSaveRequest visibleSaveRequestVisibleSave = SaveRequestKt.visibleSave(DraftSaveFrom.AIGC, AFLambdaS362S0000000_9.get$arr$(109));
            this.label = 1;
            objMo960saveDraft0E7RQCE = draftSaveService.mo960saveDraft0E7RQCE(videoPublishEditModel, visibleSaveRequestVisibleSave, this);
            if (objMo960saveDraft0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = this.$baseLogStr;
        long j = this.$startTime;
        VideoPublishEditModel videoPublishEditModel2 = this.$model;
        Function0<Unit> function0 = this.$onDone;
        if (Result.m1873isSuccessimpl(objMo960saveDraft0E7RQCE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" IN_PROGRESS; onDraftSaveSuccess");
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            AIGCDraftServiceImpl aIGCDraftServiceImpl = AIGCDraftServiceImpl.LIZ;
            AIGCDraftServiceImpl.LIZ().LJ(videoPublishEditModel2.aigcStickerModel, j, true, "photo_draft");
            if (function0 != null) {
                function0.invoke();
            }
        }
        String str2 = this.$baseLogStr;
        long j2 = this.$startTime;
        VideoPublishEditModel videoPublishEditModel3 = this.$model;
        Function0<Unit> function02 = this.$onFailed;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objMo960saveDraft0E7RQCE);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(" IN_PROGRESS; onDraftSaveFailed; errorMsg = ");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
            AIGCDraftServiceImpl aIGCDraftServiceImpl2 = AIGCDraftServiceImpl.LIZ;
            AIGCDraftServiceImpl.LIZ().LJ(videoPublishEditModel3.aigcStickerModel, j2, false, "photo_draft");
            if (function02 != null) {
                function02.invoke();
            }
        }
        return Unit.INSTANCE;
    }
}
