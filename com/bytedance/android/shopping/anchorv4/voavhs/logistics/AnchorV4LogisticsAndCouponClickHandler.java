package com.bytedance.android.shopping.anchorv4.voavhs.logistics;

import X.C0CWO;
import X.C2399551Ipq;
import X.C326810Ckm;
import X.C328180Cmz;
import X.C332290Ctc;
import X.C332350Cti;
import X.C334650CxQ;
import X.C337620D5h;
import X.C5804027z;
import X.InterfaceC319430CXi;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.hybrid.utils.SchemaOpenHelper;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$showSku$1;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV4LogisticsAndCouponClickHandler implements InterfaceC319430CXi {
    public final AnchorV4VM a;
    public final Context b;
    public C0CWO c;
    public final CommonMeta d;
    public final Lazy e;

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r5v64 */
    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) throws JSONException {
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta;
        List<String> logisticsJumpUrls;
        Object string;
        Object string2;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta2;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta2;
        List<Integer> logisticsType;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta3;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta3;
        List<Integer> logisticsTextType;
        Integer num;
        C0CWO c0cwo;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta4;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta4;
        String guaranteeHeaderUrl;
        String promotionId;
        String productId;
        String shopId;
        String authorId;
        String secAuthorId;
        String payType;
        Integer numValueOf;
        Integer numValueOf2;
        Long discountMinPrice;
        String requestAdditions;
        String marketingChannel;
        String liveRoomId;
        LinkedTreeMap<String, Object> linkedTreeMapIm1;
        String channelId;
        Integer channelType;
        String strOptString;
        String strLIZIZ;
        Map<String, ? extends Object> mapLIZ;
        String entranceInfo;
        JSONObject jSONObjectOrNull;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta5;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta5;
        String couponMeta;
        Map<String, String> map;
        JSONObject jSONObjectOptJSONObject;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta6;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta6;
        String couponMeta2;
        JSONObject jSONObjectOrNull2;
        JSONObject jSONObjectOptJSONObject2;
        Object objCreateFailure;
        Object objCreateFailure2;
        LinkedTreeMap<String, Object> linkedTreeMapIm12;
        String strLIZIZ2;
        LinkedTreeMap<String, Object> trackMeta;
        String serviceTypes;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta7;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta7;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta8;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta9;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta8;
        String specialService;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta10;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta9;
        String services;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta11;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta10;
        String newbieServiceUrl;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta12;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta11;
        Activity activity;
        String carModelLink;
        String hasAddCar;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta13;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta12;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta14;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta13;
        String pageType;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta15;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta14;
        OpenInfoMeta openInfoMeta;
        String url;
        Activity currentActivity;
        String desc;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta16;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta15;
        OpenInfoMeta openInfoMeta2;
        ?? trackMeta2;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta17;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta18;
        AnchorV4LogisticsAndCouponBusinessMeta businessMeta16;
        OpenInfoMeta openInfoMeta3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        String id = action.getId();
        PageFinder pageFinder = null;
        if (id != null) {
            switch (id.hashCode()) {
                case -2046874933:
                    if (id.equals("logistics_and_coupon_installment_event_id")) {
                        C0CWO c0cwo2 = this.c;
                        if (c0cwo2 != null && (anchorV4LogisticsAndCouponMeta18 = c0cwo2.c) != null && (businessMeta16 = anchorV4LogisticsAndCouponMeta18.getBusinessMeta()) != null && (openInfoMeta3 = businessMeta16.getOpenInfoMeta()) != null) {
                            pageType = openInfoMeta3.getPageType();
                        } else {
                            pageType = null;
                        }
                        C0CWO c0cwo3 = this.c;
                        if (c0cwo3 != null && (anchorV4LogisticsAndCouponMeta15 = c0cwo3.c) != null && (businessMeta14 = anchorV4LogisticsAndCouponMeta15.getBusinessMeta()) != null && (openInfoMeta = businessMeta14.getOpenInfoMeta()) != null && (url = openInfoMeta.getUrl()) != null && (currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity()) != null) {
                            BtmSDK btmSDK = BtmSDK.INSTANCE;
                            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c0581.d6278", Boolean.TRUE);
                            btmItemBuilder.withView(view);
                            String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                            if (Intrinsics.areEqual(pageType, "H5")) {
                                ECUrlBuilder eCUrlBuilder = new ECUrlBuilder(url);
                                eCUrlBuilder.addParam("entrance_location", "product_detail");
                                ECRouterService.INSTANCE.openAllSchema(eCUrlBuilder.build(), currentActivity);
                                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                                AnchorV4VM anchorV4VM = this.a;
                                c326810Ckm.getClass();
                                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                                if (anchorV4TrackerImplLIZIZ != null) {
                                    anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm_id", strCreateBtmId));
                                    anchorV4TrackerImplLIZIZ.LIZ("click_fxh_activity", true, "", false, null);
                                }
                            } else if (Intrinsics.areEqual(pageType, "Lynx")) {
                                C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
                                AnchorV4VM anchorV4VM2 = this.a;
                                c326810Ckm2.getClass();
                                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM2);
                                if (anchorV4TrackerImplLIZIZ2 != null) {
                                    Pair[] pairArr = new Pair[2];
                                    pairArr[0] = TuplesKt.to("btm_id", strCreateBtmId);
                                    C0CWO c0cwo4 = this.c;
                                    if (c0cwo4 == null || (anchorV4LogisticsAndCouponMeta16 = c0cwo4.c) == null || (businessMeta15 = anchorV4LogisticsAndCouponMeta16.getBusinessMeta()) == null || (openInfoMeta2 = businessMeta15.getOpenInfoMeta()) == null || (desc = openInfoMeta2.getDesc()) == null) {
                                        desc = "";
                                    }
                                    pairArr[1] = TuplesKt.to("button_name", desc);
                                    anchorV4TrackerImplLIZIZ2.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                                    pageFinder = null;
                                    anchorV4TrackerImplLIZIZ2.LIZ("click_payafteruse_campaign", true, "", false, null);
                                }
                                C2399551Ipq.LIZIZ.openPayLaterLynxDialog(this.b, url, new ALambdaS891S0100000_7(this, 262));
                            }
                            C326810Ckm c326810Ckm3 = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM3 = this.a;
                            c326810Ckm3.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ3 = C326810Ckm.LIZIZ(anchorV4VM3);
                            if (anchorV4TrackerImplLIZIZ3 != null) {
                                C0CWO c0cwo5 = this.c;
                                if (c0cwo5 != null && (anchorV4LogisticsAndCouponMeta17 = c0cwo5.c) != null) {
                                    trackMeta2 = anchorV4LogisticsAndCouponMeta17.getTrackMeta();
                                } else {
                                    trackMeta2 = pageFinder;
                                }
                                anchorV4TrackerImplLIZIZ3.LJ = trackMeta2;
                                anchorV4TrackerImplLIZIZ3.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm_id", strCreateBtmId));
                                anchorV4TrackerImplLIZIZ3.LIZ("product_detail_campaign_entrance_click", true, "", false, pageFinder);
                                break;
                            }
                        }
                    }
                    break;
                case -755574267:
                    if (id.equals("logistics_and_coupon_pick_car_model")) {
                        Context context = this.b;
                        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                            ECRouterService eCRouterService = ECRouterService.INSTANCE;
                            C0CWO c0cwo6 = this.c;
                            if (c0cwo6 != null && (anchorV4LogisticsAndCouponMeta14 = c0cwo6.c) != null && (businessMeta13 = anchorV4LogisticsAndCouponMeta14.getBusinessMeta()) != null) {
                                carModelLink = businessMeta13.getCarModelLink();
                            } else {
                                carModelLink = null;
                            }
                            eCRouterService.openAllSchema(carModelLink, activity);
                            C326810Ckm c326810Ckm4 = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM4 = this.a;
                            c326810Ckm4.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ4 = C326810Ckm.LIZIZ(anchorV4VM4);
                            if (anchorV4TrackerImplLIZIZ4 != null) {
                                Pair[] pairArr2 = new Pair[3];
                                pairArr2[0] = TuplesKt.to("module_name", "adaptation");
                                pairArr2[1] = TuplesKt.to("module_location", CarAdaptationLocation.Logistics.getModuleLocation());
                                C0CWO c0cwo7 = this.c;
                                if (c0cwo7 != null && (anchorV4LogisticsAndCouponMeta13 = c0cwo7.c) != null && (businessMeta12 = anchorV4LogisticsAndCouponMeta13.getBusinessMeta()) != null) {
                                    hasAddCar = businessMeta12.getHasAddCar();
                                } else {
                                    hasAddCar = null;
                                }
                                pairArr2[2] = TuplesKt.to("module_status", hasAddCar);
                                anchorV4TrackerImplLIZIZ4.LIZLLL = MapsKt__MapsKt.mapOf(pairArr2);
                                anchorV4TrackerImplLIZIZ4.LIZ("pd_page_module_click", true, "", false, null);
                                break;
                            }
                        }
                    }
                    break;
                case -619436570:
                    if (id.equals("logistics_and_coupon_newbie_service_event_id")) {
                        Activity currentActivity2 = ECAppInfoService.INSTANCE.getCurrentActivity();
                        if (currentActivity2 != null) {
                            C0CWO c0cwo8 = this.c;
                            if (c0cwo8 != null && (anchorV4LogisticsAndCouponMeta12 = c0cwo8.c) != null && (businessMeta11 = anchorV4LogisticsAndCouponMeta12.getBusinessMeta()) != null) {
                                newbieServiceUrl = businessMeta11.getNewbieServiceUrl();
                            } else {
                                newbieServiceUrl = null;
                            }
                            SchemaOpenHelper.openLiveLynxContainer(newbieServiceUrl, currentActivity2);
                        }
                        C326810Ckm c326810Ckm5 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM5 = this.a;
                        c326810Ckm5.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ5 = C326810Ckm.LIZIZ(anchorV4VM5);
                        if (anchorV4TrackerImplLIZIZ5 != null) {
                            anchorV4TrackerImplLIZIZ5.LIZ("click_product_service", true, "", false, null);
                            break;
                        }
                    }
                    break;
                case 24426383:
                    if (id.equals("logistics_and_coupon_service_event_id")) {
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            C0CWO c0cwo9 = this.c;
                            if (c0cwo9 != null && (anchorV4LogisticsAndCouponMeta11 = c0cwo9.c) != null && (businessMeta10 = anchorV4LogisticsAndCouponMeta11.getBusinessMeta()) != null) {
                                services = businessMeta10.getServices();
                            } else {
                                services = null;
                            }
                            objCreateFailure = new JSONArray(services);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.log11.anc44", "sserint12di", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        jSONObject2.put("services", objCreateFailure);
                        try {
                            C0CWO c0cwo10 = this.c;
                            if (c0cwo10 != null && (anchorV4LogisticsAndCouponMeta10 = c0cwo10.c) != null && (businessMeta9 = anchorV4LogisticsAndCouponMeta10.getBusinessMeta()) != null) {
                                specialService = businessMeta9.getSpecialService();
                            } else {
                                specialService = null;
                            }
                            objCreateFailure2 = new JSONArray(specialService);
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc1.vo.log11.anc44", "sserint12di", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                            objCreateFailure2 = null;
                        }
                        jSONObject2.put("special_services", objCreateFailure2);
                        jSONObject.put("data", jSONObject2);
                        jSONObject.put("identifier", this.a.c);
                        C334650CxQ c334650CxQ = C334650CxQ.LIZ;
                        CommonMeta commonMeta = this.d;
                        AnchorV4VM anchorV4VM6 = this.a;
                        if (anchorV4VM6 != null) {
                            linkedTreeMapIm12 = anchorV4VM6.im1();
                        } else {
                            linkedTreeMapIm12 = null;
                        }
                        c334650CxQ.getClass();
                        jSONObject.put("log_data", C334650CxQ.LIZ(commonMeta, linkedTreeMapIm12));
                        Context context2 = this.b;
                        C0CWO c0cwo11 = this.c;
                        if (c0cwo11 == null || (anchorV4LogisticsAndCouponMeta9 = c0cwo11.c) == null || (businessMeta8 = anchorV4LogisticsAndCouponMeta9.getBusinessMeta()) == null || (strLIZIZ2 = businessMeta8.getServicePanelUrl()) == null || !C337620D5h.LIZJ(strLIZIZ2)) {
                            C332290Ctc c332290Ctc = (C332290Ctc) this.e.getValue();
                            if (c332290Ctc != null) {
                                strLIZIZ2 = c332290Ctc.LIZIZ();
                            } else {
                                strLIZIZ2 = null;
                            }
                        }
                        this.a.pl1();
                        C334650CxQ.LIZIZ(context2, strLIZIZ2, jSONObject);
                        BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder("a1.b8094.c0581.d5511", null);
                        btmItemBuilder2.withView(view);
                        String strObtainEventBtmParams = btmSDK2.obtainEventBtmParams(btmItemBuilder2.build());
                        C326810Ckm c326810Ckm6 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM7 = this.a;
                        c326810Ckm6.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ6 = C326810Ckm.LIZIZ(anchorV4VM7);
                        if (anchorV4TrackerImplLIZIZ6 != null) {
                            C0CWO c0cwo12 = this.c;
                            if (c0cwo12 != null && (anchorV4LogisticsAndCouponMeta8 = c0cwo12.c) != null) {
                                trackMeta = anchorV4LogisticsAndCouponMeta8.getTrackMeta();
                            } else {
                                trackMeta = null;
                            }
                            anchorV4TrackerImplLIZIZ6.LJ = trackMeta;
                            Pair[] pairArr3 = new Pair[2];
                            C0CWO c0cwo13 = this.c;
                            if (c0cwo13 != null && (anchorV4LogisticsAndCouponMeta7 = c0cwo13.c) != null && (businessMeta7 = anchorV4LogisticsAndCouponMeta7.getBusinessMeta()) != null) {
                                serviceTypes = businessMeta7.getServiceTypes();
                            } else {
                                serviceTypes = null;
                            }
                            pairArr3[0] = TuplesKt.to("service_type", serviceTypes);
                            pairArr3[1] = TuplesKt.to("btm_id", strObtainEventBtmParams);
                            anchorV4TrackerImplLIZIZ6.LIZLLL = MapsKt__MapsKt.mapOf(pairArr3);
                            anchorV4TrackerImplLIZIZ6.LIZ("click_product_service", true, "", false, null);
                            break;
                        }
                    }
                    break;
                case 298367646:
                    if (id.equals("logistics_and_coupon_choose_panel_event_id")) {
                        String meta = action.getMeta();
                        if (meta == null) {
                            meta = "{}";
                        }
                        if (Intrinsics.areEqual(new JSONObject(meta).optString("sku_from"), "spec")) {
                            AnchorV4VM anchorV4VM8 = this.a;
                            C332350Cti c332350Cti = new C332350Cti(null, 4, null, null);
                            anchorV4VM8.getClass();
                            anchorV4VM8.setState(new AnchorV4VM$showSku$1(c332350Cti));
                            C326810Ckm c326810Ckm7 = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM9 = this.a;
                            c326810Ckm7.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ7 = C326810Ckm.LIZIZ(anchorV4VM9);
                            if (anchorV4TrackerImplLIZIZ7 != null) {
                                anchorV4TrackerImplLIZIZ7.LIZ("click_product_sku", true, "", false, null);
                                break;
                            }
                        } else {
                            AnchorV4VM anchorV4VM10 = this.a;
                            C332350Cti c332350Cti2 = new C332350Cti(null, 1, null, null);
                            anchorV4VM10.getClass();
                            anchorV4VM10.setState(new AnchorV4VM$showSku$1(c332350Cti2));
                            break;
                        }
                    }
                    break;
                case 1142813652:
                    if (id.equals("logistics_and_coupon_coupon_event_id")) {
                        JSONObject jSONObject3 = new JSONObject();
                        CommonMeta commonMeta2 = this.d;
                        if (commonMeta2 != null) {
                            promotionId = commonMeta2.getPromotionId();
                        } else {
                            promotionId = null;
                        }
                        jSONObject3.put("promotion_id", promotionId);
                        CommonMeta commonMeta3 = this.d;
                        if (commonMeta3 != null) {
                            productId = commonMeta3.getProductId();
                        } else {
                            productId = null;
                        }
                        jSONObject3.put("product_id", productId);
                        CommonMeta commonMeta4 = this.d;
                        if (commonMeta4 != null) {
                            shopId = commonMeta4.getShopId();
                        } else {
                            shopId = null;
                        }
                        jSONObject3.put("shop_id", shopId);
                        CommonMeta commonMeta5 = this.d;
                        if (commonMeta5 != null) {
                            authorId = commonMeta5.getAuthorId();
                        } else {
                            authorId = null;
                        }
                        jSONObject3.put("author_id", authorId);
                        CommonMeta commonMeta6 = this.d;
                        if (commonMeta6 != null) {
                            secAuthorId = commonMeta6.getSecAuthorId();
                        } else {
                            secAuthorId = null;
                        }
                        jSONObject3.put("sec_author_id", secAuthorId);
                        CommonMeta commonMeta7 = this.d;
                        if (commonMeta7 != null) {
                            payType = commonMeta7.getPayType();
                        } else {
                            payType = null;
                        }
                        jSONObject3.put("pay_type", payType);
                        CommonMeta commonMeta8 = this.d;
                        if (commonMeta8 != null) {
                            numValueOf = Integer.valueOf(commonMeta8.getProductType());
                        } else {
                            numValueOf = null;
                        }
                        jSONObject3.put("product_type", numValueOf);
                        CommonMeta commonMeta9 = this.d;
                        if (commonMeta9 != null) {
                            numValueOf2 = Integer.valueOf(commonMeta9.getPresellType());
                        } else {
                            numValueOf2 = null;
                        }
                        jSONObject3.put("presell_type", numValueOf2);
                        CommonMeta commonMeta10 = this.d;
                        if (commonMeta10 != null) {
                            discountMinPrice = commonMeta10.getDiscountMinPrice();
                        } else {
                            discountMinPrice = null;
                        }
                        jSONObject3.put("discount_price", discountMinPrice);
                        CommonMeta commonMeta11 = this.d;
                        if (commonMeta11 != null) {
                            requestAdditions = commonMeta11.getRequestAdditions();
                        } else {
                            requestAdditions = null;
                        }
                        jSONObject3.put("request_additions", requestAdditions);
                        CommonMeta commonMeta12 = this.d;
                        if (commonMeta12 != null) {
                            marketingChannel = commonMeta12.getMarketingChannel();
                        } else {
                            marketingChannel = null;
                        }
                        jSONObject3.put("marketing_channel", marketingChannel);
                        CommonMeta commonMeta13 = this.d;
                        if (commonMeta13 != null) {
                            liveRoomId = commonMeta13.getLiveRoomId();
                        } else {
                            liveRoomId = null;
                        }
                        jSONObject3.put("live_room_id", liveRoomId);
                        C334650CxQ c334650CxQ2 = C334650CxQ.LIZ;
                        CommonMeta commonMeta14 = this.d;
                        AnchorV4VM anchorV4VM11 = this.a;
                        if (anchorV4VM11 != null) {
                            linkedTreeMapIm1 = anchorV4VM11.im1();
                        } else {
                            linkedTreeMapIm1 = null;
                        }
                        c334650CxQ2.getClass();
                        jSONObject3.put("log_data", C334650CxQ.LIZ(commonMeta14, linkedTreeMapIm1));
                        C0CWO c0cwo14 = this.c;
                        if (c0cwo14 != null && (anchorV4LogisticsAndCouponMeta6 = c0cwo14.c) != null && (businessMeta6 = anchorV4LogisticsAndCouponMeta6.getBusinessMeta()) != null && (couponMeta2 = businessMeta6.getCouponMeta()) != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(couponMeta2)) != null && (jSONObjectOptJSONObject2 = jSONObjectOrNull2.optJSONObject("business_meta")) != null) {
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("deposit_presale_activity");
                            if (jSONObjectOptJSONObject3 != null) {
                                jSONObject3.put("deposit_presale_activity", jSONObjectOptJSONObject3);
                            }
                            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("subsidized_activity");
                            if (jSONObjectOptJSONObject4 != null) {
                                jSONObject3.put("subsidized_activity", jSONObjectOptJSONObject4);
                            }
                            jSONObject3.put("min_price", jSONObjectOptJSONObject2.optLong("min_price_with_pre_activity"));
                        }
                        AnchorV4DataManager.LIZ.getClass();
                        jSONObject3.put("identifier", AnchorV4DataManager.LJ);
                        CommonMeta commonMeta15 = this.d;
                        if (commonMeta15 != null) {
                            channelId = commonMeta15.getChannelId();
                        } else {
                            channelId = null;
                        }
                        jSONObject3.put("channel_id", channelId);
                        CommonMeta commonMeta16 = this.d;
                        if (commonMeta16 != null) {
                            channelType = commonMeta16.getChannelType();
                        } else {
                            channelType = null;
                        }
                        jSONObject3.put("channel_type", channelType);
                        Context context3 = this.b;
                        String iesec_coupon_panel_schema = ECSettingKeys.getIESEC_COUPON_PANEL_SCHEMA();
                        int iRl1 = this.a.rl1();
                        if (iRl1 > 0) {
                            iesec_coupon_panel_schema = C5804027z.LIZ(iesec_coupon_panel_schema, "height_percent", String.valueOf(iRl1));
                        }
                        this.a.pl1();
                        C334650CxQ.LIZIZ(context3, iesec_coupon_panel_schema, jSONObject3);
                        C0CWO c0cwo15 = this.c;
                        if (c0cwo15 != null && (anchorV4LogisticsAndCouponMeta5 = c0cwo15.c) != null && (businessMeta5 = anchorV4LogisticsAndCouponMeta5.getBusinessMeta()) != null && (couponMeta = businessMeta5.getCouponMeta()) != null) {
                            C326810Ckm c326810Ckm8 = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM12 = this.a;
                            c326810Ckm8.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ8 = C326810Ckm.LIZIZ(anchorV4VM12);
                            if (anchorV4TrackerImplLIZIZ8 != null) {
                                JSONObject jSONObjectOrNull3 = StringExtensionsKt.toJSONObjectOrNull(couponMeta);
                                if (jSONObjectOrNull3 != null && (jSONObjectOptJSONObject = jSONObjectOrNull3.optJSONObject("track_meta")) != null) {
                                    map = StringExtensionsKt.toMap(jSONObjectOptJSONObject);
                                } else {
                                    map = null;
                                }
                                anchorV4TrackerImplLIZIZ8.LIZLLL = map;
                                anchorV4TrackerImplLIZIZ8.LIZ("product_coupon_click", true, "", false, null);
                            }
                        }
                        CommonMeta commonMetaBl1 = this.a.bl1();
                        if (commonMetaBl1 != null && (entranceInfo = commonMetaBl1.getEntranceInfo()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
                            strOptString = jSONObjectOrNull.optString("log_extra");
                        } else {
                            strOptString = null;
                        }
                        CommonMeta commonMetaBl12 = this.a.bl1();
                        if (commonMetaBl12 != null && (strLIZIZ = C328180Cmz.LIZIZ(commonMetaBl12)) != null) {
                            AdLogUtils adLogUtils = AdLogUtils.LIZ;
                            CommonMeta commonMetaBl13 = this.a.bl1();
                            if (commonMetaBl13 != null) {
                                mapLIZ = C328180Cmz.LIZ(commonMetaBl13);
                            } else {
                                mapLIZ = null;
                            }
                            adLogUtils.getClass();
                            if (strLIZIZ.length() != 0) {
                                ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                                if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
                                    IEShoppingHostService iEShoppingHostService = AdLogUtils.LIZIZ;
                                    if (iEShoppingHostService != null) {
                                        iEShoppingHostService.postAdEvent("product_detail_ad", "otherclick", "coupon", strLIZIZ, strOptString, mapLIZ, null, "umeng");
                                        break;
                                    }
                                } else {
                                    AdLogUtils.LIZ().logAdTrack("otherclick", null, Long.valueOf(Long.parseLong(strLIZIZ)), strOptString);
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 2110419926:
                    if (id.equals("logistics_and_coupon_guarantee_header_event_id") && (c0cwo = this.c) != null && (anchorV4LogisticsAndCouponMeta4 = c0cwo.c) != null && (businessMeta4 = anchorV4LogisticsAndCouponMeta4.getBusinessMeta()) != null && (guaranteeHeaderUrl = businessMeta4.getGuaranteeHeaderUrl()) != null) {
                        ECLiveHybridUtil.LIZLLL(this.b, guaranteeHeaderUrl, null, false, false);
                        C326810Ckm c326810Ckm9 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM13 = this.a;
                        c326810Ckm9.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ9 = C326810Ckm.LIZIZ(anchorV4VM13);
                        if (anchorV4TrackerImplLIZIZ9 != null) {
                            anchorV4TrackerImplLIZIZ9.LIZ("wuyou_service_info_bar_click", true, "", false, null);
                            break;
                        }
                    }
                    break;
            }
        }
        C0CWO c0cwo16 = this.c;
        if (c0cwo16 != null && (anchorV4LogisticsAndCouponMeta = c0cwo16.c) != null && (businessMeta = anchorV4LogisticsAndCouponMeta.getBusinessMeta()) != null && (logisticsJumpUrls = businessMeta.getLogisticsJumpUrls()) != null) {
            int i = 0;
            for (Object obj2 : logisticsJumpUrls) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logistics_and_coupon_logistics_event_id_");
                sb.append(i);
                if (Intrinsics.areEqual(StringBuilderCache.release(sb), action.getId()) && C337620D5h.LIZJ(str)) {
                    Context context4 = this.b;
                    if ((context4 instanceof Activity) && context4 != null) {
                        if (StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://webcast", false, 2, pageFinder)) {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("identifier", this.a.c);
                            C334650CxQ.LIZIZ(this.b, str, jSONObject4);
                        } else {
                            ECRouterService.INSTANCE.openAllSchema(str, (Activity) this.b);
                        }
                    }
                    C326810Ckm c326810Ckm10 = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM14 = this.a;
                    c326810Ckm10.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ10 = C326810Ckm.LIZIZ(anchorV4VM14);
                    if (anchorV4TrackerImplLIZIZ10 != null) {
                        Pair[] pairArr4 = new Pair[2];
                        C0CWO c0cwo17 = this.c;
                        if (c0cwo17 != null && (anchorV4LogisticsAndCouponMeta3 = c0cwo17.c) != null && (businessMeta3 = anchorV4LogisticsAndCouponMeta3.getBusinessMeta()) != null && (logisticsTextType = businessMeta3.getLogisticsTextType()) != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(logisticsTextType, i)) != null) {
                            string = num.toString();
                        } else {
                            string = pageFinder;
                        }
                        pairArr4[0] = TuplesKt.to("text_type", string);
                        C0CWO c0cwo18 = this.c;
                        if (c0cwo18 != null && (anchorV4LogisticsAndCouponMeta2 = c0cwo18.c) != null && (businessMeta2 = anchorV4LogisticsAndCouponMeta2.getBusinessMeta()) != null && (logisticsType = businessMeta2.getLogisticsType()) != null) {
                            string2 = Integer.valueOf(logisticsType.get(i).intValue()).toString();
                        } else {
                            string2 = pageFinder;
                        }
                        pairArr4[1] = TuplesKt.to("type", string2);
                        anchorV4TrackerImplLIZIZ10.LIZLLL = MapsKt__MapsKt.mapOf(pairArr4);
                        pageFinder = pageFinder;
                        anchorV4TrackerImplLIZIZ10.LIZ("click_logistics_module", true, "", false, pageFinder);
                    }
                }
                i = i2;
            }
        }
    }

    public AnchorV4LogisticsAndCouponClickHandler(AnchorV4VM viewModel, Context context, C0CWO c0cwo, CommonMeta commonMeta) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = viewModel;
        this.b = context;
        this.c = c0cwo;
        this.d = commonMeta;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(335));
    }
}
