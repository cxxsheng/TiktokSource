package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharesticker;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1723450uqC;
import X.C1746200vQt;
import X.C1754050vdY;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1HGM;
import X.C555440Ljf;
import X.C571770MNw;
import X.C574330MXs;
import X.C574370MXw;
import X.InterfaceC1702450uIK;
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
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareStickerContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareStickerCellUI extends AbsCellUI<ShareStickerState> implements InterfaceC1702450uIK {
    public static final C574370MXw Companion = new Object() { // from class: X.0MXw
    };
    public ShareStickerContent content;
    public RemoteImageView coverFirstView;
    public RemoteImageView coverSecondView;
    public RemoteImageView coverThirdView;
    public Message currentMessage;
    public DmtTextView descView;
    public RemoteImageView iconView;
    public boolean isSelfMessage;
    public C574330MXs itemData;
    public DmtTextView rightButton;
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

    private final C574330MXs getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sticker.StickerData");
        return (C574330MXs) c0mxr;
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
            return cellInteractLIZ.LJJJJIZL(ShareStickerCellLogic.class);
        }
        return null;
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 47);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        DmtTextView dmtTextView = this.rightButton;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS50S0100000_13(this, 120));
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
            c1754050vdYLJ2.LJJLJLI(StringBuilderCache.release(sb2), true);
            i = 1;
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
        c1849320y7D.LJIL(1, "if_contain_button");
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
        initViewRefs(contentView);
        setOnClickListener();
        DmtTextView dmtTextView = this.rightButton;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
            dmtTextView = null;
        }
        dmtTextView.setText(getItemView().getContext().getResources().getString(R.string.__res_0x7f114b3d));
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jev);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.rightButton = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.coverFirstView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.li0);
        this.coverSecondView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.li1);
        this.coverThirdView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.li2);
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
        onBindState((ShareStickerState) c05i4, i, (List<? extends Object>) list);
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
            if (this.isSelfMessage) {
                c1849320y7D.LJJIFFI("user_role", "sender");
            } else {
                c1849320y7D.LJJIFFI("user_role", "receiver");
            }
            c1849320y7D.LJJIFFI("enter_method", str);
            C1866710yZG.LJFF("chat_prop_share_click", c1849320y7D.builder());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(ShareStickerState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C574330MXs c574330MXs;
        long jLongValue;
        ArrayList arrayList;
        List<C1746200vQt> listLJIIJJI;
        Object next;
        List<C1746200vQt> listLJIIJJI2;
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
        if (c0mxr instanceof C574330MXs) {
            c574330MXs = (C574330MXs) c0mxr;
        } else {
            c574330MXs = null;
        }
        this.itemData = c574330MXs;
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
            if ((shareStickerContent2 instanceof ShareStickerContent) && shareStickerContent2 != null) {
                DmtTextView dmtTextView = this.rightButton;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightButton");
                    dmtTextView = null;
                }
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
            Resources resources2 = getItemView().getContext().getResources();
            Object[] objArr = new Object[1];
            Long userCount = shareStickerContent.getUserCount();
            if (userCount != null) {
                jLongValue = userCount.longValue();
            } else {
                jLongValue = 0;
            }
            objArr[0] = C1HGM.LIZ(jLongValue);
            dmtTextView3.setText(resources2.getString(R.string.__res_0x7f111d8b, objArr));
            DmtTextView dmtTextView4 = this.descView;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                dmtTextView4 = null;
            }
            dmtTextView4.setVisibility(0);
            C574330MXs c574330MXs2 = this.itemData;
            if (c574330MXs2 != null && (listLJIIJJI2 = c574330MXs2.LJIIJJI()) != null) {
                arrayList = new ArrayList();
                for (Object obj : listLJIIJJI2) {
                    if (Intrinsics.areEqual(((C1746200vQt) obj).LJII, "tag_cover")) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null && arrayList.size() > 2) {
                ImFrescoHelper.LJIIIZ((C1746200vQt) arrayList.get(0), this.coverFirstView, null, null, null, false);
                ImFrescoHelper.LJIIIZ((C1746200vQt) arrayList.get(1), this.coverSecondView, null, null, null, false);
                ImFrescoHelper.LJIIIZ((C1746200vQt) arrayList.get(2), this.coverThirdView, null, null, null, false);
            } else {
                List<UrlModel> awemeCoverList = shareStickerContent.getAwemeCoverList();
                if (awemeCoverList != null && !awemeCoverList.isEmpty() && awemeCoverList.size() >= 3) {
                    C555440Ljf c555440Ljf = new C555440Ljf(this.coverFirstView);
                    c555440Ljf.LIZ.setUrlModel(awemeCoverList.get(0));
                    c555440Ljf.LIZ("cause_ShareStickerViewHolder1");
                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    C555440Ljf c555440Ljf2 = new C555440Ljf(this.coverSecondView);
                    c555440Ljf2.LIZ.setUrlModel(awemeCoverList.get(1));
                    c555440Ljf2.LIZ("cause_ShareStickerViewHolder2");
                    ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                    C555440Ljf c555440Ljf3 = new C555440Ljf(this.coverThirdView);
                    c555440Ljf3.LIZ.setUrlModel(awemeCoverList.get(2));
                    c555440Ljf3.LIZ("cause_ShareStickerViewHolder3");
                    ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
                }
            }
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
            C574330MXs c574330MXs3 = this.itemData;
            if (c574330MXs3 != null && (listLJIIJJI = c574330MXs3.LJIIJJI()) != null) {
                Iterator<T> it = listLJIIJJI.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C1746200vQt) next).LJII, "tag_avatar")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1746200vQt c1746200vQt = (C1746200vQt) next;
                if (c1746200vQt != null) {
                    RemoteImageView remoteImageView4 = this.iconView;
                    if (remoteImageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("iconView");
                    } else {
                        remoteImageView = remoteImageView4;
                    }
                    ImFrescoHelper.LJIIIZ(c1746200vQt, remoteImageView, null, ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_share_sticker_cover_opt), null, false);
                    return;
                }
            }
            RemoteImageView remoteImageView5 = this.iconView;
            if (remoteImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconView");
            } else {
                remoteImageView = remoteImageView5;
            }
            C555440Ljf c555440Ljf4 = new C555440Ljf(remoteImageView);
            c555440Ljf4.LIZ.setUrlModel(shareStickerContent.getCover());
            c555440Ljf4.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf4.LIZ("cause_ShareStickerViewHolder4");
            Drawable drawable = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_share_sticker_cover_opt);
            FrescoLoadParams frescoLoadParams = c555440Ljf4.LIZ;
            frescoLoadParams.LJJIIZ = drawable;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }
}
