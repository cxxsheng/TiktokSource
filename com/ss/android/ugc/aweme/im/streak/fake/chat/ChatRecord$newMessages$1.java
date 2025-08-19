package com.ss.android.ugc.aweme.im.streak.fake.chat;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord", f = "ChatRecord.kt", i = {0, 0, 2, 2, 2}, l = {24, GsonReflectExperiment.GSON_REDEX_CACHE_NEED, 30, MotionEventCompat.AXIS_GENERIC_2, MotionEventCompat.AXIS_GENERIC_5}, m = "newMessages", n = {"this", "messages", "this", "destination$iv$iv", "element$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$3"})
/* loaded from: classes13.dex */
public final class ChatRecord$newMessages$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChatRecord this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRecord$newMessages$1(ChatRecord chatRecord, Continuation<? super ChatRecord$newMessages$1> continuation) {
        super(continuation);
        this.this$0 = chatRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, this);
    }
}
