package com.ss.android.ugc.aweme.poi.content.manager;

import X.C0GGK;
import X.C0MDO;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.services.external.draft.model.InvisibleSaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.content.manager.PoiCommentDraftManager$saveDraft$1", f = "PoiCommentDraftManager.kt", i = {0}, l = {BalanceExecutionNormalHighType0.ID}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class PoiCommentDraftManager$saveDraft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Boolean, Unit> $saveDone;
    public final /* synthetic */ VideoPublishEditModel $videoPublishEditModel;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PoiCommentDraftManager$saveDraft$1(VideoPublishEditModel videoPublishEditModel, Function1<? super Boolean, Unit> function1, Continuation<? super PoiCommentDraftManager$saveDraft$1> continuation) {
        super(2, continuation);
        this.$videoPublishEditModel = videoPublishEditModel;
        this.$saveDone = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PoiCommentDraftManager$saveDraft$1 poiCommentDraftManager$saveDraft$1 = new PoiCommentDraftManager$saveDraft$1(this.$videoPublishEditModel, this.$saveDone, continuation);
        poiCommentDraftManager$saveDraft$1.L$0 = obj;
        return poiCommentDraftManager$saveDraft$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.poi.content.manager.PoiCommentDraftManager$saveDraft$1$1", f = "PoiCommentDraftManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.poi.content.manager.PoiCommentDraftManager$saveDraft$1$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AwemeDraft $result;
        public final /* synthetic */ Function1<Boolean, Unit> $saveDone;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super Boolean, Unit> function1, AwemeDraft awemeDraft, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$saveDone = function1;
            this.$result = awemeDraft;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$saveDone, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Boolean, Unit> function1 = this.$saveDone;
                if (this.$result != null) {
                    z = true;
                } else {
                    z = false;
                }
                function1.invoke(Boxing.boxBoolean(z));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object objMo960saveDraft0E7RQCE;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                objMo960saveDraft0E7RQCE = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            VideoPublishEditModel videoPublishEditModel = this.$videoPublishEditModel;
            InvisibleSaveRequest invisibleSaveRequestInvisibleSave = SaveRequestKt.invisibleSave(DraftSaveFrom.POI_COMMENT, AFLambdaS362S0000000_9.get$arr$(182));
            this.L$0 = coroutineScope;
            this.label = 1;
            objMo960saveDraft0E7RQCE = draftSaveService.mo960saveDraft0E7RQCE(videoPublishEditModel, invisibleSaveRequestInvisibleSave, this);
            if (objMo960saveDraft0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (Result.m1872isFailureimpl(objMo960saveDraft0E7RQCE)) {
            objMo960saveDraft0E7RQCE = null;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, C0MDO.LIZ, null, new AnonymousClass1(this.$saveDone, (AwemeDraft) objMo960saveDraft0E7RQCE, null), 2, null);
        return Unit.INSTANCE;
    }
}
