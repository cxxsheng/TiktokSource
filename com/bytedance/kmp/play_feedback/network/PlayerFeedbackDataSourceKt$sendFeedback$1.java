package com.bytedance.kmp.play_feedback.network;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.play_feedback.network.PlayerFeedbackDataSourceKt", f = "PlayerFeedbackDataSource.kt", i = {}, l = {74}, m = "sendFeedback", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PlayerFeedbackDataSourceKt$sendFeedback$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public PlayerFeedbackDataSourceKt$sendFeedback$1(Continuation<? super PlayerFeedbackDataSourceKt$sendFeedback$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return PlayerFeedbackDataSourceKt.LIZIZ(null, null, null, null, null, this);
    }
}
