package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C0FQE;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1732790v5G;
import android.text.TextUtils;
import com.bytedance.im.core.utils.MsgExtKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS134S0101000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareAwemeShootCellLogic extends AbsCellLogic<ShareAwemeShootState, ShareAwemeShootCellUI> {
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
            setState(new ALambdaS134S0101000_34(anchorType, this, 13));
            return;
        }
        setState(new ALambdaS918S0100000_34(this, 610));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareAwemeShootCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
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

    public final boolean isAuthorSelf(ShareAwemeContent shareAwemeContent) {
        String user;
        if (shareAwemeContent != null) {
            user = shareAwemeContent.getUser();
        } else {
            user = null;
        }
        return TextUtils.equals(user, C0FQE.LIZ());
    }

    public final boolean needShowTag(ShareAwemeContent shareAwemeContent) {
        ShareAwemeContent.ContentAnchorInfo anchorInfo;
        ShareAwemeContent.ContentAnchorInfo anchorInfo2;
        String[] anchorId;
        String str;
        if (shareAwemeContent != null) {
            anchorInfo = shareAwemeContent.getAnchorInfo();
        } else {
            anchorInfo = null;
        }
        if (anchorInfo == null || (anchorInfo2 = shareAwemeContent.getAnchorInfo()) == null || (anchorId = anchorInfo2.getAnchorId()) == null || (str = (String) ArraysKt___ArraysKt.firstOrNull(anchorId)) == null || !IMExtensionsKt.isNonNullOrEmpty(str)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        InvalidCoverCellLogic invalidCoverCellLogic = (InvalidCoverCellLogic) getCellInteract().LJIJI(InvalidCoverCellLogic.class);
        if (invalidCoverCellLogic != null && !invalidCoverCellLogic.isCardValid()) {
            setState(new ALambdaS918S0100000_34(this, 611));
        }
    }
}
