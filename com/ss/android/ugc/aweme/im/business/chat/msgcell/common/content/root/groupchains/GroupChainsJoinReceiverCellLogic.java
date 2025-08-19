package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains;

import X.C1704980uMP;
import X.C571860MOf;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupChainsJoinReceiverCellLogic extends BaseGroupChainsJoinCellLogic<GroupChainsJoinReceiverUI> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.BaseGroupChainsJoinCellLogic
    public boolean isSender() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChainsJoinReceiverCellLogic(C1704980uMP<C571860MOf> cellParam) {
        super(cellParam);
        Intrinsics.checkNotNullParameter(cellParam, "cellParam");
    }
}
