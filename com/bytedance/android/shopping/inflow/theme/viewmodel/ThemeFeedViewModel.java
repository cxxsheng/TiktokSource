package com.bytedance.android.shopping.inflow.theme.viewmodel;

import X.C0DQ7;
import X.C0DQM;
import X.C326750Ckg;
import X.C337620D5h;
import X.C341330DJo;
import X.C342030DMg;
import X.C342200DMx;
import X.C342290DNg;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.model.order.ProductPurchaseInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionSubsidizedActivity;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.AnchorV3Starter;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.api.anchorv3.ECAwemeItemInfo;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECProductDetailPageShowStyle;
import com.bytedance.android.shopping.api.anchorv3.ECProductInfo;
import com.bytedance.android.shopping.inflow.common.action.ProductFeedActionHelper;
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardRepository;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS57S0301000_7;
import kotlin.jvm.internal.ALambdaS61S0201000_7;
import kotlin.jvm.internal.ALambdaS7S0501000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ThemeFeedViewModel extends JediViewModel<ThemeFeedState> {
    public InFeedParams a;
    public ProductFeedActionHelper b;
    public C342200DMx c;
    public long d;
    public long e;
    public InFeedCardRepository f;
    public final AConsumerS95S0100000_7 g = new AConsumerS95S0100000_7(this, 81);

    public final void bl1() {
        withState(new ALambdaS891S0100000_7(this, 409));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ThemeFeedState(CollectionsKt__CollectionsKt.emptyList(), false, true);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        InFeedParams inFeedParams = this.a;
        if (inFeedParams != null) {
            C0DQM.LIZ(inFeedParams);
        }
        C342200DMx c342200DMx = this.c;
        if (c342200DMx != null) {
            c342200DMx.LJIJI(this.e, null);
        }
    }

    public final void Zk1(BtmItemBuilder btmItemBuilder) {
        withState(new ALambdaS61S0201000_7(btmItemBuilder, this, 0, 4));
    }

    public final void Yk1(FeedCard feedCard, int i, Function0<Unit> function0, BtmItemBuilder btmItemBuilder) throws JSONException {
        FeedCardProduct product;
        PromotionProductStruct product2;
        String productId;
        String pageName;
        String str;
        String strLIZ;
        String pageName2;
        Map<String, Object> tracker;
        String marketingChannel;
        Map<String, Object> tracker2;
        Intrinsics.checkNotNullParameter(feedCard, "feedCard");
        BcmParams bcmParams = new BcmParams();
        InFeedParams inFeedParams = this.a;
        if (inFeedParams != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            PromotionProductBaseStruct baseInfo = product2.getBaseInfo();
            if (baseInfo != null) {
                productId = baseInfo.getProductId();
            } else {
                productId = null;
            }
            String strLJIIIZ = C337620D5h.LJIIIZ(productId);
            SkuRestoreState skuRestoreState = null;
            AnchorV3Param anchorV3Param = new AnchorV3Param(new AnchorV3PromotionRequestParam(null, null, null, "", null, "", null, "", "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, Boolean.FALSE, null, 0, null, false, null, "", false, false, null, 0, 0, null, null, null, null), product2, null, null, null, "", "", null, null, null, null, null, null, null, null, null, false, null, null, 0, null, null, null, "", "", "", "", false, null, null, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, "", false, null, null, false);
            JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[15];
            String productSourcePage = inFeedParams.getProductSourcePage();
            String str2 = "";
            if (productSourcePage == null) {
                productSourcePage = "";
            }
            jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_source_page", productSourcePage);
            InFeedParams inFeedParams2 = this.a;
            if (inFeedParams2 != null) {
                pageName = inFeedParams2.getPageName();
            } else {
                pageName = null;
            }
            if (Intrinsics.areEqual(pageName, "feed_product_page")) {
                str = "feed_product_page";
            } else {
                str = "inflow";
            }
            jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("new_source_type", str);
            jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("module_label", "guess_you_like_product");
            jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("carrier_type", "full_screen_card");
            jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("module_label", "guess_you_like_product");
            String productSourcePage2 = inFeedParams.getProductSourcePage();
            if (productSourcePage2 == null) {
                productSourcePage2 = "";
            }
            jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("product_source_page", productSourcePage2);
            jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("carrier_type", "full_screen_card");
            String carrierSource = inFeedParams.getCarrierSource();
            if (carrierSource == null) {
                carrierSource = "";
            }
            jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("carrier_source", carrierSource);
            jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("source_method", "guess_you_like");
            C342030DMg respExtra = feedCard.getRespExtra();
            if (respExtra == null || (strLIZ = respExtra.LIZ()) == null) {
                strLIZ = "";
            }
            jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("request_id", strLIZ);
            jSONObjectEnvPairArr[10] = JsonDslUtilKt.objto("outflow_order", C337620D5h.LJI(inFeedParams.getOutflowRank()));
            jSONObjectEnvPairArr[11] = JsonDslUtilKt.objto("inflow_order", i);
            String prevPage = inFeedParams.getPrevPage();
            if (prevPage == null) {
                prevPage = "";
            }
            jSONObjectEnvPairArr[12] = JsonDslUtilKt.objto("previous_page", prevPage);
            String tabId = inFeedParams.getTabId();
            if (tabId == null) {
                tabId = "";
            }
            jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("tab_id", tabId);
            String updateProductIdLogExtra = inFeedParams.getUpdateProductIdLogExtra(strLJIIIZ);
            if (updateProductIdLogExtra != null) {
                str2 = updateProductIdLogExtra;
            }
            jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("label_info", str2);
            JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
            InFeedParams inFeedParams3 = this.a;
            if (inFeedParams3 != null) {
                pageName2 = inFeedParams3.getPageName();
            } else {
                pageName2 = null;
            }
            if (Intrinsics.areEqual(pageName2, "feed_product_page")) {
                InFeedParams inFeedParams4 = this.a;
                if (inFeedParams4 != null && (tracker2 = inFeedParams4.getTracker()) != null) {
                    ArrayList arrayList = new ArrayList(tracker2.size());
                    for (Map.Entry<String, Object> entry : tracker2.entrySet()) {
                        if (!Intrinsics.areEqual(entry.getKey(), "page_name")) {
                            jSONObjectJsonObj.put(entry.getKey(), entry.getValue());
                        }
                        arrayList.add(Unit.INSTANCE);
                    }
                }
            } else {
                InFeedParams inFeedParams5 = this.a;
                if (inFeedParams5 != null && (tracker = inFeedParams5.getTracker()) != null) {
                    ArrayList arrayList2 = new ArrayList(tracker.size());
                    for (Map.Entry<String, Object> entry2 : tracker.entrySet()) {
                        if (!jSONObjectJsonObj.has(entry2.getKey())) {
                            jSONObjectJsonObj.put(entry2.getKey(), entry2.getValue());
                        }
                        arrayList2.add(Unit.INSTANCE);
                    }
                }
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            ALambdaS480S0200000_7 aLambdaS480S0200000_7 = new ALambdaS480S0200000_7(product2, (PromotionProductStruct) function0, (Function0<Unit>) 132);
            ALambdaS57S0301000_7 aLambdaS57S0301000_7 = new ALambdaS57S0301000_7(this, feedCard, inFeedParams, i, 6);
            ALambdaS7S0501000_7 aLambdaS7S0501000_7 = new ALambdaS7S0501000_7(product2, (PromotionProductStruct) function0, (Function0<Unit>) this, (ThemeFeedViewModel) feedCard, (FeedCard) inFeedParams, (InFeedParams) i, 1);
            ProductFeedActionHelper productFeedActionHelper = this.b;
            if (productFeedActionHelper != null) {
                skuRestoreState = productFeedActionHelper.LIZJ;
            }
            ProductPurchaseInfo productPurchaseInfo = new ProductPurchaseInfo(true, product2, "product_detail", aLambdaS480S0200000_7, aLambdaS57S0301000_7, aLambdaS7S0501000_7, skuRestoreState, new ALambdaS891S0100000_7(this, 410), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            ProductFeedActionHelper productFeedActionHelper2 = this.b;
            if (productFeedActionHelper2 != null) {
                PromotionProductExtraStruct extraInfo = product2.getExtraInfo();
                if (extraInfo != null) {
                    marketingChannel = extraInfo.getMarketingChannel();
                } else {
                    marketingChannel = null;
                }
                productFeedActionHelper2.LIZ(productPurchaseInfo, anchorV3Param, marketingChannel, btmItemBuilder, bcmParams, feedCard.getProductV2());
            }
        }
    }

    public final void al1(Context context, int i, FeedCard feedCard, BtmItemBuilder btmItemBuilder) {
        PromotionProductStruct product;
        String productId;
        String productId2;
        String prevPage;
        String productSourcePage;
        String carrierSource;
        String strLIZ;
        String recommendInfo;
        Integer outflowRank;
        String tabName;
        String tabId;
        String eSceneId;
        String updateProductIdLogExtra;
        String pageName;
        Map<String, Object> tracker;
        String promotionId;
        String productId3;
        String enterFrom;
        C341330DJo c341330DJoLIZLLL;
        String marketingChannel;
        String marketingChannel2;
        String recommendInfo2;
        Map<String, Object> tracker2;
        PromotionProductStruct product2;
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductActivitiesStruct activities;
        PromotionSubsidizedActivity subsidizedActivity;
        Integer type;
        PromotionProductStruct product3;
        PromotionProductBaseStruct baseInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedCard, "feedCard");
        FeedCardProduct product4 = feedCard.getProduct();
        if (product4 != null && (product = product4.getProduct()) != null) {
            PromotionProductBaseStruct baseInfo2 = product.getBaseInfo();
            String strLIZIZ = null;
            if (baseInfo2 != null) {
                productId = baseInfo2.getProductId();
            } else {
                productId = null;
            }
            String strLJIIIZ = C337620D5h.LJIIIZ(productId);
            BcmParams bcmParams = new BcmParams();
            JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[17];
            FeedCardProduct product5 = feedCard.getProduct();
            if (product5 != null && (product3 = product5.getProduct()) != null && (baseInfo = product3.getBaseInfo()) != null) {
                productId2 = baseInfo.getProductId();
            } else {
                productId2 = null;
            }
            String str = "";
            if (productId2 == null) {
                productId2 = "";
            }
            jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_id", productId2);
            InFeedParams inFeedParams = this.a;
            if (inFeedParams == null || (prevPage = inFeedParams.getPrevPage()) == null) {
                prevPage = "";
            }
            jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("previous_page", prevPage);
            InFeedParams inFeedParams2 = this.a;
            if (inFeedParams2 == null || (productSourcePage = inFeedParams2.getProductSourcePage()) == null) {
                productSourcePage = "";
            }
            jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("product_source_page", productSourcePage);
            InFeedParams inFeedParams3 = this.a;
            if (inFeedParams3 == null || (carrierSource = inFeedParams3.getCarrierSource()) == null) {
                carrierSource = "";
            }
            jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("carrier_source", carrierSource);
            jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("source_method", "guess_you_like");
            jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("module_label", "guess_you_like_product");
            C342030DMg respExtra = feedCard.getRespExtra();
            if (respExtra == null || (strLIZ = respExtra.LIZ()) == null) {
                strLIZ = "";
            }
            jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("request_id", strLIZ);
            FeedCardProduct product6 = feedCard.getProduct();
            if (product6 == null || (recommendInfo = product6.getRecommendInfo()) == null) {
                recommendInfo = "";
            }
            jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("recommend_info", recommendInfo);
            jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("click_order", String.valueOf(i));
            jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("inflow_order", String.valueOf(i));
            InFeedParams inFeedParams4 = this.a;
            if (inFeedParams4 != null) {
                outflowRank = inFeedParams4.getOutflowRank();
            } else {
                outflowRank = null;
            }
            jSONObjectEnvPairArr[10] = JsonDslUtilKt.objto("outflow_order", C337620D5h.LJI(outflowRank));
            InFeedParams inFeedParams5 = this.a;
            if (inFeedParams5 == null || (tabName = inFeedParams5.getTabName()) == null) {
                tabName = "";
            }
            jSONObjectEnvPairArr[11] = JsonDslUtilKt.objto("tab_name", tabName);
            InFeedParams inFeedParams6 = this.a;
            if (inFeedParams6 == null || (tabId = inFeedParams6.getTabId()) == null) {
                tabId = "";
            }
            jSONObjectEnvPairArr[12] = JsonDslUtilKt.objto("tab_id", tabId);
            InFeedParams inFeedParams7 = this.a;
            if (inFeedParams7 == null || (eSceneId = inFeedParams7.getESceneId()) == null) {
                eSceneId = "";
            }
            jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("ecom_scene_id", eSceneId);
            InFeedParams inFeedParams8 = this.a;
            if (inFeedParams8 == null || (updateProductIdLogExtra = inFeedParams8.getUpdateProductIdLogExtra(strLJIIIZ)) == null) {
                updateProductIdLogExtra = "";
            }
            jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("label_info", updateProductIdLogExtra);
            jSONObjectEnvPairArr[15] = JsonDslUtilKt.objto("list_type", "big_card");
            jSONObjectEnvPairArr[16] = JsonDslUtilKt.objto("ecom_entrance_form", "guess_you_like");
            JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
            FeedCardProduct product7 = feedCard.getProduct();
            if (product7 != null && (product2 = product7.getProduct()) != null && (privilegeInfo = product2.getPrivilegeInfo()) != null && (activities = privilegeInfo.getActivities()) != null && (subsidizedActivity = activities.getSubsidizedActivity()) != null && (type = subsidizedActivity.getType()) != null && type.intValue() == 1) {
                jSONObjectJsonObj.put("subside_type", "explosive_subsidy");
            }
            InFeedParams inFeedParams9 = this.a;
            if (inFeedParams9 != null) {
                pageName = inFeedParams9.getPageName();
            } else {
                pageName = null;
            }
            if (Intrinsics.areEqual(pageName, "feed_product_page")) {
                InFeedParams inFeedParams10 = this.a;
                if (inFeedParams10 != null && (tracker2 = inFeedParams10.getTracker()) != null) {
                    ArrayList arrayList = new ArrayList(tracker2.size());
                    for (Map.Entry<String, Object> entry : tracker2.entrySet()) {
                        if (!Intrinsics.areEqual(entry.getKey(), "page_name")) {
                            jSONObjectJsonObj.put(entry.getKey(), entry.getValue());
                        }
                        arrayList.add(Unit.INSTANCE);
                    }
                }
            } else {
                InFeedParams inFeedParams11 = this.a;
                if (inFeedParams11 != null && (tracker = inFeedParams11.getTracker()) != null) {
                    ArrayList arrayList2 = new ArrayList(tracker.size());
                    for (Map.Entry<String, Object> entry2 : tracker.entrySet()) {
                        if (!jSONObjectJsonObj.has(entry2.getKey())) {
                            jSONObjectJsonObj.put(entry2.getKey(), entry2.getValue());
                        }
                        arrayList2.add(Unit.INSTANCE);
                    }
                }
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            PromotionProductBaseStruct baseInfo3 = product.getBaseInfo();
            if (baseInfo3 == null || (promotionId = baseInfo3.getPromotionId()) == null) {
                promotionId = "";
            }
            PromotionProductBaseStruct baseInfo4 = product.getBaseInfo();
            if (baseInfo4 != null) {
                productId3 = baseInfo4.getProductId();
            } else {
                productId3 = null;
            }
            ECProductInfo eCProductInfo = new ECProductInfo(promotionId, productId3, null, null, 0L, null, null, null, SourceType.UNKNOWN.getType(), 1, null, 0, 0L, null, null, null, null, null, 0, Boolean.FALSE, null, null, Boolean.FALSE);
            String strLIZ2 = null;
            ECAwemeItemInfo eCAwemeItemInfo = new ECAwemeItemInfo(null, "", "", null, false, null, false, 0, null, null, null, "", false, false, null, 0, 0, null, null, false);
            JSONObject jSONObjectPut = new JSONObject().put("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            ECProductDetailPageShowStyle eCProductDetailPageShowStyle = new ECProductDetailPageShowStyle(true, false, 0, true);
            InFeedParams inFeedParams12 = this.a;
            if (inFeedParams12 == null || (enterFrom = inFeedParams12.getEnterFrom()) == null) {
                enterFrom = "";
            }
            FeedCardProduct product8 = feedCard.getProduct();
            if (product8 != null && (recommendInfo2 = product8.getRecommendInfo()) != null) {
                str = recommendInfo2;
            }
            C342030DMg respExtra2 = feedCard.getRespExtra();
            if (respExtra2 != null) {
                strLIZ2 = respExtra2.LIZ();
            }
            ECLogExtraData eCLogExtraData = new ECLogExtraData(enterFrom, "inflow", "guess_you_like", null, null, str, strLIZ2, null, null, null, null, null, null, null, null, null, null, null);
            String strLJIIIIZZ = C342290DNg.LJIIIIZZ(btmItemBuilder, bcmParams);
            JSONObject jSONObject = new JSONObject();
            PromotionProductExtraStruct extraInfo = product.getExtraInfo();
            if (extraInfo != null && (marketingChannel = extraInfo.getMarketingChannel()) != null && marketingChannel.length() != 0) {
                PromotionProductExtraStruct extraInfo2 = product.getExtraInfo();
                if (extraInfo2 != null) {
                    marketingChannel2 = extraInfo2.getMarketingChannel();
                } else {
                    marketingChannel2 = null;
                }
                jSONObject.put("marketing_channel", marketingChannel2);
            }
            if (!C326750Ckg.LIZIZ()) {
                C0DQ7 productV2 = feedCard.getProductV2();
                if (productV2 != null && (c341330DJoLIZLLL = productV2.LIZLLL()) != null) {
                    strLIZIZ = c341330DJoLIZLLL.LIZIZ();
                }
                if (C337620D5h.LIZJ(strLIZIZ)) {
                    jSONObject.put("hot_sale_sku_id", strLIZIZ);
                }
            }
            new AnchorV3Starter(context, eCProductInfo, eCAwemeItemInfo, jSONObjectPut, null, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strLJIIIIZZ, null, eCProductDetailPageShowStyle, null, eCLogExtraData, jSONObject, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1073718576).LJIILJJIL();
        }
    }
}
