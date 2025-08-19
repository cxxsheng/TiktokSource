package com.ss.android.ugc.aweme.enterprise.commentlink.handler;

import com.ss.android.ugc.aweme.profile.model.User;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.commentlink.handler.ConsultationHandler$handle$1$userStruct$1", f = "ConsultationHandler.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ConsultationHandler$handle$1$userStruct$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UserStruct>, Object> {
    public int label;
    public final /* synthetic */ ConsultationHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultationHandler$handle$1$userStruct$1(ConsultationHandler consultationHandler, Continuation<? super ConsultationHandler$handle$1$userStruct$1> continuation) {
        super(2, continuation);
        this.this$0 = consultationHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConsultationHandler$handle$1$userStruct$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UserStruct> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String uid;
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
            GetRealUserInterface getRealUserInterface = (GetRealUserInterface) this.this$0.LJI.getValue();
            User user = this.this$0.LJ;
            String secUid = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            User user2 = this.this$0.LJ;
            if (user2 != null) {
                secUid = user2.getSecUid();
            }
            Deferred<UserStruct> userInfoAsync = getRealUserInterface.getUserInfoAsync(uid, secUid, "StartChatFromVideoCommentLink");
            this.label = 1;
            obj = userInfoAsync.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
