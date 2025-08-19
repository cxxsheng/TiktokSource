package com.ss.android.ugc.aweme.im.sdk.group.tag;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain", f = "GetGroupMemberTagEngine.kt", i = {0, 0}, l = {538}, m = "process", n = {"result", "requestParams"}, s = {"L$0", "L$1"})
/* loaded from: classes29.dex */
public final class GroupMemberTagCallbackChain$process$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GroupMemberTagCallbackChain this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagCallbackChain$process$1(GroupMemberTagCallbackChain groupMemberTagCallbackChain, Continuation<? super GroupMemberTagCallbackChain$process$1> continuation) {
        super(continuation);
        this.this$0 = groupMemberTagCallbackChain;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
