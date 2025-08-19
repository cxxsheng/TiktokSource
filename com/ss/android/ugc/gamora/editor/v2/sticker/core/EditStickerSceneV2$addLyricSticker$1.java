package com.ss.android.ugc.gamora.editor.v2.sticker.core;

import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2$addLyricSticker$1", f = "EditStickerSceneV2.kt", i = {}, l = {873}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class EditStickerSceneV2$addLyricSticker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effect;
    public final /* synthetic */ String $extra;
    public final /* synthetic */ StickerMobParams $mobParams;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EditStickerSceneV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditStickerSceneV2$addLyricSticker$1(EditStickerSceneV2 editStickerSceneV2, Effect effect, String str, StickerMobParams stickerMobParams, Continuation<? super EditStickerSceneV2$addLyricSticker$1> continuation) {
        super(2, continuation);
        this.this$0 = editStickerSceneV2;
        this.$effect = effect;
        this.$extra = str;
        this.$mobParams = stickerMobParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EditStickerSceneV2$addLyricSticker$1 editStickerSceneV2$addLyricSticker$1 = new EditStickerSceneV2$addLyricSticker$1(this.this$0, this.$effect, this.$extra, this.$mobParams, continuation);
        editStickerSceneV2$addLyricSticker$1.L$0 = obj;
        return editStickerSceneV2$addLyricSticker$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2$addLyricSticker$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
