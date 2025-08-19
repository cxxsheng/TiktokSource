package com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel", f = "GroupMemberRemoveViewModel.kt", i = {0, 0}, l = {139}, m = "removeMemberList-gIAlu-s", n = {"this", "memberIdList"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class GroupMemberRemoveViewModel$removeMemberList$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GroupMemberRemoveViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberRemoveViewModel$removeMemberList$1(GroupMemberRemoveViewModel groupMemberRemoveViewModel, Continuation<? super GroupMemberRemoveViewModel$removeMemberList$1> continuation) {
        super(continuation);
        this.this$0 = groupMemberRemoveViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZJ = this.this$0.LIZJ(null, this);
        return objLIZJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZJ : Result.m1865boximpl(objLIZJ);
    }
}
