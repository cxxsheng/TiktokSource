package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoodnewstyle;

import X.C05I4;
import X.C0FEA;
import X.C0MFH;
import X.C0MYS;
import X.C0MZ8;
import X.C1705400uN5;
import X.C1705410uN6;
import X.C1746200vQt;
import X.C2234501CQz;
import X.C562960Lvn;
import X.C575550Mb0;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoodnewstyle.ShareGoodNewStyleCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareGoodNewStyleCellUI extends AbsCellUI<ShareGoodNewStyleState> {
    public ShareWebContent currentContent;
    public Message currentMessage;
    public DmtTextView descView;
    public RemoteImageView iconView;
    public RemoteImageView img1View;
    public RemoteImageView img2View;
    public RemoteImageView img3View;
    public TextView inValidDesc;
    public TextView inValidTittle;
    public ViewGroup invalidLayout;
    public DmtTextView titleView;
    public ViewGroup validLayout;
    public final String tag = "ShareGoodDataNewStyle";
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public final Lazy messageCardRequestManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 364));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final MessageCardRequestManager getMessageCardRequestManager() {
        return (MessageCardRequestManager) this.messageCardRequestManager$delegate.getValue();
    }

    private final void bindMultiImageNewStyle() {
        RemoteImageView remoteImageView = this.img1View;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
        RemoteImageView remoteImageView2 = this.img2View;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(8);
        }
        RemoteImageView remoteImageView3 = this.img3View;
        if (remoteImageView3 != null) {
            remoteImageView3.setVisibility(8);
        }
    }

    private final void updateContentBg() {
        Message message = this.currentMessage;
        boolean z = false;
        if (message != null && message.isSelf()) {
            z = true;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(z);
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
        }
    }

    public final boolean isGoodsCanShow(Message message) {
        return C562960Lvn.LIZ(message);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.icon_iv);
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.vz6);
        this.descView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.fw7);
        this.img1View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.li0);
        this.img2View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.li1);
        this.img3View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.li2);
        this.invalidLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.l6j);
        this.validLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._3_w_res_0x7f0ac454);
        this.inValidTittle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.l6n);
        this.inValidDesc = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.l6f);
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MFb
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                ShareWebContent shareWebContent;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                ShareGoodNewStyleCellUI shareGoodNewStyleCellUI = this.a;
                Message message = shareGoodNewStyleCellUI.currentMessage;
                if (message != null && shareGoodNewStyleCellUI.isGoodsCanShow(message) && (shareWebContent = shareGoodNewStyleCellUI.currentContent) != null) {
                    C575450Maq.LIZ(shareWebContent, view, message, sessionInfo, String.valueOf(message.getSender()), shareGoodNewStyleCellUI.getMessageCardRequestManager());
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19ca, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    private final void bindValidNewStyle(ShareWebContent shareWebContent, C1746200vQt c1746200vQt) {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind ShareGoodNewStyleViewHolder msgid ");
        Message message = this.currentMessage;
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(' ');
        StringBuilderCache.release(sb);
        C575550Mb0.LIZIZ(shareWebContent, this.titleView);
        bindIconIv(shareWebContent, c1746200vQt);
        C575550Mb0.LIZ(shareWebContent, this.descView);
        bindMultiImageNewStyle();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindIconIv(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent r7, X.C1746200vQt r8) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L4a
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent$ImExtra r0 = r7.getImExtra()
            if (r0 == 0) goto L4a
            java.util.List<java.lang.String> r0 = r0.groupBuyCoverUrls
            if (r0 == 0) goto L4a
            boolean r1 = X.C1748690vUu.LIZIZ(r0)
            r0 = 1
            if (r1 != r0) goto L4a
        L14:
            r2 = 2131246370(0x7f083d22, float:1.8109243E38)
            if (r0 == 0) goto L2b
            r0 = r8
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = r6.iconView
            android.graphics.drawable.Drawable r4 = com.bytedance.commerce.base.res.ResUtilKt.getDrawable(r2)
            android.graphics.drawable.Drawable r3 = com.bytedance.commerce.base.res.ResUtilKt.getDrawable(r2)
            r2 = 0
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LJIIIZ(r0, r1, r2, r3, r4, r5)
        L2a:
            return
        L2b:
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r6.iconView
            if (r0 == 0) goto L3a
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r0.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            if (r0 == 0) goto L3a
            r0.setPlaceholderImage(r2)
        L3a:
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r6.iconView
            if (r0 == 0) goto L2a
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r0.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            if (r0 == 0) goto L2a
            r0.setFailureImage(r2)
            return
        L4a:
            r0 = 0
            goto L14
        L4c:
            X.0Ljf r3 = new X.0Ljf
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r6.iconView
            r3.<init>(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent$ImExtra r0 = r7.getImExtra()
            if (r0 == 0) goto L7e
            java.util.List<java.lang.String> r0 = r0.groupBuyCoverUrls
            if (r0 == 0) goto L7e
            java.lang.Object r1 = r0.get(r5)
            java.lang.String r1 = (java.lang.String) r1
        L63:
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r3.LIZ
            r0.LIZLLL = r1
            java.lang.String r0 = "cause_ShareGoodNewStyleViewHolder"
            r3.LIZ(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r1 = r3.LIZ
            android.graphics.drawable.Drawable r0 = com.bytedance.commerce.base.res.ResUtilKt.getDrawable(r2)
            r1.LJJIIJ = r0
            android.graphics.drawable.Drawable r0 = com.bytedance.commerce.base.res.ResUtilKt.getDrawable(r2)
            r1.LJJIIZ = r0
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(r1)
            return
        L7e:
            r1 = 0
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoodnewstyle.ShareGoodNewStyleCellUI.bindIconIv(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent, X.0vQt):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareGoodNewStyleState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareGoodNewStyleState state, int i, List<? extends Object> payloads) {
        LikePanelCellLogic likePanelCellLogic;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.currentMessage = state.getMessage();
        this.currentContent = state.getContent();
        updateContentBg();
        Message message = this.currentMessage;
        if (message != null) {
            if (!isGoodsCanShow(message)) {
                ViewGroup viewGroup = this.invalidLayout;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ViewGroup viewGroup2 = this.validLayout;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
                TextView textView = this.inValidTittle;
                if (textView != null) {
                    textView.setText(C0FEA.LIZ(R.string.__res_0x7f1149e7));
                }
                TextView textView2 = this.inValidDesc;
                if (textView2 != null) {
                    textView2.setText(C0FEA.LIZ(R.string.__res_0x7f1149e6));
                }
                CellInteract cellInteractLIZ = getMHolderContext().LIZ();
                if (cellInteractLIZ != null && (likePanelCellLogic = (LikePanelCellLogic) cellInteractLIZ.LJIJI(LikePanelCellLogic.class)) != null) {
                    likePanelCellLogic.forceHide();
                }
            } else {
                ViewGroup viewGroup3 = this.invalidLayout;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(8);
                }
                ViewGroup viewGroup4 = this.validLayout;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(0);
                }
                bindValidNewStyle(this.currentContent, state.getPreLoadPicData());
            }
            C1705410uN6.LIZ(new C1705400uN5(4, message, this.currentContent, state.getSessionInfo()));
        }
    }
}
