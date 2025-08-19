package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import X.C373660Ee9;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1$availableBarModelList$1$1", f = "ChatStickTopBarServiceLogic.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1$availableBarModelList$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GeneralFloatingBar>, Object> {
    public final /* synthetic */ List<C373660Ee9> $availableInterceptorList;
    public final /* synthetic */ GeneralFloatingBarExtModel $finalBarExtModel;
    public int label;
    public final /* synthetic */ ChatStickTopBarServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1$availableBarModelList$1$1(ChatStickTopBarServiceLogic chatStickTopBarServiceLogic, GeneralFloatingBarExtModel generalFloatingBarExtModel, List<C373660Ee9> list, Continuation<? super ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1$availableBarModelList$1$1> continuation) {
        super(2, continuation);
        this.this$0 = chatStickTopBarServiceLogic;
        this.$finalBarExtModel = generalFloatingBarExtModel;
        this.$availableInterceptorList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1$availableBarModelList$1$1(this.this$0, this.$finalBarExtModel, this.$availableInterceptorList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GeneralFloatingBar> continuation) {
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
            ChatStickTopBarServiceLogic chatStickTopBarServiceLogic = this.this$0;
            GeneralFloatingBarExtModel generalFloatingBarExtModel = this.$finalBarExtModel;
            List<C373660Ee9> list = this.$availableInterceptorList;
            this.label = 1;
            obj = chatStickTopBarServiceLogic.LJIILLIIL(generalFloatingBarExtModel, list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
