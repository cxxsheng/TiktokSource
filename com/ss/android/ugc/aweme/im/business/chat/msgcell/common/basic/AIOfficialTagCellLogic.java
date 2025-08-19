package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1705330uMy;
import X.C1709040uSx;
import X.C581680Mkt;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AIOfficialTagCellLogic extends AbsCellLogic<AIOfficialTagState, AIOfficialTagCellUI> {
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
        setState(new ALambdaS918S0100000_34(this, 533));
    }

    public final AIOfficialTagState parseAIOfficialTagState() {
        C581680Mkt stateReference;
        AvatarState avatarState;
        AbsCellLogic absCellLogic = (AbsCellLogic) getCellInteract().LJIJI(AvatarCellLogic.class);
        if (absCellLogic != null && (stateReference = absCellLogic.getStateReference()) != null && (avatarState = (AvatarState) stateReference.LIZ) != null && avatarState.getVisibility() == 0) {
            Message msg = getSplitData().LIZ;
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (C1709040uSx.LIZLLL(msg) && !C1705330uMy.LJI(4, msg) && C1705330uMy.LIZIZ(4, msg)) {
                String string = getContext().getString(R.string.__res_0x7f11459d);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return new AIOfficialTagState(true, string);
            }
        }
        return new AIOfficialTagState(false, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AIOfficialTagCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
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
            setState(new ALambdaS918S0100000_34(this, 534));
        } else {
            setState(AFLambdaS392S0000000_34.get$arr$(138));
        }
    }
}
