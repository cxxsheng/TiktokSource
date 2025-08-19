package com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji;

import X.AbstractC1049740dJZ;
import X.C1063160dfD;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule$initView$2", f = "EmojiGifModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class EmojiGifModule$initView$2 extends SuspendLambda implements Function2<C1063160dfD<AbstractC1049740dJZ>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EmojiGifModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiGifModule$initView$2(EmojiGifModule emojiGifModule, Continuation<? super EmojiGifModule$initView$2> continuation) {
        super(2, continuation);
        this.this$0 = emojiGifModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmojiGifModule$initView$2 emojiGifModule$initView$2 = new EmojiGifModule$initView$2(this.this$0, continuation);
        emojiGifModule$initView$2.L$0 = obj;
        return emojiGifModule$initView$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1063160dfD<AbstractC1049740dJZ> c1063160dfD, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1063160dfD, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x014e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule$initView$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
