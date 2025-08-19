package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic", f = "ChatStickTopBarServiceLogic.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {409}, m = "matchAndCombineBarText2", n = {"this", "ext", "template", "barData", "spannableStringBuilder", "matchedText", "barItemData", "currentOffset", "position"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "I$0", "I$1"})
/* loaded from: classes29.dex */
public final class ChatStickTopBarServiceLogic$matchAndCombineBarText2$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChatStickTopBarServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatStickTopBarServiceLogic$matchAndCombineBarText2$1(ChatStickTopBarServiceLogic chatStickTopBarServiceLogic, Continuation<? super ChatStickTopBarServiceLogic$matchAndCombineBarText2$1> continuation) {
        super(continuation);
        this.this$0 = chatStickTopBarServiceLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIJJLI(null, null, null, this);
    }
}
