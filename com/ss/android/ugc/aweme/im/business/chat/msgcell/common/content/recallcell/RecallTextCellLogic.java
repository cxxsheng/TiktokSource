package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell;

import X.C0MNU;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RecallTextCellLogic extends AbsCellLogic<RecallTextState, RecallTextCellUI> {
    public final C1704980uMP<C0MNU> param;
    public final C0MNU splitData;

    public final C1704980uMP<C0MNU> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MNU getSplitData() {
        return this.splitData;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e2  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void asyncUpdateState() throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            r16 = this;
            r11 = r16
            boolean r0 = r11.isSelfMessage()
            X.0MYS r14 = com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper.LIZ(r0)
            android.content.Context r1 = r11.getContext()
            int r0 = r14.LJI
            int r13 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            com.bytedance.im.core.model.Message r3 = r11.getCurrentMessage()
            java.lang.String r0 = "chatMessage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Boolean r0 = X.C1736770vBg.LJIILIIL(r3)
            boolean r0 = r0.booleanValue()
            r4 = 2131838162(0x7f1144d2, float:1.930954E38)
            java.lang.String r2 = "getString(...)"
            if (r0 == 0) goto L41
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            java.lang.String r12 = r0.getString(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
        L37:
            kotlin.jvm.internal.ALambdaS18S1201000_13 r10 = new kotlin.jvm.internal.ALambdaS18S1201000_13
            r15 = 1
            r10.<init>(r11, r12, r13, r14, r15)
            r11.setState(r10)
            return
        L41:
            java.lang.String r1 = r3.getConversationId()
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r6 = r0.LJII(r1)
            int r1 = r3.getConversationType()
            int r0 = com.bytedance.im.core.client.IMEnum.ConversationType.GROUP_CHAT
            r5 = 1
            if (r1 != r0) goto L58
            r10 = 1
            goto L59
        L58:
            r10 = 0
        L59:
            java.util.Map r1 = r3.getExt()     // Catch: java.lang.NumberFormatException -> L70
            if (r1 == 0) goto L69
            java.lang.String r0 = "s:recall_role"
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.NumberFormatException -> L70
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NumberFormatException -> L70
            if (r0 != 0) goto L6b
        L69:
            java.lang.String r0 = "-1"
        L6b:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.NumberFormatException -> L70
            goto L81
        L70:
            r9 = move-exception
            java.lang.String r8 = "java/lang/NumberFormatException"
            java.lang.String r7 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.ut.mes14"
            java.lang.String r0 = "grec15mete"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r1, r0, r8, r7)
            r0 = -1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        L81:
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.SYSTEM
            int r1 = r0.getValue()
            if (r7 == 0) goto La3
            int r0 = r7.intValue()
            if (r0 != r1) goto La3
            boolean r0 = r3.isSelf()
            if (r0 != 0) goto La4
            java.lang.String r0 = "createRecallMsgContent"
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJIJJLI(r6, r0)
            if (r0 == 0) goto La4
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJJJIL(r0)
            if (r0 != r5) goto La4
        La3:
            r5 = 0
        La4:
            if (r10 == 0) goto Le2
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.OWNER
            int r1 = r0.getValue()
            if (r7 == 0) goto Lc4
            int r0 = r7.intValue()
            if (r0 != r1) goto Lc4
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131838758(0x7f114726, float:1.9310748E38)
            java.lang.String r12 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
            goto L37
        Lc4:
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.MANAGER
            int r1 = r0.getValue()
            if (r7 == 0) goto Le2
            int r0 = r7.intValue()
            if (r0 != r1) goto Le2
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131838757(0x7f114725, float:1.9310746E38)
            java.lang.String r12 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
            goto L37
        Le2:
            if (r5 == 0) goto Lfc
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131846109(0x7f1163dd, float:1.9325658E38)
            java.lang.String r0 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.String r12 = X.C577340Mdt.LIZLLL(r3, r0)
            goto L37
        Lfc:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            java.lang.String r12 = r0.getString(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell.RecallTextCellLogic.asyncUpdateState():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecallTextCellLogic(C1704980uMP<C0MNU> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.splitData = (C0MNU) param.LIZIZ;
    }
}
