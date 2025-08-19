package com.bytedance.android.livesdk.livecommerce.promotion.cardV2;

import X.C0OJZ;
import X.C0OP6;
import X.C298660BgT;
import X.C622630ONm;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.model.promotion.ECUIAskExplainInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.response.ECPromotionCartStepperInfo;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImplV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class LivePromotionCardV2$containerAbility$1$eventAction$1 {
    public final /* synthetic */ LivePromotionCardV2 LIZ;

    public final void LJIIJJI() {
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            livePromotionCardV2.a.LJIIIZ.LJIIIZ(promotionParams);
        }
    }

    public final void LJIILIIL() {
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            livePromotionCardV2.a.LJIIIZ.LJII(promotionParams);
        }
    }

    public final void LIZJ() {
        final ECUIPromotionV2 eCUIPromotionV2;
        C622630ONm extend;
        final String strRelease;
        C0OJZ c0ojzLJIIIZ;
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        final PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            final PromotionListEventActionImplV2 promotionListEventActionImplV2 = livePromotionCardV2.a.LJIIIZ;
            promotionListEventActionImplV2.getClass();
            C0OP6 c0op6 = promotionParams.a;
            String strLIZ = null;
            if ((c0op6 instanceof ECUIPromotionV2) && (eCUIPromotionV2 = (ECUIPromotionV2) c0op6) != null && (extend = eCUIPromotionV2.getExtend()) != null && extend.LIZJ() != null) {
                C622630ONm extend2 = eCUIPromotionV2.getExtend();
                if (extend2 != null && (c0ojzLJIIIZ = extend2.LJIIIZ()) != null) {
                    strLIZ = c0ojzLJIIIZ.LIZ();
                }
                if (strLIZ != null && strLIZ.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("livesdk_click_");
                    sb.append(strLIZ);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "";
                }
                AsyncTaskKt.asyncEventWithoutLibra("livesdk_click_list_product_bottom", new Runnable() { // from class: X.0ON7
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String b = "livesdk_click_list_product_bottom";

                    @Override // java.lang.Runnable
                    public final void run() {
                        Map<String, String> mapLIZIZ;
                        C0OJZ c0ojzLJIIIZ2;
                        PromotionListEventActionImplV2 promotionListEventActionImplV22 = promotionListEventActionImplV2;
                        C622230OLy c622230OLy = new C622230OLy(this.b, promotionParams);
                        C622630ONm extend3 = eCUIPromotionV2.getExtend();
                        if (extend3 != null && (c0ojzLJIIIZ2 = extend3.LJIIIZ()) != null) {
                            mapLIZIZ = c0ojzLJIIIZ2.LIZIZ();
                        } else {
                            mapLIZIZ = null;
                        }
                        c622230OLy.LIZLLL(mapLIZIZ);
                        promotionListEventActionImplV22.LJIIL(c622230OLy, null);
                    }
                });
                if (strRelease.length() > 0) {
                    AsyncTaskKt.asyncEventWithoutLibra(strRelease, new Runnable() { // from class: X.0ON3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Map<String, String> mapLIZIZ;
                            C0OJZ c0ojzLJIIIZ2;
                            PromotionListEventActionImplV2 promotionListEventActionImplV22 = promotionListEventActionImplV2;
                            C622230OLy c622230OLy = new C622230OLy(strRelease, promotionParams);
                            C622630ONm extend3 = eCUIPromotionV2.getExtend();
                            String strLIZLLL = null;
                            if (extend3 != null && (c0ojzLJIIIZ2 = extend3.LJIIIZ()) != null) {
                                mapLIZIZ = c0ojzLJIIIZ2.LIZIZ();
                            } else {
                                mapLIZIZ = null;
                            }
                            c622230OLy.LIZLLL(mapLIZIZ);
                            C622630ONm extend4 = eCUIPromotionV2.getExtend();
                            if (extend4 != null) {
                                strLIZLLL = extend4.LIZLLL();
                            }
                            promotionListEventActionImplV22.LJIIL(c622230OLy, strLIZLLL);
                        }
                    });
                }
            }
        }
    }

    public final void LJIIIZ() {
        final int size;
        List<C298660BgT> listLJI;
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        final PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            final PromotionListEventActionImplV2 promotionListEventActionImplV2 = livePromotionCardV2.a.LJIIIZ;
            promotionListEventActionImplV2.getClass();
            C0OP6 c0op6 = promotionParams.a;
            Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotionV2");
            final ECUIPromotionV2 eCUIPromotionV2 = (ECUIPromotionV2) c0op6;
            C622630ONm extend = eCUIPromotionV2.getExtend();
            if (extend != null && (listLJI = extend.LJI()) != null) {
                size = listLJI.size();
            } else {
                size = 0;
            }
            if (!promotionListEventActionImplV2.LIZIZ.contains("livesdk_ecom_gift_bar_show", eCUIPromotionV2.getPromotionId())) {
                promotionListEventActionImplV2.LIZIZ.put("livesdk_ecom_gift_bar_show", eCUIPromotionV2.getPromotionId());
                AsyncTaskKt.asyncEventWithoutLibra("livesdk_ecom_gift_bar_show", new Runnable() { // from class: X.0ON9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0OJZ c0ojzLJIIIZ;
                        Map<String, String> mapLIZIZ;
                        PromotionListEventActionImplV2 promotionListEventActionImplV22 = promotionListEventActionImplV2;
                        C622230OLy c622230OLy = new C622230OLy("livesdk_ecom_gift_bar_show", promotionParams);
                        c622230OLy.LIZ(size, "product_cnt");
                        C622630ONm extend2 = eCUIPromotionV2.getExtend();
                        if (extend2 != null && (c0ojzLJIIIZ = extend2.LJIIIZ()) != null && (mapLIZIZ = c0ojzLJIIIZ.LIZIZ()) != null) {
                            c622230OLy.LIZLLL(mapLIZIZ);
                        }
                        promotionListEventActionImplV22.LJIIL(c622230OLy, null);
                    }
                });
            }
        }
    }

    public LivePromotionCardV2$containerAbility$1$eventAction$1(LivePromotionCardV2 livePromotionCardV2) {
        this.LIZ = livePromotionCardV2;
    }

    public final void LIZLLL(String str) {
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            livePromotionCardV2.a.LJIIIZ.LIZIZ(promotionParams, str);
        }
    }

    public final void LJ(String str) {
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            livePromotionCardV2.a.LJIIIZ.LIZ(promotionParams, str);
        }
    }

    public final void LJFF(String str) {
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            livePromotionCardV2.a.LJIIIZ.LIZJ(promotionParams, str);
        }
    }

    public final void LJI(String str) {
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            livePromotionCardV2.a.LJIIIZ.LIZLLL(promotionParams, str);
        }
    }

    public final void LJII(final ECHotAtmosphere eCHotAtmosphere) {
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        final PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            final PromotionListEventActionImplV2 promotionListEventActionImplV2 = livePromotionCardV2.a.LJIIIZ;
            promotionListEventActionImplV2.getClass();
            final C0OP6 c0op6 = promotionParams.a;
            AsyncTaskKt.asyncEventWithoutLibra("recordHotAtmosphereEvent", new Runnable() { // from class: X.0OMh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int hotAtmosphereSaleNum;
                    String hotSaleTypeStr;
                    PromotionListEventActionImplV2 promotionListEventActionImplV22 = promotionListEventActionImplV2;
                    C622230OLy c622230OLy = new C622230OLy("livesdk_show_hot_sale", promotionParams);
                    ECHotAtmosphere eCHotAtmosphere2 = eCHotAtmosphere;
                    if (eCHotAtmosphere2 != null) {
                        hotAtmosphereSaleNum = eCHotAtmosphere2.getNumInt();
                    } else {
                        hotAtmosphereSaleNum = c0op6.getHotAtmosphereSaleNum();
                    }
                    c622230OLy.LIZ(hotAtmosphereSaleNum, "hot_sale_num");
                    ECHotAtmosphere eCHotAtmosphere3 = eCHotAtmosphere;
                    if (eCHotAtmosphere3 == null || (hotSaleTypeStr = eCHotAtmosphere3.getTypeStr()) == null) {
                        hotSaleTypeStr = c0op6.getHotSaleTypeStr();
                    }
                    c622230OLy.LIZJ("hot_sale_type", hotSaleTypeStr);
                    c622230OLy.LIZJ("product_id", c0op6.getProductId());
                    promotionListEventActionImplV22.LJIIL(c622230OLy, null);
                }
            });
        }
    }

    public final void LIZIZ(final int i) {
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        final PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            final PromotionListEventActionImplV2 promotionListEventActionImplV2 = livePromotionCardV2.a.LJIIIZ;
            promotionListEventActionImplV2.getClass();
            C0OP6 c0op6 = promotionParams.a;
            Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotionV2");
            final ECUIPromotionV2 eCUIPromotionV2 = (ECUIPromotionV2) c0op6;
            AsyncTaskKt.asyncEventWithoutLibra("livesdk_ecom_gift_bar_click", new Runnable() { // from class: X.0ON8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0OJZ c0ojzLJIIIZ;
                    Map<String, String> mapLIZIZ;
                    PromotionListEventActionImplV2 promotionListEventActionImplV22 = promotionListEventActionImplV2;
                    C622230OLy c622230OLy = new C622230OLy("livesdk_ecom_gift_bar_click", promotionParams);
                    c622230OLy.LIZ(i, "order");
                    C622630ONm extend = eCUIPromotionV2.getExtend();
                    if (extend != null && (c0ojzLJIIIZ = extend.LJIIIZ()) != null && (mapLIZIZ = c0ojzLJIIIZ.LIZIZ()) != null) {
                        c622230OLy.LIZLLL(mapLIZIZ);
                    }
                    promotionListEventActionImplV22.LJIIL(c622230OLy, null);
                }
            });
        }
    }

    public final void LJIIJ(boolean z) {
        if (z) {
            LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
            PromotionParams promotionParams = livePromotionCardV2.c;
            if (promotionParams != null) {
                livePromotionCardV2.a.getHistoryMap().doActionIfNotContains("livesdk_show_have_seen_label", promotionParams.a.getPromotionId(), new ALambdaS539S0200000_14(livePromotionCardV2, promotionParams, 34));
                return;
            }
            return;
        }
        LivePromotionCardV2 livePromotionCardV22 = this.LIZ;
        PromotionParams promotionParams2 = livePromotionCardV22.c;
        if (promotionParams2 == null) {
            return;
        }
        livePromotionCardV22.a.LJIIIZ.LJIIIIZZ(promotionParams2);
    }

    public final void LJIIL(final Map<String, String> map) {
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        final PromotionListEventActionImplV2 promotionListEventActionImplV2 = livePromotionCardV2.a.LJIIIZ;
        final PromotionParams promotionParams = livePromotionCardV2.c;
        promotionListEventActionImplV2.getClass();
        if (map != null) {
            final C0OP6 c0op6 = null;
            if (!map.isEmpty()) {
                if (promotionParams != null) {
                    c0op6 = promotionParams.a;
                }
                AsyncTaskKt.asyncEventWithoutLibra("livesdk_show_product_info", new Runnable() { // from class: X.0OJr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String productId;
                        String str;
                        PromotionListEventActionImplV2 promotionListEventActionImplV22 = promotionListEventActionImplV2;
                        C622230OLy c622230OLy = new C622230OLy("livesdk_show_product_info", BaseParamsKt.orEmpty(promotionParams));
                        C0OP6 c0op62 = c0op6;
                        if (c0op62 != null) {
                            productId = c0op62.getProductId();
                        } else {
                            productId = null;
                        }
                        c622230OLy.LIZJ("product_id", productId);
                        C0OP6 c0op63 = c0op6;
                        if (c0op63 != null) {
                            c622230OLy.LIZLLL(c0op63.getEventParams());
                            c622230OLy.LIZJ("product_id", c0op63.getProductId());
                            if (c0op63.isOnExplaining()) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            c622230OLy.LIZJ("is_explaining", str);
                            int i = 1;
                            c622230OLy.LIZ(!c0op63.getSingleSku() ? 1 : 0, "with_sku");
                            c622230OLy.LIZ(c0op63.getLocalNum(), "local_num");
                            ECUIAskExplainInfo askExplainInfo = c0op63.getAskExplainInfo();
                            if (askExplainInfo == null || !askExplainInfo.isAsked()) {
                                i = 0;
                            }
                            c622230OLy.LIZ(i, "is_explain_apply");
                        }
                        c622230OLy.LIZLLL(map);
                        promotionListEventActionImplV22.LJIIL(c622230OLy, null);
                    }
                });
            }
        }
    }

    public final void LJIILJJIL(final Map<String, String> map) {
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        final PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            final PromotionListEventActionImplV2 promotionListEventActionImplV2 = livePromotionCardV2.a.LJIIIZ;
            promotionListEventActionImplV2.getClass();
            final LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
            AsyncTaskKt.asyncEventWithoutLibra("livesdk_show_store_entrance", new Runnable() { // from class: X.0OJq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String authorId;
                    String enterFromMerge;
                    String enterMethod;
                    PromotionListEventActionImplV2 promotionListEventActionImplV22 = promotionListEventActionImplV2;
                    C622230OLy c622230OLy = new C622230OLy("livesdk_show_store_info", promotionParams);
                    LiveRoomParams liveRoomParams2 = liveRoomParams;
                    if (liveRoomParams2 != null) {
                        authorId = liveRoomParams2.getAuthorId();
                    } else {
                        authorId = null;
                    }
                    c622230OLy.LIZJ("live_anchor_id", authorId);
                    c622230OLy.LIZJ("entrance_location", "live_product_card");
                    c622230OLy.LIZJ("store_type", "shop");
                    LiveRoomParams liveRoomParams3 = liveRoomParams;
                    if (liveRoomParams3 != null) {
                        enterFromMerge = liveRoomParams3.getEnterFromMerge();
                    } else {
                        enterFromMerge = null;
                    }
                    c622230OLy.LIZJ("store_source_page", enterFromMerge);
                    LiveRoomParams liveRoomParams4 = liveRoomParams;
                    if (liveRoomParams4 != null) {
                        enterMethod = liveRoomParams4.getEnterMethod();
                    } else {
                        enterMethod = null;
                    }
                    c622230OLy.LIZJ("store_source_method", enterMethod);
                    c622230OLy.LIZJ("store_group_type", "live");
                    c622230OLy.LIZLLL(map);
                    promotionListEventActionImplV22.LJIIL(c622230OLy, null);
                }
            });
        }
    }

    public final void LIZ(String str, String str2) {
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            livePromotionCardV2.a.LJIIIZ.LJ(promotionParams, true, str, str2);
        }
    }

    public final void LJIIIIZZ(final String atmosphereType, final BtmModel btmModel) {
        Intrinsics.checkNotNullParameter(atmosphereType, "atmosphereType");
        Intrinsics.checkNotNullParameter(btmModel, "btmModel");
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        final PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            final PromotionListEventActionImplV2 promotionListEventActionImplV2 = livePromotionCardV2.a.LJIIIZ;
            promotionListEventActionImplV2.getClass();
            AsyncTaskKt.asyncEventWithoutLibra("livesdk_show_auction_hot_sale", new Runnable() { // from class: X.0ONA
                public CallbackRunnable _d_p;
                public final /* synthetic */ String b = "livesdk_show_auction_hot_sale";

                @Override // java.lang.Runnable
                public final void run() {
                    PromotionListEventActionImplV2 promotionListEventActionImplV22 = promotionListEventActionImplV2;
                    C622230OLy c622230OLy = new C622230OLy(this.b, promotionParams);
                    c622230OLy.LIZJ("atmosphere_type", atmosphereType);
                    promotionListEventActionImplV22.LJIIL(c622230OLy, btmModel.getBtm());
                }
            });
        }
    }

    public final void LJIILL(final String str, final String str2) {
        LivePromotionCardV2 livePromotionCardV2 = this.LIZ;
        final PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null) {
            final PromotionListEventActionImplV2 promotionListEventActionImplV2 = livePromotionCardV2.a.LJIIIZ;
            promotionListEventActionImplV2.getClass();
            AsyncTaskKt.asyncEventWithoutLibra("ECSubShopCartEvent", new Runnable() { // from class: X.0OKv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int cartNum;
                    String btmPageId;
                    PromotionListEventActionImplV2 promotionListEventActionImplV22 = promotionListEventActionImplV2;
                    PromotionParams promotionParams2 = promotionParams;
                    String str3 = str;
                    String str4 = str2;
                    promotionListEventActionImplV22.getClass();
                    C0OP6 c0op6 = promotionParams2.a;
                    if (c0op6.canShowAddCart()) {
                        PageParams pageParams = (PageParams) promotionParams2.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
                        C622230OLy c622230OLy = new C622230OLy("livesdk_click_sub_to_cart", promotionParams2);
                        c622230OLy.LIZJ("click_area", "live_list_card");
                        ECPromotionCartStepperInfo stepperInfo = c0op6.getStepperInfo();
                        if (stepperInfo != null) {
                            cartNum = stepperInfo.getCartNum();
                        } else {
                            cartNum = 0;
                        }
                        c622230OLy.LIZ(cartNum, "cart_num");
                        try {
                            c622230OLy.LIZJ("cart_track", new JSONObject(c0op6.getTrackExtra()).optString("cart_track"));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.ut.pro61", "int1dosubcar1eact", "java/lang/Exception", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e);
                        }
                        c622230OLy.LIZJ("ecom_pitaya_json_str", C341870DLq.LIZ(c0op6));
                        c622230OLy.LIZJ("btm_id", str4);
                        if (pageParams != null && (btmPageId = pageParams.getBtmPageId()) != null) {
                            PageFinder pageFinderVia = PageFinder.via(btmPageId);
                            Map<String, String> mapLJFF = c622230OLy.LJFF();
                            EcomBcmTracker.appendEventParams(pageFinderVia, mapLJFF);
                            if (mapLJFF != null) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLJFF.size()));
                                Iterator<T> it = mapLJFF.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                                }
                                c622230OLy.LIZLLL(linkedHashMap);
                            }
                        }
                        promotionListEventActionImplV22.LJIIL(c622230OLy, str3);
                    }
                }
            });
            AsyncTaskKt.asyncEventWithoutLibra("doClickSubCartForDouPlus", new Runnable() { // from class: X.0ONB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    promotionListEventActionImplV2.LJIIJJI(promotionParams, "sub_to_cart");
                }
            });
        }
    }
}
