package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C0MXR;
import X.C1704980uMP;
import X.C1732790v5G;
import com.bytedance.im.core.utils.MsgExtKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import kotlin.jvm.internal.ALambdaS134S0101000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareAwemeCommerceCellLogic extends AbsCellLogic<ShareAwemeCommerceState, ShareAwemeCommerceCellUI> {
    public final ShareAwemeContent content;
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
        int anchorType;
        ShareAwemeContent.ContentAnchorInfo anchorInfo;
        if (C1732790v5G.LJIIIIZZ(getCurrentMessage()) && !MsgExtKt.LIZIZ(getCurrentMessage())) {
            ShareAwemeContent shareAwemeContent = this.content;
            if (shareAwemeContent != null && (anchorInfo = shareAwemeContent.getAnchorInfo()) != null) {
                anchorType = anchorInfo.getAnchorType();
            } else {
                anchorType = Integer.MIN_VALUE;
            }
            setState(new ALambdaS134S0101000_34(anchorType, this, 12));
            return;
        }
        setState(new ALambdaS918S0100000_34(this, 609));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareAwemeCommerceCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        ShareAwemeContent shareAwemeContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof ShareAwemeContent) {
            shareAwemeContent = (ShareAwemeContent) t2;
        } else {
            shareAwemeContent = null;
        }
        this.content = shareAwemeContent;
    }
}
