package com.ss.android.ugc.aweme.im.sdk.group.viewmodel;

import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel$initShowMemberListSortWithRelation$1$memberListJob$1", f = "GroupMemberListViewModel.kt", i = {}, l = {452}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupMemberListViewModel$initShowMemberListSortWithRelation$1$memberListJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends IMMember>>, Object> {
    public final /* synthetic */ String $conversationId;
    public int label;
    public final /* synthetic */ GroupMemberListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberListViewModel$initShowMemberListSortWithRelation$1$memberListJob$1(GroupMemberListViewModel groupMemberListViewModel, String str, Continuation<? super GroupMemberListViewModel$initShowMemberListSortWithRelation$1$memberListJob$1> continuation) {
        super(2, continuation);
        this.this$0 = groupMemberListViewModel;
        this.$conversationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupMemberListViewModel$initShowMemberListSortWithRelation$1$memberListJob$1(this.this$0, this.$conversationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends IMMember>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            GroupMemberListViewModel groupMemberListViewModel = this.this$0;
            String str = this.$conversationId;
            this.label = 1;
            obj = groupMemberListViewModel.xl1(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
