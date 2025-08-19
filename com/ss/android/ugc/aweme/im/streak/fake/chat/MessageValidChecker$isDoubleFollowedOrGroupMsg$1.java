package com.ss.android.ugc.aweme.im.streak.fake.chat;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.chat.MessageValidChecker", f = "MessageValidChecker.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_4, MotionEventCompat.AXIS_GENERIC_10}, m = "isDoubleFollowedOrGroupMsg", n = {"msg"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class MessageValidChecker$isDoubleFollowedOrGroupMsg$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MessageValidChecker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageValidChecker$isDoubleFollowedOrGroupMsg$1(MessageValidChecker messageValidChecker, Continuation<? super MessageValidChecker$isDoubleFollowedOrGroupMsg$1> continuation) {
        super(continuation);
        this.this$0 = messageValidChecker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
