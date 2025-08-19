package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard;

import X.C0MXR;
import X.C1704980uMP;
import X.C1723450uqC;
import X.C1849320y7D;
import X.C1866710yZG;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DeleteCardCellLogic extends AbsCellLogic<DeleteCardState, DeleteCardCellUI> {
    public final Function0<Unit> mobEvent;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS897S0100000_13(this, 235));
    }

    public final void mob() {
        String strLJJJI;
        String strLJJJJ;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", getSessionInfo().getConversationId());
        c1849320y7D.LJJIFFI("event", "close");
        String strLJJLIIIJLLLLLLLZ = null;
        if (conversationLJII != null) {
            strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
        } else {
            strLJJJI = null;
        }
        c1849320y7D.LJJIFFI("group_category", strLJJJI);
        if (conversationLJII != null) {
            strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
        } else {
            strLJJJJ = null;
        }
        c1849320y7D.LJJIFFI("group_create_type", strLJJJJ);
        if (conversationLJII != null) {
            strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
        }
        c1849320y7D.LJJIFFI("group_create_type_new", strLJJLIIIJLLLLLLLZ);
        C1866710yZG.LJFF("group_setting_card", c1849320y7D.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DeleteCardCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.mobEvent = new ALambdaS844S0100000_13(this, 328);
    }
}
