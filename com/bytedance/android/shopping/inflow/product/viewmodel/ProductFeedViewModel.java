package com.bytedance.android.shopping.inflow.product.viewmodel;

import X.C0DQM;
import X.C337620D5h;
import X.C342030DMg;
import X.C342070DMk;
import X.C342200DMx;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import com.GlobalProxyLancet;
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
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardRepository;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.product.model.FeedCardUser;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS57S0301000_7;
import kotlin.jvm.internal.ALambdaS7S0501000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ProductFeedViewModel extends JediViewModel<ProductFeedState> {
    public InFeedParams a;
    public C342070DMk b;
    public C342200DMx c;
    public long d;
    public long e;
    public InFeedCardRepository f;
    public final AConsumerS95S0100000_7 g = new AConsumerS95S0100000_7(this, 79);
    public SkuRestoreState h;

    public final void Zk1() {
        withState(new ALambdaS891S0100000_7(this, 397));
    }

    public final void bl1() {
        withState(new ALambdaS891S0100000_7(this, 399));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ProductFeedState(CollectionsKt__CollectionsKt.emptyList(), false, true);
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

    public final void Yk1(FeedCard feedCard, int i, Function0<Unit> function0) throws JSONException {
        FeedCardProduct product;
        PromotionProductStruct product2;
        String strLIZ;
        String tabName;
        String marketingChannel;
        String tabId;
        Intrinsics.checkNotNullParameter(feedCard, "feedCard");
        InFeedParams inFeedParams = this.a;
        if (inFeedParams != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            AnchorV3Param anchorV3Param = new AnchorV3Param(new AnchorV3PromotionRequestParam(null, null, null, "", null, "", null, "", "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, Boolean.FALSE, null, 0, null, false, null, "", false, false, null, 0, 0, null, null, null, null), product2, null, null, null, "", "", null, null, null, null, null, null, null, null, null, false, null, null, 0, null, null, null, "", "", "", "", false, null, null, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, "", false, null, null, false);
            JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[15];
            String productSourcePage = inFeedParams.getProductSourcePage();
            String str = "";
            if (productSourcePage == null) {
                productSourcePage = "";
            }
            int i2 = 0;
            jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_source_page", productSourcePage);
            jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("new_source_type", "inflow");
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
            InFeedParams inFeedParams2 = this.a;
            if (inFeedParams2 == null || (tabName = inFeedParams2.getTabName()) == null) {
                tabName = "";
            }
            jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("tab_name", tabName);
            InFeedParams inFeedParams3 = this.a;
            if (inFeedParams3 != null && (tabId = inFeedParams3.getTabId()) != null) {
                str = tabId;
            }
            jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("tab_id", str);
            JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
            FeedCardUser user = feedCard.getUser();
            if (user != null && user.isLive()) {
                i2 = 1;
            }
            jSONObjectJsonObj.put("is_live_product", i2);
            jSONObjectJsonObj.put("list_type", "big_card");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            ProductPurchaseInfo productPurchaseInfo = new ProductPurchaseInfo(true, product2, "product_detail", new ALambdaS480S0200000_7(product2, (PromotionProductStruct) function0, (Function0<Unit>) 122), new ALambdaS57S0301000_7(this, feedCard, inFeedParams, i, 5), new ALambdaS7S0501000_7(product2, (PromotionProductStruct) function0, (Function0<Unit>) this, (ProductFeedViewModel) feedCard, (FeedCard) inFeedParams, (InFeedParams) i, 0), this.h, new ALambdaS891S0100000_7(this, 400), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C342070DMk c342070DMk = this.b;
            if (c342070DMk != null) {
                PromotionProductExtraStruct extraInfo = product2.getExtraInfo();
                if (extraInfo != null) {
                    marketingChannel = extraInfo.getMarketingChannel();
                } else {
                    marketingChannel = null;
                }
                c342070DMk.LIZ(productPurchaseInfo, anchorV3Param, marketingChannel, null, null, null);
            }
        }
    }

    public final void al1(Context context, int i, FeedCard feedCard) {
        PromotionProductStruct product;
        String prevPage;
        String productSourcePage;
        String carrierSource;
        String strLIZ;
        String recommendInfo;
        Integer outflowRank;
        String tabName;
        String tabId;
        String eSceneId;
        String promotionId;
        String productId;
        String enterFrom;
        String marketingChannel;
        String recommendInfo2;
        PromotionProductStruct product2;
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductActivitiesStruct activities;
        PromotionSubsidizedActivity subsidizedActivity;
        Integer type;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedCard, "feedCard");
        FeedCardProduct product3 = feedCard.getProduct();
        if (product3 != null && (product = product3.getProduct()) != null) {
            JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[14];
            InFeedParams inFeedParams = this.a;
            String marketingChannel2 = null;
            if (inFeedParams != null) {
                prevPage = inFeedParams.getPrevPage();
            } else {
                prevPage = null;
            }
            String str = "";
            if (prevPage == null) {
                prevPage = "";
            }
            jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("previous_page", prevPage);
            InFeedParams inFeedParams2 = this.a;
            if (inFeedParams2 == null || (productSourcePage = inFeedParams2.getProductSourcePage()) == null) {
                productSourcePage = "";
            }
            jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("product_source_page", productSourcePage);
            InFeedParams inFeedParams3 = this.a;
            if (inFeedParams3 == null || (carrierSource = inFeedParams3.getCarrierSource()) == null) {
                carrierSource = "";
            }
            jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("carrier_source", carrierSource);
            jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("source_method", "guess_you_like");
            jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("module_label", "guess_you_like_product");
            jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("ecom_type", "product");
            C342030DMg respExtra = feedCard.getRespExtra();
            if (respExtra == null || (strLIZ = respExtra.LIZ()) == null) {
                strLIZ = "";
            }
            jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("request_id", strLIZ);
            FeedCardProduct product4 = feedCard.getProduct();
            if (product4 == null || (recommendInfo = product4.getRecommendInfo()) == null) {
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
            JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
            FeedCardProduct product5 = feedCard.getProduct();
            if (product5 != null && (product2 = product5.getProduct()) != null && (privilegeInfo = product2.getPrivilegeInfo()) != null && (activities = privilegeInfo.getActivities()) != null && (subsidizedActivity = activities.getSubsidizedActivity()) != null && (type = subsidizedActivity.getType()) != null && type.intValue() == 1) {
                jSONObjectJsonObj.put("subside_type", "explosive_subsidy");
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            PromotionProductBaseStruct baseInfo = product.getBaseInfo();
            if (baseInfo == null || (promotionId = baseInfo.getPromotionId()) == null) {
                promotionId = "";
            }
            PromotionProductBaseStruct baseInfo2 = product.getBaseInfo();
            if (baseInfo2 != null) {
                productId = baseInfo2.getProductId();
            } else {
                productId = null;
            }
            ECProductInfo eCProductInfo = new ECProductInfo(promotionId, productId, null, null, 0L, null, null, null, SourceType.UNKNOWN.getType(), 1, null, 0, 0L, null, null, null, null, null, 0, Boolean.FALSE, null, null, Boolean.FALSE);
            String strLIZ2 = null;
            ECAwemeItemInfo eCAwemeItemInfo = new ECAwemeItemInfo(null, "", "", null, false, null, false, 0, null, null, null, "", false, false, null, 0, 0, null, null, false);
            JSONObject jSONObjectPut = new JSONObject().put("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            ECProductDetailPageShowStyle eCProductDetailPageShowStyle = new ECProductDetailPageShowStyle(true, false, 0, true);
            InFeedParams inFeedParams8 = this.a;
            if (inFeedParams8 == null || (enterFrom = inFeedParams8.getEnterFrom()) == null) {
                enterFrom = "";
            }
            FeedCardProduct product6 = feedCard.getProduct();
            if (product6 != null && (recommendInfo2 = product6.getRecommendInfo()) != null) {
                str = recommendInfo2;
            }
            C342030DMg respExtra2 = feedCard.getRespExtra();
            if (respExtra2 != null) {
                strLIZ2 = respExtra2.LIZ();
            }
            ECLogExtraData eCLogExtraData = new ECLogExtraData(enterFrom, "inflow", "guess_you_like", null, null, str, strLIZ2, null, null, null, null, null, null, null, null, null, null, null);
            JSONObject jSONObject = new JSONObject();
            PromotionProductExtraStruct extraInfo = product.getExtraInfo();
            if (extraInfo != null && (marketingChannel = extraInfo.getMarketingChannel()) != null && marketingChannel.length() != 0) {
                PromotionProductExtraStruct extraInfo2 = product.getExtraInfo();
                if (extraInfo2 != null) {
                    marketingChannel2 = extraInfo2.getMarketingChannel();
                }
                jSONObject.put("marketing_channel", marketingChannel2);
            }
            new AnchorV3Starter(context, eCProductInfo, eCAwemeItemInfo, jSONObjectPut, null, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, null, eCProductDetailPageShowStyle, null, eCLogExtraData, jSONObject, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1073718704).LJIILJJIL();
        }
    }
}
