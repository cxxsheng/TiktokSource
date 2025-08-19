package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C1706820uPN;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic$tryShowGroupMemberAvatar$2$users$1", f = "ReadStateCellLogic.kt", i = {}, l = {434}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ReadStateCellLogic$tryShowGroupMemberAvatar$2$users$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends IMUser>>, Object> {
    public final /* synthetic */ C1706820uPN $readState;
    public int label;
    public final /* synthetic */ ReadStateCellLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadStateCellLogic$tryShowGroupMemberAvatar$2$users$1(ReadStateCellLogic readStateCellLogic, C1706820uPN c1706820uPN, Continuation<? super ReadStateCellLogic$tryShowGroupMemberAvatar$2$users$1> continuation) {
        super(2, continuation);
        this.this$0 = readStateCellLogic;
        this.$readState = c1706820uPN;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReadStateCellLogic$tryShowGroupMemberAvatar$2$users$1(this.this$0, this.$readState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends IMUser>> continuation) {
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
            ReadStateCellLogic readStateCellLogic = this.this$0;
            C1706820uPN c1706820uPN = this.$readState;
            this.label = 1;
            obj = readStateCellLogic.getUsers(c1706820uPN, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
