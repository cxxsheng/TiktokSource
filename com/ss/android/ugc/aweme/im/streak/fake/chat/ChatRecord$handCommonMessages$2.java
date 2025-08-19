package com.ss.android.ugc.aweme.im.streak.fake.chat;

import X.C788520Upj;
import com.bytedance.im.core.model.Message;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$handCommonMessages$2", f = "ChatRecord.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class ChatRecord$handCommonMessages$2 extends SuspendLambda implements Function3<C788520Upj, Message, Continuation<? super C788520Upj>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public ChatRecord$handCommonMessages$2(Continuation<? super ChatRecord$handCommonMessages$2> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(C788520Upj c788520Upj, Message message, Continuation<? super C788520Upj> continuation) {
        ChatRecord$handCommonMessages$2 chatRecord$handCommonMessages$2 = new ChatRecord$handCommonMessages$2(continuation);
        chatRecord$handCommonMessages$2.L$0 = c788520Upj;
        chatRecord$handCommonMessages$2.L$1 = message;
        return chatRecord$handCommonMessages$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C788520Upj c788520Upj = (C788520Upj) this.L$0;
            Message message = (Message) this.L$1;
            long jMax = Math.max(c788520Upj.LIZIZ(), message.getCreatedAt() / 1000);
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(c788520Upj.LIZ());
            mutableSet.add(Boxing.boxLong(message.getSender()));
            return new C788520Upj(jMax, mutableSet);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
