package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask", f = "ShareMsgTask.kt", i = {0, 0, 0, 0, 0, 1}, l = {660, 660}, m = "buildIMIntent", n = {"resultPath", "$this$buildIMIntent_u24lambda_u2414", "creationData", "pack", "task", "$this$buildIMIntent_u24lambda_u2414"}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "L$1"})
/* loaded from: classes11.dex */
public final class ShareMsgTask$buildIMIntent$2 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareMsgTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMsgTask$buildIMIntent$2(ShareMsgTask shareMsgTask, Continuation<? super ShareMsgTask$buildIMIntent$2> continuation) {
        super(continuation);
        this.this$0 = shareMsgTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIIZZ(null, null, null, this);
    }
}
