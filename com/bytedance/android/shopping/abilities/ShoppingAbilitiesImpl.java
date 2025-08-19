package com.bytedance.android.shopping.abilities;

import X.C0D2Z;
import X.C2399551Ipq;
import X.C337620D5h;
import X.C337730D5s;
import X.C343870DTi;
import X.C451301iW;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.pdp.PDPPreloadStrategy;
import com.bytedance.android.ec.base.pdp.PackDataSource;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.common.api.ISkuPanelService;
import com.bytedance.android.ec.common.api.abilities.AddCartOptional;
import com.bytedance.android.ec.common.api.abilities.AddCartRequired;
import com.bytedance.android.ec.common.api.abilities.AddCartResult;
import com.bytedance.android.ec.common.api.abilities.CollectCallback;
import com.bytedance.android.ec.common.api.abilities.CollectOptional;
import com.bytedance.android.ec.common.api.abilities.CollectRequired;
import com.bytedance.android.ec.common.api.abilities.ECShareResources;
import com.bytedance.android.ec.common.api.abilities.EnterCartCallback;
import com.bytedance.android.ec.common.api.abilities.EnterCartOptional;
import com.bytedance.android.ec.common.api.abilities.EnterCartRequired;
import com.bytedance.android.ec.common.api.abilities.IMCallback;
import com.bytedance.android.ec.common.api.abilities.IMOptional;
import com.bytedance.android.ec.common.api.abilities.IMRequired;
import com.bytedance.android.ec.common.api.abilities.IShoppingAbilities;
import com.bytedance.android.ec.common.api.abilities.OrderOptional;
import com.bytedance.android.ec.common.api.abilities.OrderRequired;
import com.bytedance.android.ec.common.api.abilities.PDPAction;
import com.bytedance.android.ec.common.api.abilities.PDPOptional;
import com.bytedance.android.ec.common.api.abilities.PDPRequired;
import com.bytedance.android.ec.common.api.abilities.PDPResult;
import com.bytedance.android.ec.common.api.abilities.SKUCallback;
import com.bytedance.android.ec.common.api.abilities.SKUOptional;
import com.bytedance.android.ec.common.api.abilities.SKURequired;
import com.bytedance.android.ec.common.api.abilities.ShareCallback;
import com.bytedance.android.ec.common.api.abilities.ShareOptional;
import com.bytedance.android.ec.common.api.abilities.ShareRequired;
import com.bytedance.android.ec.model.BuyNowPreloadParams;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.sku.DefaultSelect;
import com.bytedance.android.ec.model.sku.SkuCheckResult;
import com.bytedance.android.ec.model.sku.SkuExtraData;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.abilities.pdp.PdpAbilitiesHandler;
import com.bytedance.android.shopping.anchorv3.AnchorV3Starter;
import com.bytedance.android.shopping.anchorv4.bottom.AddCartComponentAbility;
import com.bytedance.android.shopping.anchorv4.bottom.CollectComponentAbility;
import com.bytedance.android.shopping.anchorv4.bottom.EnterCartComponentAbility;
import com.bytedance.android.shopping.anchorv4.bottom.IMComponentAbility;
import com.bytedance.android.shopping.api.host.IECShareHostService;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ShoppingAbilitiesImpl implements IShoppingAbilities {
    @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
    public final void submitOrderDirectly(OrderRequired orderRequired, OrderOptional orderOptional) {
        Intrinsics.checkNotNullParameter(orderRequired, "orderRequired");
        Intrinsics.checkNotNullParameter(orderOptional, "orderOptional");
    }

    @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
    public final void watchPDPAction(Function1<? super PDPAction, Unit> watch) {
        Intrinsics.checkNotNullParameter(watch, "watch");
    }

    @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
    public final void addCartDirectly(View view, AddCartRequired addCartRequired, AddCartOptional addCartOptional, AddCartResult addCartResult) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(addCartRequired, "addCartRequired");
        Intrinsics.checkNotNullParameter(addCartOptional, "addCartOptional");
        new AddCartComponentAbility(view, addCartRequired, addCartOptional, addCartResult).LIZIZ();
    }

    @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
    public final void enterCart(Context context, EnterCartRequired cartRequired, EnterCartOptional cartOptional, EnterCartCallback enterCartCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cartRequired, "cartRequired");
        Intrinsics.checkNotNullParameter(cartOptional, "cartOptional");
        new EnterCartComponentAbility(context, cartRequired, cartOptional, enterCartCallback).LIZIZ();
    }

    @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
    public final void openIM(Context context, IMRequired imRequired, IMOptional imOptional, IMCallback callbacks) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imRequired, "imRequired");
        Intrinsics.checkNotNullParameter(imOptional, "imOptional");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        new IMComponentAbility(context, imRequired, imOptional, callbacks).LIZIZ();
    }

    @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
    public final Disposable pdpCollect(Context context, CollectRequired collectRequired, CollectOptional collectOptional, CollectCallback callbacks) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(collectRequired, "collectRequired");
        Intrinsics.checkNotNullParameter(collectOptional, "collectOptional");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        return new CollectComponentAbility(context, collectRequired, collectOptional, callbacks).LIZIZ();
    }

    @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
    public final void openPDP(Context context, PDPRequired pdpRequired, PDPOptional pdpOptional, PDPResult pDPResult) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pdpRequired, "pdpRequired");
        Intrinsics.checkNotNullParameter(pdpOptional, "pdpOptional");
        PdpAbilitiesHandler pdpAbilitiesHandler = new PdpAbilitiesHandler(pdpRequired, pdpOptional, pDPResult);
        AnchorV3Starter.Companion companion = AnchorV3Starter.LJJJIL;
        PDPRequired pDPRequired = pdpAbilitiesHandler.LIZ;
        PDPOptional pDPOptional = pdpAbilitiesHandler.LIZIZ;
        PDPResult pDPResult2 = pdpAbilitiesHandler.LIZJ;
        companion.getClass();
        AnchorV3Starter anchorV3StarterLIZIZ = AnchorV3Starter.Companion.LIZIZ(context, pDPRequired, pDPOptional, pDPResult2);
        C0D2Z tracker = pdpAbilitiesHandler.LIZLLL;
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        anchorV3StarterLIZIZ.LJJIZ = tracker;
        anchorV3StarterLIZIZ.LJIILJJIL();
        C0D2Z c0d2z = pdpAbilitiesHandler.LIZLLL;
        if (c0d2z.b) {
            c0d2z.doEventAction("shopping_abilities_pdp_start", new Pair[0]);
        }
    }

    @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
    public final ISkuPanelService openSKU(FragmentManager fragmentManager, SKURequired skuRequired, SKUOptional skuOptional, SKUCallback sKUCallback) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        SkuRestoreState skuRestoreState;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString5;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString6;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString7;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString8;
        ISkuLiveService skuLiveService;
        Function0<String> promotionListEntranceInfo;
        Function2<SkuParams, Long, Unit> adLogCallBack;
        Function1<String, Unit> finishPlaybackPageListener;
        Function1<SkuProductDetailInfo, Unit> refreshDetailInfoCallback;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(skuRequired, "skuRequired");
        Intrinsics.checkNotNullParameter(skuOptional, "skuOptional");
        IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
        Function1<SkuCheckResult, Unit> skuCheckResultCallback = null;
        if (iECCommonService == null) {
            return null;
        }
        JSONObject logData = skuOptional.getLogData();
        if (logData != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(logData);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        boolean addShopCart = skuOptional.getAddShopCart();
        String orderUrl = skuOptional.getOrderUrl();
        int applyCoupon = skuOptional.getApplyCoupon();
        String[] defaultSelectedSpecId = skuOptional.getDefaultSelectedSpecId();
        if (defaultSelectedSpecId != null) {
            skuRestoreState = new SkuRestoreState(defaultSelectedSpecId.length);
            skuRestoreState.setSelectSkuKeys(defaultSelectedSpecId);
            skuRestoreState.setSelectedSkuId(skuOptional.getDefaultSelectedSkuId());
            skuRestoreState.setProductCount(skuOptional.getDefaultBuyCount());
        } else {
            skuRestoreState = null;
        }
        List<PromotionBenefitLabel> benefitLabels = skuOptional.getBenefitLabels();
        String detailUrl = skuOptional.getDetailUrl();
        boolean showSoldOutNotice = skuOptional.getShowSoldOutNotice();
        String promotionId = skuRequired.getPromotionId();
        int sceneType = skuOptional.getSceneType();
        int actionType = skuRequired.getActionType();
        int addToastType = skuOptional.getAddToastType();
        String enterMethod = skuOptional.getEnterMethod();
        boolean zIsGroupingBuy = skuOptional.isGroupingBuy();
        String productId = skuOptional.getProductId();
        Map<String, String> mapLIZIZ = C451301iW.LIZIZ(skuOptional.getEventParams());
        JSONObject transmissibleLiveJson = skuOptional.getTransmissibleLiveJson();
        if (transmissibleLiveJson != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(transmissibleLiveJson);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
        }
        String authorId = skuOptional.getAuthorId();
        String secAuthorId = skuOptional.getSecAuthorId();
        String itemId = skuOptional.getItemId();
        String roomId = skuOptional.getRoomId();
        JSONObject entranceInfo = skuOptional.getEntranceInfo();
        if (entranceInfo != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(entranceInfo);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = null;
        }
        String shopId = skuOptional.getShopId();
        String enterFrom = skuOptional.getEnterFrom();
        JSONObject addCartExtra = skuOptional.getAddCartExtra();
        if (addCartExtra != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(addCartExtra);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = null;
        }
        String promotionSource = skuOptional.getPromotionSource();
        Map<String, String> mapLIZIZ2 = C451301iW.LIZIZ(skuOptional.getLiveEventParams());
        Integer eventPrefixType = skuOptional.getEventPrefixType();
        JSONObject addCartEntranceInfo = skuOptional.getAddCartEntranceInfo();
        if (addCartEntranceInfo != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(addCartEntranceInfo);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString5 = null;
        }
        JSONObject skuLogExtra = skuOptional.getSkuLogExtra();
        if (skuLogExtra != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(skuLogExtra);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString6 = null;
        }
        ECAdInfo latestRecommendFeedAdInfo = C2399551Ipq.LIZIZ.getLatestRecommendFeedAdInfo(skuOptional.getAuthorId());
        String creativeId = skuOptional.getCreativeId();
        String str = "";
        if (creativeId == null) {
            creativeId = "";
        }
        String logExtra = skuOptional.getLogExtra();
        if (logExtra == null) {
            logExtra = "";
        }
        String adExtraData = skuOptional.getAdExtraData();
        if (adExtraData == null) {
            adExtraData = "";
        }
        String groupId = skuOptional.getGroupId();
        if (groupId != null) {
            str = groupId;
        }
        ECAdLogExtra eCAdLogExtra = new ECAdLogExtra(creativeId, logExtra, adExtraData, str);
        ECBoltParam eCBoltParam = new ECBoltParam(skuOptional.getActivityId(), skuOptional.getNewSourceId());
        JSONObject detailEventAdditions = skuOptional.getDetailEventAdditions();
        if (detailEventAdditions != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(detailEventAdditions);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString7 = null;
        }
        String spellGroupId = skuOptional.getSpellGroupId();
        String marketChannel = skuOptional.getMarketChannel();
        JSONObject transmissibleFeedJson = skuOptional.getTransmissibleFeedJson();
        if (transmissibleFeedJson != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(transmissibleFeedJson);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString8 = null;
        }
        SkuExtraData skuExtraData = new SkuExtraData(null, null, false, null, null, null, null, null, null, null, marketChannel, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString8, null);
        String receiveAddressId = skuOptional.getReceiveAddressId();
        BuyNowPreloadParams buyNowPreloadParams = skuOptional.getBuyNowPreloadParams();
        String combinationId = skuOptional.getCombinationId();
        String extraParams = skuOptional.getExtraParams();
        boolean scrollToDouInstallment = skuOptional.getScrollToDouInstallment();
        Function1<SkuShowAndDismissState, Unit> showAndDismissListener = null;
        SkuParams skuParams = new SkuParams(new DefaultSelect(skuOptional.getHotSaleSkuId(), skuOptional.getHotSaleType(), skuOptional.getDefaultSelectedSkuId(), Long.valueOf(skuOptional.getDefaultBuyCount()), false, false), skuExtraData, skuRestoreState, Boolean.FALSE, buyNowPreloadParams, -1, null, eventPrefixType, null, false, skuOptional.getUsePrerenderSku(), skuOptional.getSkuPrerenderId(), 0, showSoldOutNotice, productId, promotionId, promotionSource, true, shopId, combinationId, authorId, secAuthorId, "", itemId, roomId, zIsGroupingBuy, actionType, sceneType, skuOptional.getSelectCarId(), orderUrl, applyCoupon, detailUrl, benefitLabels, null, skuOptional.LJJJLL, skuOptional.getChannelId(), skuOptional.getChannelType(), enterFrom, null, null, null, 0, receiveAddressId, null, null, null, scrollToDouInstallment, 0, null, null, skuOptional.LJJJLIIL, null, 0, null, 0.5f, null, eCAdLogExtra, eCBoltParam, null, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, null, mapLIZIZ, null, enterMethod, null, 0L, "ShoppingAbilitiesImpl-openSKU", null, null, null, null, null, addShopCart, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, spellGroupId, latestRecommendFeedAdInfo, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString7, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString6, mapLIZIZ2, addToastType, 0, false, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString5, "", "", false, null, extraParams, null, null, null, null, null, null);
        if (sKUCallback != null) {
            skuLiveService = sKUCallback.getSkuLiveService();
            promotionListEntranceInfo = sKUCallback.getPromotionListEntranceInfo();
            adLogCallBack = sKUCallback.getAdLogCallBack();
            finishPlaybackPageListener = sKUCallback.getFinishPlaybackPageListener();
            showAndDismissListener = sKUCallback.getShowAndDismissListener();
            refreshDetailInfoCallback = sKUCallback.getRefreshDetailInfoCallback();
        } else {
            skuLiveService = null;
            promotionListEntranceInfo = null;
            adLogCallBack = null;
            finishPlaybackPageListener = null;
            refreshDetailInfoCallback = null;
        }
        ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(sKUCallback, 59);
        if (sKUCallback != null) {
            skuCheckResultCallback = sKUCallback.getSkuCheckResultCallback();
        }
        return IECCommonService.DefaultImpls.showSkuPanel$default(iECCommonService, fragmentManager, skuParams, skuLiveService, null, promotionListEntranceInfo, adLogCallBack, finishPlaybackPageListener, showAndDismissListener, refreshDetailInfoCallback, aLambdaS891S0100000_7, skuCheckResultCallback, 0, null, null, 14344, null);
    }

    @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
    public final void pdpShare(ECShareResources ecShareResources, ShareRequired shareRequired, ShareOptional shareOptional, ShareCallback shareCallback) throws JSONException {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(ecShareResources, "ecShareResources");
        Intrinsics.checkNotNullParameter(shareRequired, "shareRequired");
        Intrinsics.checkNotNullParameter(shareOptional, "shareOptional");
        Intrinsics.checkNotNullParameter(shareCallback, "shareCallback");
        C337730D5s c337730D5s = new C337730D5s(ecShareResources, shareRequired, shareOptional, shareCallback);
        c337730D5s.LIZLLL.logCallback();
        Bundle bundle = new Bundle();
        bundle.putString("button_location", c337730D5s.LIZJ.getButtonLocation());
        bundle.putString("author_id", c337730D5s.LIZJ.getAuthorId());
        bundle.putString("sec_author_id", c337730D5s.LIZJ.getSecAuthorId());
        bundle.putString("item_id", c337730D5s.LIZJ.getItemId());
        bundle.putString("meta_param", c337730D5s.LIZJ.getMetaParamWithoutSceneId());
        bundle.putString("source_page", c337730D5s.LIZIZ.getSourcePage());
        bundle.putString("enter_method", c337730D5s.LIZJ.getEnterMethod());
        bundle.putString("detail_url", c337730D5s.LIZIZ.getDetailUrl());
        bundle.putString("share_template", c337730D5s.LIZIZ.getShareTemplate());
        bundle.putString(MiPushMessage.KEY_TITLE, c337730D5s.LIZIZ.getTitle());
        bundle.putLong("price", c337730D5s.LIZIZ.getPrice());
        bundle.putSerializable("image", c337730D5s.LIZIZ.getImage());
        bundle.putString("promotion_id", c337730D5s.LIZIZ.getPromotionId());
        bundle.putString("product_id", c337730D5s.LIZIZ.getProductId());
        String itemId = c337730D5s.LIZJ.getItemId();
        Object obj = null;
        if (itemId == null || !C337620D5h.LIZJ(itemId)) {
            itemId = null;
        }
        bundle.putString("video_id", itemId);
        bundle.putString("live_id", c337730D5s.LIZJ.getRoomId());
        if (c337730D5s.LIZJ.isShopGuide()) {
            bundle.putString("shop_guide_id", c337730D5s.LIZJ.getShopGuideId());
        }
        bundle.putString("shop_id", c337730D5s.LIZIZ.getShopId());
        bundle.putString("share_action_type", c337730D5s.LIZIZ.getShareActionType());
        bundle.putInt("visitor_count", c337730D5s.LIZIZ.getVisitorCount());
        bundle.putLong("promotion_source", c337730D5s.LIZIZ.getPromotionSource());
        JSONObject jSONObject = new JSONObject();
        String marketChannel = c337730D5s.LIZJ.getMarketChannel();
        if (marketChannel == null || !C337620D5h.LIZJ(marketChannel)) {
            marketChannel = null;
        }
        jSONObject.put("marketing_channel", marketChannel);
        String secAuthorId = c337730D5s.LIZJ.getSecAuthorId();
        if (secAuthorId != null && C337620D5h.LIZJ(secAuthorId)) {
            obj = secAuthorId;
        }
        jSONObject.put("sec_author_id", obj);
        bundle.putString("request_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        bundle.putInt("million_discount_product", c337730D5s.LIZJ.getMillionDiscount() ? 1 : 0);
        bundle.putString("carrier_source", c337730D5s.LIZJ.getCarrierSource());
        Long saleCount = c337730D5s.LIZJ.getSaleCount();
        if (saleCount != null) {
            bundle.putLong("sale_count", saleCount.longValue());
        }
        bundle.putSerializable(Constants.PHONE_BRAND, c337730D5s.LIZJ.getBrand());
        bundle.putString("is_from_inflow_feed", c337730D5s.LIZJ.isFromInflowFeed());
        Integer requestPage = c337730D5s.LIZIZ.getRequestPage();
        if (requestPage != null) {
            iIntValue = requestPage.intValue();
        } else {
            iIntValue = 1;
        }
        bundle.putInt("request_page", iIntValue);
        bundle.putString("share_extra_info", c337730D5s.LIZJ.getShareExtraInfo());
        bundle.putString("channel_id", c337730D5s.LIZIZ.getChannelId());
        Integer channelType = c337730D5s.LIZIZ.getChannelType();
        if (channelType != null) {
            iIntValue2 = channelType.intValue();
        } else {
            iIntValue2 = 0;
        }
        bundle.putInt("channel_type", iIntValue2);
        bundle.putString("share_panel_title", c337730D5s.LIZJ.getSharePanelTitle());
        bundle.putString("share_token", c337730D5s.LIZJ.getShareToken());
        bundle.putString("rule_page_url", c337730D5s.LIZJ.getRulePageUrl());
        c337730D5s.LIZLLL.logWithEventParams(bundle);
        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            if (c337730D5s.LIZJ.isShopGuide()) {
                UIUtils.displayToast(c337730D5s.LIZ.getContext(), R.string.__res_0x7f118310);
            }
            IECShareHostService.DefaultImpls.shareAnchorV3Good$default(C343870DTi.LIZIZ, bundle, currentActivity, c337730D5s.LIZ.getView(), null, 8, null);
        }
    }

    @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
    public final void preloadPdpBySchema(Context context, PDPRequired pdpRequired, PDPOptional pdpOptional, PDPResult pDPResult, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pdpRequired, "pdpRequired");
        Intrinsics.checkNotNullParameter(pdpOptional, "pdpOptional");
        Intrinsics.checkNotNullParameter(schema, "schema");
        new PdpAbilitiesHandler(pdpRequired, pdpOptional, pDPResult);
        PdpAbilitiesHandler.LIZ(context, schema);
    }

    @Override // com.bytedance.android.ec.common.api.abilities.IShoppingAbilities
    public final void preloadPDP(Context context, PDPRequired pdpRequired, PDPOptional pdpOptional, PDPResult pDPResult, PDPPreloadStrategy pDPPreloadStrategy) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pdpRequired, "pdpRequired");
        Intrinsics.checkNotNullParameter(pdpOptional, "pdpOptional");
        if (pDPPreloadStrategy == null) {
            new PDPPreloadStrategy(PackDataSource.FORCE_NET);
        }
        PdpAbilitiesHandler pdpAbilitiesHandler = new PdpAbilitiesHandler(pdpRequired, pdpOptional, pDPResult);
        AnchorV3Starter.Companion companion = AnchorV3Starter.LJJJIL;
        PDPRequired pDPRequired = pdpAbilitiesHandler.LIZ;
        PDPOptional pDPOptional = pdpAbilitiesHandler.LIZIZ;
        PDPResult pDPResult2 = pdpAbilitiesHandler.LIZJ;
        companion.getClass();
        AnchorV3Starter anchorV3StarterLIZIZ = AnchorV3Starter.Companion.LIZIZ(context, pDPRequired, pDPOptional, pDPResult2);
        C0D2Z tracker = pdpAbilitiesHandler.LIZLLL;
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        anchorV3StarterLIZIZ.LJJIZ = tracker;
        anchorV3StarterLIZIZ.LJIIJ();
        C0D2Z c0d2z = pdpAbilitiesHandler.LIZLLL;
        if (c0d2z.b) {
            c0d2z.doEventAction("shopping_abilities_pdp_preload", new Pair[0]);
        }
    }
}
