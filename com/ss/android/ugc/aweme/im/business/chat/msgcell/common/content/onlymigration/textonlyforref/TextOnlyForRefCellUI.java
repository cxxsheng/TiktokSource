package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textonlyforref;

import X.C05I4;
import X.C1705250uMq;
import X.C1709040uSx;
import X.C1710760uVj;
import X.C1723450uqC;
import X.C1729600v07;
import X.C1732790v5G;
import X.C1750010vX2;
import X.C1750020vX3;
import X.C20433414qf;
import X.C332801At;
import X.C539450Kyy;
import X.C575930Mbc;
import Y.AObjectS151S0100000_13;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.ImAddCardShowAndClickMobSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.utils.SystemContentExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TextOnlyForRefCellUI extends TextOnlyCellUI {
    public boolean hasReportShow;
    public final Lazy toUserId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 398));
    public final Observer<IMUser> userLiveDataObserver = new AObjectS151S0100000_13(this, 64);

    private final String getToUserId() {
        return (String) this.toUserId$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        SessionInfo sessionInfo;
        super.onDetachedFromWindow();
        TextOnlyState mState = getMState();
        if (mState != null) {
            sessionInfo = mState.getSessionInfo();
        } else {
            sessionInfo = null;
        }
        C575930Mbc.LJFF(sessionInfo, getItemView(), this.userLiveDataObserver);
    }

    public final String getToUserIdIfSingleChat() {
        String conversationId;
        StateHelper stateHelper = StateHelper.LIZ;
        Message lastMsg = getLastMsg();
        stateHelper.getClass();
        if (!StateHelper.LJIILIIL(lastMsg)) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            Message lastMsg2 = getLastMsg();
            if (lastMsg2 != null) {
                conversationId = lastMsg2.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            if (conversationLJII != null) {
                return ConversationExtKt.LJIL(conversationLJII);
            }
            return "";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        SessionInfo sessionInfo;
        super.onAttachedToWindow();
        Message lastMsg = getLastMsg();
        if (lastMsg == null || !C539450Kyy.LIZJ(lastMsg)) {
            Message lastMsg2 = getLastMsg();
            if (lastMsg2 == null) {
                return;
            }
            C1705250uMq.LIZJ(lastMsg2);
            if (ImAddCardShowAndClickMobSettings.LIZ()) {
                C1710760uVj.LIZ(getItemView().getContext()).LIZIZ(lastMsg2);
            }
        }
        this.hasReportShow = false;
        TextOnlyState mState = getMState();
        if (mState != null) {
            sessionInfo = mState.getSessionInfo();
        } else {
            sessionInfo = null;
        }
        C575930Mbc.LJ(sessionInfo, getItemView(), this.userLiveDataObserver, new ALambdaS844S0100000_13(this, 397));
    }

    public final void logChatShareVideo() {
        String str;
        BaseContent originalContent;
        String itemId;
        SessionInfo sessionInfo;
        BaseContent originalContent2;
        ShareAwemeContent.PoiTrackParams poiTrackParams;
        SessionInfo sessionInfo2;
        RefContent refContent;
        RefContent refContent2;
        boolean z = true;
        this.hasReportShow = true;
        Message lastMsg = getLastMsg();
        if (lastMsg == null) {
            return;
        }
        StateHelper.LIZ.getClass();
        if (StateHelper.LJIILIIL(lastMsg)) {
            str = "group";
        } else {
            str = "private";
        }
        String conversationId = lastMsg.getConversationId();
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ == null || !cellInteractLIZ.LIZIZ()) {
            z = false;
        }
        String toUserId = getToUserId();
        String strValueOf = String.valueOf(lastMsg.getMsgId());
        TextOnlyState mState = getMState();
        if (mState != null) {
            originalContent = mState.getOriginalContent();
        } else {
            originalContent = null;
        }
        if ((originalContent instanceof RefContent) && (refContent2 = (RefContent) originalContent) != null) {
            itemId = refContent2.getItemId();
        } else {
            itemId = null;
        }
        String strValueOf2 = String.valueOf(lastMsg.getSender());
        TextOnlyState mState2 = getMState();
        if (mState2 != null) {
            sessionInfo = mState2.getSessionInfo();
        } else {
            sessionInfo = null;
        }
        TextOnlyState mState3 = getMState();
        if (mState3 != null) {
            originalContent2 = mState3.getOriginalContent();
        } else {
            originalContent2 = null;
        }
        if ((originalContent2 instanceof RefContent) && (refContent = (RefContent) originalContent2) != null) {
            poiTrackParams = refContent.getPoiTrackParams();
        } else {
            poiTrackParams = null;
        }
        Boolean boolIsGraphicOrVideoSync = lastMsg.isGraphicOrVideoSync();
        Intrinsics.checkNotNullExpressionValue(boolIsGraphicOrVideoSync, "isGraphicOrVideoSync(...)");
        boolean zBooleanValue = boolIsGraphicOrVideoSync.booleanValue();
        String strLIZIZ = C575930Mbc.LIZIZ(lastMsg);
        boolean zContainsKey = lastMsg.getLocalExt().containsKey("l:story_mask_url");
        TextOnlyState mState4 = getMState();
        if (mState4 != null) {
            sessionInfo2 = mState4.getSessionInfo();
        } else {
            sessionInfo2 = null;
        }
        C1750010vX2.LIZ(new C1750020vX3("chat_video_share_show", str, "0", conversationId, "share_video", z, toUserId, strValueOf, itemId, strValueOf2, sessionInfo, poiTrackParams, "0", zBooleanValue, strLIZIZ, zContainsKey, C575930Mbc.LIZ(sessionInfo2), Boolean.valueOf(C575930Mbc.LIZLLL(lastMsg)), null, C1732790v5G.LIZJ(lastMsg), C1709040uSx.LJIILL(lastMsg), 3145728));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextOnlyState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public void onBindState(TextOnlyState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState(state, i, payloads);
        if (state.getOriginalContent() != null && C1729600v07.LJJIFFI(getLastMsg()) && !C332801At.LIZ().LIZLLL) {
            Message lastMsg = getLastMsg();
            Intrinsics.checkNotNull(lastMsg);
            SystemContentExtKt.LIZ(lastMsg);
        }
    }
}
