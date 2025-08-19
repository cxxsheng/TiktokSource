package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupmilestonecard;

import X.C05I4;
import X.C0MXR;
import X.C1706680uP9;
import X.C1706690uPA;
import X.C1706710uPC;
import X.C573210MTk;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.im.infra.view.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.FansGroupMileStoneFanVbStyle2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.FansGroupMileStoneGroupOwnerVb;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.milestone.MileStoneViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.views.InterceptTouchRelativeLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class FansGroupMileStoneCardCellUI extends AbsCellUI<FansGroupMileStoneCardState> implements Observer<ChatRoomState> {
    public RemoteImageView avatarDecorIv;
    public ImageView closeIv;
    public FansGroupMileStoneContent content;
    public Message currentMessage;
    public DmtTextView groupOwnerNameTv;
    public boolean hasAdjustGroupNameTvWidth;
    public DmtTextView hintTv;
    public boolean isSelfMessage;
    public C573210MTk itemData;
    public SmartAvatarBorderView ivHeadView;
    public ConstraintLayout rootLayout;
    public DmtTextView titleTv;
    public C1706710uPC viewStubFansStyle1;
    public FansGroupMileStoneFanVbStyle2 viewStubFansStyle2;
    public FansGroupMileStoneGroupOwnerVb viewStubGroupOwner;
    public C1706690uPA viewStubIdentityTitle;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final void adjustGroupOwnerNameTvWidth() {
        DmtTextView dmtTextView;
        if (!this.hasAdjustGroupNameTvWidth && (dmtTextView = this.groupOwnerNameTv) != null) {
            TimonTransmit.android_view_View_post(dmtTextView, new Runnable() { // from class: X.0uPE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextPaint paint;
                    float fMeasureText;
                    DmtTextView dmtTextView2 = this.a.groupOwnerNameTv;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setVisibility(0);
                    }
                    DmtTextView dmtTextView3 = this.a.groupOwnerNameTv;
                    if (dmtTextView3 != null) {
                        paint = dmtTextView3.getPaint();
                    } else {
                        paint = null;
                    }
                    if (paint != null) {
                        fMeasureText = paint.measureText("@");
                        if (fMeasureText >= 0.0f) {
                        }
                        this.a.hasAdjustGroupNameTvWidth = true;
                    }
                    fMeasureText = 0.0f;
                    DmtTextView dmtTextView4 = this.a.groupOwnerNameTv;
                    if (dmtTextView4 != null) {
                        dmtTextView4.setMaxWidth(((int) fMeasureText) * 9);
                    }
                    this.a.hasAdjustGroupNameTvWidth = true;
                }
            });
        }
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(FansGroupMileStoneCardCellLogic.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        Message message;
        int type;
        C573210MTk c573210MTk;
        FansGroupMileStoneContent fansGroupMileStoneContent;
        super.onAttachedToWindow();
        List<Pair<Integer, String>> list = MileStoneViewModel.l;
        Context context = getItemView().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        MileStoneViewModel mileStoneViewModelLIZ = C1706680uP9.LIZ((FragmentActivity) context);
        C573210MTk c573210MTk2 = this.itemData;
        String mileStoneType4Log = null;
        if (c573210MTk2 != null) {
            message = c573210MTk2.LIZ;
            BaseContent baseContent = (BaseContent) c573210MTk2.LIZIZ;
            if (baseContent != null) {
                type = baseContent.getType();
            }
            c573210MTk = this.itemData;
            if (c573210MTk != null && (fansGroupMileStoneContent = (FansGroupMileStoneContent) c573210MTk.LIZIZ) != null) {
                mileStoneType4Log = fansGroupMileStoneContent.getMileStoneType4Log();
            }
            mileStoneViewModelLIZ.Yk1(type, message, mileStoneType4Log);
        }
        message = null;
        type = -1;
        c573210MTk = this.itemData;
        if (c573210MTk != null) {
            mileStoneType4Log = fansGroupMileStoneContent.getMileStoneType4Log();
        }
        mileStoneViewModelLIZ.Yk1(type, message, mileStoneType4Log);
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        onChatRoomStateChange(t2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    private final void onChatRoomStateChange(ChatRoomState chatRoomState) {
        InterceptTouchRelativeLayout interceptTouchRelativeLayout;
        boolean z;
        View mMyView = getMMyView();
        if ((mMyView instanceof InterceptTouchRelativeLayout) && (interceptTouchRelativeLayout = (InterceptTouchRelativeLayout) mMyView) != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchRelativeLayout.setIntercept(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) bindView(R.id.kda);
        this.ivHeadView = smartAvatarBorderView;
        if (smartAvatarBorderView != null) {
            smartAvatarBorderView.setBorderColor(R.color.__res_0x7f060ee1);
        }
        SmartAvatarBorderView smartAvatarBorderView2 = this.ivHeadView;
        if (smartAvatarBorderView2 != null) {
            smartAvatarBorderView2.setBorderWidth(5);
        }
        SmartAvatarBorderView smartAvatarBorderView3 = this.ivHeadView;
        if (smartAvatarBorderView3 != null && (hierarchy = smartAvatarBorderView3.getHierarchy()) != null) {
            hierarchy.setOverlayImage(ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_bg_msg_exp1_card_fans_group_invite_paw_circle));
        }
        this.closeIv = (ImageView) bindView(R.id.iv_close);
        this.titleTv = (DmtTextView) bindView(R.id.tv_title);
        this.groupOwnerNameTv = (DmtTextView) bindView(R.id._2dq_res_0x7f0ab89f);
        this.avatarDecorIv = (RemoteImageView) bindView(R.id.ml__res_0x7f0a5516);
        this.hintTv = (DmtTextView) bindView(R.id.tv_hint);
        this.rootLayout = (ConstraintLayout) bindView(R.id.dng);
        ViewStub viewStub = (ViewStub) bindView(R.id._4rj_res_0x7f0ac76b);
        Intrinsics.checkNotNull(viewStub);
        this.viewStubFansStyle1 = new C1706710uPC(viewStub);
        ViewStub viewStub2 = (ViewStub) bindView(R.id._4rk_res_0x7f0ac76c);
        Intrinsics.checkNotNull(viewStub2);
        this.viewStubFansStyle2 = new FansGroupMileStoneFanVbStyle2(viewStub2);
        ViewStub viewStub3 = (ViewStub) bindView(R.id._4ro_res_0x7f0ac770);
        Intrinsics.checkNotNull(viewStub3);
        this.viewStubGroupOwner = new FansGroupMileStoneGroupOwnerVb(viewStub3);
        ViewStub viewStub4 = (ViewStub) bindView(R.id._4rr_res_0x7f0ac773);
        Intrinsics.checkNotNull(viewStub4);
        this.viewStubIdentityTitle = new C1706690uPA(viewStub4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d17db, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bindCardContent(C573210MTk c573210MTk, IMMember iMMember) {
        UrlModel displayAvatar;
        boolean z;
        String nickName;
        FansGroupMileStoneContent fansGroupMileStoneContent;
        ViewGroup.LayoutParams layoutParams;
        String cardTitle;
        String nickName2;
        SmartAvatarBorderView smartAvatarBorderView = this.ivHeadView;
        String cardHint = null;
        if (iMMember != null) {
            displayAvatar = iMMember.getDisplayAvatar();
        } else {
            displayAvatar = null;
        }
        ImFrescoHelper.LIZ(smartAvatarBorderView, displayAvatar, "FansGroupMileStoneVH");
        BaseContent baseContent = (BaseContent) c573210MTk.LIZIZ;
        if (baseContent != null && baseContent.getType() == 99921) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1706710uPC c1706710uPC = this.viewStubFansStyle1;
            if (c1706710uPC != null) {
                c1706710uPC.setVisibility(0);
            }
            C1706710uPC c1706710uPC2 = this.viewStubFansStyle1;
            if (c1706710uPC2 != null) {
                T t2 = c573210MTk.LIZIZ;
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent");
                c1706710uPC2.LIZJ((FansGroupMileStoneContent) t2, c573210MTk.LIZ, iMMember);
            }
            DmtTextView dmtTextView = this.groupOwnerNameTv;
            if (dmtTextView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                if (iMMember != null) {
                    nickName2 = iMMember.getNickName();
                } else {
                    nickName2 = null;
                }
                sb.append(nickName2);
                dmtTextView.setText(StringBuilderCache.release(sb));
            }
            adjustGroupOwnerNameTvWidth();
        } else {
            BaseContent baseContent2 = (BaseContent) c573210MTk.LIZIZ;
            if (baseContent2 != null && baseContent2.getType() == 99922) {
                FansGroupMileStoneFanVbStyle2 fansGroupMileStoneFanVbStyle2 = this.viewStubFansStyle2;
                if (fansGroupMileStoneFanVbStyle2 != null) {
                    fansGroupMileStoneFanVbStyle2.setVisibility(0);
                }
                FansGroupMileStoneFanVbStyle2 fansGroupMileStoneFanVbStyle22 = this.viewStubFansStyle2;
                if (fansGroupMileStoneFanVbStyle22 != null) {
                    T t3 = c573210MTk.LIZIZ;
                    Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent");
                    fansGroupMileStoneFanVbStyle22.LIZJ((FansGroupMileStoneContent) t3, c573210MTk.LIZ);
                }
                DmtTextView dmtTextView2 = this.groupOwnerNameTv;
                if (dmtTextView2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('@');
                    if (iMMember != null) {
                        nickName = iMMember.getNickName();
                    } else {
                        nickName = null;
                    }
                    sb2.append(nickName);
                    dmtTextView2.setText(StringBuilderCache.release(sb2));
                }
                adjustGroupOwnerNameTvWidth();
            } else {
                BaseContent baseContent3 = (BaseContent) c573210MTk.LIZIZ;
                if (baseContent3 != null && baseContent3.getType() == 99923) {
                    FansGroupMileStoneGroupOwnerVb fansGroupMileStoneGroupOwnerVb = this.viewStubGroupOwner;
                    if (fansGroupMileStoneGroupOwnerVb != null) {
                        fansGroupMileStoneGroupOwnerVb.setVisibility(0);
                    }
                    FansGroupMileStoneGroupOwnerVb fansGroupMileStoneGroupOwnerVb2 = this.viewStubGroupOwner;
                    if (fansGroupMileStoneGroupOwnerVb2 != null) {
                        SessionInfo mSessionInfo = getMSessionInfo();
                        T t4 = c573210MTk.LIZIZ;
                        Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent");
                        fansGroupMileStoneGroupOwnerVb2.LIZJ(mSessionInfo, (FansGroupMileStoneContent) t4, c573210MTk.LIZ);
                    }
                    DmtTextView dmtTextView3 = this.groupOwnerNameTv;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setVisibility(8);
                    }
                }
            }
        }
        FansGroupMileStoneContent fansGroupMileStoneContent2 = (FansGroupMileStoneContent) c573210MTk.LIZIZ;
        if ((fansGroupMileStoneContent2 != null && fansGroupMileStoneContent2.getMileStoneType() == 4) || ((fansGroupMileStoneContent = (FansGroupMileStoneContent) c573210MTk.LIZIZ) != null && fansGroupMileStoneContent.getMileStoneType() == 5)) {
            C1706690uPA c1706690uPA = this.viewStubIdentityTitle;
            if (c1706690uPA != null) {
                c1706690uPA.setVisibility(0);
            }
            C1706690uPA c1706690uPA2 = this.viewStubIdentityTitle;
            if (c1706690uPA2 != null) {
                T t5 = c573210MTk.LIZIZ;
                Intrinsics.checkNotNull(t5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent");
                c1706690uPA2.LIZJ((FansGroupMileStoneContent) t5, c573210MTk.LIZ);
            }
        }
        FansGroupMileStoneContent fansGroupMileStoneContent3 = (FansGroupMileStoneContent) c573210MTk.LIZIZ;
        if (fansGroupMileStoneContent3 != null && fansGroupMileStoneContent3.getAvatarDecor() != null) {
            RemoteImageView remoteImageView = this.avatarDecorIv;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.avatarDecorIv);
            T t6 = c573210MTk.LIZIZ;
            Intrinsics.checkNotNull(t6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent");
            frescoLoadParams.setUrlModel(((FansGroupMileStoneContent) t6).getAvatarDecor());
            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
            frescoLoadParams.setCallerId("cause_FansGroupMileStoneVH");
            frescoLoadParams.LJJIIZ = ContextCompat.getDrawable(getItemView().getContext(), R.color.transparent);
            ImFrescoHelper.loadFresco(frescoLoadParams);
        } else {
            RemoteImageView remoteImageView2 = this.avatarDecorIv;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(8);
            }
            ConstraintLayout constraintLayout = this.rootLayout;
            if (constraintLayout != null) {
                layoutParams = constraintLayout.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = 0;
            ConstraintLayout constraintLayout2 = this.rootLayout;
            if (constraintLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams2);
            }
        }
        DmtTextView dmtTextView4 = this.titleTv;
        if (dmtTextView4 != null) {
            FansGroupMileStoneContent fansGroupMileStoneContent4 = (FansGroupMileStoneContent) c573210MTk.LIZIZ;
            if (fansGroupMileStoneContent4 != null) {
                cardTitle = fansGroupMileStoneContent4.getCardTitle();
            } else {
                cardTitle = null;
            }
            dmtTextView4.setText(cardTitle);
        }
        DmtTextView dmtTextView5 = this.hintTv;
        if (dmtTextView5 != null) {
            FansGroupMileStoneContent fansGroupMileStoneContent5 = (FansGroupMileStoneContent) c573210MTk.LIZIZ;
            if (fansGroupMileStoneContent5 != null) {
                cardHint = fansGroupMileStoneContent5.getCardHint();
            }
            dmtTextView5.setText(cardHint);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((FansGroupMileStoneCardState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(FansGroupMileStoneCardState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C573210MTk c573210MTk;
        String conversationId;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        String cardHint = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C573210MTk) {
            c573210MTk = (C573210MTk) c0mxr;
        } else {
            c573210MTk = null;
        }
        this.itemData = c573210MTk;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this);
        }
        ImageView imageView = this.closeIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2410));
        }
        DmtTextView dmtTextView = this.hintTv;
        if (dmtTextView != null) {
            FansGroupMileStoneContent fansGroupMileStoneContent = this.content;
            if (fansGroupMileStoneContent != null) {
                cardHint = fansGroupMileStoneContent.getCardHint();
            }
            dmtTextView.setText(cardHint);
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        SessionInfo mSessionInfo = getMSessionInfo();
        if (mSessionInfo == null || (conversationId = mSessionInfo.getConversationId()) == null) {
            conversationId = "";
        }
        GroupMemberManager.LJIIZILJ(conversationId, new ALambdaS897S0100000_13(this, 261));
    }
}
