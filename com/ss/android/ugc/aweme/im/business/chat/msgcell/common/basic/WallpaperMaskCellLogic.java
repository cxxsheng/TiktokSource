package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0MNR;
import X.C0MW4;
import X.C0MXR;
import X.C0MYW;
import X.C1704980uMP;
import X.C1748140vU1;
import X.C558280LoF;
import X.C572130MPg;
import X.C576350McI;
import X.C576390McM;
import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS23S0010000_13;
import kotlin.jvm.internal.ALambdaS83S0110000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WallpaperMaskCellLogic extends AbsCellLogic<WallpaperMaskState, WallpaperMaskCellUI> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final Lazy textOnceViewManager$delegate;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final C572130MPg getTextOnceViewManager() {
        return (C572130MPg) this.textOnceViewManager$delegate.getValue();
    }

    private final boolean isShareMerge() {
        if (getSessionInfo().getChatType() == 6) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        boolean z;
        if (!C558280LoF.LJFF(getSessionInfo().getConversationId()) && !getCellInteract().isWallpaperFinalSet()) {
            z = false;
        } else {
            z = true;
        }
        setState(new ALambdaS83S0110000_13(this, z, 1));
    }

    private final boolean isRefCellNeedShowWallMask() {
        StateHelper stateHelper = StateHelper.LIZ;
        Message currentMessage = getCurrentMessage();
        C572130MPg textOnceViewManager = getTextOnceViewManager();
        stateHelper.getClass();
        RefMsgHint refMsgHintLJIJI = StateHelper.LJIJI(currentMessage, textOnceViewManager);
        if (refMsgHintLJIJI == null) {
            return true;
        }
        switch (C576350McI.LIZ[C576390McM.LIZ(refMsgHintLJIJI).produce(refMsgHintLJIJI).ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                break;
            default:
                if ((getCellInteract() instanceof C0MW4) || (getCellInteract() instanceof C0MYW) || (getCellInteract() instanceof C0MNR)) {
                }
                break;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS83S0110000_13(this, z, 2));
    }

    public final void setMaskViewVisiblity(boolean z) {
        setState(new ALambdaS23S0010000_13(z, 11));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WallpaperMaskCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.textOnceViewManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 323));
    }

    public final boolean canShow(boolean z) {
        if (!isShareMerge() && isRefCellNeedShowWallMask() && getCellInteract().LJII(z)) {
            LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
            if (!ChatBubbleHelper.LIZIZ(getCurrentMessage())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
