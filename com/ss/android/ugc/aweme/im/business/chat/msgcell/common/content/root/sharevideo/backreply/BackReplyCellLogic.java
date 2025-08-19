package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1731680v3T;
import X.C1732790v5G;
import X.C581270MkE;
import X.C581680Mkt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.GroupAIAtState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.GroupAIQuickAtCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.PetAIAtState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.PetAIQuickAtCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import java.util.List;
import kotlin.jvm.internal.ALambdaS23S0010000_13;
import kotlin.jvm.internal.ALambdaS83S0110000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BackReplyCellLogic extends AbsCellLogic<BackReplyState, BackReplyCellUI> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean showBackReply() {
        C581680Mkt stateReference;
        GroupAIAtState groupAIAtState;
        C581680Mkt stateReference2;
        PetAIAtState petAIAtState;
        C581680Mkt stateReference3;
        ReplyEmojiState replyEmojiState;
        String itemId;
        C581270MkE c581270MkEStyleConfigOverlay = getCellInteract().styleConfigOverlay();
        if (c581270MkEStyleConfigOverlay != null && c581270MkEStyleConfigOverlay.LIZLLL != null) {
            return false;
        }
        BaseContent baseContent = (BaseContent) getSplitData().LIZIZ;
        if ((baseContent instanceof ImBulletViewContent) && ((itemId = ((ImBulletViewContent) baseContent).getItemId()) == null || itemId.length() == 0 || !C1732790v5G.LJIIIIZZ(getCurrentMessage()))) {
            return false;
        }
        AbsCellLogic absCellLogic = (AbsCellLogic) getCellInteract().LJIJI(ReplyEmojiCellLogic.class);
        if (absCellLogic != null && (stateReference3 = absCellLogic.getStateReference()) != null && (replyEmojiState = (ReplyEmojiState) stateReference3.LIZ) != null && replyEmojiState.getShow()) {
            return false;
        }
        AbsCellLogic absCellLogic2 = (AbsCellLogic) getCellInteract().LJIJI(PetAIQuickAtCellLogic.class);
        if (absCellLogic2 != null && (stateReference2 = absCellLogic2.getStateReference()) != null && (petAIAtState = (PetAIAtState) stateReference2.LIZ) != null && petAIAtState.getShow()) {
            return false;
        }
        AbsCellLogic absCellLogic3 = (AbsCellLogic) getCellInteract().LJIJI(GroupAIQuickAtCellLogic.class);
        if (absCellLogic3 != null && (stateReference = absCellLogic3.getStateReference()) != null && (groupAIAtState = (GroupAIAtState) stateReference.LIZ) != null && groupAIAtState.getShow()) {
            return false;
        }
        return C1731680v3T.LJII(getCurrentMessage());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BackReplyCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS23S0010000_13(z, 17));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        setState(new ALambdaS83S0110000_13(this, showBackReply(), 3));
    }
}
