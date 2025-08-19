package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase;

import X.C05I4;
import X.C0MYS;
import X.C0MZ8;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.GradientLinearLayout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ShareBaseCellUI<S extends ShareBaseCellState> extends AbsCellUI<S> {
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public RemoteImageView bgImageView;
    public Message currentMessage;
    public DmtTextView descView;
    public View divider;
    public RemoteImageView iconView;
    public GradientLinearLayout subContentLayout;
    public DmtTextView tagView;
    public LinearLayout titleLayout;
    public DmtTextView titleView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final C0MZ8 getAlphaAnimTouchHandle() {
        return this.alphaAnimTouchHandle;
    }

    public final RemoteImageView getBgImageView() {
        return this.bgImageView;
    }

    public final Message getCurrentMessage() {
        return this.currentMessage;
    }

    public final DmtTextView getDescView() {
        return this.descView;
    }

    public final View getDivider() {
        return this.divider;
    }

    public final RemoteImageView getIconView() {
        return this.iconView;
    }

    public final GradientLinearLayout getSubContentLayout() {
        return this.subContentLayout;
    }

    public final DmtTextView getTagView() {
        return this.tagView;
    }

    public final LinearLayout getTitleLayout() {
        return this.titleLayout;
    }

    public final DmtTextView getTitleView() {
        return this.titleView;
    }

    public final void setBgImageView(RemoteImageView remoteImageView) {
        this.bgImageView = remoteImageView;
    }

    public final void setCurrentMessage(Message message) {
        this.currentMessage = message;
    }

    public final void setDescView(DmtTextView dmtTextView) {
        this.descView = dmtTextView;
    }

    public final void setDivider(View view) {
        this.divider = view;
    }

    public final void setIconView(RemoteImageView remoteImageView) {
        this.iconView = remoteImageView;
    }

    public final void setSubContentLayout(GradientLinearLayout gradientLinearLayout) {
        this.subContentLayout = gradientLinearLayout;
    }

    public final void setTagView(DmtTextView dmtTextView) {
        this.tagView = dmtTextView;
    }

    public final void setTitleLayout(LinearLayout linearLayout) {
        this.titleLayout = linearLayout;
    }

    public final void setTitleView(DmtTextView dmtTextView) {
        this.titleView = dmtTextView;
    }

    public final void setAlphaAnimTouchHandle(C0MZ8 c0mz8) {
        Intrinsics.checkNotNullParameter(c0mz8, "<set-?>");
        this.alphaAnimTouchHandle = c0mz8;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.subContentLayout = (GradientLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.content_layout);
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.icon_iv);
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.vz6);
        this.titleLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.zub);
        this.descView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.fw7);
        this.tagView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.vj3);
        this.divider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.c5w);
        this.bgImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.lco);
    }

    public void updateContentBg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
        if (c0mysLIZ != null) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView = this.titleView;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
            }
            DmtTextView dmtTextView2 = this.descView;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
            }
            DmtTextView dmtTextView3 = this.tagView;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIILIIL));
            }
            View view = this.divider;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), c0mysLIZ.LJIILJJIL));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return new View(context);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareBaseCellUI<S>) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(S state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg = state.getMsg();
        if (msg != null) {
            updateContentBg(msg);
        }
    }
}
