package com.ss.android.ugc.aweme.im.sdk.group.tag;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagGetChain", f = "GetGroupMemberTagEngine.kt", i = {0, 0}, l = {296}, m = "process", n = {"contextParams", "choose"}, s = {"L$0", "L$1"})
/* loaded from: classes29.dex */
public final class GroupMemberTagGetChain$process$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GroupMemberTagGetChain this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagGetChain$process$1(GroupMemberTagGetChain groupMemberTagGetChain, Continuation<? super GroupMemberTagGetChain$process$1> continuation) {
        super(continuation);
        this.this$0 = groupMemberTagGetChain;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
