package com.ss.android.ugc.aweme.share.improve.ui;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog$showDialog$3$1$1", f = "BottomSheetDeleteDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BottomSheetDeleteDialog$showDialog$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ Ref.ObjectRef<AwemeDraft> $draftOpt;
    public final /* synthetic */ IAVDraftService $draftService;
    public final /* synthetic */ IAVPublishService $publishService;
    public final /* synthetic */ Ref.BooleanRef $showDeleteAndReedit;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetDeleteDialog$showDialog$3$1$1(IAVPublishService iAVPublishService, String str, Ref.ObjectRef<AwemeDraft> objectRef, IAVDraftService iAVDraftService, Ref.BooleanRef booleanRef, Continuation<? super BottomSheetDeleteDialog$showDialog$3$1$1> continuation) {
        super(2, continuation);
        this.$publishService = iAVPublishService;
        this.$aid = str;
        this.$draftOpt = objectRef;
        this.$draftService = iAVDraftService;
        this.$showDeleteAndReedit = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BottomSheetDeleteDialog$showDialog$3$1$1(this.$publishService, this.$aid, this.$draftOpt, this.$draftService, this.$showDeleteAndReedit, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String publishedDraftIdBy;
        IDraftQueryService queryService;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IAVPublishService iAVPublishService = this.$publishService;
            T tQueryDraft = 0;
            tQueryDraft = 0;
            if (iAVPublishService != null && (publishedDraftIdBy = iAVPublishService.getPublishedDraftIdBy(this.$aid)) != null) {
                Ref.ObjectRef<AwemeDraft> objectRef = this.$draftOpt;
                IAVDraftService iAVDraftService = this.$draftService;
                if (iAVDraftService != null && (queryService = iAVDraftService.getQueryService()) != null) {
                    tQueryDraft = queryService.queryDraft(publishedDraftIdBy, RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(333)));
                }
                objectRef.element = tQueryDraft;
                if (this.$publishService.getEditAction(this.$draftOpt.element, false, false) != null) {
                    this.$showDeleteAndReedit.element = true;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
