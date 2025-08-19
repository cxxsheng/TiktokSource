package com.ss.android.ugc.gamora.editor;

import X.C0SH6;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.EditMusicController$checkHasLyricAndAddSticker$1", f = "EditMusicController.kt", i = {}, l = {628}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class EditMusicController$checkHasLyricAndAddSticker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $musicId;
    public int label;
    public final /* synthetic */ EditMusicController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditMusicController$checkHasLyricAndAddSticker$1(EditMusicController editMusicController, String str, Continuation<? super EditMusicController$checkHasLyricAndAddSticker$1> continuation) {
        super(2, continuation);
        this.this$0 = editMusicController;
        this.$musicId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditMusicController$checkHasLyricAndAddSticker$1(this.this$0, this.$musicId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String lrcUrl;
        String effectId;
        Effect effectFI0;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Effect effectFI02 = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            EditMusicController$checkHasLyricAndAddSticker$1$result$1 editMusicController$checkHasLyricAndAddSticker$1$result$1 = new EditMusicController$checkHasLyricAndAddSticker$1$result$1(this.$musicId, null);
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, editMusicController$checkHasLyricAndAddSticker$1$result$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AVMusic aVMusic = (AVMusic) objWithContext;
        if (aVMusic != null && aVMusic.getDmvAutoShow() && (lrcUrl = aVMusic.getLrcUrl()) != null && lrcUrl.length() != 0) {
            C0SH6 c0sh6LJ = this.this$0.LJ();
            if (c0sh6LJ == null || (effectFI0 = c0sh6LJ.FI0()) == null || (effectId = effectFI0.getEffectId()) == null) {
                effectId = "";
            }
            StickerMobParams stickerMobParams = new StickerMobParams("music", "lyric", -1, "", "", "", effectId, "", false, false, "", -1, 0, "", "", false, false, false, false, false, null, null);
            C0SH6 c0sh6LJ2 = this.this$0.LJ();
            if (c0sh6LJ2 != null) {
                C0SH6 c0sh6LJ3 = this.this$0.LJ();
                if (c0sh6LJ3 != null) {
                    effectFI02 = c0sh6LJ3.FI0();
                }
                c0sh6LJ2.d71(aVMusic, effectFI02, null, true, stickerMobParams, null);
            }
        }
        return Unit.INSTANCE;
    }
}
