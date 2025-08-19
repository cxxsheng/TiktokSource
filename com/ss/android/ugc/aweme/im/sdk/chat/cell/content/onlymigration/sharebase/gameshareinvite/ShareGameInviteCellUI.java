package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.gameshareinvite;

import X.C05I4;
import X.C0MFH;
import X.C0MYS;
import X.C19518611Hx;
import X.C20456814uR;
import X.C20461614vD;
import X.C2234501CQz;
import X.C555440Ljf;
import Y.AConsumerS121S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Message;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGameInviteShareConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.gameshareinvite.ShareGameInviteCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.OpenPlatformSchemaUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ShareGameInviteCellUI extends ShareBaseCellUI<ShareGameInviteState> {
    public IMGameShareInviteContent currentContent;
    public RemoteImageView imgCover;
    public Disposable jumpDispose;
    public TextView tvDescription;
    public TextView tvTitle;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        logShowEvent();
    }

    private final void bindReceiver() {
        String title;
        TextView textView = this.tvTitle;
        if (textView != null) {
            IMGameShareInviteContent iMGameShareInviteContent = this.currentContent;
            if (iMGameShareInviteContent != null) {
                title = iMGameShareInviteContent.getTitle(false);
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
            IMGameShareInviteContent iMGameShareInviteContent = this.currentContent;
            if (iMGameShareInviteContent != null) {
                title = iMGameShareInviteContent.getTitle(true);
            } else {
                title = null;
            }
            textView.setText(title);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.jumpDispose;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.jumpDispose;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.jumpDispose = null;
        }
    }

    private final String getContentDescription() {
        IMGameShareInviteContent iMGameShareInviteContent = this.currentContent;
        if (iMGameShareInviteContent != null) {
            if (iMGameShareInviteContent.getShouldCheckAppExists() && !ToolUtils.isInstalledApp(getItemView().getContext(), iMGameShareInviteContent.getPackageName())) {
                String string = getItemView().getContext().getString(R.string.__res_0x7f114026);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            return iMGameShareInviteContent.getDescription();
        }
        String strLIZLLL = ImGameInviteShareConfig.LIZ().LIZLLL();
        if (strLIZLLL == null) {
            return "";
        }
        return strLIZLLL;
    }

    private final void logShowEvent() {
        IMGameShareInviteContent iMGameShareInviteContent;
        String str;
        String str2;
        Message currentMessage = getCurrentMessage();
        if ((currentMessage == null || !currentMessage.isSelf()) && (iMGameShareInviteContent = this.currentContent) != null) {
            boolean zIsInstalledApp = ToolUtils.isInstalledApp(getItemView().getContext(), iMGameShareInviteContent.getPackageName());
            if (iMGameShareInviteContent.getSchemeDomain() == IMGameShareInviteContent.SchemeDomain.OUTSTATION.getValue() && !zIsInstalledApp) {
                str = "download";
            } else if (iMGameShareInviteContent.getRoomStatus() == IMGameShareInviteContent.RoomStatus.ACCESSIBLE.getValue()) {
                str = "available";
            } else {
                str = "unavailable";
            }
            Message currentMessage2 = getCurrentMessage();
            if (currentMessage2 != null && C20456814uR.LIZIZ(currentMessage2)) {
                str2 = "group";
            } else {
                str2 = "private";
            }
            logGameInviteCardShow(str, str2, iMGameShareInviteContent, "game_invite");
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
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZ.LJIIJJI));
        }
    }

    public final void clickCard(IMGameShareInviteContent iMGameShareInviteContent) {
        String localExtValue;
        if (iMGameShareInviteContent.getRoomStatus() == IMGameShareInviteContent.RoomStatus.INVALID.getValue()) {
            Message currentMessage = getCurrentMessage();
            if (currentMessage != null) {
                localExtValue = currentMessage.getLocalExtValue("l:game_toast_info");
            } else {
                localExtValue = null;
            }
            if (!TextUtils.isEmpty(localExtValue)) {
                DmtToast.makeNeutralToast(getItemView().getContext(), localExtValue).show();
            }
            logClickEvent(IMGameShareInviteContent.JumpGameResult.INTERCEPT.getValue());
            return;
        }
        List<String> list = OpenPlatformSchemaUtils.LIZ;
        Context context = getItemView().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        this.jumpDispose = OpenPlatformSchemaUtils.LIZ((Activity) context, iMGameShareInviteContent).onErrorResumeNext(Observable.empty()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 795), 90));
    }

    public final void logClickEvent(int i) {
        IMGameShareInviteContent iMGameShareInviteContent;
        String str;
        String str2;
        Message currentMessage = getCurrentMessage();
        if ((currentMessage == null || !currentMessage.isSelf()) && (iMGameShareInviteContent = this.currentContent) != null) {
            if (i == IMGameShareInviteContent.JumpGameResult.PULLSTATION.getValue()) {
                str = "download";
            } else if (i == IMGameShareInviteContent.JumpGameResult.SUCCESS.getValue()) {
                str = "inflow_success";
            } else if (i == IMGameShareInviteContent.JumpGameResult.INNER.getValue()) {
                str = "inner";
            } else if (i == IMGameShareInviteContent.JumpGameResult.INTERCEPT.getValue()) {
                str = "intercept";
            } else {
                str = "inflow_fail";
            }
            Message currentMessage2 = getCurrentMessage();
            if (currentMessage2 != null && C20456814uR.LIZIZ(currentMessage2)) {
                str2 = "group";
            } else {
                str2 = "private";
            }
            logGameInviteCardClick(str, str2, iMGameShareInviteContent, "game_invite");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._2bw_res_0x7f0ab855);
        this.imgCover = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.v_y_res_0x7f0a921c);
        this.tvDescription = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._2bs_res_0x7f0ab851);
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0uPK
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                ShareGameInviteCellUI shareGameInviteCellUI = this.a;
                IMGameShareInviteContent iMGameShareInviteContent = shareGameInviteCellUI.currentContent;
                if (iMGameShareInviteContent != null) {
                    shareGameInviteCellUI.clickCard(iMGameShareInviteContent);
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

    private final int getDescriptionColor(Context context, boolean z) {
        Integer numValueOf;
        IMGameShareInviteContent iMGameShareInviteContent = this.currentContent;
        if (iMGameShareInviteContent != null) {
            numValueOf = Integer.valueOf(iMGameShareInviteContent.getRoomStatus());
        } else {
            numValueOf = null;
        }
        int value = IMGameShareInviteContent.RoomStatus.ACCESSIBLE.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061053);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, MessageCellStyleHelper.LIZ(z).LJIIL);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareGameInviteState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) {
        onBindState((ShareGameInviteState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareGameInviteState state, int i, List<? extends Object> payloads) {
        Long lValueOf;
        String uuid;
        Long lValueOf2;
        boolean z;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((ShareGameInviteCellUI) state, i, payloads);
        setCurrentMessage(state.getMsg());
        IMGameShareInviteContent content = state.getContent();
        this.currentContent = content;
        if (content != null) {
            TextView textView = this.tvDescription;
            if (textView != null) {
                textView.setText(getContentDescription());
            }
            TextView textView2 = this.tvDescription;
            if (textView2 != null) {
                Context context = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Message currentMessage = getCurrentMessage();
                if (currentMessage != null && currentMessage.isSelf()) {
                    z = true;
                } else {
                    z = false;
                }
                textView2.setTextColor(getDescriptionColor(context, z));
            }
            if (!TextUtils.isEmpty(content.getCoverUrl())) {
                C555440Ljf c555440Ljf = new C555440Ljf(this.imgCover);
                String coverUrl = content.getCoverUrl();
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = coverUrl;
                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                c555440Ljf.LIZ("cause_GameShareInviteViewHolder1");
                Drawable drawable = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_ic_game_invite);
                FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
                frescoLoadParams2.LJJIIZ = drawable;
                ImFrescoHelper.loadFresco(frescoLoadParams2);
            } else {
                C555440Ljf c555440Ljf2 = new C555440Ljf(this.imgCover);
                c555440Ljf2.LIZ.LJ = R.drawable.im_msg_game_default;
                c555440Ljf2.LIZ("cause_GameShareInviteViewHolder2");
                ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
            }
            if (content.needUpdateDescription()) {
                LruCache<Long, C19518611Hx> lruCache = C20461614vD.LIZ;
                Message currentMessage2 = getCurrentMessage();
                String conversationId = null;
                if (currentMessage2 != null) {
                    lValueOf = Long.valueOf(currentMessage2.getMsgId());
                } else {
                    lValueOf = null;
                }
                Message currentMessage3 = getCurrentMessage();
                if (currentMessage3 != null) {
                    uuid = currentMessage3.getUuid();
                } else {
                    uuid = null;
                }
                Message currentMessage4 = getCurrentMessage();
                if (currentMessage4 != null) {
                    lValueOf2 = Long.valueOf(currentMessage4.getConversationShortId());
                } else {
                    lValueOf2 = null;
                }
                Message currentMessage5 = getCurrentMessage();
                if (currentMessage5 != null) {
                    conversationId = currentMessage5.getConversationId();
                }
                C20461614vD.LIZ(lValueOf, uuid, lValueOf2, conversationId, getItemView().getContext(), content.getRequestNetworkInternalTime(), content.getShouldCheckAppExists(), content.getPackageName());
            }
        }
        if (state.isSender()) {
            bindSender();
        } else {
            bindReceiver();
        }
    }

    private final void logGameInviteCardShow(String str, String str2, IMGameShareInviteContent iMGameShareInviteContent, String str3) {
        String string;
        String str4;
        String str5;
        String str6 = str2;
        String str7 = str;
        Integer gameId = iMGameShareInviteContent.getGameId();
        String str8 = "";
        if (gameId == null || (string = gameId.toString()) == null) {
            string = "";
        }
        Map<String, String> extra = iMGameShareInviteContent.getExtra();
        if (extra == null || (str4 = extra.get("link_id")) == null) {
            str4 = "";
        }
        Map<String, String> extra2 = iMGameShareInviteContent.getExtra();
        if (extra2 == null || (str5 = extra2.get("invite_type")) == null) {
            str5 = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str7 == null) {
            str7 = "";
        }
        eventMapBuilderNewBuilder.appendParam("status", str7);
        if (str6 == null) {
            str6 = "";
        }
        eventMapBuilderNewBuilder.appendParam("chat_type", str6);
        eventMapBuilderNewBuilder.appendParam("game_app_id", string);
        eventMapBuilderNewBuilder.appendParam("link_id", str4);
        if (str3 != null) {
            str8 = str3;
        }
        eventMapBuilderNewBuilder.appendParam("params_for_special", str8);
        eventMapBuilderNewBuilder.appendParam("invite_type", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("game_invite_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.gameshareinvite.ShareGameInviteCellUI", "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.gameshareinvite.ShareGameInviteCellUI", "logGameInviteCardShow", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/im/sdk/chat/model/IMGameShareInviteContent;Ljava/lang/String;)V", "0");
    }

    private final void logGameInviteCardClick(String str, String str2, IMGameShareInviteContent iMGameShareInviteContent, String str3) {
        String string;
        String str4;
        String str5;
        String str6 = str2;
        String str7 = str;
        Integer gameId = iMGameShareInviteContent.getGameId();
        String str8 = "";
        if (gameId == null || (string = gameId.toString()) == null) {
            string = "";
        }
        Map<String, String> extra = iMGameShareInviteContent.getExtra();
        if (extra == null || (str4 = extra.get("link_id")) == null) {
            str4 = "";
        }
        Map<String, String> extra2 = iMGameShareInviteContent.getExtra();
        if (extra2 == null || (str5 = extra2.get("invite_type")) == null || str5.length() == 0) {
            if (iMGameShareInviteContent.getType() == 9701) {
                str5 = "from_game";
            } else {
                str5 = "from_camp";
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str7 == null) {
            str7 = "";
        }
        eventMapBuilderNewBuilder.appendParam("status", str7);
        if (str6 == null) {
            str6 = "";
        }
        eventMapBuilderNewBuilder.appendParam("chat_type", str6);
        eventMapBuilderNewBuilder.appendParam("game_app_id", string);
        eventMapBuilderNewBuilder.appendParam("link_id", str4);
        if (str3 != null) {
            str8 = str3;
        }
        eventMapBuilderNewBuilder.appendParam("params_for_special", str8);
        eventMapBuilderNewBuilder.appendParam("invite_type", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("game_invite_card_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.gameshareinvite.ShareGameInviteCellUI", "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.gameshareinvite.ShareGameInviteCellUI", "logGameInviteCardClick", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/im/sdk/chat/model/IMGameShareInviteContent;Ljava/lang/String;)V", "0");
    }
}
