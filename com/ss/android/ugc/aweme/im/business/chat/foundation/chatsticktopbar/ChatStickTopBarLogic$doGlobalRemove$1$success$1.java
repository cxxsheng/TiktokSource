package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarLogic$doGlobalRemove$1$success$1", f = "ChatStickTopBarLogic.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ChatStickTopBarLogic$doGlobalRemove$1$success$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ GeneralFloatingBar $barModel;
    public int label;
    public final /* synthetic */ ChatStickTopBarLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatStickTopBarLogic$doGlobalRemove$1$success$1(ChatStickTopBarLogic chatStickTopBarLogic, GeneralFloatingBar generalFloatingBar, Continuation<? super ChatStickTopBarLogic$doGlobalRemove$1$success$1> continuation) {
        super(2, continuation);
        this.this$0 = chatStickTopBarLogic;
        this.$barModel = generalFloatingBar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatStickTopBarLogic$doGlobalRemove$1$success$1(this.this$0, this.$barModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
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
            ChatStickTopBarServiceApi generalFloatBarServiceLogic = this.this$0.getGeneralFloatBarServiceLogic();
            if (generalFloatBarServiceLogic != null) {
                GeneralFloatingBar generalFloatingBar = this.$barModel;
                this.label = 1;
                obj = generalFloatBarServiceLogic.globalRemoveInterceptor(generalFloatingBar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return null;
            }
        }
        return obj;
    }
}
