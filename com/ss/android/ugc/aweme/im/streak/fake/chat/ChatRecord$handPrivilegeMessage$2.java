package com.ss.android.ugc.aweme.im.streak.fake.chat;

import X.C788520Upj;
import com.bytedance.im.core.model.Message;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$handPrivilegeMessage$2", f = "ChatRecord.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class ChatRecord$handPrivilegeMessage$2 extends SuspendLambda implements Function3<C788520Upj, Message, Continuation<? super C788520Upj>, Object> {
    public long J$0;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;
    public final /* synthetic */ ChatRecord this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRecord$handPrivilegeMessage$2(ChatRecord chatRecord, Continuation<? super ChatRecord$handPrivilegeMessage$2> continuation) {
        super(3, continuation);
        this.this$0 = chatRecord;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(C788520Upj c788520Upj, Message message, Continuation<? super C788520Upj> continuation) {
        ChatRecord$handPrivilegeMessage$2 chatRecord$handPrivilegeMessage$2 = new ChatRecord$handPrivilegeMessage$2(this.this$0, continuation);
        chatRecord$handPrivilegeMessage$2.L$0 = c788520Upj;
        chatRecord$handPrivilegeMessage$2.L$1 = message;
        return chatRecord$handPrivilegeMessage$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jMax;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jMax = this.J$0;
                Object obj3 = this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj3;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C788520Upj c788520Upj = (C788520Upj) this.L$0;
            Message message = (Message) this.L$1;
            jMax = Math.max(c788520Upj.LIZIZ(), message.getCreatedAt() / 1000);
            ChatRecord chatRecord = this.this$0;
            Set<Long> setLIZ = c788520Upj.LIZ();
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            this.L$0 = c788520Upj;
            this.J$0 = jMax;
            this.label = 1;
            obj = chatRecord.LIZIZ(conversationId, setLIZ, this);
            obj2 = c788520Upj;
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Set chatDescription = (Set) obj;
        obj2.getClass();
        Intrinsics.checkNotNullParameter(chatDescription, "chatDescription");
        return new C788520Upj(jMax, chatDescription);
    }
}
