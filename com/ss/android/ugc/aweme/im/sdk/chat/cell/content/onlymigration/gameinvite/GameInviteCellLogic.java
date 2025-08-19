package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.gameinvite;

import X.C1704980uMP;
import X.C575690MbE;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GameInviteCellLogic extends AbsCellLogic<GameInviteState, GameInviteCellUI> {
    public final C1704980uMP<C575690MbE> param;

    public final C1704980uMP<C575690MbE> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        super.asyncUpdateState();
        setState(new ALambdaS897S0100000_13(this, 497));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C575690MbE getSplitData() {
        return (C575690MbE) this.param.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameInviteCellLogic(C1704980uMP<C575690MbE> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }
}
