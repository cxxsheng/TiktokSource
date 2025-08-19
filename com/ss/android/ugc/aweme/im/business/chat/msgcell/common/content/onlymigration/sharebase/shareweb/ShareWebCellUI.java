package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareweb;

import X.C05I4;
import X.C0MFH;
import X.C2234501CQz;
import X.C559630LqQ;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ShareWebViewHolderBgBugFixSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareweb.ShareWebCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareweb.ShareWebState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class ShareWebCellUI extends ShareBaseCellUI<ShareWebState> {
    public View aiTagLayout;
    public ShareWebContent currentContent;
    public MessageCardRequestManager messageCardRequestManager;

    private final void resetUI() {
        RemoteImageView bgImageView;
        if (((Boolean) ShareWebViewHolderBgBugFixSetting.LIZ.getValue()).booleanValue() && (bgImageView = getBgImageView()) != null) {
            bgImageView.setController(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttachedToWindow() {
        /*
            r7 = this;
            super.onAttachedToWindow()
            com.bytedance.im.core.model.Message r6 = r7.getCurrentMessage()
            r4 = 0
            if (r6 == 0) goto L31
            com.im.platform.PlatformAbility r1 = com.im.platform.PlatformAbility.LIZIZ
            X.0y7A r5 = r1.getShopping()
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent r0 = r7.currentContent
            if (r0 == 0) goto L38
            java.lang.String r3 = r0.getEcomShareTrackParams()
        L18:
            X.0y7A r0 = r1.getShopping()
            r0.LJJIIZI()
            int r2 = r6.getConversationType()
            java.lang.String r1 = r6.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "web"
            r5.LJJIIZ(r2, r3, r0, r1)
        L31:
            com.bytedance.im.core.model.Message r0 = r7.getCurrentMessage()
            if (r0 != 0) goto L3a
            return
        L38:
            r3 = r4
            goto L18
        L3a:
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent r5 = r7.currentContent
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent
            if (r0 == 0) goto La3
            if (r5 == 0) goto La3
            int r0 = r5.getAweType()
            if (r0 == 0) goto L80
            java.lang.String r0 = r5.getMsgTrack()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L80
            com.bytedance.im.core.model.Message r0 = r7.getCurrentMessage()
            if (r0 == 0) goto La9
            java.lang.String r3 = r0.getConversationId()
        L5c:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper r1 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LIZ
            com.bytedance.im.core.model.Message r0 = r7.getCurrentMessage()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LJIILIIL(r0)
            if (r0 == 0) goto La6
            java.lang.String r2 = "group"
        L70:
            com.bytedance.im.core.model.Message r0 = r7.getCurrentMessage()
            if (r0 == 0) goto La4
            boolean r1 = r0.isSelf()
            r0 = 1
            if (r1 != r0) goto La4
        L7d:
            X.C1724700usD.LJIIZILJ(r3, r2, r0, r5)
        L80:
            int r1 = r5.getAweType()
            r0 = 2610(0xa32, float:3.657E-42)
            if (r1 != r0) goto La3
            android.view.View r3 = r7.getItemView()
            X.05I4 r0 = r7.getMState()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareweb.ShareWebState r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareweb.ShareWebState) r0
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r4 = r0.getSessionInfo()
        L98:
            com.bytedance.im.core.model.Message r2 = r7.getCurrentMessage()
            java.lang.String r1 = "im_dou_gift_card_show"
            java.lang.String r0 = "a1128.b17614.c3828"
            X.C1725510utW.LIZ(r1, r0, r3, r4, r2)
        La3:
            return
        La4:
            r0 = 0
            goto L7d
        La6:
            java.lang.String r2 = "private"
            goto L70
        La9:
            r3 = r4
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareweb.ShareWebCellUI.onAttachedToWindow():void");
    }

    private final int getColorFromString(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        if (z) {
            return -1;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(str);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.sharebase.shareweb.ShareWebCellUI", "gcolfstr", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, true, 4);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        getMHolderContext().LIZIZ(getAlphaAnimTouchHandle());
        this.aiTagLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.acl);
        this.messageCardRequestManager = (MessageCardRequestManager) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "message_card_request_manager");
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0ML4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Message currentMessage;
                ShareWebCellUI shareWebCellUI;
                ShareWebContent shareWebContent;
                SessionInfo sessionInfo2;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                ClickUtils.LIZ.getClass();
                if (!NoDoubleClickUtils.isDoubleClick(view) && (currentMessage = this.a.getCurrentMessage()) != null && (shareWebContent = (shareWebCellUI = this.a).currentContent) != null) {
                    ShareWebState shareWebState = (ShareWebState) shareWebCellUI.getMState();
                    if (shareWebState != null) {
                        sessionInfo2 = shareWebState.getSessionInfo();
                    } else {
                        sessionInfo2 = null;
                    }
                    C575450Maq.LIZ(shareWebContent, view, currentMessage, sessionInfo2, String.valueOf(currentMessage.getSender()), shareWebCellUI.messageCardRequestManager);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19c7, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) throws JSONException, Resources.NotFoundException {
        onBindState((ShareWebState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws JSONException, Resources.NotFoundException {
        onBindState((ShareWebState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0246  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareweb.ShareWebState r23, int r24, java.util.List<? extends java.lang.Object> r25) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareweb.ShareWebCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareweb.ShareWebState, int, java.util.List):void");
    }
}
