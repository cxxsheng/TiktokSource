package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic", f = "ChatStickTopBarServiceLogic.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {329, 330}, m = "generateGeneralFloatingBar2", n = {"this", "extData", "template", "$this$generateGeneralFloatingBar2_u24lambda_u248", "this", "extData", "template", "$this$generateGeneralFloatingBar2_u24lambda_u248"}, s = {"L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$2", "L$4"})
/* loaded from: classes29.dex */
public final class ChatStickTopBarServiceLogic$generateGeneralFloatingBar2$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChatStickTopBarServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatStickTopBarServiceLogic$generateGeneralFloatingBar2$1(ChatStickTopBarServiceLogic chatStickTopBarServiceLogic, Continuation<? super ChatStickTopBarServiceLogic$generateGeneralFloatingBar2$1> continuation) {
        super(continuation);
        this.this$0 = chatStickTopBarServiceLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILLIIL(null, null, this);
    }
}
