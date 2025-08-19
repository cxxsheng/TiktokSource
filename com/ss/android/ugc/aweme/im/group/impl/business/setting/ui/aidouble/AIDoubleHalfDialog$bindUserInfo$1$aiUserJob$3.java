package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleHalfDialog$bindUserInfo$1$aiUserJob$3", f = "AIDoubleHalfDialog.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class AIDoubleHalfDialog$bindUserInfo$1$aiUserJob$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IMUser>, Object> {
    public int label;
    public final /* synthetic */ AIDoubleHalfDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIDoubleHalfDialog$bindUserInfo$1$aiUserJob$3(AIDoubleHalfDialog aIDoubleHalfDialog, Continuation<? super AIDoubleHalfDialog$bindUserInfo$1$aiUserJob$3> continuation) {
        super(2, continuation);
        this.this$0 = aIDoubleHalfDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIDoubleHalfDialog$bindUserInfo$1$aiUserJob$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IMUser> continuation) {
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
            AIDoubleHalfDialog aIDoubleHalfDialog = this.this$0;
            String aIDoubleUid = aIDoubleHalfDialog.getAIDoubleUid();
            this.label = 1;
            obj = aIDoubleHalfDialog.getIMUser(null, aIDoubleUid, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
