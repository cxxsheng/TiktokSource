package com.ss.android.ugc.aweme.im.business.group.viewmodel;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.intimate.IntimateManager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel$getAllShowMemberListData$3$memberListJob$1", f = "GroupAtMemberListViewModel.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupAtMemberListViewModel$getAllShowMemberListData$3$memberListJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends IMMember>>, Object> {
    public int label;
    public final /* synthetic */ GroupAtMemberListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAtMemberListViewModel$getAllShowMemberListData$3$memberListJob$1(GroupAtMemberListViewModel groupAtMemberListViewModel, Continuation<? super GroupAtMemberListViewModel$getAllShowMemberListData$3$memberListJob$1> continuation) {
        super(2, continuation);
        this.this$0 = groupAtMemberListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupAtMemberListViewModel$getAllShowMemberListData$3$memberListJob$1(this.this$0, continuation);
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
            GroupAtMemberListViewModel groupAtMemberListViewModel = this.this$0;
            this.label = 1;
            groupAtMemberListViewModel.getClass();
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            Conversation conversationXl1 = groupAtMemberListViewModel.xl1();
            if (conversationXl1 != null) {
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                String conversationId = conversationXl1.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                GroupMemberManager.LJIIJJI(conversationId, new ALambdaS231S0300000_8(groupAtMemberListViewModel, (GroupAtMemberListViewModel) conversationXl1, (Conversation) safeContinuation, (Continuation<? super List<? extends IMMember>>) 21), true);
                String conversationId2 = conversationXl1.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                IntimateManager.LIZIZ(conversationXl1.getConversationShortId(), conversationId2);
            }
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
