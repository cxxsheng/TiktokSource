package com.ss.android.ugc.aweme.social.edit;

import X.C1G59;
import X.C530450KkS;
import X.C744140T0v;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.social.composer.slabs.StickerPublishModelWrapper;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerIntentParser$parseStickers$2$4", f = "EditComposerIntentParser.kt", i = {}, l = {298}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EditComposerIntentParser$parseStickers$2$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C744140T0v $compileParam;
    public final /* synthetic */ CancellableContinuation<Unit> $continuation;
    public final /* synthetic */ int $height;
    public final /* synthetic */ EditComposerSilentStickerParser $stickerParser;
    public final /* synthetic */ Intent $this_parseStickers;
    public final /* synthetic */ int $width;
    public int label;
    public final /* synthetic */ EditComposerIntentParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerIntentParser$parseStickers$2$4(EditComposerSilentStickerParser editComposerSilentStickerParser, EditComposerIntentParser editComposerIntentParser, int i, int i2, C744140T0v c744140T0v, Intent intent, CancellableContinuation<? super Unit> cancellableContinuation, Continuation<? super EditComposerIntentParser$parseStickers$2$4> continuation) {
        super(2, continuation);
        this.$stickerParser = editComposerSilentStickerParser;
        this.this$0 = editComposerIntentParser;
        this.$width = i;
        this.$height = i2;
        this.$compileParam = c744140T0v;
        this.$this_parseStickers = intent;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerIntentParser$parseStickers$2$4(this.$stickerParser, this.this$0, this.$width, this.$height, this.$compileParam, this.$this_parseStickers, this.$continuation, continuation);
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
            C1G59.LIZJ(C530450KkS.LIZIZ, "EditComposerCompat -> parseStickers: parse sticker");
            EditComposerSilentStickerParser editComposerSilentStickerParser = this.$stickerParser;
            Context context = this.this$0.LIZ;
            int i2 = this.$width;
            int i3 = this.$height;
            C744140T0v c744140T0v = this.$compileParam;
            this.label = 1;
            obj = editComposerSilentStickerParser.LIZ(context, i2, i3, c744140T0v, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$this_parseStickers.putExtra("extra_sticker_publish_model", new StickerPublishModelWrapper((List) obj));
        C1G59.LIZJ(C530450KkS.LIZIZ, "EditComposerCompat -> parseStickers: resume");
        CancellableContinuation<Unit> cancellableContinuation = this.$continuation;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        cancellableContinuation.resumeWith(unit);
        return unit;
    }
}
