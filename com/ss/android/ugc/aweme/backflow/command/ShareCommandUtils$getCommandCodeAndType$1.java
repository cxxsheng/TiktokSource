package com.ss.android.ugc.aweme.backflow.command;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils", f = "ShareCommandUtils.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 3}, l = {238, 243, 247, 251}, m = "getCommandCodeAndType", n = {"this", "text", "reflowTime", "result", "result", "code", "type", "this", "text", "result", "result"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0"})
/* loaded from: classes38.dex */
public final class ShareCommandUtils$getCommandCodeAndType$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareCommandUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCommandUtils$getCommandCodeAndType$1(ShareCommandUtils shareCommandUtils, Continuation<? super ShareCommandUtils$getCommandCodeAndType$1> continuation) {
        super(continuation);
        this.this$0 = shareCommandUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
