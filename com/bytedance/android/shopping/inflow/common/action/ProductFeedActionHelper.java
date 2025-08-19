package com.bytedance.android.shopping.inflow.common.action;

import X.C0D9E;
import X.C0D9L;
import X.C0D9M;
import X.C0D9W;
import X.C0DQ7;
import X.C335100Cy9;
import X.C337620D5h;
import X.C339470DCk;
import X.C341330DJo;
import X.C342290DNg;
import X.C343870DTi;
import X.C5804027z;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.abilities.ECShareResources;
import com.bytedance.android.ec.common.api.abilities.IShoppingAbilities;
import com.bytedance.android.ec.common.api.abilities.ShareCallback;
import com.bytedance.android.ec.common.api.abilities.ShareOptional;
import com.bytedance.android.ec.common.api.abilities.ShareRequired;
import com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB;
import com.bytedance.android.ec.core.utils.ECUrlBuilderV3;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.order.ProductPurchaseInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionMarketFloor;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PreviewWillListResponse;
import com.bytedance.android.shopping.anchorv3.utils.MallFeedActionParams;
import com.bytedance.android.shopping.api.host.IECShareHostService;
import com.bytedance.android.shopping.data.api.AddCartListener;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ProductFeedActionHelper {
    public final Activity LIZ;
    public final Fragment LIZIZ;
    public SkuRestoreState LIZJ;

    public static String LJI(String str) {
        if (str != null) {
            Uri uri = Uri.parse(str);
            JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(uri.getQueryParameter("entrance_info"));
            if (jSONObjectLJIJI != null) {
                jSONObjectLJIJI.remove("ecom_scene_id");
            }
            Intrinsics.checkNotNull(uri);
            return C5804027z.LIZJ(uri, "entrance_info", String.valueOf(jSONObjectLJIJI)).toString();
        }
        return null;
    }

    public ProductFeedActionHelper(FragmentActivity activity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = activity;
        this.LIZIZ = fragment;
    }

    public final void LIZJ(String schema, String str) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        ECRouterService.INSTANCE.openSchema(this.LIZ, C342290DNg.LJFF(uri, str).toString());
    }

    public static void LIZIZ(boolean z, PromotionProductStruct product, final Function0 success) {
        int i;
        String productId;
        String productId2;
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(success, "success");
        C335100Cy9 c335100Cy9 = AnchorV3Api.LIZ;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        PromotionProductBaseStruct baseInfo = product.getBaseInfo();
        String str = "";
        if (baseInfo == null || (productId = baseInfo.getProductId()) == null) {
            productId = "";
        }
        PromotionProductBaseStruct baseInfo2 = product.getBaseInfo();
        if (baseInfo2 != null && (productId2 = baseInfo2.getProductId()) != null) {
            str = productId2;
        }
        c335100Cy9.getClass();
        SchedulerUtilKt.io2main(C335100Cy9.LIZ("", "", 1, "", "", "", productId, i, "inner_feed", str)).subscribe(new Observer<PreviewWillListResponse>() { // from class: X.08Ds
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(PreviewWillListResponse t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                success.invoke();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v1, types: [com.bytedance.android.ec.common.api.abilities.ShareOptional$Companion] */
    /* JADX WARN: Type inference failed for: r29v1, types: [com.bytedance.android.ec.model.ECUrlModel] */
    public static void LJ(ProductFeedActionHelper productFeedActionHelper, PromotionProductStruct product, View view, String pageName) {
        String detailUrl;
        String shareTemplate;
        String title;
        long jLongValue;
        ECUrlModel icon;
        ECUrlModel eCUrlModel;
        String promotionId;
        String productId;
        String shopId;
        int visitorCount;
        long type;
        PromotionProductActivitiesStruct activities;
        String marketingChannel;
        Integer promotionSource;
        List<ECUrlModel> images;
        PromotionProductActivitiesStruct activities2;
        PromotionMarketFloor platformTextActivity;
        Long sales;
        IShoppingAbilities iShoppingAbilities;
        String detailUrl2;
        String shareTemplate2;
        String title2;
        long jLongValue2;
        ECUrlModel eCUrlModel2;
        String promotionId2;
        String productId2;
        String shopId2;
        int visitorCount2;
        long type2;
        PromotionProductActivitiesStruct activities3;
        PromotionMarketFloor platformTextActivity2;
        String marketingChannel2;
        Long sales2;
        Integer promotionSource2;
        List<ECUrlModel> images2;
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Object marketingChannel3 = null;
        int i = 0;
        long jLongValue3 = 0;
        String str = "";
        if (ShoppingAbilitiesAB.getPDP_SHARE() == 1) {
            View view2 = productFeedActionHelper.LIZIZ.getView();
            if (view2 != null && (iShoppingAbilities = (IShoppingAbilities) ECSdk.INSTANCE.getService(IShoppingAbilities.class)) != null) {
                ECShareResources eCShareResources = new ECShareResources(productFeedActionHelper.LIZ, view2);
                PromotionProductExtraStruct extraInfo = product.getExtraInfo();
                if (extraInfo != null) {
                    detailUrl2 = extraInfo.getDetailUrl();
                } else {
                    detailUrl2 = null;
                }
                String strLJI = LJI(detailUrl2);
                if (strLJI == null) {
                    strLJI = "";
                }
                PromotionProductExtraStruct extraInfo2 = product.getExtraInfo();
                if (extraInfo2 == null || (shareTemplate2 = extraInfo2.getShareTemplate()) == null) {
                    shareTemplate2 = "";
                }
                PromotionProductBaseStruct baseInfo = product.getBaseInfo();
                if (baseInfo == null || (title2 = baseInfo.getTitle()) == null) {
                    title2 = "";
                }
                C0D9E.LIZ.getClass();
                Long lLIZ = C0D9E.LIZ(product);
                if (lLIZ != null) {
                    jLongValue2 = lLIZ.longValue();
                } else {
                    jLongValue2 = 0;
                }
                PromotionProductBaseStruct baseInfo2 = product.getBaseInfo();
                if (baseInfo2 == null || (images2 = baseInfo2.getImages()) == null || (eCUrlModel2 = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images2)) == null) {
                    eCUrlModel2 = new ECUrlModel();
                }
                PromotionProductBaseStruct baseInfo3 = product.getBaseInfo();
                if (baseInfo3 == null || (promotionId2 = baseInfo3.getPromotionId()) == null) {
                    promotionId2 = "";
                }
                PromotionProductBaseStruct baseInfo4 = product.getBaseInfo();
                if (baseInfo4 == null || (productId2 = baseInfo4.getProductId()) == null) {
                    productId2 = "";
                }
                PromotionProductExtraStruct extraInfo3 = product.getExtraInfo();
                if (extraInfo3 == null || (shopId2 = extraInfo3.getShopId()) == null) {
                    shopId2 = "";
                }
                PromotionProductExtraStruct extraInfo4 = product.getExtraInfo();
                if (extraInfo4 != null) {
                    visitorCount2 = (int) extraInfo4.getVisitorCount();
                } else {
                    visitorCount2 = 0;
                }
                PromotionProductBaseStruct baseInfo5 = product.getBaseInfo();
                if (baseInfo5 != null && (promotionSource2 = baseInfo5.getPromotionSource()) != null) {
                    type2 = promotionSource2.intValue();
                } else {
                    type2 = SourceType.UNKNOWN.getType();
                }
                ShareRequired shareRequired = new ShareRequired(pageName, strLJI, shareTemplate2, title2, jLongValue2, eCUrlModel2, promotionId2, productId2, shopId2, "click", visitorCount2, type2, 1, null, 0);
                ?? r28 = ShareOptional.Companion;
                PromotionProductBaseStruct baseInfo6 = product.getBaseInfo();
                if (baseInfo6 != null && (sales2 = baseInfo6.getSales()) != null) {
                    jLongValue3 = sales2.longValue();
                }
                PromotionProductExtraStruct extraInfo5 = product.getExtraInfo();
                if (extraInfo5 != null && (marketingChannel2 = extraInfo5.getMarketingChannel()) != null) {
                    str = marketingChannel2;
                }
                PromotionProductPrivilegesStruct privilegeInfo = product.getPrivilegeInfo();
                if (privilegeInfo != null && (activities3 = privilegeInfo.getActivities()) != null && (platformTextActivity2 = activities3.getPlatformTextActivity()) != null) {
                    marketingChannel3 = platformTextActivity2.getIcon();
                }
                iShoppingAbilities.pdpShare(eCShareResources, shareRequired, r28.buildInFeed(marketingChannel3, str, jLongValue3, ProfileManager.VERSION), new ShareCallback() { // from class: X.0D5G
                    @Override // com.bytedance.android.ec.common.api.abilities.ShareCallback
                    public final void logCallback() {
                        ShareCallback.DefaultImpls.logCallback(this);
                    }

                    @Override // com.bytedance.android.ec.common.api.abilities.ShareCallback
                    public final void logWithEventParams(Bundle bundle) {
                        ShareCallback.DefaultImpls.logWithEventParams(this, bundle);
                    }
                });
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("source_page", pageName);
        PromotionProductExtraStruct extraInfo6 = product.getExtraInfo();
        if (extraInfo6 != null) {
            detailUrl = extraInfo6.getDetailUrl();
        } else {
            detailUrl = null;
        }
        bundle.putString("detail_url", LJI(detailUrl));
        PromotionProductExtraStruct extraInfo7 = product.getExtraInfo();
        if (extraInfo7 != null) {
            shareTemplate = extraInfo7.getShareTemplate();
        } else {
            shareTemplate = null;
        }
        bundle.putString("share_template", shareTemplate);
        PromotionProductBaseStruct baseInfo7 = product.getBaseInfo();
        if (baseInfo7 != null) {
            title = baseInfo7.getTitle();
        } else {
            title = null;
        }
        bundle.putString(MiPushMessage.KEY_TITLE, title);
        C0D9E.LIZ.getClass();
        Long lLIZ2 = C0D9E.LIZ(product);
        if (lLIZ2 != null) {
            jLongValue = lLIZ2.longValue();
        } else {
            jLongValue = 0;
        }
        bundle.putLong("price", jLongValue);
        PromotionProductBaseStruct baseInfo8 = product.getBaseInfo();
        if (baseInfo8 != null && (sales = baseInfo8.getSales()) != null) {
            jLongValue3 = sales.longValue();
        }
        bundle.putLong("sale_count", jLongValue3);
        PromotionProductPrivilegesStruct privilegeInfo2 = product.getPrivilegeInfo();
        if (privilegeInfo2 != null && (activities2 = privilegeInfo2.getActivities()) != null && (platformTextActivity = activities2.getPlatformTextActivity()) != null) {
            icon = platformTextActivity.getIcon();
        } else {
            icon = null;
        }
        bundle.putSerializable(Constants.PHONE_BRAND, icon);
        PromotionProductBaseStruct baseInfo9 = product.getBaseInfo();
        if (baseInfo9 != null && (images = baseInfo9.getImages()) != null) {
            eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images);
        } else {
            eCUrlModel = null;
        }
        bundle.putSerializable("image", eCUrlModel);
        PromotionProductBaseStruct baseInfo10 = product.getBaseInfo();
        if (baseInfo10 != null) {
            promotionId = baseInfo10.getPromotionId();
        } else {
            promotionId = null;
        }
        bundle.putString("promotion_id", promotionId);
        PromotionProductBaseStruct baseInfo11 = product.getBaseInfo();
        if (baseInfo11 != null) {
            productId = baseInfo11.getProductId();
        } else {
            productId = null;
        }
        bundle.putString("product_id", productId);
        PromotionProductExtraStruct extraInfo8 = product.getExtraInfo();
        if (extraInfo8 == null || (shopId = extraInfo8.getShopId()) == null) {
            shopId = "";
        }
        bundle.putString("shop_id", shopId);
        bundle.putString("share_action_type", "click");
        PromotionProductExtraStruct extraInfo9 = product.getExtraInfo();
        if (extraInfo9 != null) {
            visitorCount = (int) extraInfo9.getVisitorCount();
        } else {
            visitorCount = 0;
        }
        bundle.putInt("visitor_count", visitorCount);
        PromotionProductBaseStruct baseInfo12 = product.getBaseInfo();
        if (baseInfo12 != null && (promotionSource = baseInfo12.getPromotionSource()) != null) {
            type = promotionSource.intValue();
        } else {
            type = SourceType.UNKNOWN.getType();
        }
        bundle.putLong("promotion_source", type);
        PromotionProductExtraStruct extraInfo10 = product.getExtraInfo();
        if (extraInfo10 != null && (marketingChannel = extraInfo10.getMarketingChannel()) != null && marketingChannel.length() != 0) {
            JSONObject jSONObject = new JSONObject();
            PromotionProductExtraStruct extraInfo11 = product.getExtraInfo();
            if (extraInfo11 != null) {
                marketingChannel3 = extraInfo11.getMarketingChannel();
            }
            jSONObject.put("marketing_channel", marketingChannel3);
            bundle.putString("request_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        PromotionProductPrivilegesStruct privilegeInfo3 = product.getPrivilegeInfo();
        if (privilegeInfo3 != null && (activities = privilegeInfo3.getActivities()) != null && activities.getSubsidizedActivity() != null) {
            i = 1;
        }
        bundle.putInt("million_discount_product", i);
        bundle.putString("is_from_inflow_feed", ProfileManager.VERSION);
        IECShareHostService.DefaultImpls.shareAnchorV3Good$default(C343870DTi.LIZIZ, bundle, productFeedActionHelper.LIZ, view, null, 8, null);
    }

    public final void LIZLLL(PromotionProductStruct promotion, BtmModel btmModel, String str, AddCartListener addCartListener, C0DQ7 c0dq7) {
        String promotionId;
        String productId;
        boolean z;
        String strLIZIZ;
        C341330DJo c341330DJoLIZLLL;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        ActivityVO activityVOLIZJ = C339470DCk.LIZJ(promotion);
        C0D9M c0d9m = C0D9M.LIZ;
        Fragment fragment = this.LIZIZ;
        PromotionProductBaseStruct baseInfo = promotion.getBaseInfo();
        if (baseInfo == null || (promotionId = baseInfo.getPromotionId()) == null) {
            promotionId = "";
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(promotionId);
        String promotionId2 = null;
        ECUserService eCUserService = ECUserService.INSTANCE;
        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = new AnchorV3PromotionRequestParam(listListOf, null, null, "", null, "source_page", null, eCUserService.getCurrentUserId(), eCUserService.getCurrentSecUserId(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, Boolean.FALSE, null, 0, null, false, null, "", false, false, null, 0, 0, null, null, null, null);
        PromotionProductBaseStruct baseInfo2 = promotion.getBaseInfo();
        if (baseInfo2 != null) {
            productId = baseInfo2.getProductId();
        } else {
            productId = null;
        }
        PromotionProductBaseStruct baseInfo3 = promotion.getBaseInfo();
        if (baseInfo3 != null) {
            promotionId2 = baseInfo3.getPromotionId();
        }
        AnchorV3Param anchorV3Param = new AnchorV3Param(anchorV3PromotionRequestParam, promotion, productId, null, promotionId2, "", "", null, null, null, null, str, null, null, null, null, false, null, null, 0, null, null, null, "", "", "", "", false, null, null, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, "", false, null, null, false);
        if (activityVOLIZJ.getActivityType() == 1 && activityVOLIZJ.isOnActivity()) {
            z = true;
        } else {
            z = false;
        }
        MallFeedActionParams mallFeedActionParams = new MallFeedActionParams(addCartListener, 0L, 2, null);
        SkuRestoreState skuRestoreState = this.LIZJ;
        ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, 391);
        if (c0dq7 != null && (c341330DJoLIZLLL = c0dq7.LIZLLL()) != null) {
            strLIZIZ = c341330DJoLIZLLL.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C0D9M.LIZIZ(c0d9m, fragment, anchorV3Param, null, z, false, promotion, null, btmModel, null, mallFeedActionParams, skuRestoreState, aLambdaS891S0100000_7, null, strLIZIZ, 4420);
    }

    public final void LIZ(ProductPurchaseInfo purchaseInfo, AnchorV3Param anchorV3Params, String str, BtmItemBuilder btmItemBuilder, BcmParams bcmParams, C0DQ7 c0dq7) {
        boolean z;
        ProductDetailPageParams productDetailPageParams;
        C341330DJo c341330DJoLIZLLL;
        Intrinsics.checkNotNullParameter(purchaseInfo, "purchaseInfo");
        Intrinsics.checkNotNullParameter(anchorV3Params, "anchorV3Params");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String strLIZIZ = null;
        if (!z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("marketing_channel", str);
            productDetailPageParams = new ProductDetailPageParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null, null, false, false, null, null, null, 0L, null, null, null, null, null, null, null, null);
        } else {
            productDetailPageParams = null;
        }
        Activity activity = this.LIZ;
        if (activity instanceof FragmentActivity) {
            C0D9L c0d9l = C0D9L.LIZ;
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            ECOrderTrackerData eCOrderTrackerDataLJJIFFI = C0D9W.LJJIFFI(anchorV3Params);
            BtmModel btmModelLJI = C342290DNg.LJI(btmItemBuilder, bcmParams);
            if (c0dq7 != null && (c341330DJoLIZLLL = c0dq7.LIZLLL()) != null) {
                strLIZIZ = c341330DJoLIZLLL.LIZIZ();
            }
            C0D9L.LJ(c0d9l, fragmentActivity, eCOrderTrackerDataLJJIFFI, purchaseInfo, productDetailPageParams, btmItemBuilder, btmModelLJI, null, null, strLIZIZ, 960);
        }
    }

    public final void LJFF(String schema, String previousPage, String productId, String pageName, String str, String str2) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (schema.length() == 0) {
            return;
        }
        ECUrlBuilderV3 eCUrlBuilderV3 = new ECUrlBuilderV3(schema);
        if (!Intrinsics.areEqual(pageName, "feed_product_page")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(pageName);
            sb.append("_inflow");
            pageName = StringBuilderCache.release(sb);
        }
        eCUrlBuilderV3.addWeakParam("store_source_page", previousPage);
        eCUrlBuilderV3.addWeakParam("store_source_method", "guess_you_like");
        eCUrlBuilderV3.addWeakParam("entrance_location", pageName);
        eCUrlBuilderV3.addWeakParam("source_product_id", productId);
        eCUrlBuilderV3.addWeakParam("pass_through_api", str);
        if (str2 != null && str2.length() != 0) {
            eCUrlBuilderV3.addWeakParam("source_btm_token", str2);
        }
        ECRouterService.INSTANCE.openSchema(this.LIZ, eCUrlBuilderV3.build());
    }
}
