package com.ss.android.ugc.aweme.backflow.command;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils", f = "ShareCommandUtils.kt", i = {}, l = {94}, m = "getLongUrlCodeByShort", n = {}, s = {})
/* loaded from: classes38.dex */
public final class ShareCommandUtils$getLongUrlCodeByShort$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareCommandUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCommandUtils$getLongUrlCodeByShort$1(ShareCommandUtils shareCommandUtils, Continuation<? super ShareCommandUtils$getLongUrlCodeByShort$1> continuation) {
        super(continuation);
        this.this$0 = shareCommandUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
