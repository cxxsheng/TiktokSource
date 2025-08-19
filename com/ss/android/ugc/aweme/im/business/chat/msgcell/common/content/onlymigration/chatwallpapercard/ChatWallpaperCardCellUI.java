package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chatwallpapercard;

import X.C05I4;
import X.C0FEA;
import X.C0MFG;
import X.C0MFH;
import X.C0MGX;
import X.C0MKF;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1892540zEv;
import X.C555440Ljf;
import X.C558280LoF;
import X.InterfaceC558320LoJ;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chatwallpapercard.ChatWallpaperCardCellUI;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatWallpaperCardContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChatWallpaperCardCellUI extends AbsCellUI<ChatWallpaperCardState> {
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public ChatWallpaperCardContent chatWallpaperCardContent;
    public ChatWallpaperCardContent content;
    public Conversation conversation;
    public Message currentMessage;
    public DmtTextView descView;
    public View divider;
    public RemoteImageView iconView;
    public boolean imageLoading;
    public boolean isSelfMessage;
    public C0MKF itemData;
    public DmtTextView tagView;
    public DmtTextView titleView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.imageLoading = false;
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

    private final C0MKF getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.chatwallpaper.ChatWallpaperCardData");
        return (C0MKF) c0mxr;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ChatWallpaperCardCellLogic.class);
        }
        return null;
    }

    public final String getCallerId() {
        Message msg$im_chatroom_base_release;
        ChatWallpaperCardState mState = getMState();
        if (mState != null && (msg$im_chatroom_base_release = mState.getMsg$im_chatroom_base_release()) != null && msg$im_chatroom_base_release.isSelf()) {
            return "IMPictureSend";
        }
        return "IMPictureRecv";
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 22);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    private final void loadCracked() {
        GenericDraweeHierarchy hierarchy;
        Resources resources = C1740710vI2.LIZJ().getResources();
        RemoteImageView remoteImageView = this.iconView;
        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
            hierarchy.setBackgroundImage(resources.getDrawable(R.color.BGInput));
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER);
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(resources.getDimensionPixelSize(R.dimen.__res_0x7f070641)));
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.iconView);
        frescoLoadParams.LJ = R.drawable.im_ic_rip_media_card;
        frescoLoadParams.LJI = (int) resources.getDimension(R.dimen.__res_0x7f070653);
        frescoLoadParams.LJFF = (int) resources.getDimension(R.dimen.__res_0x7f070654);
        frescoLoadParams.setCallerId(getCallerId());
        frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060040));
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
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

    public final void loadPicture(String str) {
        this.imageLoading = false;
        C555440Ljf c555440Ljf = new C555440Ljf(this.iconView);
        c555440Ljf.LIZ.LIZLLL = str;
        c555440Ljf.LIZ("cause_ChatWallpaperCardViewHolder2");
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJ = R.drawable.im_bg_chat_wallpaper_card_defalut;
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
        setOnClickListener();
    }

    public final void initViewRefs(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.descView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fw7);
        this.tagView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vj3);
        this.divider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5w);
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ;
        if (message != null && (c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage)) != null) {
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

    public final UrlModel createUrlModel(Message message, String str) {
        EncryptUrlModel encryptUrlModel;
        ChatWallpaperCardContent chatWallpaperCardContent = this.chatWallpaperCardContent;
        String picturePath = null;
        if (chatWallpaperCardContent != null) {
            encryptUrlModel = chatWallpaperCardContent.getEncryptUrlModel();
        } else {
            encryptUrlModel = null;
        }
        UrlModel urlModelConvert = EncryptUrlModel.convert(encryptUrlModel, str);
        ChatWallpaperCardContent chatWallpaperCardContent2 = this.chatWallpaperCardContent;
        if (chatWallpaperCardContent2 != null) {
            picturePath = chatWallpaperCardContent2.getPicturePath(message);
        }
        return C0MGX.LJ(urlModelConvert, picturePath);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19c7, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final String getDescText(Message message, Conversation conversation) {
        if (CommonExtKt.LJJJLL(message)) {
            return C0FEA.LIZ(R.string.__res_0x7f113cf8);
        }
        if (message.isSelf()) {
            return C0FEA.LIZ(R.string.__res_0x7f113cf9);
        }
        long jLIZLLL = C558280LoF.LIZLLL(conversation);
        int iLIZJ = C558280LoF.LIZJ(conversation);
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("card state ");
        sb.append(jLIZLLL);
        sb.append(' ');
        sb.append(iLIZJ);
        sb.append(' ');
        sb.append(message.getMsgId());
        sb.append(' ');
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (jLIZLLL == message.getMsgId()) {
            if (iLIZJ != 0) {
                if (iLIZJ != 1) {
                    if (iLIZJ != 2) {
                        return C0FEA.LIZ(R.string.__res_0x7f113cf6);
                    }
                    if (IMChatThemeEntranceExp.LIZ()) {
                        return C0FEA.LIZ(R.string.__res_0x7f113cf6);
                    }
                    return C0FEA.LIZ(R.string.__res_0x7f113cf5);
                }
                return C0FEA.LIZ(R.string.__res_0x7f113cf7);
            }
            return C0FEA.LIZ(R.string.__res_0x7f113cf6);
        }
        return C0FEA.LIZ(R.string.__res_0x7f113cf6);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ChatWallpaperCardState) c05i4, i, (List<? extends Object>) list);
    }

    private final void getWallpaperUrl(final Message message, String str, final EncryptUrlModel encryptUrlModel) {
        boolean z;
        if (!this.imageLoading && encryptUrlModel != null) {
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                loadPicture(null);
                return;
            }
            boolean zHasUrlList = encryptUrlModel.hasUrlList("medium");
            if (!C0MGX.LJI(message, null, false, 6) && !zHasUrlList) {
                this.imageLoading = true;
                encryptUrlModel.fetchUrlList("medium", new InterfaceC558320LoJ() { // from class: X.0MFe
                    @Override // X.InterfaceC558320LoJ
                    public final void LIZ(C408980Fu1 result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        ChatWallpaperCardCellUI chatWallpaperCardCellUI = this.LIZ;
                        ChatWallpaperCardContent chatWallpaperCardContent = chatWallpaperCardCellUI.chatWallpaperCardContent;
                        if (chatWallpaperCardContent != null) {
                            Message message2 = message;
                            chatWallpaperCardCellUI.loadPicture(chatWallpaperCardCellUI.createUrlModel(message2, "medium"), null, message2);
                            message2.updateContent(chatWallpaperCardContent);
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            C1736770vBg.LJJIFFI(message2, UpdateMessageParam.LJIIJ);
                        }
                    }

                    @Override // X.InterfaceC558320LoJ
                    public final void onFailure(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Failed fetching url_list! oid = ");
                        sb.append(encryptUrlModel.getOid());
                        sb.append(", size = medium");
                        IMLog.LIZJ(StringBuilderCache.release(sb));
                        this.LIZ.loadPicture(null);
                    }
                });
            } else {
                loadPicture(createUrlModel(message, "medium"), null, message);
            }
        }
    }

    public final void loadPicture(UrlModel urlModel, String str, Message message) {
        String picturePath;
        this.imageLoading = false;
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.iconView);
        Resources resources = C1740710vI2.LIZJ().getResources();
        frescoLoadParams.setUrlModel(urlModel);
        frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
        frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060040));
        frescoLoadParams.setCallerId("cause_ChatWallpaperCardViewHolder");
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.LJFF = new C1892540zEv(resources.getDimensionPixelSize(R.dimen.__res_0x7f070641), 0.0f, 0.0f, resources.getDimensionPixelSize(R.dimen.__res_0x7f070641));
        frescoLoadParams.LJJ = builder.build();
        if (!TextUtils.isEmpty(str)) {
            frescoLoadParams.setLowUrl(str);
            ImFrescoHelper.loadFresco(frescoLoadParams);
            return;
        }
        ChatWallpaperCardContent chatWallpaperCardContent = this.chatWallpaperCardContent;
        if (chatWallpaperCardContent != null) {
            picturePath = chatWallpaperCardContent.getPicturePath(message);
        } else {
            picturePath = null;
        }
        String strLIZ = C0MGX.LIZ(picturePath);
        if (!TextUtils.isEmpty(strLIZ)) {
            frescoLoadParams.setLowUrl(strLIZ);
            MediaHelper mediaHelper = MediaHelper.INSTANCE;
            mediaHelper.getClass();
            if (MediaHelper.LIZIZ > 0) {
                mediaHelper.getClass();
                if (MediaHelper.LIZJ > 0) {
                    mediaHelper.getClass();
                    frescoLoadParams.LJIILL = MediaHelper.LIZIZ;
                    mediaHelper.getClass();
                    frescoLoadParams.LJIILLIIL = MediaHelper.LIZJ;
                }
            }
            ImFrescoHelper.loadFresco(frescoLoadParams);
            return;
        }
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(ChatWallpaperCardState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MKF c0mkf;
        String oid;
        EncryptUrlModel encryptUrlModel;
        String title;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        EncryptUrlModel encryptUrlModel2 = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MKF) {
            c0mkf = (C0MKF) c0mxr;
        } else {
            c0mkf = null;
        }
        this.itemData = c0mkf;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        Message message = getItem().LIZ;
        this.chatWallpaperCardContent = (ChatWallpaperCardContent) getItem().LIZIZ;
        this.conversation = C1723450uqC.LIZ().LJII(message.getConversationId());
        DmtTextView dmtTextView = this.titleView;
        if (dmtTextView != null) {
            ChatWallpaperCardContent chatWallpaperCardContent = (ChatWallpaperCardContent) getItem().LIZIZ;
            if (chatWallpaperCardContent != null) {
                title = chatWallpaperCardContent.getTitle();
            } else {
                title = null;
            }
            dmtTextView.setText(title);
        }
        DmtTextView dmtTextView2 = this.descView;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(getDescText(message, this.conversation));
        }
        DmtTextView dmtTextView3 = this.descView;
        if (dmtTextView3 != null) {
            dmtTextView3.setVisibility(0);
        }
        if (CommonExtKt.LJJJLL(getItem().LIZ)) {
            loadCracked();
            return;
        }
        ChatWallpaperCardContent chatWallpaperCardContent2 = this.chatWallpaperCardContent;
        if (chatWallpaperCardContent2 != null && (encryptUrlModel = chatWallpaperCardContent2.getEncryptUrlModel()) != null) {
            oid = encryptUrlModel.getOid();
        } else {
            oid = null;
        }
        ChatWallpaperCardContent chatWallpaperCardContent3 = this.chatWallpaperCardContent;
        if (chatWallpaperCardContent3 != null) {
            encryptUrlModel2 = chatWallpaperCardContent3.getEncryptUrlModel();
        }
        getWallpaperUrl(message, oid, encryptUrlModel2);
    }
}
