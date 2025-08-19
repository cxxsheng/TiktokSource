package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.cloudgameinvite;

import X.C05I4;
import X.C0MFH;
import X.C0MMB;
import X.C0MYS;
import X.C1B0S;
import X.C2234501CQz;
import X.C555440Ljf;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMCloudGameInviteContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.game.IMGameViewModel;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CloudGameInviteCellUI extends ShareBaseCellUI<CloudGameInviteState> {
    public IMCloudGameInviteContent currentContent;
    public IMGameViewModel gameViewModel;
    public RemoteImageView rivCover;
    public TextView tvStatus;
    public TextView tvTitle;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    private final void bindReceiver() {
        String title;
        TextView textView = this.tvTitle;
        if (textView != null) {
            IMCloudGameInviteContent iMCloudGameInviteContent = this.currentContent;
            if (iMCloudGameInviteContent != null) {
                title = iMCloudGameInviteContent.getTitle(false);
            } else {
                title = null;
            }
            textView.setText(title);
        }
    }

    private final void bindSender() {
        String title;
        TextView textView = this.tvTitle;
        if (textView != null) {
            IMCloudGameInviteContent iMCloudGameInviteContent = this.currentContent;
            if (iMCloudGameInviteContent != null) {
                title = iMCloudGameInviteContent.getTitle(true);
            } else {
                title = null;
            }
            textView.setText(title);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttachedToWindow() {
        /*
            r10 = this;
            super.onAttachedToWindow()
            java.lang.String r3 = "cloud_game_card_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.bytedance.im.core.model.Message r0 = r10.getCurrentMessage()
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper r1 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LIZ
            com.bytedance.im.core.model.Message r0 = r10.getCurrentMessage()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LJIILIIL(r0)
            if (r0 == 0) goto L3a
            java.lang.String r1 = "group"
        L23:
            java.lang.String r0 = "chat_type"
            r2.appendParam(r0, r1)
            java.util.Map r4 = r2.builder()
            java.lang.String r5 = "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.cloudgameinvite.CloudGameInviteCellUI"
            java.lang.String r6 = "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.cloudgameinvite.CloudGameInviteCellUI"
            java.lang.String r7 = "onAttachedToWindow"
            java.lang.String r8 = "()V"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
            return
        L3a:
            java.lang.String r1 = "private"
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.cloudgameinvite.CloudGameInviteCellUI.onAttachedToWindow():void");
    }

    private final String getStatusDesc(int i) throws Resources.NotFoundException {
        if (i == -2) {
            String string = ApplicationHolder.getResources().getString(R.string.__res_0x7f114a52);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = ApplicationHolder.getResources().getString(R.string.__res_0x7f1149cf);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public void updateContentBg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.updateContentBg(msg);
        Message currentMessage = getCurrentMessage();
        boolean z = false;
        if (currentMessage != null && currentMessage.isSelf()) {
            z = true;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(z);
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LJIIJJI));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._2bw_res_0x7f0ab855);
        this.tvStatus = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._2bs_res_0x7f0ab851);
        this.rivCover = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.v_y_res_0x7f0a921c);
        if (getItemView().getContext() instanceof FragmentActivity) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.gameViewModel = C0MMB.LIZ((FragmentActivity) context);
        }
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MLI
            /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
            @Override // X.C0MFH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.view.View r12, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r13) {
                /*
                    r11 = this;
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r0 = "sessionInfo"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.cloudgameinvite.CloudGameInviteCellUI r3 = r11.a
                    com.ss.android.ugc.aweme.im.sdk.chat.model.IMCloudGameInviteContent r1 = r3.currentContent
                    if (r1 == 0) goto L58
                    java.lang.String r0 = r1.getScheme()
                    if (r0 == 0) goto L58
                    java.lang.String r2 = r1.getScheme()
                    java.lang.String r1 = "cloud_game_invite"
                    java.lang.String r0 = "smart_router"
                    X.C1726060uuP.LIZJ(r2, r1, r0)
                    java.lang.String r4 = "cloud_game_card_click"
                    com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                    com.bytedance.im.core.model.Message r0 = r3.getCurrentMessage()
                    if (r0 == 0) goto L59
                    com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper r1 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LIZ
                    com.bytedance.im.core.model.Message r0 = r3.getCurrentMessage()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    r1.getClass()
                    boolean r1 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LJIILIIL(r0)
                    r0 = 1
                    if (r1 != r0) goto L59
                    java.lang.String r1 = "group"
                L42:
                    java.lang.String r0 = "chat_type"
                    r2.appendParam(r0, r1)
                    java.util.Map r5 = r2.builder()
                    java.lang.String r6 = "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.cloudgameinvite.CloudGameInviteCellUI"
                    java.lang.String r7 = "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.cloudgameinvite.CloudGameInviteCellUI$onViewCreated$1"
                    java.lang.String r8 = "onContentViewClick"
                    java.lang.String r9 = "(Landroid/view/View;Lcom/ss/android/ugc/aweme/im/sdk/chat/SessionInfo;)V"
                    java.lang.String r10 = "0"
                    com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
                L58:
                    return
                L59:
                    java.lang.String r1 = "private"
                    goto L42
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0MLI.LJI(android.view.View, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):void");
            }
        });
        getMHolderContext().LIZIZ(getAlphaAnimTouchHandle());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d195d, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((CloudGameInviteState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) {
        onBindState((CloudGameInviteState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    private final int getStatusDescColor(Context context, int i, boolean z) {
        if (i == -2) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, MessageCellStyleHelper.LIZ(z).LJIIL);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060180);
    }

    public void onBindState(CloudGameInviteState state, int i, List<? extends Object> payloads) {
        String conversationId;
        boolean z;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((CloudGameInviteCellUI) state, i, payloads);
        setCurrentMessage(state.getMsg());
        IMCloudGameInviteContent content = state.getContent();
        this.currentContent = content;
        if (content != null) {
            TextView textView = this.tvStatus;
            if (textView != null) {
                textView.setText(getStatusDesc(content.getUIStatus()));
            }
            TextView textView2 = this.tvStatus;
            if (textView2 != null) {
                Context context = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int uIStatus = content.getUIStatus();
                Message currentMessage = getCurrentMessage();
                if (currentMessage != null && currentMessage.isSelf()) {
                    z = true;
                } else {
                    z = false;
                }
                textView2.setTextColor(getStatusDescColor(context, uIStatus, z));
            }
            if (!TextUtils.isEmpty(content.getCoverImg())) {
                C555440Ljf c555440Ljf = new C555440Ljf(this.rivCover);
                c555440Ljf.LIZ.LIZLLL = content.getCoverImg();
                c555440Ljf.LIZ("cause_CloudGameInviteViewHolder");
                c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                Drawable drawable = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_ic_img_signin_defaultavatar);
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LJJIIZ = drawable;
                ImFrescoHelper.loadFresco(frescoLoadParams);
            }
            if (content.needUpdateStatus()) {
                C1B0S c1b0s = C1B0S.LIZ;
                Message currentMessage2 = getCurrentMessage();
                String uuid = null;
                if (currentMessage2 != null) {
                    conversationId = currentMessage2.getConversationId();
                } else {
                    conversationId = null;
                }
                Message currentMessage3 = getCurrentMessage();
                if (currentMessage3 != null) {
                    uuid = currentMessage3.getUuid();
                }
                String gameId = content.getGameId();
                String roomId = content.getRoomId();
                c1b0s.getClass();
                C1B0S.LIZ(conversationId, uuid, gameId, roomId);
            }
        }
        if (state.isSender()) {
            bindSender();
        } else {
            bindReceiver();
        }
    }
}
