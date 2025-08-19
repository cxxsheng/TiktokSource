package com.ss.android.ugc.aweme.enterprise.commentlink.handler;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.enterprise.commentlink.api.CommentLinkApi;
import com.ss.android.ugc.aweme.enterprise.commentlink.model.InvitedGroupInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.commentlink.handler.GroupInviteHandler$handle$1$1$invitedGroupInfo$1", f = "GroupInviteHandler.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupInviteHandler$handle$1$1$invitedGroupInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InvitedGroupInfo>, Object> {
    public final /* synthetic */ String $it;
    public int label;
    public final /* synthetic */ GroupInviteHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupInviteHandler$handle$1$1$invitedGroupInfo$1(GroupInviteHandler groupInviteHandler, String str, Continuation<? super GroupInviteHandler$handle$1$1$invitedGroupInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = groupInviteHandler;
        this.$it = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupInviteHandler$handle$1$1$invitedGroupInfo$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InvitedGroupInfo> continuation) {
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
            Deferred<InvitedGroupInfo> invitedGroupInfoAsync = ((CommentLinkApi) this.this$0.LJIIIIZZ.getValue()).getInvitedGroupInfoAsync(this.$it);
            this.label = 1;
            obj = invitedGroupInfoAsync.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
