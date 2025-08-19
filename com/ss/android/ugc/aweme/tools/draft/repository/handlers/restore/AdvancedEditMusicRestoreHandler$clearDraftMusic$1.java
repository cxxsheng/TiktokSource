package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0GGK;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.music.model.Music;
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
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.AdvancedEditMusicRestoreHandler$clearDraftMusic$1", f = "AdvancedEditMusicRestoreHandler.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AdvancedEditMusicRestoreHandler$clearDraftMusic$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ String $draftPrimaryKey;
    public final /* synthetic */ Music $music;
    public int label;
    public final /* synthetic */ AdvancedEditMusicRestoreHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedEditMusicRestoreHandler$clearDraftMusic$1(String str, AdvancedEditMusicRestoreHandler advancedEditMusicRestoreHandler, Music music, AwemeDraft awemeDraft, Continuation<? super AdvancedEditMusicRestoreHandler$clearDraftMusic$1> continuation) {
        super(2, continuation);
        this.$draftPrimaryKey = str;
        this.this$0 = advancedEditMusicRestoreHandler;
        this.$music = music;
        this.$draft = awemeDraft;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdvancedEditMusicRestoreHandler$clearDraftMusic$1(this.$draftPrimaryKey, this.this$0, this.$music, this.$draft, continuation);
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
            String str = this.$draftPrimaryKey;
            Intrinsics.checkNotNull(str);
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.MUSIC, new ALambdaS232S0300000_9(this.this$0, this.$music, this.$draft, 59));
            this.label = 1;
            if (draftSaveService.mo962updateDraft0E7RQCE(str, saveRequestSave, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
