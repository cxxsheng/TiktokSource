package com.ss.android.ugc.aweme.im.streak.fake.chat;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord", f = "ChatRecord.kt", i = {0, 0}, l = {109}, m = "fillToAchieve", n = {"$this$fillToAchieve", "result"}, s = {"L$0", "L$1"})
/* loaded from: classes13.dex */
public final class ChatRecord$fillToAchieve$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChatRecord this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRecord$fillToAchieve$1(ChatRecord chatRecord, Continuation<? super ChatRecord$fillToAchieve$1> continuation) {
        super(continuation);
        this.this$0 = chatRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
