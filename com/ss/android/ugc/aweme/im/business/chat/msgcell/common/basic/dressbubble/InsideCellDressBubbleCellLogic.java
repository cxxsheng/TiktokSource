package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble;

import X.C0MXR;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class InsideCellDressBubbleCellLogic extends DressBubbleCellLogic<ContentDressBubbleCellUI> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressBubbleCellLogic, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return getParam().LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsideCellDressBubbleCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
    }
}
