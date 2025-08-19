package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardargee;

import X.C0MXR;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class FlamePetSynopsisCardArgeeCellLogic extends BaseFlamePetSynopsisCardCellLogic<FlamePetSynopsisCardArgeeState, FlamePetSynopsisCardArgeeCellUI> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellLogic
    public C1704980uMP<C0MXR<? extends BaseContent>> getParam$streak_release() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellLogic, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS918S0100000_34(this, 785));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlamePetSynopsisCardArgeeCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }
}
