package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic;

import X.C0MXR;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class IncentiveChatPrivateReceiveCellLogic extends BaseIncentiveInviteCellLogic<IncentiveChatPrivateReceiveState, IncentiveChatPrivateReceiveCellUI> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellLogic
    public C1704980uMP<C0MXR<? extends BaseContent>> getParam$im_incentive_chat_impl_release() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellLogic, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS918S0100000_34(this, 762));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IncentiveChatPrivateReceiveCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }
}
