package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C0FQE;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1723450uqC;
import X.C1729600v07;
import X.C581250MkC;
import X.C581460MkX;
import X.C581480MkZ;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellLogic;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.List;
import kotlin.jvm.internal.ALambdaS83S0110000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SmartAssistantCellLogic extends AbsCellLogic<SmartAssistantState, SmartAssistantCellUI> {
    public C581250MkC currentTipsData;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final boolean canShow() {
        DefaultFlavorService.LIZIZ().LJJIJ();
        if (isSelfMessage() && PlatformAbility.LIZIZ.getEnterprise().isEnterpriseVerified(C0FQE.LIZIZ())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        C581460MkX c581460MkXLJIILL;
        String strLJIJ;
        TextContent textContent;
        boolean zCanShow = canShow();
        C581250MkC c581250MkC = null;
        text = null;
        String text = null;
        c581250MkC = null;
        if (zCanShow && (c581460MkXLJIILL = C1729600v07.LJIILL(getCurrentMessage())) != null) {
            String strLJIILLIIL = C1729600v07.LJIILLIIL(getCurrentMessage());
            C581480MkZ c581480MkZLJIIZILJ = C1729600v07.LJIIZILJ(getCurrentMessage());
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(getCurrentMessage().getConversationId());
            if (conversationLJII == null || (strLJIJ = ConversationExtKt.LJIJ(conversationLJII)) == null) {
                strLJIJ = "";
            }
            String conversationId = getCurrentMessage().getConversationId();
            T t2 = getSplitData().LIZIZ;
            if ((t2 instanceof TextContent) && (textContent = (TextContent) t2) != null) {
                text = textContent.getText();
            }
            c581250MkC = new C581250MkC(c581460MkXLJIILL, strLJIILLIIL, c581480MkZLJIIZILJ, strLJIJ, conversationId, text);
        }
        this.currentTipsData = c581250MkC;
        setState(new ALambdaS83S0110000_13(zCanShow, this, 5));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SmartAssistantCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        NoticeCellLogic noticeCellLogic = (NoticeCellLogic) getCellInteract().LJIJI(NoticeCellLogic.class);
        if (noticeCellLogic != null) {
            noticeCellLogic.setTipsForModify(this.currentTipsData);
        }
    }
}
