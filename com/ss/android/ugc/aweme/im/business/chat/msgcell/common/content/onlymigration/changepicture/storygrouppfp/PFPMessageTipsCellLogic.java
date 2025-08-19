package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp;

import X.C0MXR;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class PFPMessageTipsCellLogic extends AbsCellLogic<PFPMessageTipsState, PFPMessageTipsCellUI> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    public final void hideMessageTips() {
        setState(AFLambdaS367S0000000_13.get$arr$(99));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PFPMessageTipsCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }
}
