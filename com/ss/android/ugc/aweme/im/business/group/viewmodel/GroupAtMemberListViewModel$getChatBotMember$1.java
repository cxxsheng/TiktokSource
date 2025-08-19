package com.ss.android.ugc.aweme.im.business.group.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel", f = "GroupAtMemberListViewModel.kt", i = {0}, l = {266}, m = "getChatBotMember", n = {"roleType"}, s = {"J$0"})
/* loaded from: classes54.dex */
public final class GroupAtMemberListViewModel$getChatBotMember$1 extends ContinuationImpl {
    public long J$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GroupAtMemberListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAtMemberListViewModel$getChatBotMember$1(GroupAtMemberListViewModel groupAtMemberListViewModel, Continuation<? super GroupAtMemberListViewModel$getChatBotMember$1> continuation) {
        super(continuation);
        this.this$0 = groupAtMemberListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Bl1(0L, this);
    }
}
