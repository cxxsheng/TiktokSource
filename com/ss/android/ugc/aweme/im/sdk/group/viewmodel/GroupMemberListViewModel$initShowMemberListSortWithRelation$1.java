package com.ss.android.ugc.aweme.im.sdk.group.viewmodel;

import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel$initShowMemberListSortWithRelation$1", f = "GroupMemberListViewModel.kt", i = {0}, l = {454}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class GroupMemberListViewModel$initShowMemberListSortWithRelation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ GroupMemberListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberListViewModel$initShowMemberListSortWithRelation$1(GroupMemberListViewModel groupMemberListViewModel, String str, Continuation<? super GroupMemberListViewModel$initShowMemberListSortWithRelation$1> continuation) {
        super(2, continuation);
        this.this$0 = groupMemberListViewModel;
        this.$conversationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GroupMemberListViewModel$initShowMemberListSortWithRelation$1 groupMemberListViewModel$initShowMemberListSortWithRelation$1 = new GroupMemberListViewModel$initShowMemberListSortWithRelation$1(this.this$0, this.$conversationId, continuation);
        groupMemberListViewModel$initShowMemberListSortWithRelation$1.L$0 = obj;
        return groupMemberListViewModel$initShowMemberListSortWithRelation$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                Object obj3 = this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj3;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new GroupMemberListViewModel$initShowMemberListSortWithRelation$1$memberListJob$1(this.this$0, this.$conversationId, null), 3, null);
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = deferredAsync$default.await(this);
            obj2 = coroutineScope;
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        NoticeSessionUtilsKt.runOnMain(obj2, new ALambdaS533S0200000_8((List) obj, (List<? extends IMMember>) this.this$0, (GroupMemberListViewModel) 45));
        return Unit.INSTANCE;
    }
}
