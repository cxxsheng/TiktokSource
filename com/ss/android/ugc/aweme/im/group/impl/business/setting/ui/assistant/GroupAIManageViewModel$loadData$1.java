package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant;

import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.EnterAiDoubleListPageParams;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel$loadData$1", f = "GroupAIManageViewModel.kt", i = {}, l = {82, 87}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupAIManageViewModel$loadData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ EnterAiDoubleListPageParams $aiDoubleEnterParams;
    public final /* synthetic */ String $conversationId;
    public Object L$0;
    public int label;
    public final /* synthetic */ GroupAIManageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAIManageViewModel$loadData$1(GroupAIManageViewModel groupAIManageViewModel, String str, EnterAiDoubleListPageParams enterAiDoubleListPageParams, Continuation<? super GroupAIManageViewModel$loadData$1> continuation) {
        super(2, continuation);
        this.this$0 = groupAIManageViewModel;
        this.$conversationId = str;
        this.$aiDoubleEnterParams = enterAiDoubleListPageParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupAIManageViewModel$loadData$1(this.this$0, this.$conversationId, this.$aiDoubleEnterParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            java.lang.String r4 = "a:group_assistant_summary_switch"
            r6 = 2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L57
            if (r0 == r2) goto L69
            if (r0 != r6) goto Ld4
            kotlin.ResultKt.throwOnFailure(r9)
        L14:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel r5 = r8.this$0
            java.lang.String r6 = r8.$conversationId
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.AssistantAIChangeObserver r0 = r5.j
            if (r0 == 0) goto L2a
            com.bytedance.im.core.model.Conversation r0 = r5.e
            if (r0 == 0) goto L24
            java.lang.String r3 = r0.getConversationId()
        L24:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r0 != 0) goto L54
        L2a:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.AssistantAIChangeObserver r1 = r5.j
            if (r1 == 0) goto L35
            X.14qf r0 = X.C1723450uqC.LIZ()
            r0.LJJI(r1)
        L35:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.AssistantAIChangeObserver r2 = new com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.AssistantAIChangeObserver
            java.lang.String r1 = "a:ai_lead_spk"
            java.lang.String r0 = "a:ai_w_msg"
            java.lang.String[] r0 = new java.lang.String[]{r4, r0, r1}
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel$observeIfNeed$2 r0 = new com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel$observeIfNeed$2
            r0.<init>()
            r2.<init>(r6, r0, r1)
            X.14qf r0 = X.C1723450uqC.LIZ()
            r0.LIZ(r2)
            r5.j = r2
        L54:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L57:
            kotlin.ResultKt.throwOnFailure(r9)
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel r0 = r8.this$0
            java.lang.String r1 = r8.$conversationId
            r8.L$0 = r0
            r8.label = r2
            java.lang.Object r9 = com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt.LIZIZ(r1, r8)
            if (r9 != r5) goto L70
            return r5
        L69:
            java.lang.Object r0 = r8.L$0
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel r0 = (com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel) r0
            kotlin.ResultKt.throwOnFailure(r9)
        L70:
            com.bytedance.im.core.model.Conversation r9 = (com.bytedance.im.core.model.Conversation) r9
            r0.e = r9
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel r1 = r8.this$0
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.EnterAiDoubleListPageParams r0 = r8.$aiDoubleEnterParams
            r1.f = r0
            java.lang.String r0 = r8.$conversationId
            boolean r0 = X.C397460FbR.LIZIZ(r0)
            r1.g = r0
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel r2 = r8.this$0
            java.lang.String r1 = r8.$conversationId
            java.lang.String r0 = "convId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = X.C397460FbR.LIZJ(r1, r4)
            r2.h = r0
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel r7 = r8.this$0
            com.bytedance.im.core.model.Conversation r0 = r7.e
            if (r0 == 0) goto Lc0
            java.util.List r1 = r0.getChatBots()
            if (r1 == 0) goto Lc0
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        Lac:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc1
            java.lang.Object r0 = r1.next()
            com.bytedance.im.core.model.ChatBot r0 = (com.bytedance.im.core.model.ChatBot) r0
            java.lang.Long r0 = r0.getUid()
            r2.add(r0)
            goto Lac
        Lc0:
            r2 = r3
        Lc1:
            r7.i = r2
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel r2 = r8.this$0
            boolean r1 = r2.g
            boolean r0 = r2.h
            r8.L$0 = r3
            r8.label = r6
            java.lang.Object r0 = r2.Zk1(r1, r0, r8)
            if (r0 != r5) goto L14
            return r5
        Ld4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel$loadData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
