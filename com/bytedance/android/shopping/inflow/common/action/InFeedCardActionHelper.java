package com.bytedance.android.shopping.inflow.common.action;

import X.C0D9E;
import X.C0D9L;
import X.C0D9M;
import X.C0D9W;
import X.C0DQ7;
import X.C325090Ci0;
import X.C328270Cn8;
import X.C335100Cy9;
import X.C337620D5h;
import X.C339470DCk;
import X.C341330DJo;
import X.C342030DMg;
import X.C342040DMh;
import X.C342290DNg;
import X.C343110DQk;
import X.C343870DTi;
import X.C5804027z;
import X.InterfaceC325100Ci1;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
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
import com.bytedance.android.ec.model.response.anchorv3.PromotionCustomButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionMarketFloor;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLink;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.utils.MallFeedActionParams;
import com.bytedance.android.shopping.api.host.IECShareHostService;
import com.bytedance.android.shopping.data.api.AddCartListener;
import com.bytedance.android.shopping.inflow.common.data.api.ApplyCouponApi;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.product.model.FeedCardUser;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS18S0310000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class InFeedCardActionHelper implements InterfaceC325100Ci1 {
    public static final /* synthetic */ int e = 0;
    public final /* synthetic */ C328270Cn8 a;
    public final Activity b;
    public final Fragment c;
    public SkuRestoreState d;

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public final String LJII(String str) {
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

    public InFeedCardActionHelper(FragmentActivity activity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new C328270Cn8();
        this.b = activity;
        this.c = fragment;
    }

    public final void LJ(FeedCard feedCard, BtmItemBuilder btmItemBuilder) {
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionCustomButtonStruct customButton;
        PromotionProductLink links;
        String universalLink;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (customButton = product2.getCustomButton()) != null && (links = customButton.getLinks()) != null && (universalLink = links.getUniversalLink()) != null && universalLink.length() != 0) {
            ECUrlBuilderV3 eCUrlBuilderV3 = new ECUrlBuilderV3(universalLink);
            C342290DNg.LIZJ(eCUrlBuilderV3, btmItemBuilder);
            ECRouterService.INSTANCE.openSchema(this.b, eCUrlBuilderV3.build());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.bytedance.android.ec.common.api.abilities.ShareOptional$Companion] */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.bytedance.android.ec.model.ECUrlModel] */
    public final void LJIIIIZZ(FeedCard feedCard, InFeedParams inFeedParams) throws JSONException {
        FeedCardProduct product;
        PromotionProductStruct product2;
        String pageName;
        String detailUrl;
        String shareTemplate;
        String title;
        long jLongValue;
        long jLongValue2;
        ECUrlModel icon;
        ECUrlModel eCUrlModel;
        String promotionId;
        String productId;
        int visitorCount;
        long type;
        PromotionProductActivitiesStruct activities;
        String marketingChannel;
        Integer promotionSource;
        String shopId;
        List<ECUrlModel> images;
        PromotionProductActivitiesStruct activities2;
        PromotionMarketFloor platformTextActivity;
        Long sales;
        IShoppingAbilities iShoppingAbilities;
        String pageName2;
        String detailUrl2;
        String shareTemplate2;
        String title2;
        long jLongValue3;
        ECUrlModel eCUrlModel2;
        String promotionId2;
        String productId2;
        String shopId2;
        long type2;
        long jLongValue4;
        PromotionProductActivitiesStruct activities3;
        PromotionMarketFloor platformTextActivity2;
        Long sales2;
        String marketingChannel2;
        Integer promotionSource2;
        List<ECUrlModel> images2;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            int i = 1;
            int visitorCount2 = 0;
            String str = "";
            Object marketingChannel3 = null;
            if (ShoppingAbilitiesAB.getPDP_SHARE() == 1) {
                View view = this.c.getView();
                if (view != null && (iShoppingAbilities = (IShoppingAbilities) ECSdk.INSTANCE.getService(IShoppingAbilities.class)) != null) {
                    ECShareResources eCShareResources = new ECShareResources(this.b, view);
                    if (inFeedParams == null || (pageName2 = inFeedParams.getPageName()) == null) {
                        pageName2 = "";
                    }
                    PromotionProductExtraStruct extraInfo = product2.getExtraInfo();
                    if (extraInfo != null) {
                        detailUrl2 = extraInfo.getDetailUrl();
                    } else {
                        detailUrl2 = null;
                    }
                    String strLJII = LJII(detailUrl2);
                    if (strLJII == null) {
                        strLJII = "";
                    }
                    PromotionProductExtraStruct extraInfo2 = product2.getExtraInfo();
                    if (extraInfo2 == null || (shareTemplate2 = extraInfo2.getShareTemplate()) == null) {
                        shareTemplate2 = "";
                    }
                    PromotionProductBaseStruct baseInfo = product2.getBaseInfo();
                    if (baseInfo == null || (title2 = baseInfo.getTitle()) == null) {
                        title2 = "";
                    }
                    C0D9E.LIZ.getClass();
                    Long lLIZ = C0D9E.LIZ(product2);
                    if (lLIZ != null) {
                        jLongValue3 = lLIZ.longValue();
                    } else {
                        jLongValue3 = 0;
                    }
                    PromotionProductBaseStruct baseInfo2 = product2.getBaseInfo();
                    if (baseInfo2 == null || (images2 = baseInfo2.getImages()) == null || (eCUrlModel2 = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images2)) == null) {
                        eCUrlModel2 = new ECUrlModel();
                    }
                    PromotionProductBaseStruct baseInfo3 = product2.getBaseInfo();
                    if (baseInfo3 == null || (promotionId2 = baseInfo3.getPromotionId()) == null) {
                        promotionId2 = "";
                    }
                    PromotionProductBaseStruct baseInfo4 = product2.getBaseInfo();
                    if (baseInfo4 == null || (productId2 = baseInfo4.getProductId()) == null) {
                        productId2 = "";
                    }
                    PromotionProductExtraStruct extraInfo3 = product2.getExtraInfo();
                    if (extraInfo3 == null || (shopId2 = extraInfo3.getShopId()) == null) {
                        shopId2 = "";
                    }
                    PromotionProductExtraStruct extraInfo4 = product2.getExtraInfo();
                    if (extraInfo4 != null) {
                        visitorCount2 = (int) extraInfo4.getVisitorCount();
                    }
                    PromotionProductBaseStruct baseInfo5 = product2.getBaseInfo();
                    if (baseInfo5 != null && (promotionSource2 = baseInfo5.getPromotionSource()) != null) {
                        type2 = promotionSource2.intValue();
                    } else {
                        type2 = SourceType.UNKNOWN.getType();
                    }
                    ShareRequired shareRequired = new ShareRequired(pageName2, strLJII, shareTemplate2, title2, jLongValue3, eCUrlModel2, promotionId2, productId2, shopId2, "click", visitorCount2, type2, 1, null, 0);
                    ?? r11 = ShareOptional.Companion;
                    PromotionProductExtraStruct extraInfo5 = product2.getExtraInfo();
                    if (extraInfo5 != null && (marketingChannel2 = extraInfo5.getMarketingChannel()) != null) {
                        str = marketingChannel2;
                    }
                    PromotionProductBaseStruct baseInfo6 = product2.getBaseInfo();
                    if (baseInfo6 != null && (sales2 = baseInfo6.getSales()) != null) {
                        jLongValue4 = sales2.longValue();
                    } else {
                        jLongValue4 = 0;
                    }
                    PromotionProductPrivilegesStruct privilegeInfo = product2.getPrivilegeInfo();
                    if (privilegeInfo != null && (activities3 = privilegeInfo.getActivities()) != null && (platformTextActivity2 = activities3.getPlatformTextActivity()) != null) {
                        marketingChannel3 = platformTextActivity2.getIcon();
                    }
                    iShoppingAbilities.pdpShare(eCShareResources, shareRequired, r11.buildInFeed(marketingChannel3, str, jLongValue4, ProfileManager.VERSION), new ShareCallback() { // from class: X.0D5F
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
            if (inFeedParams == null || (pageName = inFeedParams.getPageName()) == null) {
                pageName = "";
            }
            bundle.putString("source_page", pageName);
            PromotionProductExtraStruct extraInfo6 = product2.getExtraInfo();
            if (extraInfo6 != null) {
                detailUrl = extraInfo6.getDetailUrl();
            } else {
                detailUrl = null;
            }
            bundle.putString("detail_url", LJII(detailUrl));
            PromotionProductExtraStruct extraInfo7 = product2.getExtraInfo();
            if (extraInfo7 != null) {
                shareTemplate = extraInfo7.getShareTemplate();
            } else {
                shareTemplate = null;
            }
            bundle.putString("share_template", shareTemplate);
            PromotionProductBaseStruct baseInfo7 = product2.getBaseInfo();
            if (baseInfo7 != null) {
                title = baseInfo7.getTitle();
            } else {
                title = null;
            }
            bundle.putString(MiPushMessage.KEY_TITLE, title);
            C0D9E.LIZ.getClass();
            Long lLIZ2 = C0D9E.LIZ(product2);
            if (lLIZ2 != null) {
                jLongValue = lLIZ2.longValue();
            } else {
                jLongValue = 0;
            }
            bundle.putLong("price", jLongValue);
            PromotionProductBaseStruct baseInfo8 = product2.getBaseInfo();
            if (baseInfo8 != null && (sales = baseInfo8.getSales()) != null) {
                jLongValue2 = sales.longValue();
            } else {
                jLongValue2 = 0;
            }
            bundle.putLong("sale_count", jLongValue2);
            PromotionProductPrivilegesStruct privilegeInfo2 = product2.getPrivilegeInfo();
            if (privilegeInfo2 != null && (activities2 = privilegeInfo2.getActivities()) != null && (platformTextActivity = activities2.getPlatformTextActivity()) != null) {
                icon = platformTextActivity.getIcon();
            } else {
                icon = null;
            }
            bundle.putSerializable(Constants.PHONE_BRAND, icon);
            PromotionProductBaseStruct baseInfo9 = product2.getBaseInfo();
            if (baseInfo9 != null && (images = baseInfo9.getImages()) != null) {
                eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images);
            } else {
                eCUrlModel = null;
            }
            bundle.putSerializable("image", eCUrlModel);
            PromotionProductBaseStruct baseInfo10 = product2.getBaseInfo();
            if (baseInfo10 != null) {
                promotionId = baseInfo10.getPromotionId();
            } else {
                promotionId = null;
            }
            bundle.putString("promotion_id", promotionId);
            PromotionProductBaseStruct baseInfo11 = product2.getBaseInfo();
            if (baseInfo11 != null) {
                productId = baseInfo11.getProductId();
            } else {
                productId = null;
            }
            bundle.putString("product_id", productId);
            PromotionProductExtraStruct extraInfo8 = product2.getExtraInfo();
            if (extraInfo8 != null && (shopId = extraInfo8.getShopId()) != null) {
                str = shopId;
            }
            bundle.putString("shop_id", str);
            bundle.putString("share_action_type", "click");
            PromotionProductExtraStruct extraInfo9 = product2.getExtraInfo();
            if (extraInfo9 != null) {
                visitorCount = (int) extraInfo9.getVisitorCount();
            } else {
                visitorCount = 0;
            }
            bundle.putInt("visitor_count", visitorCount);
            PromotionProductBaseStruct baseInfo12 = product2.getBaseInfo();
            if (baseInfo12 != null && (promotionSource = baseInfo12.getPromotionSource()) != null) {
                type = promotionSource.intValue();
            } else {
                type = SourceType.UNKNOWN.getType();
            }
            bundle.putLong("promotion_source", type);
            PromotionProductExtraStruct extraInfo10 = product2.getExtraInfo();
            if (extraInfo10 != null && (marketingChannel = extraInfo10.getMarketingChannel()) != null && marketingChannel.length() != 0) {
                JSONObject jSONObject = new JSONObject();
                PromotionProductExtraStruct extraInfo11 = product2.getExtraInfo();
                if (extraInfo11 != null) {
                    marketingChannel3 = extraInfo11.getMarketingChannel();
                }
                jSONObject.put("marketing_channel", marketingChannel3);
                bundle.putString("request_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            PromotionProductPrivilegesStruct privilegeInfo3 = product2.getPrivilegeInfo();
            if (privilegeInfo3 == null || (activities = privilegeInfo3.getActivities()) == null || activities.getSubsidizedActivity() == null) {
                i = 0;
            }
            bundle.putInt("million_discount_product", i);
            bundle.putString("is_from_inflow_feed", ProfileManager.VERSION);
            View view2 = this.c.getView();
            if (view2 == null) {
                return;
            }
            IECShareHostService.DefaultImpls.shareAnchorV3Good$default(C343870DTi.LIZIZ, bundle, this.b, view2, null, 8, null);
        }
    }

    public final void LIZIZ(FeedCard feedCard, Function0<Unit> function0, BtmItemBuilder btmItemBuilder) {
        C343110DQk coupon;
        String strLIZ;
        if (feedCard != null && (coupon = feedCard.getCoupon()) != null) {
            if (coupon.LJIIJ()) {
                ApplyCouponApi.LIZ.getClass();
                ApplyCouponApi applyCouponApi = (ApplyCouponApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", ApplyCouponApi.class);
                C342040DMh c342040DMhLJFF = coupon.LJFF();
                if (c342040DMhLJFF != null) {
                    strLIZ = c342040DMhLJFF.LIZ();
                } else {
                    strLIZ = null;
                }
                SchedulerUtilKt.io2main(applyCouponApi.applyCoupon(strLIZ)).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7(coupon, (C343110DQk) function0, (Function0<Unit>) 111), 71), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(225), 71));
                return;
            }
            if (coupon.LJIIIZ() && C337620D5h.LIZJ(coupon.LIZIZ())) {
                if (btmItemBuilder != null) {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilderCopy = btmItemBuilder.copy();
                    btmItemBuilderCopy.setEnterPage(true);
                    btmSDK.createBtmId(btmItemBuilderCopy.build());
                }
                ECRouterService.INSTANCE.openSchema(this.b, coupon.LIZIZ());
            }
        }
    }

    public final void LIZLLL(FeedCard feedCard, InFeedParams inFeedParams, Function1<? super Boolean, Unit> function1) {
        FeedCardProduct product;
        PromotionProductStruct product2;
        boolean zAreEqual;
        int i;
        String productId;
        String productId2;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            PromotionProductExtraStruct extraInfo = product2.getExtraInfo();
            if (extraInfo != null) {
                zAreEqual = Intrinsics.areEqual(extraInfo.getFavorited(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            C335100Cy9 c335100Cy9 = AnchorV3Api.LIZ;
            if (zAreEqual) {
                i = 2;
            } else {
                i = 1;
            }
            PromotionProductBaseStruct baseInfo = product2.getBaseInfo();
            String pageName = null;
            if (baseInfo != null) {
                productId = baseInfo.getProductId();
            } else {
                productId = null;
            }
            String str = "";
            if (productId == null) {
                productId = "";
            }
            if (inFeedParams != null) {
                pageName = inFeedParams.getPageName();
            }
            PromotionProductBaseStruct baseInfo2 = product2.getBaseInfo();
            if (baseInfo2 != null && (productId2 = baseInfo2.getProductId()) != null) {
                str = productId2;
            }
            c335100Cy9.getClass();
            Disposable disposableSubscribe = SchedulerUtilKt.io2main(C335100Cy9.LIZ("", "", 1, "", "", "", productId, i, pageName, str)).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS18S0310000_7(this, (InFeedCardActionHelper) zAreEqual, (boolean) product2, (PromotionProductStruct) function1, (Function1<? super Boolean, Unit>) 5), 71), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(226), 71));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C325090Ci0.LIZ(disposableSubscribe, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.bytedance.android.shopping.inflow.product.model.FeedCard r9, com.bytedance.android.shopping.inflow.common.params.InFeedParams r10, int r11, com.bytedance.android.btm.api.model.BtmItemBuilder r12) throws org.json.JSONException {
        /*
            r8 = this;
            if (r9 == 0) goto Lac
            com.bytedance.android.shopping.model.FeedCardProduct r0 = r9.getProduct()
            if (r0 == 0) goto Lac
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r7 = r0.getProduct()
            if (r7 == 0) goto Lac
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct r0 = r7.getEntryInfo()
            r4 = 0
            if (r0 == 0) goto Le1
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStoreEntryStruct r0 = r0.getStoreEntry()
            if (r0 == 0) goto Le1
            java.lang.String r6 = r0.getNavLink()
            r1 = 0
            if (r6 == 0) goto Le1
            int r0 = r6.length()
            if (r0 == 0) goto Le1
            if (r10 == 0) goto Lde
            java.lang.String r3 = r10.getRecTopicId()
            if (r3 == 0) goto L36
            int r0 = r3.length()
            if (r0 != 0) goto L37
        L36:
            r1 = 1
        L37:
            java.lang.String r5 = ""
            if (r1 == 0) goto Laf
            if (r10 == 0) goto L44
            java.lang.String r0 = r10.getPrevPage()
            if (r0 == 0) goto L44
            r5 = r0
        L44:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            if (r10 == 0) goto L56
            java.lang.String r1 = r10.getESceneId()
            if (r1 == 0) goto L56
            java.lang.String r0 = "ecom_scene_id"
            r2.put(r0, r1)
        L56:
            com.bytedance.android.ec.core.utils.ECUrlBuilderV3 r3 = new com.bytedance.android.ec.core.utils.ECUrlBuilderV3
            r3.<init>(r6)
            java.lang.String r0 = "store_source_page"
            r3.addToughParam(r0, r5)
            java.lang.String r1 = "store_source_method"
            java.lang.String r0 = "guess_you_like"
            r3.addToughParam(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            if (r10 == 0) goto Lad
            java.lang.String r0 = r10.getPageName()
        L71:
            r1.append(r0)
            java.lang.String r0 = "_inflow"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "entrance_location"
            r3.addToughParam(r0, r1)
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r7.getBaseInfo()
            if (r0 == 0) goto L8c
            java.lang.String r4 = r0.getProductId()
        L8c:
            java.lang.String r0 = "source_product_id"
            r3.addWeakParam(r0, r4)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
            java.lang.String r1 = android.net.Uri.encode(r0)
            java.lang.String r0 = "pass_through_api"
            r3.addWeakParam(r0, r1)
            X.C342290DNg.LIZJ(r3, r12)
            com.bytedance.android.ec.sdk.helper.ECRouterService r2 = com.bytedance.android.ec.sdk.helper.ECRouterService.INSTANCE
            android.app.Activity r1 = r8.b
            java.lang.String r0 = r3.build()
            r2.openSchema(r1, r0)
        Lac:
            return
        Lad:
            r0 = r4
            goto L71
        Laf:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r10.getPrevPage()
            if (r0 != 0) goto Lba
            r0 = r5
        Lba:
            r2.append(r0)
            java.lang.String r1 = "__"
            r2.append(r1)
            java.lang.String r0 = r10.getPageName()
            if (r0 == 0) goto Lc9
            r5 = r0
        Lc9:
            r2.append(r5)
            r2.append(r1)
            r2.append(r11)
            r2.append(r1)
            r2.append(r3)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            goto L44
        Lde:
            r3 = r4
            goto L36
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper.LJI(com.bytedance.android.shopping.inflow.product.model.FeedCard, com.bytedance.android.shopping.inflow.common.params.InFeedParams, int, com.bytedance.android.btm.api.model.BtmItemBuilder):void");
    }

    public final void LIZ(FeedCard feedCard, InFeedParams inFeedParams, AddCartListener addCartListener, String str, BtmModel btmModel) {
        FeedCardProduct product;
        PromotionProductStruct product2;
        String promotionId;
        String productId;
        String promotionId2;
        boolean z;
        String strLIZIZ;
        C341330DJo c341330DJoLIZLLL;
        String pageName;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            ActivityVO activityVOLIZJ = C339470DCk.LIZJ(product2);
            C0D9M c0d9m = C0D9M.LIZ;
            Fragment fragment = this.c;
            PromotionProductBaseStruct baseInfo = product2.getBaseInfo();
            String str2 = "";
            if (baseInfo == null || (promotionId = baseInfo.getPromotionId()) == null) {
                promotionId = "";
            }
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(promotionId);
            if (inFeedParams != null && (pageName = inFeedParams.getPageName()) != null) {
                str2 = pageName;
            }
            ECUserService eCUserService = ECUserService.INSTANCE;
            AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = new AnchorV3PromotionRequestParam(listListOf, null, null, "", null, str2, null, eCUserService.getCurrentUserId(), eCUserService.getCurrentSecUserId(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, Boolean.FALSE, null, 0, null, false, null, "", false, false, null, 0, 0, null, null, null, null);
            PromotionProductBaseStruct baseInfo2 = product2.getBaseInfo();
            if (baseInfo2 != null) {
                productId = baseInfo2.getProductId();
            } else {
                productId = null;
            }
            PromotionProductBaseStruct baseInfo3 = product2.getBaseInfo();
            if (baseInfo3 != null) {
                promotionId2 = baseInfo3.getPromotionId();
            } else {
                promotionId2 = null;
            }
            AnchorV3Param anchorV3Param = new AnchorV3Param(anchorV3PromotionRequestParam, product2, productId, null, promotionId2, "", "", null, null, null, null, str, null, null, null, null, false, null, null, 0, null, null, null, "", "", "", "", false, null, null, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, "", false, null, null, false);
            if (activityVOLIZJ.getActivityType() == 1 && activityVOLIZJ.isOnActivity()) {
                z = true;
            } else {
                z = false;
            }
            MallFeedActionParams mallFeedActionParams = new MallFeedActionParams(addCartListener, 0L, 2, null);
            SkuRestoreState skuRestoreState = this.d;
            ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, 389);
            C0DQ7 productV2 = feedCard.getProductV2();
            if (productV2 != null && (c341330DJoLIZLLL = productV2.LIZLLL()) != null) {
                strLIZIZ = c341330DJoLIZLLL.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            C0D9M.LIZIZ(c0d9m, fragment, anchorV3Param, null, z, false, product2, null, btmModel, null, mallFeedActionParams, skuRestoreState, aLambdaS891S0100000_7, null, strLIZIZ, 4420);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.android.shopping.inflow.product.model.FeedCard r64, int r65, com.bytedance.android.shopping.inflow.common.params.InFeedParams r66, com.bytedance.android.btm.api.model.BtmItemBuilder r67, com.bytedance.android.bcm.api.model.BcmParams r68) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper.LJFF(com.bytedance.android.shopping.inflow.product.model.FeedCard, int, com.bytedance.android.shopping.inflow.common.params.InFeedParams, com.bytedance.android.btm.api.model.BtmItemBuilder, com.bytedance.android.bcm.api.model.BcmParams):void");
    }

    public final void LIZJ(FeedCard feedCard, InFeedParams inFeedParams, int i, Function1<? super Boolean, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, BtmItemBuilder btmItemBuilder, BcmParams bcmParams) {
        FeedCardProduct product;
        PromotionProductStruct product2;
        String productId;
        String productSourcePage;
        String productSourcePage2;
        String carrierSource;
        String strLIZ;
        Integer outflowRank;
        String prevPage;
        String tabId;
        String eSceneId;
        int i2;
        ProductDetailPageParams productDetailPageParams;
        C341330DJo c341330DJoLIZLLL;
        String marketingChannel;
        Map<String, Object> tracker;
        String eSceneId2;
        String updateProductIdLogExtra;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
            PromotionProductBaseStruct baseInfo = product2.getBaseInfo();
            String strLIZIZ = null;
            if (baseInfo != null) {
                productId = baseInfo.getProductId();
            } else {
                productId = null;
            }
            String strLJIIIZ = C337620D5h.LJIIIZ(productId);
            AnchorV3Param anchorV3Param = new AnchorV3Param(new AnchorV3PromotionRequestParam(null, null, null, "", null, "", null, "", "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, Boolean.FALSE, null, 0, null, false, null, "", false, false, null, 0, 0, null, null, null, null), product2, null, null, null, "", "", null, null, null, null, null, null, null, null, null, false, null, null, 0, null, null, null, "", "", "", "", false, null, null, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, "", false, null, null, false);
            JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[16];
            if (inFeedParams != null) {
                productSourcePage = inFeedParams.getProductSourcePage();
            } else {
                productSourcePage = null;
            }
            String str = "";
            if (productSourcePage == null) {
                productSourcePage = "";
            }
            jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_source_page", productSourcePage);
            jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("new_source_type", "inflow");
            jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("module_label", "guess_you_like_product");
            jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("carrier_type", "full_screen_card");
            jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("module_label", "guess_you_like_product");
            if (inFeedParams == null || (productSourcePage2 = inFeedParams.getProductSourcePage()) == null) {
                productSourcePage2 = "";
            }
            jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("product_source_page", productSourcePage2);
            jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("carrier_type", "full_screen_card");
            jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("list_type", "big_card");
            if (inFeedParams == null || (carrierSource = inFeedParams.getCarrierSource()) == null) {
                carrierSource = "";
            }
            jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("carrier_source", carrierSource);
            jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("source_method", "guess_you_like");
            C342030DMg respExtra = feedCard.getRespExtra();
            if (respExtra == null || (strLIZ = respExtra.LIZ()) == null) {
                strLIZ = "";
            }
            jSONObjectEnvPairArr[10] = JsonDslUtilKt.objto("request_id", strLIZ);
            if (inFeedParams != null) {
                outflowRank = inFeedParams.getOutflowRank();
            } else {
                outflowRank = null;
            }
            jSONObjectEnvPairArr[11] = JsonDslUtilKt.objto("outflow_order", C337620D5h.LJI(outflowRank));
            jSONObjectEnvPairArr[12] = JsonDslUtilKt.objto("inflow_order", i);
            if (inFeedParams == null || (prevPage = inFeedParams.getPrevPage()) == null) {
                prevPage = "";
            }
            jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("previous_page", prevPage);
            if (inFeedParams == null || (tabId = inFeedParams.getTabId()) == null) {
                tabId = "";
            }
            jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("tab_id", tabId);
            if (inFeedParams != null && (updateProductIdLogExtra = inFeedParams.getUpdateProductIdLogExtra(strLJIIIZ)) != null) {
                str = updateProductIdLogExtra;
            }
            jSONObjectEnvPairArr[15] = JsonDslUtilKt.objto("label_info", str);
            JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
            if (inFeedParams != null) {
                eSceneId = inFeedParams.getESceneId();
            } else {
                eSceneId = null;
            }
            if (C337620D5h.LIZJ(eSceneId)) {
                if (inFeedParams != null) {
                    eSceneId2 = inFeedParams.getESceneId();
                } else {
                    eSceneId2 = null;
                }
                jSONObjectJsonObj.put("ecom_scene_id", eSceneId2);
            }
            FeedCardUser user = feedCard.getUser();
            if (user != null && user.isLive()) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObjectJsonObj.put("is_live_product", i2);
            if (inFeedParams != null && (tracker = inFeedParams.getTracker()) != null) {
                ArrayList arrayList = new ArrayList(tracker.size());
                for (Map.Entry<String, Object> entry : tracker.entrySet()) {
                    if (!jSONObjectJsonObj.has(entry.getKey())) {
                        jSONObjectJsonObj.put(entry.getKey(), entry.getValue());
                    }
                    arrayList.add(Unit.INSTANCE);
                }
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            ProductPurchaseInfo productPurchaseInfo = new ProductPurchaseInfo(true, product2, "product_detail", function1, function0, function02, this.d, new ALambdaS891S0100000_7(this, 390), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            PromotionProductExtraStruct extraInfo = product2.getExtraInfo();
            if (extraInfo != null && (marketingChannel = extraInfo.getMarketingChannel()) != null && marketingChannel.length() != 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("marketing_channel", marketingChannel);
                strLIZIZ = null;
                productDetailPageParams = new ProductDetailPageParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null, null, false, false, null, null, null, 0L, null, null, null, null, null, null, null, null);
            } else {
                productDetailPageParams = null;
            }
            Activity activity = this.b;
            if (activity instanceof FragmentActivity) {
                C0D9L c0d9l = C0D9L.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) activity;
                ECOrderTrackerData eCOrderTrackerDataLJJIFFI = C0D9W.LJJIFFI(anchorV3Param);
                BtmModel btmModelLJI = C342290DNg.LJI(btmItemBuilder, bcmParams);
                C0DQ7 productV2 = feedCard.getProductV2();
                if (productV2 != null && (c341330DJoLIZLLL = productV2.LIZLLL()) != null) {
                    strLIZIZ = c341330DJoLIZLLL.LIZIZ();
                }
                C0D9L.LJ(c0d9l, fragmentActivity, eCOrderTrackerDataLJJIFFI, productPurchaseInfo, productDetailPageParams, btmItemBuilder, btmModelLJI, null, null, strLIZIZ, 960);
            }
        }
    }
}
