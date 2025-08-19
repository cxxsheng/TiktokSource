package com.ss.android.ugc.aweme.im.group.impl.common.picker;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource", f = "GroupMemberCommonDataSource.kt", i = {0, 0}, l = {172}, m = "getSecUidToMemberMap", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
/* loaded from: classes29.dex */
public final class GroupMemberCommonDataSource$getSecUidToMemberMap$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GroupMemberCommonDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberCommonDataSource$getSecUidToMemberMap$1(GroupMemberCommonDataSource groupMemberCommonDataSource, Continuation<? super GroupMemberCommonDataSource$getSecUidToMemberMap$1> continuation) {
        super(continuation);
        this.this$0 = groupMemberCommonDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJII(this);
    }
}
