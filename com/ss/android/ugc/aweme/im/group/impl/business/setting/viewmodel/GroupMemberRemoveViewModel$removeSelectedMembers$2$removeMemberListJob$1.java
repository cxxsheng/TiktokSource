package com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel;

import com.bytedance.im.core.model.IMError;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$removeSelectedMembers$2$removeMemberListJob$1", f = "GroupMemberRemoveViewModel.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupMemberRemoveViewModel$removeSelectedMembers$2$removeMemberListJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends IMError>>, Object> {
    public final /* synthetic */ List<Long> $memberIdList;
    public int label;
    public final /* synthetic */ GroupMemberRemoveViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberRemoveViewModel$removeSelectedMembers$2$removeMemberListJob$1(GroupMemberRemoveViewModel groupMemberRemoveViewModel, List<Long> list, Continuation<? super GroupMemberRemoveViewModel$removeSelectedMembers$2$removeMemberListJob$1> continuation) {
        super(2, continuation);
        this.this$0 = groupMemberRemoveViewModel;
        this.$memberIdList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupMemberRemoveViewModel$removeSelectedMembers$2$removeMemberListJob$1(this.this$0, this.$memberIdList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends IMError>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZJ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objLIZJ = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            GroupMemberRemoveViewModel groupMemberRemoveViewModel = this.this$0;
            List<Long> list = this.$memberIdList;
            this.label = 1;
            objLIZJ = groupMemberRemoveViewModel.LIZJ(list, this);
            if (objLIZJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m1865boximpl(objLIZJ);
    }
}
