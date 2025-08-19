package com.ss.android.ugc.aweme.im.sdk.group;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager", f = "GroupMemberManager.kt", i = {0, 0, 0}, l = {1204}, m = "getIMUser", n = {"uid", "st", "en1"}, s = {"J$0", "J$1", "J$2"})
/* loaded from: classes29.dex */
public final class GroupMemberManager$getIMUser$1 extends ContinuationImpl {
    public long J$0;
    public long J$1;
    public long J$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GroupMemberManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberManager$getIMUser$1(GroupMemberManager groupMemberManager, Continuation<? super GroupMemberManager$getIMUser$1> continuation) {
        super(continuation);
        this.this$0 = groupMemberManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIJI(0L, this);
    }
}
