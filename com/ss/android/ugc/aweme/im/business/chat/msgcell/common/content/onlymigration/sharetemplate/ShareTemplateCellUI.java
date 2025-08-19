package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharetemplate;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MUJ;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1746200vQt;
import X.C1754050vdY;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1HGM;
import X.C555440Ljf;
import X.InterfaceC559030LpS;
import X.InterfaceC581950MlK;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareTemplateContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareTemplateCellUI extends AbsCellUI<ShareTemplateState> {
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public ShareTemplateContent content;
    public RemoteImageView coverFirstView;
    public RemoteImageView coverSecondView;
    public RemoteImageView coverThirdView;
    public Message currentMessage;
    public DmtTextView descView;
    public RemoteImageView iconView;
    public boolean isSelfMessage;
    public C0MUJ itemData;
    public DmtTextView rightButton;
    public DmtTextView titleView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ShareTemplateCellLogic.class);
        }
        return null;
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 49);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        DmtTextView dmtTextView = this.rightButton;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS50S0100000_13(this, 122));
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        if (c0mysLIZ != null) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView = this.titleView;
            DmtTextView dmtTextView2 = null;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                dmtTextView = null;
            }
            DmtTextView dmtTextView3 = this.titleView;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                dmtTextView3 = null;
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIIJJI));
            DmtTextView dmtTextView4 = this.descView;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                dmtTextView4 = null;
            }
            DmtTextView dmtTextView5 = this.descView;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
            } else {
                dmtTextView2 = dmtTextView5;
            }
            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.icon_iv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.iconView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.vz6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.titleView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.fw7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.descView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.jev);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.rightButton = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.coverFirstView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.li0);
        this.coverSecondView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.li1);
        this.coverThirdView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.li2);
        DmtTextView dmtTextView = this.rightButton;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
            dmtTextView = null;
        }
        dmtTextView.setText(contentView.getContext().getResources().getString(R.string.__res_0x7f114b3d));
        DmtTextView dmtTextView3 = this.rightButton;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
            dmtTextView3 = null;
        }
        dmtTextView3.setVisibility(0);
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        C0MZ8 c0mz8 = this.alphaAnimTouchHandle;
        View[] viewArr = new View[1];
        DmtTextView dmtTextView4 = this.rightButton;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
        } else {
            dmtTextView2 = dmtTextView4;
        }
        viewArr[0] = dmtTextView2;
        c0mz8.LJIIJ(viewArr);
        setOnClickListener();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19c9, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((ShareTemplateState) c05i4, i, (List<? extends Object>) list);
    }

    public final void logTemplateClick(ShareTemplateContent shareTemplateContent, Message message, String str) {
        List<UrlModel> awemeCoverList;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        SessionInfo mSessionInfo = getMSessionInfo();
        if (mSessionInfo != null && shareTemplateContent != null && message != null) {
            if (mSessionInfo.isSingleChat()) {
                ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("chat_type", "private");
            } else {
                ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("chat_type", "group");
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("conversation_id", mSessionInfo.getConversationId());
            c1849320y7D.LJJIFFI("to_user_id", mSessionInfo.getSingleChatFromUserId());
            int i = 1;
            if (shareTemplateContent.getAwemeCoverList() != null && (awemeCoverList = shareTemplateContent.getAwemeCoverList()) != null && awemeCoverList.size() >= 3) {
                c1849320y7D.LJIL(1, "if_contain_button");
            } else {
                c1849320y7D.LJIL(0, "if_contain_button");
            }
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(message.getUuid());
            sb.append("key_template_card_first_click");
            if (!c1754050vdYLJ.LJII(StringBuilderCache.release(sb))) {
                C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(message.getUuid());
                sb2.append("key_template_card_first_click");
                c1754050vdYLJ2.LJJLJLI(StringBuilderCache.release(sb2), true);
            } else {
                i = 0;
            }
            c1849320y7D.LJIL(i, "if_first_time");
            if (this.isSelfMessage) {
                c1849320y7D.LJJIFFI("user_role", "sender");
            } else {
                c1849320y7D.LJJIFFI("user_role", "receiver");
            }
            c1849320y7D.LJJIFFI("enter_method", str);
            C1866710yZG.LJFF("chat_template_share_click", c1849320y7D.builder());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(ShareTemplateState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        C0MXR<?> c0mxr;
        C0MUJ c0muj;
        boolean zIsSelf;
        ShareTemplateContent shareTemplateContent;
        String string;
        List<C1746200vQt> listLJIIJJI;
        C1746200vQt c1746200vQt;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.content = state.getContent$im_chatroom_base_release();
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        RemoteImageView remoteImageView = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MUJ) {
            c0muj = (C0MUJ) c0mxr;
        } else {
            c0muj = null;
        }
        this.itemData = c0muj;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        this.currentMessage = msg$im_chatroom_base_release;
        if (msg$im_chatroom_base_release != null) {
            zIsSelf = msg$im_chatroom_base_release.isSelf();
        } else {
            zIsSelf = false;
        }
        this.isSelfMessage = zIsSelf;
        Message message = this.currentMessage;
        if (message != null) {
            updateContentBg(message);
        }
        C0MUJ c0muj2 = this.itemData;
        if (c0muj2 != null && (shareTemplateContent = (ShareTemplateContent) c0muj2.LIZIZ) != null) {
            DmtTextView dmtTextView = this.titleView;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                dmtTextView = null;
            }
            dmtTextView.setText(shareTemplateContent.getTitle());
            DmtTextView dmtTextView2 = this.descView;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                dmtTextView2 = null;
            }
            dmtTextView2.setVisibility(0);
            Long userCount = shareTemplateContent.getUserCount();
            DmtTextView dmtTextView3 = this.descView;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                dmtTextView3 = null;
            }
            if (userCount != null && userCount.longValue() > 0) {
                string = getItemView().getContext().getResources().getString(R.string.__res_0x7f118ac8, C1HGM.LIZ(userCount.longValue()));
            } else {
                string = getItemView().getContext().getResources().getString(R.string.__res_0x7f118acb);
            }
            dmtTextView3.setText(string);
            RemoteImageView remoteImageView2 = this.iconView;
            if (remoteImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconView");
                remoteImageView2 = null;
            }
            RoundingParams roundingParams = remoteImageView2.getHierarchy().getRoundingParams();
            if (roundingParams != null) {
                roundingParams.setRoundAsCircle(false);
            }
            RemoteImageView remoteImageView3 = this.iconView;
            if (remoteImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconView");
                remoteImageView3 = null;
            }
            remoteImageView3.getHierarchy().setRoundingParams(roundingParams);
            C0MUJ c0muj3 = this.itemData;
            if (c0muj3 != null && (listLJIIJJI = c0muj3.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                RemoteImageView remoteImageView4 = this.iconView;
                if (remoteImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iconView");
                } else {
                    remoteImageView = remoteImageView4;
                }
                ImFrescoHelper.LJIIIZ(c1746200vQt, remoteImageView, null, ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_share_sticker_cover_opt), null, false);
                return;
            }
            RemoteImageView remoteImageView5 = this.iconView;
            if (remoteImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconView");
            } else {
                remoteImageView = remoteImageView5;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            c555440Ljf.LIZ.setUrlModel(shareTemplateContent.getCover());
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ("cause_ShareTemplateViewHolder4");
            Drawable drawable = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_share_sticker_cover_opt);
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJIIZ = drawable;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }
}
