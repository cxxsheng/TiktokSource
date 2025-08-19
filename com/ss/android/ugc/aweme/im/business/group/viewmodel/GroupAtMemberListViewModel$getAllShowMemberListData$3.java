package com.ss.android.ugc.aweme.im.business.group.viewmodel;

import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel$getAllShowMemberListData$3", f = "GroupAtMemberListViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {213, 214}, m = "invokeSuspend", n = {"$this$launch", "aiIMMemberJob", "result", "$this$launch", "result", "memberList"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes54.dex */
public final class GroupAtMemberListViewModel$getAllShowMemberListData$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<List<? extends IMMember>, Unit> $callback;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ GroupAtMemberListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupAtMemberListViewModel$getAllShowMemberListData$3(GroupAtMemberListViewModel groupAtMemberListViewModel, Function1<? super List<? extends IMMember>, Unit> function1, Continuation<? super GroupAtMemberListViewModel$getAllShowMemberListData$3> continuation) {
        super(2, continuation);
        this.this$0 = groupAtMemberListViewModel;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GroupAtMemberListViewModel$getAllShowMemberListData$3 groupAtMemberListViewModel$getAllShowMemberListData$3 = new GroupAtMemberListViewModel$getAllShowMemberListData$3(this.this$0, this.$callback, continuation);
        groupAtMemberListViewModel$getAllShowMemberListData$3.L$0 = obj;
        return groupAtMemberListViewModel$getAllShowMemberListData$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel$getAllShowMemberListData$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
