package com.ss.android.ugc.aweme.social.modelparser;

import X.C744140T0v;
import android.content.Intent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$parseStickers$2$2$1", f = "EditComposerModelParser.kt", i = {}, l = {649}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EditComposerModelParser$parseStickers$2$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C744140T0v $compileParam;
    public final /* synthetic */ Continuation<Unit> $continuation;
    public final /* synthetic */ int $height;
    public final /* synthetic */ Intent $intent;
    public final /* synthetic */ ModelSilentStickerParser $stickerParser;
    public final /* synthetic */ int $width;
    public int label;
    public final /* synthetic */ EditComposerModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerModelParser$parseStickers$2$2$1(ModelSilentStickerParser modelSilentStickerParser, EditComposerModelParser editComposerModelParser, int i, int i2, C744140T0v c744140T0v, Intent intent, Continuation<? super Unit> continuation, Continuation<? super EditComposerModelParser$parseStickers$2$2$1> continuation2) {
        super(2, continuation2);
        this.$stickerParser = modelSilentStickerParser;
        this.this$0 = editComposerModelParser;
        this.$width = i;
        this.$height = i2;
        this.$compileParam = c744140T0v;
        this.$intent = intent;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerModelParser$parseStickers$2$2$1(this.$stickerParser, this.this$0, this.$width, this.$height, this.$compileParam, this.$intent, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$parseStickers$2$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
