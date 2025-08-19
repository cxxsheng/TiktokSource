package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.mlbbgameshare;

import X.C05I4;
import X.C0MFH;
import X.C1707880uR5;
import X.C1730260v1B;
import X.C1733210v5w;
import X.C20456814uR;
import X.C2234501CQz;
import X.C529350Kig;
import X.C555440Ljf;
import Y.AConsumerS121S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGameInviteShareConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.OpenPlatformSchemaUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ShareMLBBGameCellUI extends ShareBaseCellUI<ShareMLBBGameState> {
    public final ShareMLBBGameCellUI$cotentClickListener$1 cotentClickListener = new C0MFH() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.mlbbgameshare.ShareMLBBGameCellUI$cotentClickListener$1
        @Override // X.C0MFH
        public final void LJI(View view, SessionInfo sessionInfo) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            ShareMLBBGameCellUI shareMLBBGameCellUI = this.a;
            IMGameShareInviteContent iMGameShareInviteContent = shareMLBBGameCellUI.currentContent;
            if (iMGameShareInviteContent != null) {
                List<String> list = OpenPlatformSchemaUtils.LIZ;
                Context context = shareMLBBGameCellUI.getItemView().getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                OpenPlatformSchemaUtils.LIZ((Activity) context, iMGameShareInviteContent).doOnNext(new AConsumerS121S0100000_34(new ALambdaS507S0200000_34(shareMLBBGameCellUI, iMGameShareInviteContent, 103), 91)).onErrorResumeNext(Observable.empty()).subscribe();
            }
        }
    };
    public RemoteImageView coverImg;
    public IMGameShareInviteContent currentContent;
    public DmtTextView statusInfo;
    public DmtTextView title;
    public DmtTextView userName;
    public DmtTextView userRank;
    public DmtTextView userTag;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        onScreenReport();
    }

    private final void bindClickHandle() {
        getMHolderContext().LIZLLL(this.cotentClickListener);
    }

    private final void onScreenReport() {
        IMGameShareInviteContent iMGameShareInviteContent;
        String str;
        String str2;
        Message currentMessage = getCurrentMessage();
        if ((currentMessage == null || !currentMessage.isSelf()) && (iMGameShareInviteContent = this.currentContent) != null) {
            boolean zIsInstalledApp = ToolUtils.isInstalledApp(getItemView().getContext(), iMGameShareInviteContent.getPackageName());
            if (iMGameShareInviteContent.getSchemeDomain() == IMGameShareInviteContent.SchemeDomain.OUTSTATION.getValue() && !zIsInstalledApp) {
                str = "download";
            } else {
                str = "available";
            }
            Message currentMessage2 = getCurrentMessage();
            if (currentMessage2 != null && C20456814uR.LIZIZ(currentMessage2)) {
                str2 = "group";
            } else {
                str2 = "private";
            }
            logGameInviteCardShow(str, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindCover(ShareMLBBGameState shareMLBBGameState) {
        IMGameShareInviteContent iMGameShareInviteContent;
        C1733210v5w itemData = shareMLBBGameState.getItemData();
        String coverUrl = null;
        if (itemData != null && (iMGameShareInviteContent = (IMGameShareInviteContent) itemData.LIZIZ) != null) {
            coverUrl = iMGameShareInviteContent.getCoverUrl();
        }
        if (!TextUtils.isEmpty(coverUrl)) {
            C555440Ljf c555440Ljf = new C555440Ljf(this.coverImg);
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = coverUrl;
            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ("cause_MLBBGameShareInviteVH");
            Drawable drawable = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_ic_game_invite);
            FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
            frescoLoadParams2.LJJIIZ = drawable;
            ImFrescoHelper.loadFresco(frescoLoadParams2);
            return;
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(this.coverImg);
        c555440Ljf2.LIZ.LJ = R.drawable.im_msg_game_default;
        c555440Ljf2.LIZ("cause_MLBBGameShareInviteVH2");
        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.coverImg = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.v_y_res_0x7f0a921c);
        this.title = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._2bw_res_0x7f0ab855);
        this.userTag = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._3i5_res_0x7f0abfc7);
        this.userName = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.tv_user_name);
        this.userRank = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._3i1_res_0x7f0abfc3);
        this.statusInfo = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.xh6);
    }

    private final void bindDescribe(ShareMLBBGameState shareMLBBGameState) {
        String strLJIL;
        String strLJIJJ;
        C1733210v5w itemData = shareMLBBGameState.getItemData();
        String strLJIJJLI = null;
        if (itemData != null) {
            strLJIL = itemData.LJIL();
        } else {
            strLJIL = null;
        }
        C1733210v5w itemData2 = shareMLBBGameState.getItemData();
        if (itemData2 != null) {
            strLJIJJ = itemData2.LJIJJ();
        } else {
            strLJIJJ = null;
        }
        C1733210v5w itemData3 = shareMLBBGameState.getItemData();
        if (itemData3 != null) {
            strLJIJJLI = itemData3.LJIJJLI();
        }
        if (IMExtensionsKt.isNonNullOrEmpty(strLJIL)) {
            DmtTextView dmtTextView = this.userTag;
            if (dmtTextView != null) {
                dmtTextView.setText(strLJIL);
            }
            DmtTextView dmtTextView2 = this.userTag;
            if (dmtTextView2 != null) {
                C1707880uR5.LJFF(dmtTextView2);
            }
            DmtTextView dmtTextView3 = this.userName;
            if (dmtTextView3 != null) {
                C1707880uR5.LIZLLL(dmtTextView3);
            }
            DmtTextView dmtTextView4 = this.userRank;
            if (dmtTextView4 != null) {
                C1707880uR5.LIZLLL(dmtTextView4);
                return;
            }
            return;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(strLJIJJ) && IMExtensionsKt.isNonNullOrEmpty(strLJIJJLI)) {
            DmtTextView dmtTextView5 = this.userTag;
            if (dmtTextView5 != null) {
                C1707880uR5.LIZLLL(dmtTextView5);
            }
            DmtTextView dmtTextView6 = this.userName;
            if (dmtTextView6 != null) {
                C1707880uR5.LJFF(dmtTextView6);
            }
            DmtTextView dmtTextView7 = this.userRank;
            if (dmtTextView7 != null) {
                C1707880uR5.LJFF(dmtTextView7);
            }
            DmtTextView dmtTextView8 = this.userName;
            if (dmtTextView8 != null) {
                dmtTextView8.setText(strLJIJJ);
            }
            DmtTextView dmtTextView9 = this.userRank;
            if (dmtTextView9 == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('-');
            sb.append(strLJIJJLI);
            dmtTextView9.setText(StringBuilderCache.release(sb));
            return;
        }
        DmtTextView dmtTextView10 = this.userTag;
        if (dmtTextView10 != null) {
            C1707880uR5.LIZLLL(dmtTextView10);
        }
        DmtTextView dmtTextView11 = this.userName;
        if (dmtTextView11 != null) {
            C1707880uR5.LIZLLL(dmtTextView11);
        }
        DmtTextView dmtTextView12 = this.userRank;
        if (dmtTextView12 == null) {
            return;
        }
        C1707880uR5.LIZLLL(dmtTextView12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindStatus(ShareMLBBGameState shareMLBBGameState) {
        String packageName;
        Map<String, String> extra;
        IMGameShareInviteContent iMGameShareInviteContent;
        C1733210v5w itemData = shareMLBBGameState.getItemData();
        if (itemData != null) {
            IMGameShareInviteContent iMGameShareInviteContent2 = (IMGameShareInviteContent) itemData.LIZIZ;
            String strLIZLLL = null;
            if (iMGameShareInviteContent2 != null) {
                packageName = iMGameShareInviteContent2.getPackageName();
            } else {
                packageName = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(packageName) && (iMGameShareInviteContent = this.currentContent) != null && iMGameShareInviteContent.getShouldCheckAppExists() && !ToolUtils.isInstalledApp(getItemView().getContext(), packageName)) {
                DmtTextView dmtTextView = this.statusInfo;
                if (dmtTextView != null) {
                    dmtTextView.setText(getItemView().getContext().getString(R.string.__res_0x7f114026));
                }
                DmtTextView dmtTextView2 = this.title;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(itemData.LJIILJJIL());
                    return;
                }
                return;
            }
            IMGameShareInviteContent iMGameShareInviteContent3 = (IMGameShareInviteContent) itemData.LIZIZ;
            if (iMGameShareInviteContent3 != null && (extra = iMGameShareInviteContent3.getExtra()) != null) {
                strLIZLLL = extra.get("room_info");
            }
            DmtTextView dmtTextView3 = this.statusInfo;
            if (dmtTextView3 != null) {
                if ((strLIZLLL == null || strLIZLLL.length() == 0) && (strLIZLLL = ImGameInviteShareConfig.LIZ().LIZLLL()) == null) {
                    strLIZLLL = "";
                }
                dmtTextView3.setText(strLIZLLL);
            }
            DmtTextView dmtTextView4 = this.title;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(itemData.LJIJI());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1971, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    public final void reportServer(C1730260v1B c1730260v1B, int i) {
        IMGameShareInviteContent iMGameShareInviteContent;
        IMGameShareInviteContent iMGameShareInviteContent2;
        if (i == IMGameShareInviteContent.JumpGameResult.SUCCESS.getValue() && (iMGameShareInviteContent = this.currentContent) != null && iMGameShareInviteContent.getType() == 9701 && (iMGameShareInviteContent2 = this.currentContent) != null) {
            C529350Kig.LIZ(c1730260v1B.LIZIZ, c1730260v1B.LIZJ, iMGameShareInviteContent2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void logGameInviteCardShow(String str, String str2) {
        Object objLJIILL;
        String strLJIIZILJ;
        String strLJIILLIIL;
        String str3;
        String conversationId;
        String strLJIL;
        String strLJIJJ;
        String strLJIJJLI;
        C1733210v5w itemData;
        String strLJIJ;
        C1733210v5w itemData2;
        C1733210v5w itemData3;
        C1733210v5w itemData4;
        C1733210v5w itemData5;
        C1733210v5w itemData6;
        C1733210v5w itemData7;
        String str4 = str;
        ShareMLBBGameState shareMLBBGameState = (ShareMLBBGameState) getMState();
        String str5 = "";
        if (shareMLBBGameState == null || (itemData7 = shareMLBBGameState.getItemData()) == null || (objLJIILL = itemData7.LJIILL()) == null) {
            objLJIILL = "";
        }
        ShareMLBBGameState shareMLBBGameState2 = (ShareMLBBGameState) getMState();
        if (shareMLBBGameState2 == null || (itemData6 = shareMLBBGameState2.getItemData()) == null || (strLJIIZILJ = itemData6.LJIIZILJ()) == null) {
            strLJIIZILJ = "";
        }
        ShareMLBBGameState shareMLBBGameState3 = (ShareMLBBGameState) getMState();
        if (shareMLBBGameState3 == null || (itemData5 = shareMLBBGameState3.getItemData()) == null || (strLJIILLIIL = itemData5.LJIILLIIL()) == null) {
            strLJIILLIIL = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("status", str4);
        if (str2 == null) {
            str3 = "";
        } else {
            str3 = str2;
        }
        eventMapBuilderNewBuilder.appendParam("chat_type", str3);
        eventMapBuilderNewBuilder.appendParam("game_app_id", objLJIILL);
        eventMapBuilderNewBuilder.appendParam("link_id", strLJIIZILJ);
        if (!Intrinsics.areEqual(str2, "group")) {
            conversationId = "";
        } else {
            Message currentMessage = getCurrentMessage();
            if (currentMessage != null) {
                conversationId = currentMessage.getConversationId();
            } else {
                conversationId = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("to_group_id", conversationId);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "game_invite");
        eventMapBuilderNewBuilder.appendParam("invite_type", strLJIILLIIL);
        ShareMLBBGameState shareMLBBGameState4 = (ShareMLBBGameState) getMState();
        if (shareMLBBGameState4 == null || (itemData4 = shareMLBBGameState4.getItemData()) == null || (strLJIL = itemData4.LJIL()) == null) {
            strLJIL = "";
        }
        eventMapBuilderNewBuilder.appendParam("game_sign", strLJIL);
        StringBuilder sb = new StringBuilder();
        ShareMLBBGameState shareMLBBGameState5 = (ShareMLBBGameState) getMState();
        if (shareMLBBGameState5 == null || (itemData3 = shareMLBBGameState5.getItemData()) == null || (strLJIJJ = itemData3.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        sb.append(strLJIJJ);
        sb.append('_');
        ShareMLBBGameState shareMLBBGameState6 = (ShareMLBBGameState) getMState();
        if (shareMLBBGameState6 == null || (itemData2 = shareMLBBGameState6.getItemData()) == null || (strLJIJJLI = itemData2.LJIJJLI()) == null) {
            strLJIJJLI = "";
        }
        sb.append(strLJIJJLI);
        eventMapBuilderNewBuilder.appendParam("player_info", sb.toString());
        ShareMLBBGameState shareMLBBGameState7 = (ShareMLBBGameState) getMState();
        if (shareMLBBGameState7 != null && (itemData = shareMLBBGameState7.getItemData()) != null && (strLJIJ = itemData.LJIJ()) != null) {
            str5 = strLJIJ;
        }
        eventMapBuilderNewBuilder.appendParam("room_type", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("game_invite_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.mlbbgameshare.ShareMLBBGameCellUI", "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.mlbbgameshare.ShareMLBBGameCellUI", "logGameInviteCardShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void logGameInviteCardClick(int i, IMGameShareInviteContent iMGameShareInviteContent) {
        String str;
        Object objLJIILL;
        String strLJIIZILJ;
        String strLJIILLIIL;
        String str2;
        String strLJIL;
        String strLJIJJ;
        String strLJIJJLI;
        C1733210v5w itemData;
        Message currentMessage;
        String conversationId;
        C1733210v5w itemData2;
        C1733210v5w itemData3;
        C1733210v5w itemData4;
        C1733210v5w itemData5;
        C1733210v5w itemData6;
        C1733210v5w itemData7;
        String str3 = "download";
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
        boolean zIsInstalledApp = ToolUtils.isInstalledApp(getItemView().getContext(), iMGameShareInviteContent.getPackageName());
        if (iMGameShareInviteContent.getSchemeDomain() != IMGameShareInviteContent.SchemeDomain.OUTSTATION.getValue() || zIsInstalledApp) {
            str3 = "available";
        }
        ShareMLBBGameState shareMLBBGameState = (ShareMLBBGameState) getMState();
        String str4 = "";
        if (shareMLBBGameState == null || (itemData7 = shareMLBBGameState.getItemData()) == null || (objLJIILL = itemData7.LJIILL()) == null) {
            objLJIILL = "";
        }
        ShareMLBBGameState shareMLBBGameState2 = (ShareMLBBGameState) getMState();
        if (shareMLBBGameState2 == null || (itemData6 = shareMLBBGameState2.getItemData()) == null || (strLJIIZILJ = itemData6.LJIIZILJ()) == null) {
            strLJIIZILJ = "";
        }
        ShareMLBBGameState shareMLBBGameState3 = (ShareMLBBGameState) getMState();
        if (shareMLBBGameState3 == null || (itemData5 = shareMLBBGameState3.getItemData()) == null || (strLJIILLIIL = itemData5.LJIILLIIL()) == null) {
            strLJIILLIIL = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", str);
        Message currentMessage2 = getCurrentMessage();
        if (currentMessage2 != null && C20456814uR.LIZIZ(currentMessage2)) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        eventMapBuilderNewBuilder.appendParam("chat_type", str2);
        eventMapBuilderNewBuilder.appendParam("card_status", str3);
        eventMapBuilderNewBuilder.appendParam("game_app_id", objLJIILL);
        eventMapBuilderNewBuilder.appendParam("link_id", strLJIIZILJ);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "game_invite");
        eventMapBuilderNewBuilder.appendParam("invite_type", strLJIILLIIL);
        ShareMLBBGameState shareMLBBGameState4 = (ShareMLBBGameState) getMState();
        String strLJIJ = null;
        if (shareMLBBGameState4 != null && (itemData4 = shareMLBBGameState4.getItemData()) != null) {
            strLJIL = itemData4.LJIL();
        } else {
            strLJIL = null;
        }
        eventMapBuilderNewBuilder.appendParam("game_sign", strLJIL);
        StringBuilder sb = new StringBuilder();
        ShareMLBBGameState shareMLBBGameState5 = (ShareMLBBGameState) getMState();
        if (shareMLBBGameState5 == null || (itemData3 = shareMLBBGameState5.getItemData()) == null || (strLJIJJ = itemData3.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        sb.append(strLJIJJ);
        sb.append('_');
        ShareMLBBGameState shareMLBBGameState6 = (ShareMLBBGameState) getMState();
        if (shareMLBBGameState6 == null || (itemData2 = shareMLBBGameState6.getItemData()) == null || (strLJIJJLI = itemData2.LJIJJLI()) == null) {
            strLJIJJLI = "";
        }
        sb.append(strLJIJJLI);
        eventMapBuilderNewBuilder.appendParam("player_info", sb.toString());
        Message currentMessage3 = getCurrentMessage();
        if (currentMessage3 != null && C20456814uR.LIZIZ(currentMessage3) && (currentMessage = getCurrentMessage()) != null && (conversationId = currentMessage.getConversationId()) != null) {
            str4 = conversationId;
        }
        eventMapBuilderNewBuilder.appendParam("to_group_id", str4);
        ShareMLBBGameState shareMLBBGameState7 = (ShareMLBBGameState) getMState();
        if (shareMLBBGameState7 != null && (itemData = shareMLBBGameState7.getItemData()) != null) {
            strLJIJ = itemData.LJIJ();
        }
        eventMapBuilderNewBuilder.appendParam("room_type", strLJIJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("game_invite_card_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.mlbbgameshare.ShareMLBBGameCellUI", "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.mlbbgameshare.ShareMLBBGameCellUI", "logGameInviteCardClick", "(ILcom/ss/android/ugc/aweme/im/sdk/chat/model/IMGameShareInviteContent;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareMLBBGameState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) {
        onBindState((ShareMLBBGameState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareMLBBGameState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((ShareMLBBGameCellUI) state, i, payloads);
        setCurrentMessage(state.getMsg());
        this.currentContent = state.getContent();
        bindDescribe(state);
        bindStatus(state);
        bindCover(state);
        bindClickHandle();
    }
}
