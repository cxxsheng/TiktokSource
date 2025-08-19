package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C577300Mdp;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.MessageAdvTipsViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AdvTipsCellLogic extends AbsCellLogic<AdvTipsState, AdvTipsCellUI> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final MessageAdvTipsViewModel spamMsgViewModel;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS897S0100000_13(this, 364));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdvTipsCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.spamMsgViewModel = C577300Mdp.LIZ(getActivity());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        MessageAdvTipsViewModel messageAdvTipsViewModel = this.spamMsgViewModel;
        Message currentMessage = getCurrentMessage();
        SessionInfo sessionInfo = getSessionInfo();
        messageAdvTipsViewModel.getClass();
        if (MessageAdvTipsViewModel.Yk1(currentMessage, sessionInfo)) {
            this.spamMsgViewModel.al1(getCurrentMessage(), getCurrentMessage().getUuid());
        }
    }
}
