package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0GGK;
import X.C0MDO;
import X.C0TTS;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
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
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1", f = "ImagesPublishFragment.kt", i = {0}, l = {2463}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0TTS $prePublishRecord;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ImagesPublishFragment this$0;
    public final /* synthetic */ ImagesPublishFragment.ShortVideoPublishEntrance this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1(ImagesPublishFragment imagesPublishFragment, C0TTS c0tts, ImagesPublishFragment.ShortVideoPublishEntrance shortVideoPublishEntrance, Continuation<? super ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1> continuation) {
        super(2, continuation);
        this.this$0 = imagesPublishFragment;
        this.$prePublishRecord = c0tts;
        this.this$1 = shortVideoPublishEntrance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1 imagesPublishFragment$ShortVideoPublishEntrance$realPublish$1 = new ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1(this.this$0, this.$prePublishRecord, this.this$1, continuation);
        imagesPublishFragment$ShortVideoPublishEntrance$realPublish$1.L$0 = obj;
        return imagesPublishFragment$ShortVideoPublishEntrance$realPublish$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1$2", f = "ImagesPublishFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ ImagesPublishFragment.ShortVideoPublishEntrance this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ImagesPublishFragment.ShortVideoPublishEntrance shortVideoPublishEntrance, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = shortVideoPublishEntrance;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.gotoPublish();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            VideoPublishEditModel videoPublishEditModelBV = this.this$0.BV();
            VisibleSaveRequest visibleSaveRequestVisibleSave = SaveRequestKt.visibleSave(DraftSaveFrom.IMAGE_PUBLISH, new ALambdaS482S0200000_9(this.$prePublishRecord, this.this$1, 106));
            this.L$0 = coroutineScope;
            this.label = 1;
            if (draftSaveService.mo960saveDraft0E7RQCE(videoPublishEditModelBV, visibleSaveRequestVisibleSave, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, C0MDO.LIZ, null, new AnonymousClass2(this.this$1, null), 2, null);
        return Unit.INSTANCE;
    }
}
