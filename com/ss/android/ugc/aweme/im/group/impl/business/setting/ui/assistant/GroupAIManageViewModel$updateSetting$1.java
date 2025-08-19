package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel$updateSetting$1", f = "GroupAIManageViewModel.kt", i = {}, l = {155, 156, BalanceExecutionNormalLow.ID}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupAIManageViewModel$updateSetting$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $enable;
    public int label;
    public final /* synthetic */ GroupAIManageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAIManageViewModel$updateSetting$1(GroupAIManageViewModel groupAIManageViewModel, boolean z, Continuation<? super GroupAIManageViewModel$updateSetting$1> continuation) {
        super(2, continuation);
        this.this$0 = groupAIManageViewModel;
        this.$enable = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupAIManageViewModel$updateSetting$1(this.this$0, this.$enable, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r4 = 3
            r6 = 2
            r5 = 1
            if (r0 == 0) goto L17
            if (r0 == r5) goto L40
            if (r0 == r6) goto L5b
            if (r0 != r4) goto Lc6
            kotlin.ResultKt.throwOnFailure(r9)
        L14:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L17:
            kotlin.ResultKt.throwOnFailure(r9)
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel r7 = r8.this$0
            boolean r0 = r7.g
            boolean r2 = r8.$enable
            if (r0 != r2) goto L25
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L25:
            X.0FRs r1 = new X.0FRs
            com.bytedance.im.core.model.Conversation r0 = r7.e
            r1.<init>(r0, r2)
            r1.report()
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel r2 = r8.this$0
            boolean r1 = r8.$enable
            r2.g = r1
            boolean r0 = r2.h
            r8.label = r5
            java.lang.Object r0 = r2.Zk1(r1, r0, r8)
            if (r0 != r3) goto L43
            return r3
        L40:
            kotlin.ResultKt.throwOnFailure(r9)
        L43:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel r0 = r8.this$0
            com.bytedance.im.core.model.Conversation r0 = r0.e
            if (r0 == 0) goto L58
            long r0 = r0.getConversationShortId()
        L4d:
            boolean r2 = r8.$enable
            r8.label = r6
            java.lang.Object r9 = X.C397460FbR.LJ(r2, r0, r8)
            if (r9 != r3) goto L5e
            return r3
        L58:
            r0 = 0
            goto L4d
        L5b:
            kotlin.ResultKt.throwOnFailure(r9)
        L5e:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r7 = r9.booleanValue()
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r6 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_AI
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel r0 = r8.this$0
            com.bytedance.im.core.model.Conversation r0 = r0.e
            r1 = 0
            if (r0 == 0) goto Lb6
            java.lang.String r0 = r0.getConversationId()
        L75:
            r2.append(r0)
            java.lang.String r0 = "#updateAISwitch to "
            r2.append(r0)
            boolean r0 = r8.$enable
            r2.append(r0)
            java.lang.String r0 = ": "
            r2.append(r0)
            r2.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r6, r0, r1)
            if (r7 != 0) goto Lb8
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel r1 = r8.this$0
            com.bytedance.im.core.model.Conversation r0 = r1.e
            if (r0 == 0) goto L9f
            java.lang.String r0 = r0.getConversationId()
            if (r0 != 0) goto La1
        L9f:
            java.lang.String r0 = ""
        La1:
            boolean r0 = X.C397460FbR.LIZIZ(r0)
            r1.g = r0
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel r2 = r8.this$0
            boolean r1 = r2.g
            boolean r0 = r2.h
            r8.label = r4
            java.lang.Object r0 = r2.Zk1(r1, r0, r8)
            if (r0 != r3) goto L14
            return r3
        Lb6:
            r0 = r1
            goto L75
        Lb8:
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            r0.setGroupAIAssistantGuideDialogShownFlag(r5)
            goto L14
        Lc6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel$updateSetting$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
