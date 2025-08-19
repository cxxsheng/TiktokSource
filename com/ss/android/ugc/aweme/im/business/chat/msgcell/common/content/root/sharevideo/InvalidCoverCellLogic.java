package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C0MC4;
import X.C0MC5;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1729600v07;
import X.C1732790v5G;
import X.C1732910v5S;
import X.C2423811Jns;
import X.C581680Mkt;
import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardState;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImChatRoomInvaildAddLogSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS102S0110000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class InvalidCoverCellLogic extends AbsCellLogic<InvalidCoverState, InvalidCoverCellUI> {
    public boolean lastValid;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final int getBackgroundRes(boolean z) {
        return z ? R.drawable.im_bg_msg_card_wallpaper_mask : R.drawable.im_bg_msg_aweme_invalid_ui_opt_v2;
    }

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    public final boolean isCardValid() {
        return this.lastValid;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS918S0100000_34(this, 603));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InvalidCoverState resolveState() {
        Integer numValueOf;
        boolean z;
        C581680Mkt stateReference;
        BulletCardState bulletCardState;
        boolean zCardValid = cardValid(getCurrentMessage(), (BaseContent) getSplitData().LIZIZ);
        int backgroundRes = getBackgroundRes(getCellInteract().isWallpaperFinalSet());
        AbsCellLogic absCellLogic = (AbsCellLogic) getCellInteract().LJIJI(BulletCardCellLogic.class);
        if (absCellLogic != null && (stateReference = absCellLogic.getStateReference()) != null && (bulletCardState = (BulletCardState) stateReference.LIZ) != null) {
            numValueOf = Integer.valueOf(bulletCardState.getWidth());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            z = true;
        } else {
            z = false;
        }
        if (zCardValid) {
            return new InvalidCoverState(true, "", "", backgroundRes, numValueOf, z);
        }
        Pair pairLJ = C1732910v5S.LJ(getContext(), getCurrentMessage(), (BaseContent) getSplitData().LIZIZ);
        return new InvalidCoverState(false, (CharSequence) pairLJ.getFirst(), (CharSequence) pairLJ.getSecond(), backgroundRes, numValueOf, z);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS102S0110000_34(this, z, 10));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InvalidCoverCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.lastValid = true;
    }

    private final boolean cardValid(Message message, BaseContent baseContent) {
        if (message.getMsgType() == 102) {
            LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
            return C0MC4.LIZ(message, baseContent);
        }
        boolean zLJIIIIZZ = C1732790v5G.LJIIIIZZ(message);
        if (!((Boolean) ABImChatRoomInvaildAddLogSetting.LIZ.getValue()).booleanValue() || zLJIIIIZZ) {
            return zLJIIIIZZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme in chatRoom invaild conversationId ");
        sb.append(message.getConversationId());
        sb.append(" state");
        C1732790v5G.LIZ.getClass();
        sb.append(C1732790v5G.LIZIZ(message));
        sb.append(" aid");
        sb.append(C1729600v07.LJIIIIZZ(message));
        sb.append("  localState ");
        sb.append(message.getLocalExt().get("l:aweme_state"));
        IMLog.i(StringBuilderCache.release(sb));
        return zLJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        InvalidCoverState invalidCoverStateResolveState = resolveState();
        if (this.lastValid != invalidCoverStateResolveState.getContentValid()) {
            setState(new ALambdaS918S0100000_34(invalidCoverStateResolveState, 604));
        }
        this.lastValid = invalidCoverStateResolveState.getContentValid();
    }
}
