package com.ss.android.ugc.aweme.tools.draft.service2;

import com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$3", f = "DraftSaveService.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3}, l = {133, 193, 157, 204}, m = "invokeSuspend", n = {"$this$withContext", "saveFrom", "workflow$iv", "$this$invokeSuspend_u24lambda_u242_u24lambda_u240", "start", "$this$withContext", "saveFrom", "$this$onError$iv", "$this$withContext", "saveFrom", "it", "workflow$iv", "$this$invokeSuspend_u24lambda_u245_u24lambda_u243", "start", "$this$withContext", "saveFrom", "$this$onError$iv"}, s = {"L$0", "L$1", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class DraftSaveService$saveDraft$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends AwemeDraft>>, Object> {
    public final /* synthetic */ Object $data;
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ SaveRequest $request;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftSaveService$saveDraft$3(SaveRequest saveRequest, Object obj, AwemeDraft awemeDraft, Continuation<? super DraftSaveService$saveDraft$3> continuation) {
        super(2, continuation);
        this.$request = saveRequest;
        this.$data = obj;
        this.$draft = awemeDraft;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DraftSaveService$saveDraft$3 draftSaveService$saveDraft$3 = new DraftSaveService$saveDraft$3(this.$request, this.$data, this.$draft, continuation);
        draftSaveService$saveDraft$3.L$0 = obj;
        return draftSaveService$saveDraft$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends AwemeDraft>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$3$3", f = "DraftSaveService.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$3$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AwemeDraft $draft;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AwemeDraft awemeDraft, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$draft = awemeDraft;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$draft, continuation);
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
                AwemeDraft awemeDraft = this.$draft;
                this.label = 1;
                if (DraftCoverExtKt.LIZ(awemeDraft, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0122 A[Catch: all -> 0x021d, TryCatch #0 {all -> 0x021d, blocks: (B:50:0x0195, B:51:0x0198, B:53:0x01c0, B:32:0x00f7, B:33:0x00fa, B:35:0x0122, B:22:0x0089, B:25:0x0099, B:27:0x00de, B:38:0x013c, B:40:0x0140, B:43:0x0156, B:45:0x017b, B:58:0x0217, B:59:0x021c), top: B:66:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c0 A[Catch: all -> 0x021d, TryCatch #0 {all -> 0x021d, blocks: (B:50:0x0195, B:51:0x0198, B:53:0x01c0, B:32:0x00f7, B:33:0x00fa, B:35:0x0122, B:22:0x0089, B:25:0x0099, B:27:0x00de, B:38:0x013c, B:40:0x0140, B:43:0x0156, B:45:0x017b, B:58:0x0217, B:59:0x021c), top: B:66:0x000c }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
