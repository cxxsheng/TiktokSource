package com.ss.android.ugc.aweme.im.business.group.groupchains;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.group.groupchains.GroupChainsEntranceManager$startInner$2", f = "GroupChainsEntranceManager.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class GroupChainsEntranceManager$startInner$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GroupChainsContent $content;
    public final /* synthetic */ String $convId;
    public final /* synthetic */ Conversation $conversation;
    public final /* synthetic */ boolean $isStart;
    public final /* synthetic */ Message $message;
    public final /* synthetic */ Ref.ObjectRef<String> $serverData;
    public final /* synthetic */ String $url;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChainsEntranceManager$startInner$2(String str, boolean z, GroupChainsContent groupChainsContent, Ref.ObjectRef<String> objectRef, String str2, Conversation conversation, Message message, Continuation<? super GroupChainsEntranceManager$startInner$2> continuation) {
        super(2, continuation);
        this.$convId = str;
        this.$isStart = z;
        this.$content = groupChainsContent;
        this.$serverData = objectRef;
        this.$url = str2;
        this.$conversation = conversation;
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupChainsEntranceManager$startInner$2(this.$convId, this.$isStart, this.$content, this.$serverData, this.$url, this.$conversation, this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.group.groupchains.GroupChainsEntranceManager$startInner$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
