package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.gameinvite2;

import X.C05I4;
import X.C0MFH;
import X.C0MMB;
import X.C0MMI;
import X.C0MYS;
import X.C1746200vQt;
import X.C1B0S;
import X.C2234501CQz;
import X.C555440Ljf;
import android.content.Context;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteV2Content;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.game.IMGameViewModel;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareGameInviteV2CellUI extends ShareBaseCellUI<ShareGameInviteV2State> {
    public IMGameInviteV2Content currentContent;
    public IMGameViewModel gameViewModel;
    public RemoteImageView rivCover;
    public TextView tvStatus;
    public TextView tvTitle;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    private final void bindReceiver() {
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(ApplicationHolder.getResources().getString(R.string.__res_0x7f11402b));
        }
    }

    private final void bindSender() {
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(ApplicationHolder.getResources().getString(R.string.__res_0x7f11402d));
        }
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
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0LnR
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                IMGameInviteV2Content iMGameInviteV2Content = this.a.currentContent;
                if (iMGameInviteV2Content != null && iMGameInviteV2Content.getScheme() != null && 2 != iMGameInviteV2Content.getStatus()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iMGameInviteV2Content.getScheme());
                    sb.append("&from=chat_game_card");
                    C1726060uuP.LIZJ(StringBuilderCache.release(sb), "game_invite_v2", "smart_router");
                }
            }
        });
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
        onBindState((ShareGameInviteV2State) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) {
        onBindState((ShareGameInviteV2State) shareBaseCellState, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareGameInviteV2State state, int i, List<? extends Object> payloads) {
        String conversationId;
        boolean z;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((ShareGameInviteV2CellUI) state, i, payloads);
        setCurrentMessage(state.getMsg());
        IMGameInviteV2Content content = state.getContent();
        this.currentContent = content;
        if (content != null) {
            TextView textView = this.tvStatus;
            if (textView != null) {
                textView.setText(C0MMI.LIZ(content.getStatus()));
            }
            TextView textView2 = this.tvStatus;
            if (textView2 != null) {
                Context context = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int status = content.getStatus();
                Message currentMessage = getCurrentMessage();
                if (currentMessage != null && currentMessage.isSelf()) {
                    z = true;
                } else {
                    z = false;
                }
                textView2.setTextColor(C0MMI.LIZIZ(context, status, z));
            }
            C1746200vQt preLoadPicData = state.getPreLoadPicData();
            if (preLoadPicData != null) {
                ImFrescoHelper.LJIIIZ(preLoadPicData, this.rivCover, null, ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_ic_img_signin_defaultavatar), null, false);
            } else if (!TextUtils.isEmpty(content.getCoverImg())) {
                C555440Ljf c555440Ljf = new C555440Ljf(this.rivCover);
                String coverImg = content.getCoverImg();
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = coverImg;
                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                c555440Ljf.LIZ("cause_GameInviteV2ViewHolder");
                Drawable drawable = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_ic_img_signin_defaultavatar);
                FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
                frescoLoadParams2.LJJIIZ = drawable;
                ImFrescoHelper.loadFresco(frescoLoadParams2);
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
                String roomInfo = content.getRoomInfo();
                c1b0s.getClass();
                C1B0S.LIZLLL(conversationId, uuid, roomInfo);
            }
        }
        if (state.isSender()) {
            bindSender();
        } else {
            bindReceiver();
        }
    }
}
