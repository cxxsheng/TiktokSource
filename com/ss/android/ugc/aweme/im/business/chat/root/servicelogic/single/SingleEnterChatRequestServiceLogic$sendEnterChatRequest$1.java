package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleEnterChatRequestServiceLogic$sendEnterChatRequest$1", f = "SingleEnterChatRequestServiceLogic.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class SingleEnterChatRequestServiceLogic$sendEnterChatRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Conversation $conversation;
    public final /* synthetic */ Map<String, String> $extra;
    public final /* synthetic */ Message $lastNonSystemMessage;
    public final /* synthetic */ Boolean $needReport;
    public final /* synthetic */ int $source;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ Long $stayDurationSec;
    public final /* synthetic */ IMUser $toUser;
    public int label;
    public final /* synthetic */ SingleEnterChatRequestServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleEnterChatRequestServiceLogic$sendEnterChatRequest$1(Conversation conversation, int i, SingleEnterChatRequestServiceLogic singleEnterChatRequestServiceLogic, IMUser iMUser, Message message, Long l, Boolean bool, Map<String, String> map, long j, Continuation<? super SingleEnterChatRequestServiceLogic$sendEnterChatRequest$1> continuation) {
        super(2, continuation);
        this.$conversation = conversation;
        this.$source = i;
        this.this$0 = singleEnterChatRequestServiceLogic;
        this.$toUser = iMUser;
        this.$lastNonSystemMessage = message;
        this.$stayDurationSec = l;
        this.$needReport = bool;
        this.$extra = map;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleEnterChatRequestServiceLogic$sendEnterChatRequest$1(this.$conversation, this.$source, this.this$0, this.$toUser, this.$lastNonSystemMessage, this.$stayDurationSec, this.$needReport, this.$extra, this.$startTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0254  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r42) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleEnterChatRequestServiceLogic$sendEnterChatRequest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
