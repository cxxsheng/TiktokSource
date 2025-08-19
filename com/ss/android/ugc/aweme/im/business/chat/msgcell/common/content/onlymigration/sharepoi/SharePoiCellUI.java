package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharepoi;

import X.C05I4;
import X.C0FEA;
import X.C0MFG;
import X.C0MFH;
import X.C0MJ0;
import X.C0MK8;
import X.C0MYS;
import X.C0MZ8;
import X.C1705400uN5;
import X.C1705410uN6;
import X.C555440Ljf;
import X.C570480MIx;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.view.RecyclerViewGradualItemLayoutX;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes6.dex */
public final class SharePoiCellUI extends AbsCellUI<SharePoiState> {
    public static final C570480MIx Companion = new C570480MIx();
    public SharePoiContent content;
    public Message currentMessage;
    public DmtTextView descView;
    public RemoteImageView iconView;
    public RemoteImageView img1View;
    public RemoteImageView img2View;
    public RemoteImageView img3View;
    public TextView inValidDesc;
    public TextView inValidTittle;
    public ViewGroup invalidLayout;
    public boolean isSelfMessage;
    public C0MK8 itemData;
    public RecyclerViewGradualItemLayoutX mRecyclerViewGradualItemLayout;
    public DmtTextView titleView;
    public ViewGroup validLayout;
    public final Lazy messageCardRequestManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 377));
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @JvmStatic
    public static final void jumpPoi(MessageCardRequestManager messageCardRequestManager, Message message, SessionInfo sessionInfo, SharePoiContent sharePoiContent) {
        Companion.getClass();
        C570480MIx.LIZ(messageCardRequestManager, message, sessionInfo, sharePoiContent);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final MessageCardRequestManager getMessageCardRequestManager() {
        return (MessageCardRequestManager) this.messageCardRequestManager$delegate.getValue();
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(SharePoiCellLogic.class);
        }
        return null;
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 46);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    private final boolean isPoiCanShow(Message message) {
        return C0MJ0.LIZ(message);
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    private final void bindIconIv(int i) {
        C555440Ljf c555440Ljf = new C555440Ljf(this.iconView);
        c555440Ljf.LIZ("cause_SharePoiViewHolder2");
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJ = i;
        frescoLoadParams.LJJIIJ = ResUtilKt.getDrawable(i);
        frescoLoadParams.LJJIIZ = ResUtilKt.getDrawable(i);
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        initViewRefs(contentView);
    }

    private final void bindIconNewStyle(SharePoiContent sharePoiContent) {
        UrlModel urlModel;
        List<UrlModel> coverUrl;
        C555440Ljf c555440Ljf = new C555440Ljf(this.iconView);
        c555440Ljf.LIZ("cause_SharePoiViewHolder");
        if (sharePoiContent != null && (coverUrl = sharePoiContent.getCoverUrl()) != null) {
            urlModel = coverUrl.get(0);
        } else {
            urlModel = null;
        }
        c555440Ljf.LIZ.setUrlModel(urlModel);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIJ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_default_icon);
        frescoLoadParams.LJJIIZ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_default_icon);
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    private final void bindV1Style(SharePoiContent sharePoiContent) {
        bindIconIv(R.drawable.im_icon_poi_message_icon);
        bindDescNewStyle(sharePoiContent);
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

    private final void bindValidNewStyle(SharePoiContent sharePoiContent) {
        List<UrlModel> coverUrl;
        String title;
        DmtTextView dmtTextView = this.titleView;
        if (dmtTextView != null) {
            if (sharePoiContent != null) {
                title = sharePoiContent.getTitle();
            } else {
                title = null;
            }
            dmtTextView.setText(title);
        }
        if (sharePoiContent != null && (coverUrl = sharePoiContent.getCoverUrl()) != null && coverUrl.size() >= 1) {
            bindIconNewStyle(sharePoiContent);
            bindDescNewStyle(sharePoiContent);
        } else {
            bindV1Style(sharePoiContent);
        }
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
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
    }

    private final void bindNewStyle(SharePoiContent sharePoiContent) {
        LikePanelCellLogic likePanelCellLogic;
        if (!isPoiCanShow(getCurrentMessage())) {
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
                textView.setText(C0FEA.LIZ(R.string.__res_0x7f114a62));
            }
            TextView textView2 = this.inValidDesc;
            if (textView2 != null) {
                textView2.setText(C0FEA.LIZ(R.string.__res_0x7f114a61));
            }
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && (likePanelCellLogic = (LikePanelCellLogic) cellInteractLIZ.LJIJI(LikePanelCellLogic.class)) != null) {
                likePanelCellLogic.forceHide();
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = this.invalidLayout;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        ViewGroup viewGroup4 = this.validLayout;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(0);
        }
        bindValidNewStyle(sharePoiContent);
    }

    private final void initViewRefs(View view) {
        this.invalidLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l6j);
        this.validLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_w_res_0x7f0ac454);
        this.inValidTittle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l6n);
        this.inValidDesc = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l6f);
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.descView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fw7);
        this.img1View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.li0);
        this.img2View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.li1);
        this.img3View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.li2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rl5);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RecyclerViewGradualItemLayoutX) {
            this.mRecyclerViewGradualItemLayout = (RecyclerViewGradualItemLayoutX) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
    }

    private final void bindDescNewStyle(SharePoiContent sharePoiContent) {
        boolean z;
        String price;
        Integer intOrNull;
        int iIntValue;
        if (sharePoiContent != null) {
            DmtTextView dmtTextView = this.descView;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            boolean z2 = true;
            String strRelease = "";
            if (!TextUtils.isEmpty(sharePoiContent.getPoiType())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(sharePoiContent.getPoiType());
                strRelease = StringBuilderCache.release(sb);
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(sharePoiContent.getPrice()) && (price = sharePoiContent.getPrice()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(price)) != null && (iIntValue = intOrNull.intValue()) > 0) {
                if (z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(" · 人均");
                    sb2.append(iIntValue);
                    strRelease = StringBuilderCache.release(sb2);
                    z2 = z;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("人均");
                    sb3.append(iIntValue);
                    strRelease = StringBuilderCache.release(sb3);
                }
            } else {
                z2 = z;
            }
            if (!TextUtils.isEmpty(sharePoiContent.getLocation())) {
                if (z2) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append(" · ");
                    sb4.append(sharePoiContent.getLocation());
                    strRelease = StringBuilderCache.release(sb4);
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease);
                    sb5.append(sharePoiContent.getLocation());
                    strRelease = StringBuilderCache.release(sb5);
                }
            }
            DmtTextView dmtTextView2 = this.descView;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(strRelease);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19ca, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((SharePoiState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(SharePoiState state, int i, List<? extends Object> payloads) {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C0MK8 c0mk8 = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C0MK8) {
            c0mk8 = (C0MK8) obj;
        }
        this.itemData = c0mk8;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        bindNewStyle(this.content);
        C1705410uN6.LIZ(new C1705400uN5(3, getCurrentMessage(), this.content, getMSessionInfo()));
        setOnClickListener();
    }
}
