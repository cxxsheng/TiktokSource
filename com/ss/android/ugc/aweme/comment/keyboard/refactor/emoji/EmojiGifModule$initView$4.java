package com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji;

import X.AbstractC1058070dX0;
import X.C1057430dVy;
import X.C1057450dW0;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule$initView$4", f = "EmojiGifModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class EmojiGifModule$initView$4 extends SuspendLambda implements Function2<AbstractC1058070dX0, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EmojiGifModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiGifModule$initView$4(EmojiGifModule emojiGifModule, Continuation<? super EmojiGifModule$initView$4> continuation) {
        super(2, continuation);
        this.this$0 = emojiGifModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmojiGifModule$initView$4 emojiGifModule$initView$4 = new EmojiGifModule$initView$4(this.this$0, continuation);
        emojiGifModule$initView$4.L$0 = obj;
        return emojiGifModule$initView$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC1058070dX0 abstractC1058070dX0, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(abstractC1058070dX0, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            if (Intrinsics.areEqual(obj2, C1057450dW0.LIZ)) {
                IEmojiChoosePanel iEmojiChoosePanel = this.this$0.f8978J;
                if (iEmojiChoosePanel != null) {
                    iEmojiChoosePanel.onResume();
                }
            } else if (Intrinsics.areEqual(obj2, C1057430dVy.LIZ)) {
                EmojiGifModule emojiGifModule = this.this$0;
                IEmojiChoosePanel iEmojiChoosePanel2 = emojiGifModule.f8978J;
                if (iEmojiChoosePanel2 != null) {
                    iEmojiChoosePanel2.onDestroy();
                }
                EventBusWrapper.unregister(emojiGifModule);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
