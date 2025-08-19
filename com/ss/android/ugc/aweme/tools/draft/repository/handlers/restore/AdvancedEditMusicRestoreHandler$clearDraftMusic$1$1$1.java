package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0SRG;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.AdvancedEditMusicRestoreHandler$clearDraftMusic$1$1$1", f = "AdvancedEditMusicRestoreHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AdvancedEditMusicRestoreHandler$clearDraftMusic$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ Music $music;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AdvancedEditMusicRestoreHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedEditMusicRestoreHandler$clearDraftMusic$1$1$1(AdvancedEditMusicRestoreHandler advancedEditMusicRestoreHandler, Music music, AwemeDraft awemeDraft, Continuation<? super AdvancedEditMusicRestoreHandler$clearDraftMusic$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = advancedEditMusicRestoreHandler;
        this.$music = music;
        this.$draft = awemeDraft;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AdvancedEditMusicRestoreHandler$clearDraftMusic$1$1$1 advancedEditMusicRestoreHandler$clearDraftMusic$1$1$1 = new AdvancedEditMusicRestoreHandler$clearDraftMusic$1$1$1(this.this$0, this.$music, this.$draft, continuation);
        advancedEditMusicRestoreHandler$clearDraftMusic$1$1$1.L$0 = obj;
        return advancedEditMusicRestoreHandler$clearDraftMusic$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            awemeDraft.LLLLL(null);
            awemeDraft.LLLLJI(null);
            if (!TextUtils.isEmpty(awemeDraft.LJLILLLLZI())) {
                NLEEditor nLEEditorLIZ = C0SRG.LIZ();
                nLEEditorLIZ.LJIILIIL(awemeDraft.LJLILLLLZI());
                AdvancedEditMusicRestoreHandler advancedEditMusicRestoreHandler = this.this$0;
                NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                Music music = this.$music;
                advancedEditMusicRestoreHandler.getClass();
                Pair pairLJFF = AdvancedEditMusicRestoreHandler.LJFF(nLEModelLJIIIZ, music);
                NLETrackSlot nLETrackSlot = (NLETrackSlot) pairLJFF.getFirst();
                NLETrack nLETrack = (NLETrack) pairLJFF.getSecond();
                if (nLETrackSlot != null && nLETrack != null) {
                    nLETrack.LJL(nLETrackSlot);
                    if (nLETrack.LJJLIIIJLLLLLLLZ().size() == 0) {
                        nLEEditorLIZ.LJIIIZ().LJJLIIIJLLLLLLLZ(nLETrack);
                    }
                    nLEEditorLIZ.LIZJ();
                    Boxing.boxBoolean(nLEEditorLIZ.LJFF());
                }
                String strLJIIZILJ = nLEEditorLIZ.LJIIZILJ();
                if (strLJIIZILJ != null) {
                    AwemeDraft awemeDraft2 = this.$draft;
                    awemeDraft.LLLLLL(strLJIIZILJ);
                    awemeDraft2.LLLLLL(strLJIIZILJ);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
