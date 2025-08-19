package com.ss.android.ugc.aweme.sticker.types.musicinfo;

import X.C2268221DjV;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler$updateMusicInfo$2$musicWithLyric$1", f = "MusicInfoStickerHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MusicInfoStickerHandler$updateMusicInfo$2$musicWithLyric$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AVMusic>, Object> {
    public final /* synthetic */ AVMusic $music;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicInfoStickerHandler$updateMusicInfo$2$musicWithLyric$1(AVMusic aVMusic, Continuation<? super MusicInfoStickerHandler$updateMusicInfo$2$musicWithLyric$1> continuation) {
        super(2, continuation);
        this.$music = aVMusic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicInfoStickerHandler$updateMusicInfo$2$musicWithLyric$1(this.$music, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AVMusic> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return C2268221DjV.LIZ().LJLJLLL().LJ(this.$music.getMusicId());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
