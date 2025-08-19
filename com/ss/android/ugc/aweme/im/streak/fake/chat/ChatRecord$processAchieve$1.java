package com.ss.android.ugc.aweme.im.streak.fake.chat;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord", f = "ChatRecord.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 7, 7}, l = {MotionEventCompat.AXIS_GENERIC_13, 53, 54, 56, 61, BaseNotice.CREATOR, 64, 66, 74}, m = "processAchieve", n = {"this", "validMessages", "messageConsumer", "cid", "this", "messageConsumer", "cid", "conversationChatRecord", "m", "dayId", "dayChatRecord", "diff", "this", "messageConsumer", "cid", "conversationChatRecord", "m", "dayId", "this", "messageConsumer", "cid", "conversationChatRecord", "this", "cid", "conversationChatRecord", "this", "cid", "conversationChatRecord", "this", "cid", "conversationChatRecord", "this", "cid", "destination$iv$iv", "it"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$4"})
/* loaded from: classes13.dex */
public final class ChatRecord$processAchieve$1 extends ContinuationImpl {
    public int I$0;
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
    public final /* synthetic */ ChatRecord this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRecord$processAchieve$1(ChatRecord chatRecord, Continuation<? super ChatRecord$processAchieve$1> continuation) {
        super(continuation);
        this.this$0 = chatRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, null, this);
    }
}
