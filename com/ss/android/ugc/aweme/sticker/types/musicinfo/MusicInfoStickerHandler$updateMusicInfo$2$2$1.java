package com.ss.android.ugc.aweme.sticker.types.musicinfo;

import X.C1DW8;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler$updateMusicInfo$2$2$1", f = "MusicInfoStickerHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MusicInfoStickerHandler$updateMusicInfo$2$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1DW8>, Object> {
    public final /* synthetic */ C1DW8 $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicInfoStickerHandler$updateMusicInfo$2$2$1(C1DW8 c1dw8, Continuation<? super MusicInfoStickerHandler$updateMusicInfo$2$2$1> continuation) {
        super(2, continuation);
        this.$it = c1dw8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicInfoStickerHandler$updateMusicInfo$2$2$1(this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1DW8> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.$it;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
