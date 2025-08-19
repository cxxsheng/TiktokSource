package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharewebfromthird;

import X.C05I4;
import X.C0MFH;
import X.C2234501CQz;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebFromThirdContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareWebFromThirdCellUI extends ShareBaseCellUI<ShareWebFromThirdState> {
    public RemoteImageView appIconIv;
    public DmtTextView appNameTv;
    public ShareWebFromThirdContent currentContent;

    public final RemoteImageView getAppIconIv() {
        return this.appIconIv;
    }

    public final DmtTextView getAppNameTv() {
        return this.appNameTv;
    }

    public final void setAppIconIv(RemoteImageView remoteImageView) {
        this.appIconIv = remoteImageView;
    }

    public final void setAppNameTv(DmtTextView dmtTextView) {
        this.appNameTv = dmtTextView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.appIconIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.i);
        this.appNameTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.a1l);
        getMHolderContext().LIZIZ(getAlphaAnimTouchHandle());
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MNE
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                String openUrl;
                String openUrl2;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                ShareWebFromThirdContent shareWebFromThirdContent = this.a.currentContent;
                String sDKClientKey = null;
                if (shareWebFromThirdContent != null) {
                    openUrl = shareWebFromThirdContent.getOpenUrl();
                } else {
                    openUrl = null;
                }
                if (!TextUtils.isEmpty(openUrl) && this.a.getCurrentMessage() != null) {
                    ShareWebFromThirdContent shareWebFromThirdContent2 = this.a.currentContent;
                    if (shareWebFromThirdContent2 != null) {
                        openUrl2 = shareWebFromThirdContent2.getOpenUrl();
                    } else {
                        openUrl2 = null;
                    }
                    C1726060uuP.LIZIZ(openUrl2, "share_web_from_thread_click");
                    ShareWebFromThirdContent shareWebFromThirdContent3 = this.a.currentContent;
                    if (shareWebFromThirdContent3 != null) {
                        sDKClientKey = shareWebFromThirdContent3.getSDKClientKey();
                    }
                    if (!TextUtils.isEmpty(sDKClientKey)) {
                        C1724700usD.LJIIJ(this.a.getCurrentMessage());
                        return;
                    }
                    if (!C1736770vBg.LJIIIZ(this.a.getCurrentMessage(), this.a.currentContent)) {
                        return;
                    }
                    Message currentMessage = this.a.getCurrentMessage();
                    Intrinsics.checkNotNull(currentMessage);
                    String strValueOf = String.valueOf(currentMessage.getSender());
                    Message currentMessage2 = this.a.getCurrentMessage();
                    Intrinsics.checkNotNull(currentMessage2);
                    C1854550yFe.LJJJJZ(strValueOf, String.valueOf(currentMessage2.getMsgId()), "picture");
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public void updateContentBg(Message msg) {
        Context context;
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.updateContentBg(msg);
        DmtTextView dmtTextView = this.appNameTv;
        if (dmtTextView != null) {
            DmtTextView titleView = getTitleView();
            if (titleView == null || (context = titleView.getContext()) == null) {
                context = getItemView().getContext();
            }
            Message currentMessage = getCurrentMessage();
            boolean z = false;
            if (currentMessage != null && currentMessage.isSelf()) {
                z = true;
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, MessageCellStyleHelper.LIZ(z).LJIIL));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19d3, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareWebFromThirdState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) {
        onBindState((ShareWebFromThirdState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharewebfromthird.ShareWebFromThirdState r13, int r14, java.util.List<? extends java.lang.Object> r15) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharewebfromthird.ShareWebFromThirdCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharewebfromthird.ShareWebFromThirdState, int, java.util.List):void");
    }
}
