package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharefanscoupon;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MYS;
import X.C0MZ8;
import X.C1723450uqC;
import X.C1729600v07;
import X.C1736770vBg;
import X.C1848800y6N;
import X.C555440Ljf;
import X.C573440MUh;
import X.C577090MdU;
import X.C577110MdW;
import X.C577120MdX;
import X.InterfaceC581950MlK;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ProductDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShopDetail;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class ShareFansCouponCellUI extends AbsCellUI<ShareFansCouponState> {
    public DmtTextView actionBtn;
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public DmtTextView amountTv;
    public ShareFansCouponContent content;
    public LinearLayout contentLayout;
    public Message currentMessage;
    public DmtTextView descTv;
    public RemoteImageView icon;
    public boolean isSelfMessage;
    public C573440MUh itemData;
    public Message msg;
    public DmtTextView timeLimitTv;
    public DmtTextView titleTv;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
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

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ShareFansCouponCellLogic.class);
        }
        return null;
    }

    private final void fetchCouponInfo() {
        ShareFansCouponContent shareFansCouponContent = this.content;
        Intrinsics.checkNotNull(shareFansCouponContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent");
        if (shareFansCouponContent.getNeedUpdateFromUseCoupon()) {
            shareFansCouponContent.setNeedUpdateFromUseCoupon(false);
            C577120MdX c577120MdX = C577120MdX.LIZ;
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C577120MdX.LJIIIZ(c577120MdX, context, getCurrentMessage(), shareFansCouponContent);
        }
    }

    private final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 38);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        DmtTextView dmtTextView = this.actionBtn;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS50S0100000_13(this, 119));
        }
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    private final void bindAmount(ShareFansCouponContent shareFansCouponContent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.style.__res_0x7f1208ba));
        arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b1));
        arrayList.add(Integer.valueOf(R.style.__res_0x7f1208c0));
        C577120MdX c577120MdX = C577120MdX.LIZ;
        DmtTextView dmtTextView = this.amountTv;
        int couponType = shareFansCouponContent.getCouponType();
        float discount = shareFansCouponContent.getDiscount();
        int credit = shareFansCouponContent.getCredit();
        c577120MdX.getClass();
        C577120MdX.LIZ(dmtTextView, couponType, discount, credit, arrayList);
    }

    private final void updateContentBg(Message message) {
        Context context;
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
        }
        DmtTextView dmtTextView = this.titleTv;
        if (dmtTextView != null) {
            Context context2 = dmtTextView.getContext();
            if (context2 == null) {
                context2 = getItemView().getContext();
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, c0mysLIZ.LJIIJJI));
        }
        DmtTextView dmtTextView2 = this.descTv;
        if (dmtTextView2 != null) {
            Context context3 = dmtTextView2.getContext();
            if (context3 == null) {
                context3 = getItemView().getContext();
            }
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, c0mysLIZ.LJIIL));
        }
        DmtTextView dmtTextView3 = this.timeLimitTv;
        if (dmtTextView3 != null) {
            DmtTextView dmtTextView4 = this.descTv;
            if (dmtTextView4 == null || (context = dmtTextView4.getContext()) == null) {
                context = getItemView().getContext();
            }
            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, c0mysLIZ.LJIIL));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.icon = (RemoteImageView) bindView(R.id.icon_iv);
        this.amountTv = (DmtTextView) bindView(R.id.alk);
        this.titleTv = (DmtTextView) bindView(R.id.vz6);
        this.descTv = (DmtTextView) bindView(R.id.fw7);
        this.actionBtn = (DmtTextView) bindView(R.id.s0);
        this.timeLimitTv = (DmtTextView) bindView(R.id._0jb_res_0x7f0aacdf);
        this.contentLayout = (LinearLayout) bindView(R.id.content_layout);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            cellInteractLIZ.LIZIZ();
        }
        if (this.isSelfMessage) {
            DmtTextView dmtTextView = this.actionBtn;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
            IMViewExtKt.LJIIIIZZ(this.contentLayout, UExKt.LIZIZ(16));
        }
        setOnClickListener();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void logOnlyOnceWhenAttachToWindow(Message message) {
        String productId;
        String shopId;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(message, "message");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getCurrentMessage().getConversationId());
        ShareFansCouponContent shareFansCouponContent = this.content;
        if ((shareFansCouponContent instanceof ShareFansCouponContent) && shareFansCouponContent != null) {
            ProductDetail productDetail = shareFansCouponContent.getProductDetail();
            String strLJJJLZIJ = "";
            if (productDetail == null || (productId = productDetail.getProductId()) == null) {
                productId = "";
            }
            ShopDetail shopDetail = shareFansCouponContent.getShopDetail();
            if (shopDetail == null || (shopId = shopDetail.getShopId()) == null) {
                shopId = "";
            }
            String strLJJJJZ = ConversationExtKt.LJJJJZ(conversationLJII);
            String couponMetaId = shareFansCouponContent.getCouponMetaId();
            if (couponMetaId == null) {
                couponMetaId = "";
            }
            String conversationId = getCurrentMessage().getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            if (conversationLJII != null && conversationLJII.isSingleChat()) {
                str = "private";
            } else {
                str = "group";
            }
            if (conversationLJII != null && conversationLJII.isGroupChat()) {
                strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
            }
            String strValueOf = String.valueOf(C1729600v07.LIZ(getCurrentMessage()));
            if (C577110MdW.LIZ(shareFansCouponContent.getCouponType())) {
                str2 = "product";
            } else {
                str2 = "shop";
            }
            C1848800y6N.LJJJJ(getCurrentMessage().getMsgType(), shareFansCouponContent.getType(), "fansgroup_coupon_show", productId, shopId, strLJJJJZ, couponMetaId, conversationId, str, strLJJJLZIJ, "chat", strValueOf, str2);
        }
    }

    @Subscribe
    public final void onCouponStatusUpdate(C577090MdU event) {
        Map<String, String> localExt;
        Intrinsics.checkNotNullParameter(event, "event");
        CouponDetail[] couponDetailArr = event.LIZ;
        if (couponDetailArr == null) {
            return;
        }
        ShareFansCouponContent shareFansCouponContent = this.content;
        if ((shareFansCouponContent instanceof ShareFansCouponContent) && shareFansCouponContent != null) {
            Intrinsics.checkNotNull(couponDetailArr);
            ArrayList arrayList = new ArrayList();
            for (CouponDetail couponDetail : couponDetailArr) {
                if (Intrinsics.areEqual(couponDetail.getCouponMetaId(), shareFansCouponContent.getCouponMetaId()) && couponDetail.getServerMessageId() == getCurrentMessage().getMsgId() && couponDetail.getCouponStatus() != C1729600v07.LIZ(getCurrentMessage())) {
                    arrayList.add(couponDetail);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                CouponDetail couponDetail2 = (CouponDetail) it.next();
                Message currentMessage = getCurrentMessage();
                int couponStatus = couponDetail2.getCouponStatus();
                if (currentMessage != null && (localExt = currentMessage.getLocalExt()) != null) {
                    localExt.put("coupon_status", String.valueOf(couponStatus));
                }
                C577120MdX.LIZ.LJI(currentMessage, couponDetail2.getShowExpireTime());
                UpdateMessageParam.LJIIIIZZ.getClass();
                C1736770vBg.LJJIFFI(currentMessage, UpdateMessageParam.LJIIJJI);
            }
        }
    }

    private final void bindScript(Message message, ShareFansCouponContent shareFansCouponContent) {
        DmtTextView dmtTextView;
        if (message != null && (dmtTextView = this.timeLimitTv) != null) {
            C577120MdX.LIZ.getClass();
            dmtTextView.setText(C577120MdX.LJ(message, shareFansCouponContent));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19b5, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void bindBtnStatus(Message message, ShareFansCouponContent shareFansCouponContent) {
        if (message != null && !this.isSelfMessage) {
            IMViewExtKt.LJIIIIZZ(this.contentLayout, UExKt.LIZIZ(60));
            C577120MdX c577120MdX = C577120MdX.LIZ;
            DmtTextView dmtTextView = this.actionBtn;
            Integer numValueOf = Integer.valueOf(C1729600v07.LIZ(message));
            c577120MdX.getClass();
            C577120MdX.LIZIZ(dmtTextView, numValueOf);
            return;
        }
        DmtTextView dmtTextView2 = this.actionBtn;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        IMViewExtKt.LJIIIIZZ(this.contentLayout, UExKt.LIZIZ(16));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareFansCouponState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareFansCouponState state, int i, List<? extends Object> payloads) {
        Object obj;
        String shopLogo;
        String productImg;
        String productName;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C573440MUh c573440MUh = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C573440MUh) {
            c573440MUh = (C573440MUh) obj;
        }
        this.itemData = c573440MUh;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        this.msg = getCurrentMessage();
        ShareFansCouponContent shareFansCouponContent = this.content;
        if (shareFansCouponContent != null) {
            String str = "";
            if (C577110MdW.LIZ(shareFansCouponContent.getCouponType())) {
                C555440Ljf c555440Ljf = new C555440Ljf(this.icon);
                ProductDetail productDetail = shareFansCouponContent.getProductDetail();
                if (productDetail == null || (productImg = productDetail.getProductImg()) == null) {
                    productImg = "";
                }
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = productImg;
                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                c555440Ljf.LIZ("cause_ShareFansCouponViewHolder");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                DmtTextView dmtTextView = this.descTv;
                if (dmtTextView != null) {
                    ProductDetail productDetail2 = shareFansCouponContent.getProductDetail();
                    if (productDetail2 != null && (productName = productDetail2.getProductName()) != null) {
                        str = productName;
                    }
                    dmtTextView.setText(str);
                }
                DmtTextView dmtTextView2 = this.titleTv;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(shareFansCouponContent.getCouponName());
                }
            } else {
                C555440Ljf c555440Ljf2 = new C555440Ljf(this.icon);
                ShopDetail shopDetail = shareFansCouponContent.getShopDetail();
                if (shopDetail != null && (shopLogo = shopDetail.getShopLogo()) != null) {
                    str = shopLogo;
                }
                FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
                frescoLoadParams2.LIZLLL = str;
                frescoLoadParams2.setConfig(Bitmap.Config.ARGB_8888);
                c555440Ljf2.LIZ("cause_ShareFansCouponViewHolder");
                ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                DmtTextView dmtTextView3 = this.descTv;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(shareFansCouponContent.getTypeString());
                }
                DmtTextView dmtTextView4 = this.titleTv;
                if (dmtTextView4 != null) {
                    dmtTextView4.setText(shareFansCouponContent.getCouponName());
                }
            }
            bindBtnStatus(getCurrentMessage(), shareFansCouponContent);
            if (shareFansCouponContent.getNeedUpdateFromUseCoupon()) {
                fetchCouponInfo();
            } else {
                bindBtnStatus(getCurrentMessage(), shareFansCouponContent);
            }
            bindAmount(shareFansCouponContent);
            bindScript(getCurrentMessage(), shareFansCouponContent);
        }
    }
}
