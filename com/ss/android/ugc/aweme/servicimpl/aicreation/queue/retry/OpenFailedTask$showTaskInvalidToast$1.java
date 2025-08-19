package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry;

import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedTask", f = "OpenFailedTask.kt", i = {0, 0}, l = {220}, m = "showTaskInvalidToast", n = {"taskId", MiPushCommandMessage.KEY_REASON}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class OpenFailedTask$showTaskInvalidToast$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ OpenFailedTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenFailedTask$showTaskInvalidToast$1(OpenFailedTask openFailedTask, Continuation<? super OpenFailedTask$showTaskInvalidToast$1> continuation) {
        super(continuation);
        this.this$0 = openFailedTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, this);
    }
}
