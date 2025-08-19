package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard;

import X.C05I4;
import X.C0MXR;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C577040MdP;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Message;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes29.dex */
public abstract class BaseFlamePetSynopsisCardCellUI<S extends BaseFlamePetSynopsisCardState> extends AbsCellUI<S> {
    public DuxTextView actionTv;
    public FlamePetSynopsisContent content;
    public Message currentMessage;
    public RemoteImageView headIv;
    public boolean isSelfMessage;
    public C577040MdP<? extends FlamePetSynopsisContent> itemData;
    public int petId;
    public DuxImageView rightArrow;
    public DuxTextView subTitleTv;
    public DuxTextView titleTv;
    public View vaildView;
    public final Lazy mMine$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 828));
    public String uid = "";

    public abstract String cardType();

    public abstract String getButtonText(FlamePetSynopsisContent flamePetSynopsisContent);

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public abstract void refreshStatus();

    public abstract void setActionBarClick();

    public void setContentViewClick() {
    }

    public abstract String showType();

    public abstract String status();

    public final DuxTextView getActionTv() {
        return this.actionTv;
    }

    public final FlamePetSynopsisContent getContent() {
        return this.content;
    }

    public final RemoteImageView getHeadIv() {
        return this.headIv;
    }

    public C577040MdP<? extends FlamePetSynopsisContent> getItemData() {
        return this.itemData;
    }

    public final int getPetId() {
        return this.petId;
    }

    public final DuxImageView getRightArrow() {
        return this.rightArrow;
    }

    public final DuxTextView getSubTitleTv() {
        return this.subTitleTv;
    }

    public final DuxTextView getTitleTv() {
        return this.titleTv;
    }

    public final String getUid() {
        return this.uid;
    }

    public final View getVaildView() {
        return this.vaildView;
    }

    public final boolean isSelfMessage() {
        return this.isSelfMessage;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final IMUser getMMine() {
        return (IMUser) this.mMine$delegate.getValue();
    }

    public C577040MdP<? extends FlamePetSynopsisContent> getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.BaseData<out com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent>");
        return (C577040MdP) c0mxr;
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(BaseFlamePetSynopsisCardCellLogic.class);
        }
        return null;
    }

    public final void mobShow() {
        String conversationId;
        IMUser singleChatFromUser;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("card_type", cardType());
        c1849320y7D.LJJIFFI("show_type", showType());
        SessionInfo mSessionInfo = getMSessionInfo();
        String uid = null;
        if (mSessionInfo != null) {
            conversationId = mSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        SessionInfo mSessionInfo2 = getMSessionInfo();
        if (mSessionInfo2 != null && (singleChatFromUser = mSessionInfo2.getSingleChatFromUser()) != null) {
            uid = singleChatFromUser.getUid();
        }
        c1849320y7D.LJJIFFI("to_user_id", uid);
        c1849320y7D.LJIL(this.petId, "pet_id");
        c1849320y7D.LJJIFFI("params_for_special", "douyin_social_game");
        c1849320y7D.LJJIFFI("status", status());
        C1866710yZG.LJFF("invite_streak_monster_chat_card_show", c1849320y7D.builder());
    }

    public final void setActionTv(DuxTextView duxTextView) {
        this.actionTv = duxTextView;
    }

    public final void setContent(FlamePetSynopsisContent flamePetSynopsisContent) {
        this.content = flamePetSynopsisContent;
    }

    public final void setHeadIv(RemoteImageView remoteImageView) {
        this.headIv = remoteImageView;
    }

    public void setItemData(C577040MdP<? extends FlamePetSynopsisContent> c577040MdP) {
        this.itemData = c577040MdP;
    }

    public final void setPetId(int i) {
        this.petId = i;
    }

    public final void setRightArrow(DuxImageView duxImageView) {
        this.rightArrow = duxImageView;
    }

    public final void setSelfMessage(boolean z) {
        this.isSelfMessage = z;
    }

    public final void setSubTitleTv(DuxTextView duxTextView) {
        this.subTitleTv = duxTextView;
    }

    public final void setTitleTv(DuxTextView duxTextView) {
        this.titleTv = duxTextView;
    }

    public final void setVaildView(View view) {
        this.vaildView = view;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    public final void mobClick(String str) {
        String conversationId;
        String uid;
        IMUser singleChatFromUser;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("card_type", cardType());
        c1849320y7D.LJJIFFI("show_type", showType());
        c1849320y7D.LJJIFFI("button_action", str);
        SessionInfo mSessionInfo = getMSessionInfo();
        CharSequence text = null;
        if (mSessionInfo != null) {
            conversationId = mSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        SessionInfo mSessionInfo2 = getMSessionInfo();
        if (mSessionInfo2 != null && (singleChatFromUser = mSessionInfo2.getSingleChatFromUser()) != null) {
            uid = singleChatFromUser.getUid();
        } else {
            uid = null;
        }
        c1849320y7D.LJJIFFI("to_user_id", uid);
        DuxTextView duxTextView = this.actionTv;
        if (duxTextView != null) {
            text = duxTextView.getText();
        }
        c1849320y7D.LJIILIIL(text, "button_name");
        c1849320y7D.LJJIFFI("params_for_special", "douyin_social_game");
        c1849320y7D.LJIL(this.petId, "pet_id");
        C1866710yZG.LJFF("invite_streak_monster_chat_card_click", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.titleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.l79);
        this.subTitleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.zcq);
        this.headIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.l66);
        this.actionTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.a2b);
        this.vaildView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._3_w_res_0x7f0ac454);
        this.rightArrow = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.tgh);
    }

    public final void setActionButtonColor(boolean z) {
        if (z) {
            DuxTextView duxTextView = this.actionTv;
            if (duxTextView != null) {
                duxTextView.setTextColor(-1);
            }
            DuxTextView duxTextView2 = this.actionTv;
            if (duxTextView2 != null) {
                duxTextView2.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg);
            }
            DuxTextView duxTextView3 = this.actionTv;
            if (duxTextView3 != null) {
                duxTextView3.setEnabled(true);
                return;
            }
            return;
        }
        DuxTextView duxTextView4 = this.actionTv;
        if (duxTextView4 != null) {
            duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView duxTextView5 = this.actionTv;
        if (duxTextView5 != null) {
            duxTextView5.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView duxTextView6 = this.actionTv;
        if (duxTextView6 == null) {
            return;
        }
        duxTextView6.setEnabled(false);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewInflate = LayoutInflater.from(context).inflate((XmlPullParser) null, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((BaseFlamePetSynopsisCardCellUI<S>) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(S state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C577040MdP<? extends FlamePetSynopsisContent> c577040MdP;
        int petId;
        String headUrl;
        RemoteImageView remoteImageView;
        String subTitle;
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        String title = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C577040MdP) {
            c577040MdP = (C577040MdP) c0mxr;
        } else {
            c577040MdP = null;
        }
        setItemData(c577040MdP);
        Message msg = state.getMsg();
        Intrinsics.checkNotNull(msg);
        setCurrentMessage(msg);
        this.content = state.getContent();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        refreshStatus();
        if (!getCurrentMessage().isSelf()) {
            FlamePetSynopsisContent flamePetSynopsisContent = (FlamePetSynopsisContent) getItem().LIZIZ;
            if (flamePetSynopsisContent != null) {
                title = flamePetSynopsisContent.getTitleReceiver();
            }
        } else {
            FlamePetSynopsisContent flamePetSynopsisContent2 = (FlamePetSynopsisContent) getItem().LIZIZ;
            if (flamePetSynopsisContent2 != null) {
                title = flamePetSynopsisContent2.getTitle();
            }
        }
        DuxTextView duxTextView2 = this.titleTv;
        if (duxTextView2 != null) {
            duxTextView2.setText(title);
        }
        FlamePetSynopsisContent flamePetSynopsisContent3 = (FlamePetSynopsisContent) getItem().LIZIZ;
        if (flamePetSynopsisContent3 != null && (subTitle = flamePetSynopsisContent3.getSubTitle()) != null && (duxTextView = this.subTitleTv) != null) {
            duxTextView.setText(subTitle);
        }
        FlamePetSynopsisContent flamePetSynopsisContent4 = (FlamePetSynopsisContent) getItem().LIZIZ;
        if (flamePetSynopsisContent4 != null) {
            petId = flamePetSynopsisContent4.getPetId();
        } else {
            petId = 0;
        }
        this.petId = petId;
        FlamePetSynopsisContent flamePetSynopsisContent5 = (FlamePetSynopsisContent) getItem().LIZIZ;
        if (flamePetSynopsisContent5 != null && (headUrl = flamePetSynopsisContent5.getHeadUrl()) != null && (remoteImageView = this.headIv) != null) {
            ImFrescoUtils.INSTANCE.bindImage(remoteImageView, headUrl, "BaseFlamePetSynopsisCardViewHolder");
        }
        String buttonText = getButtonText((FlamePetSynopsisContent) getItem().LIZIZ);
        DuxTextView duxTextView3 = this.actionTv;
        if (duxTextView3 != null) {
            duxTextView3.setText(buttonText);
        }
        setContentViewClick();
        setActionBarClick();
        if (!SystemNoticeMobHelper.LIZIZ(getCurrentMessage())) {
            mobShow();
        }
    }
}
