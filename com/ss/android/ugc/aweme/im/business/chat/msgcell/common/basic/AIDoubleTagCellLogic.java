package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1705330uMy;
import X.C581680Mkt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AIDoubleTagCellLogic extends AbsCellLogic<AIDoubleTagState, AIDoubleTagCellUI> {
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
        setState(new ALambdaS897S0100000_13(this, 210));
    }

    public final AIDoubleTagState parseAIDoubleTagState() {
        C581680Mkt stateReference;
        AvatarState avatarState;
        AbsCellLogic absCellLogic = (AbsCellLogic) getCellInteract().LJIJI(AvatarCellLogic.class);
        if (absCellLogic != null && (stateReference = absCellLogic.getStateReference()) != null && (avatarState = (AvatarState) stateReference.LIZ) != null && avatarState.getVisibility() == 0 && C1705330uMy.LJFF(getSplitData().LIZ)) {
            String string = getContext().getString(R.string.__res_0x7f113b1b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return new AIDoubleTagState(true, string);
        }
        return new AIDoubleTagState(false, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AIDoubleTagCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        C581680Mkt stateReference;
        AvatarState avatarState;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        AbsCellLogic absCellLogic = (AbsCellLogic) getCellInteract().LJIJI(AvatarCellLogic.class);
        if (absCellLogic != null && (stateReference = absCellLogic.getStateReference()) != null && (avatarState = (AvatarState) stateReference.LIZ) != null && avatarState.getVisibility() == 0) {
            setState(new ALambdaS897S0100000_13(this, 211));
        } else {
            setState(AFLambdaS367S0000000_13.get$arr$(89));
        }
    }
}
