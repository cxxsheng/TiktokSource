package com.ss.android.ugc.aweme.shortvideo.publish;

import X.C0GGK;
import X.C0GYL;
import X.C2268221DjV;
import X.InterfaceC427000Ghz;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.photo.publish.Publish;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt$showDraftAfterCancel$1", f = "PublishExt.kt", i = {0}, l = {294}, m = "invokeSuspend", n = {"draft"}, s = {"L$2"})
/* loaded from: classes2.dex */
public final class PublishExtKt$showDraftAfterCancel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $draftKey;
    public final /* synthetic */ InterfaceC427000Ghz $draftService;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishExtKt$showDraftAfterCancel$1(String str, InterfaceC427000Ghz interfaceC427000Ghz, Continuation<? super PublishExtKt$showDraftAfterCancel$1> continuation) {
        super(2, continuation);
        this.$draftKey = str;
        this.$draftService = interfaceC427000Ghz;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublishExtKt$showDraftAfterCancel$1(this.$draftKey, this.$draftService, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC427000Ghz interfaceC427000Ghz;
        AwemeDraft awemeDraftQueryDraft;
        Object objMo961updateDraft0E7RQCE;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                awemeDraftQueryDraft = (AwemeDraft) this.L$2;
                interfaceC427000Ghz = (InterfaceC427000Ghz) this.L$1;
                ResultKt.throwOnFailure(obj);
                objMo961updateDraft0E7RQCE = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLIIIJL();
            C0GGK c0ggk = C0GGK.LIZ;
            String str = this.$draftKey;
            interfaceC427000Ghz = this.$draftService;
            awemeDraftQueryDraft = C0GGK.LIZJ.queryDraft(str, RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(362)));
            if (awemeDraftQueryDraft != null) {
                int iLJLJLLL = awemeDraftQueryDraft.LJLJLLL();
                boolean z = !Publish.LIZ.contains(Boxing.boxInt(iLJLJLLL));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[showDraftAfterCancel]: prevPublishStage: ");
                sb.append(iLJLJLLL);
                sb.append(" isVisibleDraft: ");
                sb.append(z);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                if (!z) {
                    DraftSaveService draftSaveService = C0GGK.LIZIZ;
                    VisibleSaveRequest visibleSaveRequestVisibleSave = SaveRequestKt.visibleSave(DraftSaveFrom.PUBLISH_CANCEL, AFLambdaS362S0000000_9.get$arr$(361));
                    this.L$0 = c0ggk;
                    this.L$1 = interfaceC427000Ghz;
                    this.L$2 = awemeDraftQueryDraft;
                    this.label = 1;
                    objMo961updateDraft0E7RQCE = draftSaveService.mo961updateDraft0E7RQCE(awemeDraftQueryDraft, visibleSaveRequestVisibleSave, this);
                    if (objMo961updateDraft0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                C0GYL c0gyl = DraftSaveFrom.Companion;
                PublishExtKt.LJFF(awemeDraftQueryDraft, interfaceC427000Ghz);
            }
            return Unit.INSTANCE;
        }
        if (Result.m1873isSuccessimpl(objMo961updateDraft0E7RQCE)) {
            C0GYL c0gyl2 = DraftSaveFrom.Companion;
            PublishExtKt.LJFF(awemeDraftQueryDraft, interfaceC427000Ghz);
        }
        return Unit.INSTANCE;
    }
}
