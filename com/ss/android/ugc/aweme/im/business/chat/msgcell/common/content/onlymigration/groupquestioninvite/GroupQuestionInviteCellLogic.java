package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupquestioninvite;

import X.C0MTJ;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupQuestionInviteCellLogic extends AbsCellLogic<GroupQuestionInviteState, GroupQuestionInviteCellUI> {
    public final C1704980uMP<C0MTJ> param;

    public final C1704980uMP<C0MTJ> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS897S0100000_13(this, 268));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MTJ getSplitData() {
        return (C0MTJ) this.param.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupQuestionInviteCellLogic(C1704980uMP<? extends C0MTJ> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }
}
