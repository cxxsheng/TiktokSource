package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharestickersimple;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1723450uqC;
import X.C1745420vPd;
import X.C1746200vQt;
import X.C1754050vdY;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1HGM;
import X.C571770MNw;
import X.C574340MXt;
import X.C574390MXy;
import X.InterfaceC1702450uIK;
import X.InterfaceC559030LpS;
import X.InterfaceC581950MlK;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharepicture.SharePictureCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareStickerContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareStickerSimpleCellUI extends AbsCellUI<ShareStickerSimpleState> implements InterfaceC1702450uIK {
    public static final C574390MXy Companion = new Object() { // from class: X.0MXy
    };
    public ShareStickerContent content;
    public Message currentMessage;
    public DmtTextView descView;
    public RemoteImageView iconView;
    public boolean isSelfMessage;
    public C574340MXt itemData;
    public DmtTextView rightButton;
    public DmtTextView tagView;
    public DmtTextView titleView;
    public String uid = "";
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.c_b_res_0x7f0a1945, false, false, 6);
    }

    private final C574340MXt getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sticker.SimpleStickerData");
        return (C574340MXt) c0mxr;
    }

    private final boolean isImageTemplate() {
        ShareStickerContent shareStickerContent = this.content;
        if (!(shareStickerContent instanceof ShareStickerContent)) {
            shareStickerContent = null;
        }
        if (shareStickerContent == null) {
            return false;
        }
        boolean zLJIILIIL = PlatformAbility.LIZIZ.getAvTools().LJIILIIL("share_sticker");
        if (!shareStickerContent.isImageTemplate() || !zLJIILIIL) {
            return false;
        }
        return true;
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(SharePictureCellLogic.class);
        }
        return null;
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 48);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        DmtTextView dmtTextView = this.rightButton;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS50S0100000_13(this, BuildConfig.VERSION_CODE));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        int i;
        String strLJIJ;
        String str;
        String str2;
        super.onAttachedToWindow();
        if (this.content == null) {
            return;
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getCurrentMessage().getUuid());
        sb.append("key_sticker_card_first_show");
        if (!c1754050vdYLJ.LJII(StringBuilderCache.release(sb))) {
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getCurrentMessage().getUuid());
            sb2.append("key_sticker_card_first_show");
            i = 1;
            c1754050vdYLJ2.LJJLJLI(StringBuilderCache.release(sb2), true);
        } else {
            i = 0;
        }
        if (getCurrentMessage().getConversationType() != IMEnum.ConversationType.SINGLE_CHAT || (strLJIJ = ConversationExtKt.LJIJ(C1723450uqC.LIZ().LJII(getCurrentMessage().getConversationId()))) == null) {
            strLJIJ = "";
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (getCurrentMessage().getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            str = "group";
        } else {
            str = "private";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("chat_type", str);
        c1849320y7D.LJJIFFI("conversation_id", getCurrentMessage().getConversationId());
        c1849320y7D.LJJIFFI("to_user_id", strLJIJ);
        c1849320y7D.LJIL(0, "if_contain_button");
        c1849320y7D.LJIL(i, "if_first_time");
        if (this.isSelfMessage) {
            str2 = "sender";
        } else {
            str2 = "receiver";
        }
        c1849320y7D.LJJIFFI("user_role", str2);
        C1866710yZG.LJFF("chat_prop_share_show", c1849320y7D.builder());
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    private final void initViewRefs(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.iconView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.titleView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fw7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.descView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.tagView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vj3);
        this.rightButton = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jev);
        if (ABIMExperienceOptPart1.LJFF()) {
            RemoteImageView remoteImageView = this.iconView;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconView");
                remoteImageView = null;
            }
            GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
            }
        }
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(message.isSelf());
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
            DmtTextView dmtTextView6 = this.tagView;
            if (dmtTextView6 != null) {
                dmtTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView6.getContext(), c0mysLIZ.LJIILIIL));
            }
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
        initViewRefs(contentView);
        setOnClickListener();
        DmtTextView dmtTextView = this.rightButton;
        if (dmtTextView != null) {
            dmtTextView.setText(getItemView().getContext().getResources().getString(R.string.__res_0x7f114b3d));
        }
        DmtTextView dmtTextView2 = this.rightButton;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(0);
        }
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        this.alphaAnimTouchHandle.LJIIJ(this.rightButton);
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
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareStickerSimpleState) c05i4, i, (List<? extends Object>) list);
    }

    public final void logStickerPropClick(ShareStickerContent shareStickerContent, Message message, String str) {
        List<UrlModel> awemeCoverList;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        SessionInfo mSessionInfo = getMSessionInfo();
        if (mSessionInfo != null && shareStickerContent != null && message != null) {
            if (mSessionInfo.isSingleChat()) {
                ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("chat_type", "private");
            } else {
                ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("chat_type", "group");
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("conversation_id", mSessionInfo.getConversationId());
            c1849320y7D.LJJIFFI("to_user_id", mSessionInfo.getSingleChatFromUserId());
            int i = 1;
            if (shareStickerContent.getAwemeCoverList() != null && (awemeCoverList = shareStickerContent.getAwemeCoverList()) != null && awemeCoverList.size() >= 3) {
                c1849320y7D.LJIL(1, "if_contain_button");
            } else {
                c1849320y7D.LJIL(0, "if_contain_button");
            }
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(message.getUuid());
            sb.append("key_sticker_card_first_click");
            if (!c1754050vdYLJ.LJII(StringBuilderCache.release(sb))) {
                C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(message.getUuid());
                sb2.append("key_sticker_card_first_click");
                c1754050vdYLJ2.LJJLJLI(StringBuilderCache.release(sb2), true);
            } else {
                i = 0;
            }
            c1849320y7D.LJIL(i, "if_first_time");
            if (message.isSelf()) {
                c1849320y7D.LJJIFFI("user_role", "sender");
            } else {
                c1849320y7D.LJJIFFI("user_role", "receiver");
            }
            c1849320y7D.LJJIFFI("enter_method", str);
            C1866710yZG.LJFF("chat_prop_share_click", c1849320y7D.builder());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(ShareStickerSimpleState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C574340MXt c574340MXt;
        long jLongValue;
        C1746200vQt c1746200vQt;
        List<C1746200vQt> listLJIIJJI;
        DmtTextView dmtTextView;
        Resources resources;
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        RemoteImageView remoteImageView = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C574340MXt) {
            c574340MXt = (C574340MXt) c0mxr;
        } else {
            c574340MXt = null;
        }
        this.itemData = c574340MXt;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        updateContentBg(getCurrentMessage());
        ShareStickerContent shareStickerContent = (ShareStickerContent) getItem().LIZIZ;
        if (shareStickerContent != null) {
            ShareStickerContent shareStickerContent2 = this.content;
            if ((shareStickerContent2 instanceof ShareStickerContent) && shareStickerContent2 != null && (dmtTextView = this.rightButton) != null) {
                if (isImageTemplate()) {
                    resources = getItemView().getContext().getResources();
                    i2 = R.string.__res_0x7f11428b;
                } else {
                    resources = getItemView().getContext().getResources();
                    i2 = R.string.__res_0x7f114b3d;
                }
                dmtTextView.setText(resources.getString(i2));
            }
            DmtTextView dmtTextView2 = this.titleView;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                dmtTextView2 = null;
            }
            dmtTextView2.setText(shareStickerContent.getTitle());
            DmtTextView dmtTextView3 = this.descView;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                dmtTextView3 = null;
            }
            dmtTextView3.setVisibility(0);
            DmtTextView dmtTextView4 = this.descView;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                dmtTextView4 = null;
            }
            Resources resources2 = getItemView().getContext().getResources();
            Object[] objArr = new Object[1];
            Long userCount = shareStickerContent.getUserCount();
            if (userCount != null) {
                jLongValue = userCount.longValue();
            } else {
                jLongValue = 0;
            }
            objArr[0] = C1HGM.LIZ(jLongValue);
            dmtTextView4.setText(resources2.getString(R.string.__res_0x7f111d8b, objArr));
            C574340MXt c574340MXt2 = this.itemData;
            if (c574340MXt2 != null && (listLJIIJJI = c574340MXt2.LJIIJJI()) != null) {
                c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
            } else {
                c1746200vQt = null;
            }
            if (c1746200vQt != null) {
                RemoteImageView remoteImageView2 = this.iconView;
                if (remoteImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iconView");
                    remoteImageView2 = null;
                }
                GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(remoteImageView2.getContext().getResources());
                genericDraweeHierarchyBuilder.setPlaceholderImage(R.drawable.im_share_sticker_cover_opt);
                genericDraweeHierarchyBuilder.setFailureImage(R.drawable.im_share_sticker_cover_opt);
                RemoteImageView remoteImageView3 = this.iconView;
                if (remoteImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iconView");
                    remoteImageView3 = null;
                }
                remoteImageView3.setHierarchy(genericDraweeHierarchyBuilder.build());
                RemoteImageView remoteImageView4 = this.iconView;
                if (remoteImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iconView");
                } else {
                    remoteImageView = remoteImageView4;
                }
                ImFrescoHelper.LJIIIZ(c1746200vQt, remoteImageView, null, null, null, false);
            } else {
                RemoteImageView remoteImageView5 = this.iconView;
                if (remoteImageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iconView");
                } else {
                    remoteImageView = remoteImageView5;
                }
                C1745420vPd.LIZ(remoteImageView, shareStickerContent.getCover());
            }
        }
        DmtTextView dmtTextView5 = this.tagView;
        if (dmtTextView5 != null) {
            dmtTextView5.setText(R.string.__res_0x7f1185fb);
        }
    }
}
