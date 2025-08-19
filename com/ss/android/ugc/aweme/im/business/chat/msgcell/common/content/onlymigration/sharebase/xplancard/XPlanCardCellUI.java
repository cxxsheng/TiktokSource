package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.xplancard;

import X.C05I4;
import X.C0MFH;
import X.C0MZ2;
import X.C1731290v2q;
import X.C20861016dR;
import X.C2234501CQz;
import X.C555440Ljf;
import X.C574480MYh;
import X.C574620MYv;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EventMode;
import com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.widget.dialog.XDownloadCheckDialog;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import kotlin.jvm.internal.ALambdaS189S1100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class XPlanCardCellUI extends ShareBaseCellUI<XPlanCardState> {
    public XPlanCardContent currentContent;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        getMHolderContext().LIZIZ(getAlphaAnimTouchHandle());
        getMHolderContext().LIZLLL(new C0MFH() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.xplancard.XPlanCardCellUI.onViewCreated.1
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                String eventName;
                EventMode event;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                XPlanCardContent xPlanCardContent = XPlanCardCellUI.this.currentContent;
                if (xPlanCardContent == null || (event = xPlanCardContent.getEvent()) == null || (eventName = event.getEventName()) == null) {
                    eventName = "";
                }
                if (C1731290v2q.LJIIJJI(XPlanCardCellUI.this.getCurrentMessage())) {
                    Message currentMessage = XPlanCardCellUI.this.getCurrentMessage();
                    if (currentMessage != null) {
                        Context context = XPlanCardCellUI.this.getItemView().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C0MZ2.LIZJ("message_card", context, currentMessage);
                        return;
                    }
                    return;
                }
                C574480MYh c574480MYh = XDownloadCheckDialog.Companion;
                ALambdaS189S1100000_13 aLambdaS189S1100000_13 = new ALambdaS189S1100000_13(XPlanCardCellUI.this, eventName, 2);
                Context context2 = XPlanCardCellUI.this.getItemView().getContext();
                c574480MYh.getClass();
                C574480MYh.LIZ(aLambdaS189S1100000_13, context2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19c4, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) {
        onBindState((XPlanCardState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((XPlanCardState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(XPlanCardState state, int i, List<? extends Object> payloads) {
        Context context;
        List<String> urlList;
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((XPlanCardCellUI) state, i, payloads);
        setCurrentMessage(state.getMsg());
        XPlanCardContent content = state.getContent();
        this.currentContent = content;
        if (content != null) {
            DmtTextView titleView = getTitleView();
            if (titleView != null) {
                titleView.setText(content.getTitle());
            }
            DmtTextView descView = getDescView();
            if (descView != null) {
                descView.setVisibility(0);
            }
            DmtTextView titleView2 = getTitleView();
            String eventName = null;
            if (titleView2 != null) {
                context = titleView2.getContext();
            } else {
                context = null;
            }
            if (C20861016dR.LIZ(context)) {
                DmtTextView descView2 = getDescView();
                if (descView2 != null) {
                    descView2.setText(content.getInstalledDesc());
                }
            } else {
                DmtTextView descView3 = getDescView();
                if (descView3 != null) {
                    descView3.setText(content.getUnInstallDesc());
                }
            }
            RemoteImageView iconView = getIconView();
            if (iconView != null && (hierarchy = iconView.getHierarchy()) != null) {
                hierarchy.setPlaceholderImage(R.drawable.im_share_web_cover);
            }
            UrlModel icon = content.getIcon();
            if (icon != null && (urlList = icon.getUrlList()) != null && (!urlList.isEmpty())) {
                C555440Ljf c555440Ljf = new C555440Ljf(getIconView());
                c555440Ljf.LIZ.setUrlModel(content.getIcon());
                c555440Ljf.LIZ("cause_XPlanCardViewHolder");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            }
            DmtTextView tagView = getTagView();
            if (tagView != null) {
                tagView.setText(content.getSourceTitle());
            }
            View divider = getDivider();
            if (divider != null) {
                divider.setVisibility(0);
            }
            EventMode event = content.getEvent();
            if (event != null) {
                eventName = event.getEventName();
            }
            C574620MYv.LIZLLL(eventName, "impression");
        }
    }
}
