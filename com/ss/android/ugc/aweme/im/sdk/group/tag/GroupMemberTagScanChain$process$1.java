package com.ss.android.ugc.aweme.im.sdk.group.tag;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagScanChain", f = "GetGroupMemberTagEngine.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {197}, m = "process", n = {"this", "userTagMap", "tagConfig", "resultList", "requestParams", "dataResult", "choose"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes29.dex */
public final class GroupMemberTagScanChain$process$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GroupMemberTagScanChain this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagScanChain$process$1(GroupMemberTagScanChain groupMemberTagScanChain, Continuation<? super GroupMemberTagScanChain$process$1> continuation) {
        super(continuation);
        this.this$0 = groupMemberTagScanChain;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
