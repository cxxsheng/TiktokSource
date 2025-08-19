package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.creatorbatchinvitefans;

import X.C05I4;
import X.C0FQE;
import X.C0MFG;
import X.C0MFH;
import X.C0MMT;
import X.C0MMV;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1740710vI2;
import X.C555440Ljf;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CreatorBatchManagementInviteFansContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CreatorBatchInviteFansCellUI extends AbsCellUI<CreatorBatchInviteFansState> {
    public static final C0MMV Companion = new Object() { // from class: X.0MMV
    };
    public CreatorBatchManagementInviteFansContent content;
    public AvatarImageView creatorAvatar;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C0MMT itemData;
    public IMUser localUser;
    public DmtTextView subTitleTextView;
    public DmtTextView titleTextView;
    public String uid = "";
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        super.onAttachedToWindow();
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

    private final C0MMT getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.CreatorBatchManagementInviteData");
        return (C0MMT) c0mxr;
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(CreatorBatchInviteFansCellLogic.class);
        }
        return null;
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 25);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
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

    private final void updateContentBg(Message message) {
        if (message == null) {
            return;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
        }
        DmtTextView dmtTextView = this.titleTextView;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
        }
        DmtTextView dmtTextView2 = this.subTitleTextView;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
        }
    }

    private final void bindUser(CreatorBatchManagementInviteFansContent creatorBatchManagementInviteFansContent) throws Resources.NotFoundException {
        String strValueOf;
        DmtTextView dmtTextView = this.titleTextView;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        DmtTextView dmtTextView2 = this.subTitleTextView;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(0);
        }
        DmtTextView dmtTextView3 = this.titleTextView;
        if (dmtTextView3 != null) {
            String title = creatorBatchManagementInviteFansContent.getTitle();
            if (title == null) {
                title = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113e2a);
                Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
            }
            dmtTextView3.setText(title);
        }
        if (creatorBatchManagementInviteFansContent.getGroupMemberCount() > 99999) {
            strValueOf = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114ac6);
        } else {
            strValueOf = String.valueOf(creatorBatchManagementInviteFansContent.getGroupMemberCount());
        }
        Intrinsics.checkNotNull(strValueOf);
        DmtTextView dmtTextView4 = this.subTitleTextView;
        if (dmtTextView4 != null) {
            dmtTextView4.setText(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113e29, String.valueOf(creatorBatchManagementInviteFansContent.getGroupCount()), strValueOf));
        }
        bindAvatar(creatorBatchManagementInviteFansContent);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.creatorAvatar = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.avatar);
        this.titleTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.title);
        this.subTitleTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.uvg);
        setOnClickListener();
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    private final void bindAvatar(CreatorBatchManagementInviteFansContent creatorBatchManagementInviteFansContent) {
        List<String> urlList;
        SessionInfo mSessionInfo;
        IMUser singleChatFromUser;
        IMUser singleChatFromUser2;
        String str = null;
        avatarThumb = null;
        UrlModel avatarThumb = null;
        str = null;
        if (!this.isSelfMessage && (mSessionInfo = getMSessionInfo()) != null && (singleChatFromUser = mSessionInfo.getSingleChatFromUser()) != null && singleChatFromUser.getAvatarThumb() != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(this.creatorAvatar);
            SessionInfo mSessionInfo2 = getMSessionInfo();
            if (mSessionInfo2 != null && (singleChatFromUser2 = mSessionInfo2.getSingleChatFromUser()) != null) {
                avatarThumb = singleChatFromUser2.getAvatarThumb();
            }
            c555440Ljf.LIZ.setUrlModel(avatarThumb);
            c555440Ljf.LIZ("cause_CreatorBatchInviteFansViewHolder1");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            return;
        }
        if (this.isSelfMessage) {
            C555440Ljf c555440Ljf2 = new C555440Ljf(this.creatorAvatar);
            UrlModel avatarThumb2 = C0FQE.LIZIZ().getAvatarThumb();
            if (avatarThumb2 != null && (urlList = avatarThumb2.getUrlList()) != null) {
                str = urlList.get(0);
            }
            FrescoLoadParams frescoLoadParams = c555440Ljf2.LIZ;
            frescoLoadParams.LIZLLL = str;
            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf2.LIZ("cause_CreatorBatchInviteFansViewHolder2");
            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
            return;
        }
        String userAvatar = creatorBatchManagementInviteFansContent.getUserAvatar();
        if (userAvatar != null && userAvatar.length() > 0) {
            C555440Ljf c555440Ljf3 = new C555440Ljf(this.creatorAvatar);
            c555440Ljf3.LIZ.LIZLLL = creatorBatchManagementInviteFansContent.getUserAvatar();
            c555440Ljf3.LIZ("cause_CreatorBatchInviteFansViewHolder3");
            c555440Ljf3.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
            return;
        }
        C555440Ljf c555440Ljf4 = new C555440Ljf(this.creatorAvatar);
        c555440Ljf4.LIZ.LJ = R.drawable.im_ic_img_signin_defaultavatar;
        c555440Ljf4.LIZ("cause_CreatorBatchInviteFansViewHolder4");
        ImFrescoHelper.loadFresco(c555440Ljf4.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d194c, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((CreatorBatchInviteFansState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(CreatorBatchInviteFansState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C0MMT c0mmt = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C0MMT) {
            c0mmt = (C0MMT) obj;
        }
        this.itemData = c0mmt;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        updateContentBg(getCurrentMessage());
        CreatorBatchManagementInviteFansContent creatorBatchManagementInviteFansContent = (CreatorBatchManagementInviteFansContent) getItem().LIZIZ;
        if (creatorBatchManagementInviteFansContent != null) {
            bindUser(creatorBatchManagementInviteFansContent);
        }
    }
}
