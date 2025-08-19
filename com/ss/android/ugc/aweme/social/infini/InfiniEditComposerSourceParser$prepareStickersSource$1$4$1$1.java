package com.ss.android.ugc.aweme.social.infini;

import X.C0GU1;
import com.ss.android.ugc.aweme.services.composer.edit.LyricStickerConfigCompat;
import com.ss.android.ugc.aweme.social.util.SourceUtils;
import com.ss.ugc.aweme.sticker.LyricStickerConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser$prepareStickersSource$1$4$1$1", f = "InfiniEditComposerSourceParser.kt", i = {}, l = {379}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniEditComposerSourceParser$prepareStickersSource$1$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LyricStickerConfigCompat $compat;
    public final /* synthetic */ C0GU1 $effectPlatform;
    public final /* synthetic */ LyricStickerConfig $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditComposerSourceParser$prepareStickersSource$1$4$1$1(C0GU1 c0gu1, LyricStickerConfigCompat lyricStickerConfigCompat, LyricStickerConfig lyricStickerConfig, Continuation<? super InfiniEditComposerSourceParser$prepareStickersSource$1$4$1$1> continuation) {
        super(2, continuation);
        this.$effectPlatform = c0gu1;
        this.$compat = lyricStickerConfigCompat;
        this.$it = lyricStickerConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniEditComposerSourceParser$prepareStickersSource$1$4$1$1(this.$effectPlatform, this.$compat, this.$it, continuation);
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
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C0GU1 c0gu1 = this.$effectPlatform;
            LyricStickerConfigCompat lyricStickerConfigCompat = this.$compat;
            String musicId = this.$it.getMusicId();
            this.label = 1;
            if (SourceUtils.LIZLLL(c0gu1, lyricStickerConfigCompat, musicId, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
