package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardargee;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C1703840uKZ;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1747640vTD;
import X.C1747740vTN;
import X.C1747780vTR;
import X.C1748100vTx;
import X.C20433414qf;
import X.C577040MdP;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FlamePetSynopsisCardArgeeCellUI extends BaseFlamePetSynopsisCardCellUI<FlamePetSynopsisCardArgeeState> {
    public static final C1747780vTR Companion = new Object() { // from class: X.0vTR
    };
    public int status;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public String cardType() {
        return "invite_success";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public void setActionBarClick() {
    }

    public final int getStatus() {
        return this.status;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public String showType() {
        if (isSelfMessage()) {
            return "invitee";
        }
        return "inviter";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public String status() {
        if (this.status == 0) {
            return "accepted";
        }
        return "invalid";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public void setContentViewClick() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS971S0100000_34 aLambdaS971S0100000_34 = new ALambdaS971S0100000_34(this, 42);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS971S0100000_34));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public void refreshStatus() {
        String conversationId;
        String conversationId2;
        boolean zAreEqual;
        String strLIZ;
        String content;
        String string;
        String str = getCurrentMessage().getExt().get("a:pet_elf_invite_accept");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo mSessionInfo = getMSessionInfo();
        String string2 = null;
        if (mSessionInfo != null) {
            conversationId = mSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        boolean zLIZLLL = C1747740vTN.LIZLLL(conversationLJII, 3);
        C1747780vTR c1747780vTR = Companion;
        Message currentMessage = getCurrentMessage();
        c1747780vTR.getClass();
        C20433414qf c20433414qfLIZ2 = C1723450uqC.LIZ();
        if (currentMessage != null) {
            conversationId2 = currentMessage.getConversationId();
        } else {
            conversationId2 = null;
        }
        Conversation conversationLJII2 = c20433414qfLIZ2.LJII(conversationId2);
        int i = 1;
        if (conversationLJII2 != null && (strLIZ = C1747640vTD.LIZ(conversationLJII2)) != null && (!Intrinsics.areEqual(strLIZ, "0"))) {
            if (currentMessage != null) {
                content = currentMessage.getContent();
            } else {
                content = null;
            }
            FlamePetSynopsisContent flamePetSynopsisContent = (FlamePetSynopsisContent) GsonUtil.LJII(FlamePetSynopsisContent.class, content);
            if (flamePetSynopsisContent != null) {
                string = Integer.valueOf(flamePetSynopsisContent.getPetId()).toString();
            } else {
                string = null;
            }
            IMModuleTag iMModuleTag = IMModuleTag.STREAK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FlamePetSynopsisCardArgeeViewHolder isSamePet convPetId");
            sb.append(strLIZ);
            sb.append(" msgPetId");
            sb.append(string);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            zAreEqual = Intrinsics.areEqual(strLIZ, string);
        } else {
            zAreEqual = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("msgPetElfInviteAccept");
        sb2.append(str);
        sb2.append(" isInvaild");
        sb2.append(zLIZLLL);
        sb2.append(" isSamePet ");
        sb2.append(zAreEqual);
        String strRelease = StringBuilderCache.release(sb2);
        if (conversationLJII != null) {
            string2 = Long.valueOf(conversationLJII.getConversationShortId()).toString();
        }
        IMLog.i(C1748100vTx.LIZ(strRelease, "invite_card", string2, String.valueOf(getCurrentMessage().getMsgId()), "FlamePetSynopsisCardArgeeViewHolder.kt", "didShow", "邀请卡片展示", 2));
        if (!zLIZLLL && !Intrinsics.areEqual(str, "2") && zAreEqual) {
            i = 0;
        }
        this.status = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public String getButtonText(FlamePetSynopsisContent flamePetSynopsisContent) {
        DuxImageView rightArrow = getRightArrow();
        if (rightArrow != null) {
            rightArrow.setVisibility(8);
        }
        int i = this.status;
        if (i != 0) {
            if (i != 1) {
                return "";
            }
            View vaildView = getVaildView();
            if (vaildView != null) {
                vaildView.setEnabled(false);
            }
            setActionButtonColor(false);
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114620);
            Intrinsics.checkNotNull(string);
            return string;
        }
        View vaildView2 = getVaildView();
        if (vaildView2 != null) {
            vaildView2.setEnabled(true);
        }
        setActionButtonColor(true);
        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114622);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1997, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public /* bridge */ /* synthetic */ void onBindState(BaseFlamePetSynopsisCardState baseFlamePetSynopsisCardState, int i, List list) {
        onBindState((FlamePetSynopsisCardArgeeState) baseFlamePetSynopsisCardState, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((FlamePetSynopsisCardArgeeState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(FlamePetSynopsisCardArgeeState state, int i, List<? extends Object> payloads) {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((FlamePetSynopsisCardArgeeCellUI) state, i, payloads);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C577040MdP<? extends FlamePetSynopsisContent> c577040MdP = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C1703840uKZ) {
            c577040MdP = (C577040MdP) obj;
        }
        setItemData(c577040MdP);
        Message msg = state.getMsg();
        Intrinsics.checkNotNull(msg);
        setCurrentMessage(msg);
        setContent(state.getContent());
        setSelfMessage(getCurrentMessage().isSelf());
    }
}
