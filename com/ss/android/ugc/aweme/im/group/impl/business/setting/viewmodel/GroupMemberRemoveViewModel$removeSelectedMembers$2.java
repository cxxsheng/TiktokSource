package com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel;

import com.bytedance.im.core.model.IMError;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$removeSelectedMembers$2", f = "GroupMemberRemoveViewModel.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 4, 5, 5}, l = {97, 98, 102, 103, 105, 106}, m = "invokeSuspend", n = {"$this$launch", "oldRightTextBtnStyle", "$this$launch", "oldRightTextBtnStyle", "oldRightTextBtnStyle", "removeMemberListJob", "oldRightTextBtnStyle", "removeAiListError", "oldRightTextBtnStyle", "removeAiListError", "removeMemberListError", "removeAiListError", "removeMemberListError"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes54.dex */
public final class GroupMemberRemoveViewModel$removeSelectedMembers$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Long> $aiIdList;
    public final /* synthetic */ Function1<List<? extends IMError>, Unit> $callback;
    public final /* synthetic */ List<Long> $memberIdList;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ GroupMemberRemoveViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupMemberRemoveViewModel$removeSelectedMembers$2(GroupMemberRemoveViewModel groupMemberRemoveViewModel, Function1<? super List<? extends IMError>, Unit> function1, List<Long> list, List<Long> list2, Continuation<? super GroupMemberRemoveViewModel$removeSelectedMembers$2> continuation) {
        super(2, continuation);
        this.this$0 = groupMemberRemoveViewModel;
        this.$callback = function1;
        this.$aiIdList = list;
        this.$memberIdList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GroupMemberRemoveViewModel$removeSelectedMembers$2 groupMemberRemoveViewModel$removeSelectedMembers$2 = new GroupMemberRemoveViewModel$removeSelectedMembers$2(this.this$0, this.$callback, this.$aiIdList, this.$memberIdList, continuation);
        groupMemberRemoveViewModel$removeSelectedMembers$2.L$0 = obj;
        return groupMemberRemoveViewModel$removeSelectedMembers$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0107 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$removeSelectedMembers$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
