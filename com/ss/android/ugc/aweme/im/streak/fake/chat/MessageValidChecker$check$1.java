package com.ss.android.ugc.aweme.im.streak.fake.chat;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.chat.MessageValidChecker", f = "MessageValidChecker.kt", i = {0, 1}, l = {24, 28}, m = "check", n = {"message", "match"}, s = {"L$0", "I$0"})
/* loaded from: classes54.dex */
public final class MessageValidChecker$check$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MessageValidChecker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageValidChecker$check$1(MessageValidChecker messageValidChecker, Continuation<? super MessageValidChecker$check$1> continuation) {
        super(continuation);
        this.this$0 = messageValidChecker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
