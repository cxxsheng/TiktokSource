package com.ss.android.ugc.aweme.im.streak.pet.widget;

import X.C01N7;
import X.C1754620veT;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.pet.widget.SinglePetElfLogic$tryInit$1", f = "SinglePetElfLogic.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SinglePetElfLogic$tryInit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SinglePetElfLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePetElfLogic$tryInit$1(SinglePetElfLogic singlePetElfLogic, Continuation<? super SinglePetElfLogic$tryInit$1> continuation) {
        super(2, continuation);
        this.this$0 = singlePetElfLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SinglePetElfLogic$tryInit$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        String strLJJLJLI;
        Map<String, String> localKV;
        String str;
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
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Conversation conversation = this.this$0.i;
        if (C01N7.LIZ && conversation != null) {
            String strLJJZZI = ConversationExtKt.LJJZZI(conversation);
            if (strLJJZZI != null && strLJJZZI.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z || (((strLJJLJLI = ConversationExtKt.LJJLJLI(conversation)) != null && strLJJLJLI.length() != 0) || ((localKV = conversation.getLocalKV()) != null && (str = localKV.get("a:pet_ai_chat_style")) != null && str.length() != 0))) {
                IMLog2.LJIIJ(IMModuleTag.PETAI, "clearPetAIInfo", null);
                String conversationId = conversation.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
                conversationModelImplLIZ.LJIL("a:pet_elf_nickname");
                conversationModelImplLIZ.LJIL("a:pet_elf_avatar");
                conversationModelImplLIZ.LJIL("a:pet_ai_chat_style");
            }
        }
        return Unit.INSTANCE;
    }
}
