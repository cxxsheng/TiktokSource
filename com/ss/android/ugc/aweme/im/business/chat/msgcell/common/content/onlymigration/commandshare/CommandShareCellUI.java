package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commandshare;

import O.O;
import X.C05I4;
import X.C0FQE;
import X.C0MFG;
import X.C0MFH;
import X.C0MK4;
import X.C0MXR;
import X.C0MZ8;
import X.C1723450uqC;
import X.C1746200vQt;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C555440Ljf;
import X.InterfaceC559030LpS;
import X.InterfaceC581950MlK;
import Y.ACallableS0S2100000_1;
import Y.AContinuationS26S2100000_1;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commandshare.CommandShareCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommandShareContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class CommandShareCellUI extends AbsCellUI<CommandShareState> {
    public CommandShareContent content;
    public Message currentMessage;
    public TextView descTv;
    public InterfaceC559030LpS eventMapBuilder;
    public boolean isSelfMessage;
    public C0MK4 itemData;
    public RemoteImageView pictureIv;
    public TextView titleTv;
    public String mChatFromUserId = "";
    public String uid = "";
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final TextView getTitleTv() {
        return this.titleTv;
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

    public final int getTitleSrcId() {
        if (this.isSelfMessage) {
            return R.string.__res_0x7f113d5b;
        }
        return R.string.__res_0x7f113d59;
    }

    private final C0MK4 getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.command.CommandShareData");
        return (C0MK4) c0mxr;
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(CommandShareCellLogic.class);
        }
        return null;
    }

    private final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 23);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    public final void setTitleTv(TextView textView) {
        this.titleTv = textView;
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
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(MessageCellStyleHelper.LIZ(this.isSelfMessage).LJIIJ);
        }
    }

    public final void bindFromUser(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        final IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(C1723450uqC.LIZ().LJII(msg.getConversationId()), "CommandShareViewHolder-bindFromUser");
        if (iMUserLJIJJLI != null) {
            String uid = iMUserLJIJJLI.getUid();
            if (uid == null) {
                uid = "";
            }
            this.mChatFromUserId = uid;
        }
        final TextView textView = this.titleTv;
        if (textView != null) {
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0MIG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String displayName;
                    IMUser iMUser = iMUserLJIJJLI;
                    if (iMUser == null) {
                        displayName = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d30);
                        Intrinsics.checkNotNull(displayName);
                    } else {
                        displayName = iMUser.getDisplayName();
                        if (displayName == null) {
                            displayName = "";
                        }
                    }
                    CommandShareCellUI commandShareCellUI = this;
                    TextView textView2 = textView;
                    String string = C1740710vI2.LIZJ().getString(this.getTitleSrcId());
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    commandShareCellUI.hideMiddleString(textView2, displayName, string);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.pictureIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.tc8);
        this.titleTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.vz6);
        this.descTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.fw7);
        setOnClickListener();
    }

    private final void mobShow(CommandShareContent commandShareContent) {
        String str;
        String strLIZ;
        String strLIZ2;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_id", commandShareContent.getItemId());
        if (commandShareContent.isSendMsg()) {
            str = "receive";
        } else {
            str = "send";
        }
        c1849320y7D.LJJIFFI("user_type", str);
        if (commandShareContent.isSendMsg()) {
            strLIZ = this.mChatFromUserId;
        } else {
            strLIZ = C0FQE.LIZ();
            strLIZ.toString();
        }
        c1849320y7D.LJJIFFI("from_user_id", strLIZ);
        if (commandShareContent.isSendMsg()) {
            strLIZ2 = C0FQE.LIZ();
            strLIZ2.toString();
        } else {
            strLIZ2 = this.mChatFromUserId;
        }
        c1849320y7D.LJJIFFI("to_user_id", strLIZ2);
        this.eventMapBuilder = c1849320y7D;
        C1866710yZG.LJFF("token_video_card_show", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1a98, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((CommandShareState) c05i4, i, (List<? extends Object>) list);
    }

    public final void hideMiddleString(TextView textView, String str, String str2) {
        ImTask.callInBackground("CommandShareViewHolder_hideMiddleString", new ACallableS0S2100000_1(textView, str, str2, 0)).continueWith(new AContinuationS26S2100000_1(textView, str, str2, 0), Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(CommandShareState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MK4 c0mk4;
        UrlModel coverUrl;
        CellInteract cellInteractLIZ;
        NoticeCellLogic noticeCellLogic;
        List<C1746200vQt> listLJIIJJI;
        C1746200vQt c1746200vQt;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        String authorName = null;
        if (cellInteractLIZ2 != null) {
            c0mxr = cellInteractLIZ2.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MK4) {
            c0mk4 = (C0MK4) c0mxr;
        } else {
            c0mk4 = null;
        }
        this.itemData = c0mk4;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        updateContentBg(getCurrentMessage());
        CommandShareContent commandShareContent = (CommandShareContent) getItem().LIZIZ;
        C0MK4 c0mk42 = this.itemData;
        if (c0mk42 != null && (listLJIIJJI = c0mk42.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, this.pictureIv, null, null, null, false);
        } else {
            C555440Ljf c555440Ljf = new C555440Ljf(this.pictureIv);
            if (commandShareContent != null) {
                coverUrl = commandShareContent.getCoverUrl();
            } else {
                coverUrl = null;
            }
            c555440Ljf.LIZ.setUrlModel(coverUrl);
            c555440Ljf.LIZ("cause_CommandShareViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        TextView textView = this.descTv;
        if (textView != null) {
            if (commandShareContent != null) {
                authorName = commandShareContent.getAuthorName();
            }
            textView.setText(O.C("@", authorName));
        }
        bindFromUser(getItem().LIZ);
        if (commandShareContent != null) {
            mobShow(commandShareContent);
        }
        if (getItem().LIZ.getMsgStatus() == 3 && (cellInteractLIZ = getMHolderContext().LIZ()) != null && (noticeCellLogic = (NoticeCellLogic) cellInteractLIZ.LJIJI(NoticeCellLogic.class)) != null) {
            String string = getItemView().getContext().getString(R.string.__res_0x7f113d31);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            noticeCellLogic.setNotice(string);
        }
    }
}
