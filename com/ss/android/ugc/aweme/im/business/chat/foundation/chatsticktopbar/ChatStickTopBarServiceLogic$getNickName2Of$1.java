package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic", f = "ChatStickTopBarServiceLogic.kt", i = {0}, l = {531}, m = "getNickName2Of", n = {"this"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class ChatStickTopBarServiceLogic$getNickName2Of$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChatStickTopBarServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatStickTopBarServiceLogic$getNickName2Of$1(ChatStickTopBarServiceLogic chatStickTopBarServiceLogic, Continuation<? super ChatStickTopBarServiceLogic$getNickName2Of$1> continuation) {
        super(continuation);
        this.this$0 = chatStickTopBarServiceLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIJI(null, this);
    }
}
