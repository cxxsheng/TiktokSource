package com.bytedance.android.shopping.sku.params.schema;

import X.AbstractC335230CyM;
import X.C335190CyI;
import X.C337620D5h;
import X.InterfaceC335580Cyv;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.TokenModel;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.utils.CheckValidBeforeActivityLauncherHelperKt;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECAddCartExtraParams;
import com.bytedance.android.ec.model.sku.DefaultSelect;
import com.bytedance.android.ec.model.sku.SkuExtraData;
import com.bytedance.android.ec.model.sku.SkuOrderParams;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.api.sku.ISkuStandardCallBack;
import com.bytedance.android.shopping.sku.common.utils.SkuBuyNowPanelHeightHelper;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS18S0310000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuSchemaRouterHandler {
    public final Uri LIZ;
    public final ISkuStandardCallBack LIZIZ;

    public final Pair<SkuParams, SkuSchemaParams> LIZ(final FragmentActivity fragmentActivity) {
        SkuOrderParams skuOrderParams;
        boolean z;
        int size;
        String[] strArr;
        Integer numValueOf;
        Integer numValueOf2;
        String string;
        DefaultSelect defaultSelect;
        boolean z2;
        float fFloatValue;
        int iIntValue;
        ECAdLogExtra eCAdLogExtra;
        Object obj;
        String str;
        Object obj2;
        String str2;
        Object obj3;
        String str3;
        Object obj4;
        String str4;
        Object objNewInstance;
        final SkuSchemaParams skuSchemaParams = new SkuSchemaParams();
        skuSchemaParams.initData(this.LIZ);
        SkuClientParams clientParams = skuSchemaParams.getClientParams();
        Lazy lazy = SkuBuyNowPanelHeightHelper.LIZ;
        clientParams.appendOrReplaceParams("height_percent", Integer.valueOf(SkuBuyNowPanelHeightHelper.LIZ(skuSchemaParams.getClientParams().getHeightPercent(), skuSchemaParams.getBizContext().getSceneType())));
        SkuChainInfo chainInfo = skuSchemaParams.getChainInfo();
        SkuProductInfo productInfo = skuSchemaParams.getProductInfo();
        final SkuBizContext bizContext = skuSchemaParams.getBizContext();
        SkuUserInfo userInfo = skuSchemaParams.getUserInfo();
        final SkuClientParams clientParams2 = skuSchemaParams.getClientParams();
        SkuPassThrough passThrough = skuSchemaParams.getPassThrough();
        SkuCustomParams customParams = skuSchemaParams.getCustomParams();
        final String queryParameter = this.LIZ.getQueryParameter("source_btm_token");
        String queryParameter2 = this.LIZ.getQueryParameter("order_params");
        if (queryParameter2 != null) {
            try {
                objNewInstance = GsonHelper.get().fromJson(queryParameter2, SkuOrderParams.class);
                if (objNewInstance == null) {
                    objNewInstance = SkuOrderParams.class.newInstance();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.par2.sc.sku12", "doact5", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e.toString());
                objNewInstance = SkuOrderParams.class.newInstance();
            }
            skuOrderParams = (SkuOrderParams) objNewInstance;
        } else {
            skuOrderParams = null;
        }
        if (bizContext.getActionType() != null && bizContext.getSceneType() != null) {
            String productId = productInfo.getProductId();
            if (productId != null && productId.length() == 0) {
                return null;
            }
            Boolean createNewActivity = clientParams2.getCreateNewActivity();
            String orderUrl = bizContext.getOrderUrl();
            String actionType = bizContext.getActionType();
            if (actionType != null && Integer.parseInt(actionType) == 2) {
                z = true;
            } else {
                z = false;
            }
            List<String> defaultSpecId = clientParams2.getDefaultSpecId();
            if (defaultSpecId != null) {
                size = defaultSpecId.size();
            } else {
                size = 1;
            }
            SkuRestoreState skuRestoreState = new SkuRestoreState(size);
            List<String> defaultSpecId2 = clientParams2.getDefaultSpecId();
            if (defaultSpecId2 != null) {
                strArr = (String[]) defaultSpecId2.toArray(new String[0]);
            } else {
                strArr = null;
            }
            skuRestoreState.saveSelectedSpec(strArr, clientParams2.getDefaultCount(), bizContext.getSkuId(), null, null, null, 1);
            String detailUrl = bizContext.getDetailUrl();
            String promotionId = productInfo.getPromotionId();
            Intrinsics.checkNotNull(promotionId);
            String sceneType = bizContext.getSceneType();
            if (sceneType != null) {
                numValueOf = Integer.valueOf(Integer.parseInt(sceneType));
            } else {
                numValueOf = null;
            }
            int iLJFF = C337620D5h.LJFF(0, numValueOf);
            String actionType2 = bizContext.getActionType();
            if (actionType2 != null) {
                numValueOf2 = Integer.valueOf(Integer.parseInt(actionType2));
            } else {
                numValueOf2 = null;
            }
            int iLJFF2 = C337620D5h.LJFF(0, numValueOf2);
            Boolean boolIsGroupBuy = bizContext.isGroupBuy();
            Boolean bool = Boolean.TRUE;
            boolean zAreEqual = Intrinsics.areEqual(boolIsGroupBuy, bool);
            String productId2 = productInfo.getProductId();
            String authorId = bizContext.getAuthorId();
            if (authorId == null) {
                authorId = "";
            }
            String secAuthorId = bizContext.getSecAuthorId();
            if (secAuthorId == null) {
                secAuthorId = "";
            }
            String shopId = productInfo.getShopId();
            String combinationId = productInfo.getCombinationId();
            String itemId = bizContext.getItemId();
            String roomId = bizContext.getRoomId();
            Long promotionSource = productInfo.getPromotionSource();
            if (promotionSource != null) {
                string = promotionSource.toString();
            } else {
                string = null;
            }
            SkuExtraData skuExtraData = new SkuExtraData(null, null, false, null, null, null, null, null, null, null, chainInfo.getMarketingChannel(), null, null);
            String userAddrId = userInfo.getUserAddrId();
            boolean zAreEqual2 = Intrinsics.areEqual(clientParams2.getScrollToInstallment(), bool);
            Integer termCount = clientParams2.getTermCount();
            Integer hotSaleType = bizContext.getHotSaleType();
            if (hotSaleType != null && hotSaleType.intValue() == 1) {
                defaultSelect = new DefaultSelect(productInfo.getHotSaleSkuId(), bizContext.getHotSaleType(), null, null, false, false);
            } else {
                defaultSelect = new DefaultSelect(null, null, bizContext.getSkuId(), clientParams2.getDefaultCount(), false, false);
            }
            if (this.LIZIZ != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            String skuSessionId = clientParams2.getSkuSessionId();
            String channelId = chainInfo.getChannelId();
            Integer channelType = chainInfo.getChannelType();
            Integer touTiaoAppId = chainInfo.getTouTiaoAppId();
            String cpsTrack = customParams.getCpsTrack();
            String enterFrom = chainInfo.getEnterFrom();
            String maskBackgroundColor = clientParams2.getMaskBackgroundColor();
            Float maskAlpha = clientParams2.getMaskAlpha();
            if (maskAlpha != null) {
                fFloatValue = maskAlpha.floatValue();
            } else {
                fFloatValue = 0.5f;
            }
            String bizCampaignType = chainInfo.getBizCampaignType();
            String nGroupBuyToken = bizContext.getNGroupBuyToken();
            String bizIdentifier = bizContext.getBizIdentifier();
            Integer forceYataSku = clientParams2.getForceYataSku();
            Integer standardAddCartToastType = clientParams2.getStandardAddCartToastType();
            if (standardAddCartToastType != null) {
                iIntValue = standardAddCartToastType.intValue();
            } else {
                iIntValue = 0;
            }
            if (customParams.getAdLogData() != null) {
                Map<?, ?> adLogData = customParams.getAdLogData();
                if (adLogData != null) {
                    obj = adLogData.get("creative_id");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                Map<?, ?> adLogData2 = customParams.getAdLogData();
                if (adLogData2 != null) {
                    obj2 = adLogData2.get("log_extra");
                } else {
                    obj2 = null;
                }
                if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
                    str2 = "";
                }
                Map<?, ?> adLogData3 = customParams.getAdLogData();
                if (adLogData3 != null) {
                    obj3 = adLogData3.get("ad_extra_data");
                } else {
                    obj3 = null;
                }
                if (!(obj3 instanceof String) || (str3 = (String) obj3) == null) {
                    str3 = "";
                }
                Map<?, ?> adLogData4 = customParams.getAdLogData();
                if (adLogData4 != null) {
                    obj4 = adLogData4.get("group_id");
                } else {
                    obj4 = null;
                }
                if (!(obj4 instanceof String) || (str4 = (String) obj4) == null) {
                    str4 = "";
                }
                eCAdLogExtra = new ECAdLogExtra(str, str2, str3, str4);
            } else {
                eCAdLogExtra = null;
            }
            final SkuParams skuParams = new SkuParams(defaultSelect, skuExtraData, skuRestoreState, createNewActivity, null, -1, null, null, null, false, false, "", 0, false, productId2, promotionId, string, true, shopId, combinationId, authorId, secAuthorId, "", itemId, roomId, zAreEqual, iLJFF2, iLJFF, bizContext.getCarId(), orderUrl, 1, detailUrl, null, nGroupBuyToken, bizIdentifier, channelId, channelType, enterFrom, chainInfo.getEcomEntranceForm(), null, bizCampaignType, touTiaoAppId, userAddrId, null, null, skuSessionId, zAreEqual2, termCount, null, null, forceYataSku, null, clientParams2.getHeightPercent(), maskBackgroundColor, fFloatValue, null, eCAdLogExtra, null, null, cpsTrack, null, null, null, MapsKt__MapsKt.emptyMap(), null, "", null, 0L, "SkuSchemaHandler-startFromSchema", null, null, null, null, null, z, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), 0, iIntValue, z2, null, "", "", true, null, null, null, skuOrderParams, null, UUID.randomUUID().toString(), null, null);
            Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
            ECParamTrackerCenter.LIZLLL("Sku", skuParams.getUniqueId());
            List<Object> list = passThrough.getList();
            try {
                int size2 = list.size();
                for (int i = 0; i < size2; i++) {
                    JSONObject jSONObject = StringExtensionsKt.toJSONObject(String.valueOf(list.get(i)));
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("to");
                    int length = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        LIZIZ(jSONArrayOptJSONArray.optString(i2), jSONObject.optString("data"), skuParams, skuSchemaParams);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.par2.sc.sku12", "doact5", "java/lang/Throwable", ProfileManager.VERSION);
            }
            Map<String, ECParamTracker> map2 = ECParamTrackerCenter.LIZ;
            InterfaceC335580Cyv interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(skuParams.getUniqueId());
            if (interfaceC335580CyvLIZJ != null) {
                interfaceC335580CyvLIZJ.LIZ(this.LIZ);
            }
            if (fragmentActivity == null) {
                return new Pair<>(skuParams, skuSchemaParams);
            }
            final boolean zAreEqual3 = Intrinsics.areEqual(productInfo.isMulti(), Boolean.TRUE);
            C335190CyI c335190CyI = new C335190CyI();
            c335190CyI.LIZIZ(new ALambdaS891S0100000_7(fragmentActivity, 479));
            c335190CyI.LIZIZ(new ALambdaS18S0310000_7(zAreEqual3, createNewActivity, fragmentActivity, productInfo, 6));
            c335190CyI.LIZ(new Function1<AbstractC335230CyM, Unit>() { // from class: com.bytedance.android.shopping.sku.params.schema.SkuSchemaRouterHandler$doActions$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC335230CyM abstractC335230CyM) {
                    FragmentManager supportFragmentManager;
                    Integer numValueOf3;
                    Integer numValueOf4;
                    String marketChannel;
                    AbstractC335230CyM it = abstractC335230CyM;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (!zAreEqual3 && ECMegaUrlDataUtils.INSTANCE.isNotNullOrEmpty(bizContext.getSkuId())) {
                        String actionType3 = bizContext.getActionType();
                        if (actionType3 != null) {
                            numValueOf3 = Integer.valueOf(Integer.parseInt(actionType3));
                        } else {
                            numValueOf3 = null;
                        }
                        String str5 = "";
                        if (numValueOf3 != null) {
                            if (numValueOf3.intValue() == 1) {
                                SkuSchemaRouterHandler skuSchemaRouterHandler = this;
                                FragmentActivity fragmentActivity2 = fragmentActivity;
                                SkuParams skuParams2 = skuParams;
                                String skuId = bizContext.getSkuId();
                                if (skuId != null) {
                                    str5 = skuId;
                                }
                                String str6 = queryParameter;
                                skuSchemaRouterHandler.getClass();
                                IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
                                if (iECCommonService != null) {
                                    iECCommonService.buyNowDirectly(fragmentActivity2, skuParams2, str5, 1L, str6);
                                }
                            } else if (numValueOf3.intValue() == 2) {
                                SkuSchemaRouterHandler skuSchemaRouterHandler2 = this;
                                FragmentActivity fragmentActivity3 = fragmentActivity;
                                SkuBizContext skuBizContext = bizContext;
                                SkuClientParams skuClientParams = clientParams2;
                                SkuParams skuParams3 = skuParams;
                                String str7 = queryParameter;
                                skuSchemaRouterHandler2.getClass();
                                BtmSDK.INSTANCE.removeSourceBtmTokenInQueue(str7);
                                IECCommonService iECCommonService2 = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
                                if (iECCommonService2 != null) {
                                    String sceneType2 = skuBizContext.getSceneType();
                                    if (sceneType2 != null) {
                                        numValueOf4 = Integer.valueOf(Integer.parseInt(sceneType2));
                                    } else {
                                        numValueOf4 = null;
                                    }
                                    int iLJFF3 = C337620D5h.LJFF(0, numValueOf4);
                                    String promotionId2 = skuParams3.getPromotionId();
                                    String productId3 = skuParams3.getProductId();
                                    if (productId3 == null) {
                                        productId3 = "";
                                    }
                                    String authorId2 = skuParams3.getAuthorId();
                                    String secAuthorId2 = skuParams3.getSecAuthorId();
                                    String roomId2 = skuParams3.getRoomId();
                                    if (roomId2 == null) {
                                        roomId2 = "";
                                    }
                                    String shopId2 = skuParams3.getShopId();
                                    if (shopId2 != null) {
                                        str5 = shopId2;
                                    }
                                    String trackExtra = skuParams3.getTrackExtra();
                                    String str8 = "{}";
                                    if (trackExtra != null) {
                                        str8 = trackExtra;
                                    }
                                    boolean zIsGroupingBuy = skuParams3.isGroupingBuy();
                                    String receiveAddressId = skuParams3.getReceiveAddressId();
                                    SkuExtraData skuExtraData2 = skuParams3.getSkuExtraData();
                                    if (skuExtraData2 != null) {
                                        marketChannel = skuExtraData2.getMarketChannel();
                                    } else {
                                        marketChannel = null;
                                    }
                                    String skuId2 = skuBizContext.getSkuId();
                                    TokenModel tokenModel = new TokenModel(str7);
                                    String skuSessionId2 = skuClientParams.getSkuSessionId();
                                    String channelId2 = skuParams3.getChannelId();
                                    Integer channelType2 = skuParams3.getChannelType();
                                    ECAddCartExtraParams eCAddCartExtraParams = new ECAddCartExtraParams();
                                    eCAddCartExtraParams.setPageSessionId(skuParams3.getUniqueId());
                                    IECCommonService.DefaultImpls.addCartDirectly$default(iECCommonService2, fragmentActivity3, iLJFF3, 0, "", "", promotionId2, productId3, authorId2, secAuthorId2, roomId2, str5, str8, zIsGroupingBuy, receiveAddressId, marketChannel, false, null, skuId2, false, null, tokenModel, true, skuSessionId2, channelId2, channelType2, null, null, skuParams3.getBizCampaignType(), eCAddCartExtraParams, null, null, skuBizContext.getFoodTakeoutCustomPropertyList(), skuBizContext.getFoodTakeoutSalePackageList(), null, 1677721600, 2, null);
                                }
                            }
                        }
                    } else {
                        SkuSchemaRouterHandler skuSchemaRouterHandler3 = this;
                        FragmentActivity fragmentActivity4 = fragmentActivity;
                        Uri uri = skuSchemaRouterHandler3.LIZ;
                        SkuBizContext skuBizContext2 = bizContext;
                        SkuParams skuParams4 = skuParams;
                        String str9 = queryParameter;
                        SkuSchemaParams skuSchemaParams2 = skuSchemaParams;
                        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(skuSchemaRouterHandler3, 1004);
                        skuSchemaRouterHandler3.getClass();
                        IECCommonService iECCommonService3 = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
                        if (iECCommonService3 != null) {
                            if (fragmentActivity4 != null) {
                                supportFragmentManager = fragmentActivity4.getSupportFragmentManager();
                            } else {
                                supportFragmentManager = null;
                            }
                            IECCommonService.DefaultImpls.showSkuPanel$default(iECCommonService3, supportFragmentManager, skuParams4, null, new TokenModel(str9), null, new ALambdaS944S0100000_7(skuSchemaRouterHandler3, 135), null, new ALambdaS480S0200000_7(skuSchemaRouterHandler3, skuParams4, 164), new ALambdaS891S0100000_7(skuSchemaRouterHandler3, 480), new ALambdaS230S0300000_7(skuBizContext2, uri, skuParams4, 36), null, 0, skuSchemaParams2, aLambdaS838S0100000_7, 3156, null);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            c335190CyI.LIZJ();
            return null;
        }
        return null;
    }

    public SkuSchemaRouterHandler(Uri uri, ISkuStandardCallBack iSkuStandardCallBack) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        this.LIZIZ = iSkuStandardCallBack;
    }

    public final void LIZJ(Context context, boolean z) {
        if (context == null && (context = ECAppInfoService.INSTANCE.getCurrentActivity()) == null) {
            SkuCommonLog.LIZJ("SkuSchemaHandler", "context is null");
        } else {
            CheckValidBeforeActivityLauncherHelperKt.tryWaitValidActivityCreated(context, z, null, new ALambdaS891S0100000_7(this, 481), AFLambdaS303S0000000_7.get$arr$(698));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZIZ(String str, String str2, SkuParams skuParams, SkuSchemaParams skuSchemaParams) {
        if (str != null && !StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -2098840255:
                        if (str.equals("track.add_cart")) {
                            if (skuParams.getSkuExtraData() != null) {
                                SkuExtraData skuExtraData = skuParams.getSkuExtraData();
                                if (skuExtraData != null) {
                                    skuExtraData.setAddCartTrackMeta(StringExtensionsKt.toMap(StringExtensionsKt.toJSONObject(str2)));
                                    break;
                                }
                            } else {
                                skuParams.setSkuExtraData(new SkuExtraData(null, null, false, null, null, null, null, null, null, null, null, null, StringExtensionsKt.toMap(StringExtensionsKt.toJSONObject(str2))));
                                break;
                            }
                        }
                        break;
                    case -1793220942:
                        if (str.equals("api.sku.entrance_info")) {
                            skuParams.setEntranceInfo(str2);
                            break;
                        }
                        break;
                    case -917030386:
                        if (str.equals("url.coupon.log_data")) {
                            skuParams.setCouponLogData(StringExtensionsKt.toJSONObjectOrNull(str2));
                            break;
                        }
                        break;
                    case -613803836:
                        if (str.equals("url.order.log_data")) {
                            skuParams.setLogData(str2);
                            break;
                        }
                        break;
                    case 54623351:
                        if (str.equals("track.client.entrance_info")) {
                            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(skuParams.getEventParams());
                            mutableMap.put("entrance_info", str2);
                            skuParams.setEventParams(mutableMap);
                            break;
                        }
                        break;
                    case 1278258638:
                        if (str.equals("track.client")) {
                            Map<String, String> mutableMap2 = MapsKt__MapsKt.toMutableMap(skuParams.getEventParams());
                            mutableMap2.putAll(StringExtensionsKt.toMap(StringExtensionsKt.toJSONObject(str2)));
                            skuParams.setEventParams(mutableMap2);
                            break;
                        }
                        break;
                    case 1953935791:
                        if (str.equals("api.add.extra")) {
                            skuParams.setTrackExtra(str2);
                            break;
                        }
                        break;
                }
            }
            if (ECMegaUrlDataUtils.INSTANCE.isNotNullOrEmpty(str)) {
                List<String> passThroughToKeys = skuSchemaParams.getPassThroughToKeys();
                if (!passThroughToKeys.contains(str)) {
                    passThroughToKeys.add(str);
                }
            }
        }
    }
}
