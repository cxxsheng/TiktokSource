package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoods;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MVV;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1743720vMt;
import X.C1746200vQt;
import X.C1748690vUu;
import X.C1866710yZG;
import X.C2249601CuZ;
import X.C555440Ljf;
import X.C571090MLg;
import X.InterfaceC1849290y7A;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ShareGoodsCellUI extends AbsCellUI<ShareGoodsState> {
    public static final C2249601CuZ Companion = new Object() { // from class: X.1CuZ
    };
    public ShareGoodContent content;
    public Message currentMessage;
    public ShareGoodContent currentShareGoodContent;
    public RemoteImageView iconView;
    public boolean isSelfMessage;
    public boolean isShowPriceDesc;
    public C0MVV itemData;
    public int leftWidth;
    public LinearLayout priceDesLayoutOpt;
    public DmtTextView priceDesTv;
    public DmtTextView priceTv;
    public DmtTextView priceUnitTv;
    public DmtTextView salesCountTv;
    public DmtTextView strikePriceTv;
    public DmtTextView titleView;
    public DmtTextView userCountTv;
    public final int COUNT_LIMIT = 10000;
    public final double COUNT_LIMIT_DOUBLE = 10000.0d;
    public final String DATA_TYPE = "data_type";
    public final String COMMERCE_DATA = "commerce_data";
    public final String CHAT_TYPE = "chat_type";
    public final String CONVERSATION_ID = "conversation_id";
    public final String COMMODITY_ID = "commodity_id";
    public final String COMMODITY_TYPE = "commodity_type";
    public final String PRODUCT_ID = "product_id";
    public final String FROM_USER_ID = "from_user_id";
    public final String IS_RECEPTOR = "is_receptor";
    public final String PROMOTION_ID = "promotion_id";
    public final String TARGET_UID = "target_uid";
    public final String SEC_TARGET_UID = "sec_target_uid";
    public final String SOURCE_PAGE = "source_page";
    public final String FLAGSHOP_IM = "flagshop_im";
    public final String META_PARAMS = "meta_params";
    public final String ENTRANCE_INFO$1 = "entrance_info";
    public final String COUNT_FORMAT = "0.0";
    public final String UNIT_WAN = "w";
    public final String STRING_ZERO = "0";
    public final String STRING_DOT = ".";
    public final String KEY_REQUEST_ADDITIONS = "request_additions";
    public final String MESSAGE = "message";
    public final String CLICK_MESSAGE = "click_message";
    public final String ITEM_ID = "ad_item_id";
    public final String LIVE_ROOM_ID = "live_room_id";
    public final String ENTER_FROM = "enter_from";
    public final String META_PARAM = "meta_param";
    public final String CHANNEL_ID = "channel_id";
    public final String CHANNEL_TYPE = "channel_type";
    public final Lazy VIEW_LEFT_MARGIN$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 366));
    public final Lazy PRICE_UNIT_RIGHT_MARGIN$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 365));
    public String showProductPrice = "";
    public List<String> showProduceDetailList = new ArrayList();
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

    private final int getPRICE_UNIT_RIGHT_MARGIN() {
        return ((Number) this.PRICE_UNIT_RIGHT_MARGIN$delegate.getValue()).intValue();
    }

    private final int getVIEW_LEFT_MARGIN() {
        return ((Number) this.VIEW_LEFT_MARGIN$delegate.getValue()).intValue();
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
            return cellInteractLIZ.LJJJJIZL(ShareGoodsCellLogic.class);
        }
        return null;
    }

    private final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS984S0100000_48 aLambdaS984S0100000_48 = new ALambdaS984S0100000_48(this, 22);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS984S0100000_48));
    }

    private final void bindPriceDesInfoOpt() throws Resources.NotFoundException, NumberFormatException {
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZ = C1743720vMt.LIZ(0, context, false);
        Context context2 = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.leftWidth = iLIZ - ZoomUtils.LJI(context2, 112);
        this.showProduceDetailList.clear();
        bindPrice();
        this.isShowPriceDesc = false;
        bindPriceDes();
        bindStrikePrice();
        bindSalesInfo();
    }

    private final String getSalesText() {
        ShareGoodContent shareGoodContent = this.currentShareGoodContent;
        if (shareGoodContent != null) {
            long saleCount = shareGoodContent.getSaleCount();
            if (saleCount > 0) {
                String strValueOf = String.valueOf(saleCount);
                if (saleCount >= this.COUNT_LIMIT) {
                    String countLimitSalesText = getCountLimitSalesText(String.valueOf((saleCount + LivePhotoEditExperiments.DEFAULT) / 1000));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(countLimitSalesText);
                    sb.append(this.UNIT_WAN);
                    return StringBuilderCache.release(sb);
                }
                return strValueOf;
            }
            return "";
        }
        return "";
    }

    public final String isReceptor() {
        if (TextUtils.equals(PlatformAbility.LIZIZ.getAccount().getCurUser().getUid(), String.valueOf(getCurrentMessage().getSender()))) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    private final void bindPrice() {
        Long lValueOf;
        DmtTextView dmtTextView = this.priceTv;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        String str = getCurrentMessage().getLocalExt().get("l:share_good_info_discount_price");
        if (str != null) {
            lValueOf = Long.valueOf(Long.parseLong(str));
        } else {
            lValueOf = null;
        }
        if (lValueOf == null || lValueOf.longValue() == 0) {
            ShareGoodContent shareGoodContent = this.currentShareGoodContent;
            if (shareGoodContent != null) {
                lValueOf = Long.valueOf(shareGoodContent.getPrice());
            } else {
                lValueOf = 0L;
            }
        }
        String price = getPrice(lValueOf.longValue());
        DmtTextView dmtTextView2 = this.priceTv;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(price);
        }
        this.leftWidth -= getShowTextWidth(this.priceTv, price);
        this.showProductPrice = price;
    }

    private final void bindPriceDes() {
        String str = getCurrentMessage().getLocalExt().get("l:share_good_info_price_desc");
        if (TextUtils.isEmpty(str)) {
            DmtTextView dmtTextView = this.priceDesTv;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
                return;
            }
            return;
        }
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLJI = ZoomUtils.LJI(context, 2);
        int showTextWidth = getShowTextWidth(this.priceDesTv, str);
        if (str != null && showTextWidth <= this.leftWidth - iLJI) {
            DmtTextView dmtTextView2 = this.priceDesTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            DmtTextView dmtTextView3 = this.priceDesTv;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(str);
            }
            this.leftWidth = (this.leftWidth - iLJI) - showTextWidth;
            this.showProduceDetailList.add(str);
            this.isShowPriceDesc = true;
            return;
        }
        DmtTextView dmtTextView4 = this.priceDesTv;
        if (dmtTextView4 != null) {
            dmtTextView4.setVisibility(8);
        }
    }

    public final String getECShareTrackParams() {
        JSONObject jSONObject;
        String ecomShareTrackParams;
        if (this.currentShareGoodContent == null) {
            return null;
        }
        new JSONObject();
        try {
            ShareGoodContent shareGoodContent = this.currentShareGoodContent;
            if (shareGoodContent == null || (ecomShareTrackParams = shareGoodContent.getEcomShareTrackParams()) == null || TextUtils.isEmpty(ecomShareTrackParams)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(ecomShareTrackParams);
            }
            addPriceInfo(jSONObject);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.sharegoods.ShareGoodsCellUI", "gecshtrap", "java/lang/Exception", ProfileManager.VERSION);
            ShareGoodContent shareGoodContent2 = this.currentShareGoodContent;
            if (shareGoodContent2 == null) {
                return null;
            }
            return shareGoodContent2.getEcomShareTrackParams();
        }
    }

    public final void logContentClick() {
        String str;
        ShareGoodContent shareGoodContent = this.content;
        if ((shareGoodContent instanceof ShareGoodContent) && shareGoodContent != null) {
            HashMap map = new HashMap();
            map.put(this.DATA_TYPE, this.COMMERCE_DATA);
            String str2 = this.CHAT_TYPE;
            if (isGroupChat(getCurrentMessage())) {
                str = "group";
            } else {
                str = "private";
            }
            map.put(str2, str);
            map.put(this.CONVERSATION_ID, getCurrentMessage().getConversationId());
            map.put(this.FROM_USER_ID, String.valueOf(getCurrentMessage().getSender()));
            map.put(this.IS_RECEPTOR, isReceptor());
            map.put(this.COMMODITY_ID, shareGoodContent.getPromotionId());
            map.put(this.COMMODITY_TYPE, shareGoodContent.getCommodityType());
            map.put(this.PRODUCT_ID, shareGoodContent.getProductId());
            C1866710yZG.LJFF("chat_product_share_click", map);
        }
    }

    private final void bindSalesInfo() {
        long saleCount;
        ShareGoodContent shareGoodContent = this.currentShareGoodContent;
        if (shareGoodContent != null) {
            saleCount = shareGoodContent.getSaleCount();
        } else {
            saleCount = 0;
        }
        if (saleCount < 100) {
            DmtTextView dmtTextView = this.salesCountTv;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
                return;
            }
            return;
        }
        String salesText = getSalesText();
        if (TextUtils.isEmpty(salesText)) {
            DmtTextView dmtTextView2 = this.salesCountTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(8);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getItemView().getResources().getString(R.string.__res_0x7f11406c));
        sb.append(salesText);
        String strRelease = StringBuilderCache.release(sb);
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (getShowTextWidth(this.salesCountTv, strRelease) <= this.leftWidth - ZoomUtils.LJI(context, 4)) {
            DmtTextView dmtTextView3 = this.salesCountTv;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(strRelease);
            }
            DmtTextView dmtTextView4 = this.salesCountTv;
            if (dmtTextView4 != null) {
                dmtTextView4.setVisibility(0);
            }
            this.showProduceDetailList.add(strRelease);
            return;
        }
        DmtTextView dmtTextView5 = this.salesCountTv;
        if (dmtTextView5 != null) {
            dmtTextView5.setVisibility(8);
        }
    }

    private final void bindStrikePrice() throws Resources.NotFoundException, NumberFormatException {
        TextPaint paint;
        if (this.isShowPriceDesc) {
            DmtTextView dmtTextView = this.strikePriceTv;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
                return;
            }
            return;
        }
        String string = getItemView().getContext().getResources().getString(R.string.__res_0x7f114663);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = getCurrentMessage().getLocalExt().get("l:share_good_info_regular_price");
        if (str != null) {
            long j = Long.parseLong(str);
            if (j != 0) {
                Context context = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iLJI = ZoomUtils.LJI(context, 4);
                String str2 = String.format(string, Arrays.copyOf(new Object[]{getPrice(j)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                int showTextWidth = getShowTextWidth(this.strikePriceTv, str2);
                if (showTextWidth <= this.leftWidth - iLJI) {
                    DmtTextView dmtTextView2 = this.strikePriceTv;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setText(str2);
                    }
                    DmtTextView dmtTextView3 = this.strikePriceTv;
                    if (dmtTextView3 != null && (paint = dmtTextView3.getPaint()) != null) {
                        paint.setFlags(16);
                    }
                    DmtTextView dmtTextView4 = this.strikePriceTv;
                    if (dmtTextView4 != null) {
                        dmtTextView4.setVisibility(0);
                    }
                    this.leftWidth = (this.leftWidth - iLJI) - showTextWidth;
                    this.showProduceDetailList.add(String.valueOf(j));
                    return;
                }
            }
        }
        DmtTextView dmtTextView5 = this.strikePriceTv;
        if (dmtTextView5 != null) {
            dmtTextView5.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        String str;
        String str2;
        super.onAttachedToWindow();
        if (this.content == null) {
            return;
        }
        C0MVV c0mvv = this.itemData;
        if (c0mvv != null && c0mvv.LIZIZ != 0) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1849290y7A shopping = platformAbility.getShopping();
            String eCShareTrackParams = getECShareTrackParams();
            platformAbility.getShopping().LJJII();
            int conversationType = getCurrentMessage().getConversationType();
            String conversationId = getCurrentMessage().getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            shopping.LJJIIZ(conversationType, eCShareTrackParams, "product_detail", conversationId);
        }
        HashMap map = new HashMap();
        map.put(this.DATA_TYPE, this.COMMERCE_DATA);
        String str3 = this.CHAT_TYPE;
        if (isGroupChat(getCurrentMessage())) {
            str = "group";
        } else {
            str = "private";
        }
        map.put(str3, str);
        map.put(this.CONVERSATION_ID, getCurrentMessage().getConversationId());
        map.put(this.FROM_USER_ID, String.valueOf(getCurrentMessage().getSender()));
        map.put(this.IS_RECEPTOR, isReceptor());
        String str4 = this.COMMODITY_ID;
        ShareGoodContent shareGoodContent = this.content;
        Intrinsics.checkNotNull(shareGoodContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent");
        String promotionId = shareGoodContent.getPromotionId();
        String str5 = "";
        if (promotionId == null) {
            promotionId = "";
        }
        map.put(str4, promotionId);
        String str6 = this.COMMODITY_TYPE;
        ShareGoodContent shareGoodContent2 = this.content;
        Intrinsics.checkNotNull(shareGoodContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent");
        String commodityType = shareGoodContent2.getCommodityType();
        if (commodityType == null) {
            commodityType = "";
        }
        map.put(str6, commodityType);
        String str7 = this.PRODUCT_ID;
        ShareGoodContent shareGoodContent3 = this.content;
        Intrinsics.checkNotNull(shareGoodContent3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent");
        String productId = shareGoodContent3.getProductId();
        if (productId == null) {
            productId = "";
        }
        map.put(str7, productId);
        ShareGoodContent shareGoodContent4 = this.content;
        Intrinsics.checkNotNull(shareGoodContent4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent");
        if (C1748690vUu.LIZ(shareGoodContent4.shopGuideId)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_from_shopping_guide", str2);
        ShareGoodContent shareGoodContent5 = this.content;
        Intrinsics.checkNotNull(shareGoodContent5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent");
        String str8 = shareGoodContent5.shopGuideId;
        if (str8 != null) {
            str5 = str8;
        }
        map.put("shopping_guide_id", str5);
        C1866710yZG.LJFF("chat_product_share_show", map);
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

    public final boolean isGroupChat(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            return true;
        }
        return false;
    }

    private final void addPriceInfo(JSONObject jSONObject) throws JSONException {
        if (!TextUtils.isEmpty(this.showProductPrice)) {
            jSONObject.put("chat_product_price", this.showProductPrice);
        }
        if (C1748690vUu.LIZIZ(this.showProduceDetailList)) {
            jSONObject.put("chat_product_detail", this.showProduceDetailList.toString());
        }
    }

    private final String getCountLimitSalesText(String str) {
        int length = str.length();
        List list = StringsKt___StringsKt.toList(str);
        String strRelease = "";
        for (int i = 0; i < length; i++) {
            if (i == length - 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(this.STRING_DOT);
                strRelease = StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(((Character) list.get(i)).charValue());
            strRelease = StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        if (getMHolderContext().getContentView() != null) {
            View contentView = getMHolderContext().getContentView();
            Intrinsics.checkNotNull(contentView);
            initViewRefs(contentView);
        } else {
            initViewRefs(getItemView());
        }
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        setOnClickListener();
    }

    private final String getPrice(long j) {
        long j2 = 100;
        if (j % j2 == 0) {
            return String.valueOf(j / j2);
        }
        if (j % 10 == 0) {
            String str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(div(j, 100.0d, 1))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(div(j, 100.0d, 2))}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    private final void initViewRefs(View view) {
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.userCountTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._30k_res_0x7f0ac28d);
        this.priceDesLayoutOpt = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fvy);
        this.priceUnitTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.um2);
        this.priceTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.umx);
        this.priceDesTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.umk);
        this.strikePriceTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_y);
        this.salesCountTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wrz);
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(message.isSelf());
        if (c0mysLIZ != null) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView = this.titleView;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZ.LJIIJJI));
            }
            DmtTextView dmtTextView2 = this.userCountTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZ.LJIIL));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getMetaParams(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent r7) throws org.json.JSONException {
        /*
            r6 = this;
            if (r7 == 0) goto Lc
            java.lang.String r1 = r7.getEcomShareTrackParams()
        L6:
            r4 = 0
            java.lang.String r5 = ""
            if (r1 == 0) goto L16
            goto Le
        Lc:
            r1 = 0
            goto L6
        Le:
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)     // Catch: java.lang.Exception -> L51
            if (r0 != 0) goto L16
            r0 = 0
            goto L17
        L16:
            r0 = 1
        L17:
            if (r0 != 0) goto L5d
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L51
            r3.<init>(r1)     // Catch: java.lang.Exception -> L51
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L51
            r2.<init>()     // Catch: java.lang.Exception -> L51
            java.lang.String r1 = r6.LIVE_ROOM_ID     // Catch: java.lang.Exception -> L51
            java.lang.String r0 = r3.optString(r1)     // Catch: java.lang.Exception -> L51
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L51
            java.lang.String r1 = r6.ENTER_FROM     // Catch: java.lang.Exception -> L51
            java.lang.String r0 = r3.optString(r1)     // Catch: java.lang.Exception -> L51
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L51
            java.lang.String r1 = r6.CHANNEL_ID     // Catch: java.lang.Exception -> L51
            java.lang.String r0 = r3.optString(r1)     // Catch: java.lang.Exception -> L51
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L51
            java.lang.String r1 = r6.CHANNEL_TYPE     // Catch: java.lang.Exception -> L51
            int r0 = r3.optInt(r1, r4)     // Catch: java.lang.Exception -> L51
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L51
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: java.lang.Exception -> L51
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L51
            return r1
        L51:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.sharegoods.ShareGoodsCellUI"
            java.lang.String r0 = "gmet1p"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L5d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoods.ShareGoodsCellUI.getMetaParams(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent):java.lang.String");
    }

    private final void setUserCount(ShareGoodContent shareGoodContent) {
        String strValueOf = String.valueOf(shareGoodContent.getUserCount());
        if (shareGoodContent.getUserCount() > 0) {
            if (shareGoodContent.getUserCount() >= this.COUNT_LIMIT) {
                String strSubstring = new DecimalFormat(this.COUNT_FORMAT).format(shareGoodContent.getUserCount() / this.COUNT_LIMIT_DOUBLE);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "format(...)");
                if (StringsKt__StringsJVMKt.endsWith$default(strSubstring, this.STRING_ZERO, false, 2, null) && StringsKt__StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) this.STRING_DOT, false, 2, (Object) null)) {
                    strSubstring = strSubstring.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, this.STRING_DOT, 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstring);
                sb.append(this.UNIT_WAN);
                strValueOf = StringBuilderCache.release(sb);
            }
            DmtTextView dmtTextView = this.userCountTv;
            if (dmtTextView != null) {
                Locale locale = Locale.getDefault();
                String string = getItemView().getContext().getString(R.string.__res_0x7f114060);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(locale, string, Arrays.copyOf(new Object[]{strValueOf}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                dmtTextView.setText(str);
            }
            DmtTextView dmtTextView2 = this.userCountTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.userCountTv;
        if (dmtTextView3 != null) {
            dmtTextView3.setVisibility(0);
        }
        DmtTextView dmtTextView4 = this.userCountTv;
        if (dmtTextView4 == null) {
            return;
        }
        dmtTextView4.setText(R.string.__res_0x7f11405f);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getShareGoodsMsgId(com.bytedance.im.core.model.Message r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoods.ShareGoodsCellUI.getShareGoodsMsgId(com.bytedance.im.core.model.Message):java.lang.String");
    }

    private final int getShowTextWidth(DmtTextView dmtTextView, String str) {
        TextPaint paint;
        if (str == null || dmtTextView == null || (paint = dmtTextView.getPaint()) == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return (int) paint.measureText(new SpannableStringBuilder(str), 0, str.length());
    }

    public final String getSourcePage(Message message, ShareGoodContent shareGoodContent) {
        if (message.getExt().get("saiyan_component_type") == null && message.getExt().get("a:saiyan_component_type") == null) {
            return "chat";
        }
        return this.FLAGSHOP_IM;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19b7, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final String getEnterMethod(Message message, ShareGoodContent shareGoodContent) {
        String enterMethod;
        if (message.getExt().get("saiyan_component_type") == null && message.getExt().get("a:saiyan_component_type") == null) {
            if (shareGoodContent == null || (enterMethod = shareGoodContent.getEnterMethod()) == null) {
                return "";
            }
            return enterMethod;
        }
        return this.CLICK_MESSAGE;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareGoodsState) c05i4, i, (List<? extends Object>) list);
    }

    private final double div(double d, double d2, int i) {
        if (i >= 0) {
            return new BigDecimal(Double.toString(d)).divide(new BigDecimal(Double.toString(d2)), i, 4).doubleValue();
        }
        "The scale must be a positive integer or zero".toString();
        throw new IllegalArgumentException("The scale must be a positive integer or zero");
    }

    public void onBindState(ShareGoodsState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MVV c0mvv;
        List<C1746200vQt> listLJIIJJI;
        C1746200vQt c1746200vQt;
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MVV) {
            c0mvv = (C0MVV) c0mxr;
        } else {
            c0mvv = null;
        }
        this.itemData = c0mvv;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        updateContentBg(getCurrentMessage());
        ShareGoodContent shareGoodContent = this.content;
        if (shareGoodContent != null) {
            this.currentShareGoodContent = shareGoodContent;
            DmtTextView dmtTextView = this.titleView;
            if (dmtTextView != null) {
                dmtTextView.setText(shareGoodContent.getTitle());
            }
            DmtTextView dmtTextView2 = this.userCountTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            LinearLayout linearLayout = this.priceDesLayoutOpt;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            setUserCount(shareGoodContent);
            RemoteImageView remoteImageView = this.iconView;
            if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                hierarchy.setPlaceholderImage(R.drawable.im_img_im_good_placeholder);
            }
            C0MVV c0mvv2 = this.itemData;
            if (c0mvv2 != null && (listLJIIJJI = c0mvv2.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                ImFrescoHelper.LJIIIZ(c1746200vQt, this.iconView, null, null, null, false);
            } else {
                C555440Ljf c555440Ljf = new C555440Ljf(this.iconView);
                c555440Ljf.LIZ.setUrlModel(shareGoodContent.getAvatar());
                c555440Ljf.LIZ("cause_ShareGoodsViewHolder");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            }
            C571090MLg.LJII(getCurrentMessage());
        }
    }
}
