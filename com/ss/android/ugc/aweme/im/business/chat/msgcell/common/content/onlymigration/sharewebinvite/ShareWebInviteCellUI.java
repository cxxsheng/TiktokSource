package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharewebinvite;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MZ8;
import X.C1746200vQt;
import X.C555440Ljf;
import X.C571010MKy;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareWebInviteCellUI extends AbsCellUI<ShareWebInviteState> {
    public ShareWebContent content;
    public Message currentMessage;
    public DmtTextView descView;
    public RemoteImageView iconView;
    public RemoteImageView inviteImageView;
    public boolean isSelfMessage;
    public C571010MKy itemData;
    public final Lazy messageCardRequestManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 381));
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

    public final MessageCardRequestManager getMessageCardRequestManager() {
        return (MessageCardRequestManager) this.messageCardRequestManager$delegate.getValue();
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ShareWebInviteCellLogic.class);
        }
        return null;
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

    public final void initViewRefs(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.inviteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l7r);
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l7s);
        this.descView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l6__res_0x7f0a520c);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        initViewRefs(contentView);
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 52);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d193b, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareWebInviteState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareWebInviteState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C571010MKy c571010MKy;
        List<C1746200vQt> listLJIIJJI;
        C1746200vQt c1746200vQt;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C571010MKy) {
            c571010MKy = (C571010MKy) c0mxr;
        } else {
            c571010MKy = null;
        }
        this.itemData = c571010MKy;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        String.valueOf(getCurrentMessage().getSender());
        ShareWebContent shareWebContent = this.content;
        if (shareWebContent == null) {
            return;
        }
        DmtTextView dmtTextView = this.descView;
        if (dmtTextView != null) {
            dmtTextView.setText(shareWebContent.getActivityText());
        }
        C571010MKy c571010MKy2 = this.itemData;
        if (c571010MKy2 != null && (listLJIIJJI = c571010MKy2.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, this.inviteImageView, null, null, null, false);
        } else {
            C555440Ljf c555440Ljf = new C555440Ljf(this.inviteImageView);
            c555440Ljf.LIZ.LIZLLL = shareWebContent.getBigPicUrl();
            c555440Ljf.LIZ("cause_ShareWebInviteViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(this.iconView);
        c555440Ljf2.LIZ.LIZLLL = shareWebContent.getSmallIconUrl();
        c555440Ljf2.LIZ("cause_ShareWebInviteViewHolder2");
        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
    }
}
