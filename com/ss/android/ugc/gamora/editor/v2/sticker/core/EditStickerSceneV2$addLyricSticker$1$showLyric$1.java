package com.ss.android.ugc.gamora.editor.v2.sticker.core;

import X.C1AOH;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2$addLyricSticker$1$showLyric$1", f = "EditStickerSceneV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class EditStickerSceneV2$addLyricSticker$1$showLyric$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public int label;
    public final /* synthetic */ EditStickerSceneV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditStickerSceneV2$addLyricSticker$1$showLyric$1(EditStickerSceneV2 editStickerSceneV2, Continuation<? super EditStickerSceneV2$addLyricSticker$1$showLyric$1> continuation) {
        super(2, continuation);
        this.this$0 = editStickerSceneV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditStickerSceneV2$addLyricSticker$1$showLyric$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String musicId;
        boolean z;
        String lrcUrl;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
            AVMusic curMusic = this.this$0.jy().LIZJ().getCurMusic();
            if (curMusic == null || (musicId = curMusic.getMusicId()) == null) {
                musicId = "";
            }
            AVMusic aVMusicLJ = c1aohLJLJLLL.LJ(musicId);
            if (aVMusicLJ != null && (lrcUrl = aVMusicLJ.getLrcUrl()) != null && lrcUrl.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            return Boxing.boxBoolean(!z);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
