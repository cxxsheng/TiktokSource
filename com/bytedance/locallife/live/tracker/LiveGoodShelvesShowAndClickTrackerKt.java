package com.bytedance.locallife.live.tracker;

import X.C1015800cQp;
import X.C1015820cQr;
import X.C1511300pK1;
import X.C1GSS;
import X.C2340411Gce;
import X.C2340471Gck;
import X.C2340481Gcl;
import X.C2342301Gfh;
import X.C2343111Gh0;
import X.C2343161Gh5;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.goodsshelves.bean.BrandLabel;
import com.bytedance.locallife.live.goodsshelves.bean.DisplayControl;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.bytedance.locallife.live.goodsshelves.bean.MiniCardExtra;
import com.bytedance.locallife.live.goodsshelves.bean.PoiInfo;
import com.bytedance.locallife.live.goodsshelves.bean.TicketInfo;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveGoodShelvesShowAndClickTrackerKt {
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("201", "用户未登录"), TuplesKt.to("202", "网络请求错误"), TuplesKt.to("203", "statusCode非0"), TuplesKt.to("204", "card_list为空"), TuplesKt.to("205", "网络请求回来之前关闭了货架"));
    public static final Map<String, String> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("201", "讲解卡数据为空"), TuplesKt.to("202", "网络请求异常"), TuplesKt.to("203", "横屏模式"), TuplesKt.to("204", "请求主动消失"), TuplesKt.to("205", "RoomID不一致"), TuplesKt.to("206", "消息刷新"));

    public static final String mapCouponStatusToStr(int i) {
        return i != 1 ? i != 2 ? "no_coupon" : "received" : "pending";
    }

    public static final boolean haveTickets(LiveGoodsShelvesCard liveGoodsShelvesCard) {
        List<TicketInfo> tickets;
        LiveLocalLifeCardData card_data;
        List<TicketInfo> tickets2;
        LiveLocalLifeCardData card_data2;
        if (liveGoodsShelvesCard != null && (card_data2 = liveGoodsShelvesCard.getCard_data()) != null) {
            tickets = card_data2.getTickets();
        } else {
            tickets = null;
        }
        if (tickets == null || (card_data = liveGoodsShelvesCard.getCard_data()) == null || (tickets2 = card_data.getTickets()) == null || tickets2.size() <= 0) {
            return false;
        }
        return true;
    }

    public static final void sendCardShowErrorLog(String errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        C2340411Gce.LIZ("live_life_card_show_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", errorCode), TuplesKt.to("error_msg", LIZIZ.get(errorCode))), true);
    }

    public static final void sendLifeMemberProductListLog(C1GSS c1gss) {
        if (c1gss != null && Intrinsics.areEqual((Object) c1gss.LIZIZ, (Object) 3)) {
            C2340411Gce.LIZ("life_member_product_list", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "life_member_center"), TuplesKt.to("enter_method", "click_coupon"), TuplesKt.to("previous_enter_from", "livebroadcasting")), true);
        }
    }

    public static final void sendShelfShowErrorLog(String errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        C2340411Gce.LIZ("live_life_shelf_show_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", errorCode), TuplesKt.to("error_msg", LIZ.get(errorCode))), true);
    }

    public static final void addSalePointInfo(Map<String, String> map, LiveGoodsShelvesCard liveGoodsShelvesCard) {
        Intrinsics.checkNotNullParameter(map, "map");
        map.put("is_selling_point_show", "0");
    }

    public static final void addExtraLogInfo(Map<String, String> map, LiveGoodsShelvesCard liveGoodsShelvesCard) {
        Map<String, Object> extraLog;
        if (liveGoodsShelvesCard != null && (extraLog = liveGoodsShelvesCard.getExtraLog()) != null && !extraLog.isEmpty()) {
            for (Map.Entry<String, Object> entry : extraLog.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    map.put(key, value.toString());
                }
            }
        }
    }

    public static final void addMpInfo(Map<String, String> map, LiveGoodsShelvesCard liveGoodsShelvesCard) {
        String str;
        String app_id;
        Intrinsics.checkNotNullParameter(map, "map");
        if (liveGoodsShelvesCard != null && liveGoodsShelvesCard.getLive_card_type() == 20) {
            MiniCardExtra mini_card_extra = liveGoodsShelvesCard.getMini_card_extra();
            String app_name = null;
            if (mini_card_extra != null) {
                app_id = mini_card_extra.getApp_id();
            } else {
                app_id = null;
            }
            map.put("mp_id", app_id);
            MiniCardExtra mini_card_extra2 = liveGoodsShelvesCard.getMini_card_extra();
            if (mini_card_extra2 != null) {
                app_name = mini_card_extra2.getApp_name();
            }
            map.put("mp_name", app_name);
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_has_mp", str);
    }

    public static final void addRecommendInfo(Map<String, String> map, LiveGoodsShelvesCard liveGoodsShelvesCard) {
        String request_id;
        String cli_extra;
        Intrinsics.checkNotNullParameter(map, "map");
        map.put("is_recommend_product", "0");
        if (liveGoodsShelvesCard == null || (request_id = liveGoodsShelvesCard.getRequest_id()) == null) {
            request_id = "";
        }
        map.put("spu_rec_req_id", request_id);
        if (liveGoodsShelvesCard != null) {
            cli_extra = liveGoodsShelvesCard.getCli_extra();
        } else {
            cli_extra = null;
        }
        map.put("server_parameter", cli_extra);
    }

    public static final void addCouponId(Map<String, String> map, LiveGoodsShelvesCard liveGoodsShelvesCard) {
        String ticketMerchantId;
        LiveLocalLifeCardData card_data;
        List<TicketInfo> tickets;
        TicketInfo ticketInfo;
        LiveLocalLifeCardData card_data2;
        List<TicketInfo> tickets2;
        TicketInfo ticketInfo2;
        Intrinsics.checkNotNullParameter(map, "map");
        if (haveTickets(liveGoodsShelvesCard)) {
            String ticketMerchantId2 = null;
            if (liveGoodsShelvesCard != null && (card_data2 = liveGoodsShelvesCard.getCard_data()) != null && (tickets2 = card_data2.getTickets()) != null && (ticketInfo2 = tickets2.get(0)) != null) {
                ticketMerchantId = ticketInfo2.getTicketMerchantId();
            } else {
                ticketMerchantId = null;
            }
            if (!TextUtils.isEmpty(ticketMerchantId)) {
                if (liveGoodsShelvesCard != null && (card_data = liveGoodsShelvesCard.getCard_data()) != null && (tickets = card_data.getTickets()) != null && (ticketInfo = tickets.get(0)) != null) {
                    ticketMerchantId2 = ticketInfo.getTicketMerchantId();
                }
                map.put("coupon_id", ticketMerchantId2);
            }
        }
    }

    public static final void addImParam(String str, Map<String, String> map) {
        String strOptString;
        C2340481Gcl.LIZ.getClass();
        JSONObject jSONObjectLIZIZ = C2340481Gcl.LIZIZ(str);
        if (jSONObjectLIZIZ != null && (strOptString = jSONObjectLIZIZ.optString("im_tracker_extra")) != null && strOptString.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "imTrackerParams.keys()");
                while (itKeys.hasNext()) {
                    String imKey = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(imKey, "imKey");
                    String strOptString2 = jSONObject.optString(imKey);
                    if (strOptString2 == null) {
                        strOptString2 = "";
                    }
                    map.put(imKey, strOptString2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.tra8.liv494", "aimpar", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void addMinusSaleInfo(java.util.Map<java.lang.String, java.lang.String> r3, com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard r4) {
        /*
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r4 == 0) goto L5d
            com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r4.getCard_data()
            if (r0 == 0) goto L3d
            com.bytedance.locallife.live.model.GroupPurchaseMinusSale r2 = r0.getMinusSale()
            if (r2 == 0) goto L3d
            java.lang.String r0 = r2.getTaskId()
            if (r0 == 0) goto L28
            int r0 = r0.length()
            if (r0 == 0) goto L28
            java.lang.String r1 = "alliance_task_id"
            java.lang.String r0 = r2.getTaskId()
            r3.put(r1, r0)
        L28:
            java.lang.String r0 = r2.getMinusActivityId()
            if (r0 == 0) goto L3d
            int r0 = r0.length()
            if (r0 == 0) goto L3d
            java.lang.String r1 = "minus_activity_id"
            java.lang.String r0 = r2.getMinusActivityId()
            r3.put(r1, r0)
        L3d:
            com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r4.getCard_data()
            if (r0 == 0) goto L5d
            com.bytedance.locallife.live.model.GroupPurchaseMinusSale r0 = r0.getMinusSale()
            if (r0 == 0) goto L5d
            java.lang.String r0 = r0.getSaleId()
            if (r0 == 0) goto L5d
            int r0 = r0.length()
            if (r0 == 0) goto L5d
            java.lang.String r1 = "1"
        L57:
            java.lang.String r0 = "minus_exclusive_status"
            r3.put(r0, r1)
            return
        L5d:
            java.lang.String r1 = "0"
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt.addMinusSaleInfo(java.util.Map, com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard):void");
    }

    public static final void addXInfo$lambda$6$setServiceTag(LiveLocalLifeCardData liveLocalLifeCardData, JSONObject jSONObject) throws JSONException {
        String labelText;
        List<TicketInfo> tickets;
        String str;
        String labelText2;
        BrandLabel brandLabel = liveLocalLifeCardData.getBrandLabel();
        if (brandLabel != null) {
            labelText = brandLabel.getLabelText();
        } else {
            labelText = null;
        }
        String str2 = "";
        if (!TextUtils.isEmpty(labelText)) {
            BrandLabel brandLabel2 = liveLocalLifeCardData.getBrandLabel();
            if (brandLabel2 != null && (labelText2 = brandLabel2.getLabelText()) != null) {
                str2 = labelText2;
            }
            jSONObject.put(ProfileManager.VERSION, str2);
            return;
        }
        int i = 0;
        if (liveLocalLifeCardData.getTickets() == null || ((tickets = liveLocalLifeCardData.getTickets()) != null && tickets.isEmpty())) {
            List<String> rightList = liveLocalLifeCardData.getRightList();
            Intrinsics.checkNotNull(rightList);
            for (Object obj : rightList) {
                int i2 = i + 1;
                if (i < 2) {
                    jSONObject.put(String.valueOf(i2), obj);
                }
                i = i2;
            }
            return;
        }
        List<TicketInfo> tickets2 = liveLocalLifeCardData.getTickets();
        Intrinsics.checkNotNull(tickets2);
        if (tickets2.size() < 2) {
            StringBuilder sb = StringBuilderCache.get();
            List<TicketInfo> tickets3 = liveLocalLifeCardData.getTickets();
            Intrinsics.checkNotNull(tickets3);
            sb.append(tickets3.get(0).getCouponType());
            List<TicketInfo> tickets4 = liveLocalLifeCardData.getTickets();
            Intrinsics.checkNotNull(tickets4);
            sb.append(tickets4.get(0).getCouponRule());
            jSONObject.put(ProfileManager.VERSION, StringBuilderCache.release(sb));
            List<String> rightList2 = liveLocalLifeCardData.getRightList();
            if (rightList2 != null && (str = rightList2.get(0)) != null) {
                str2 = str;
            }
            jSONObject.put("2", str2);
            return;
        }
        List<TicketInfo> tickets5 = liveLocalLifeCardData.getTickets();
        Intrinsics.checkNotNull(tickets5);
        if (tickets5.size() < 2) {
            return;
        }
        List<TicketInfo> tickets6 = liveLocalLifeCardData.getTickets();
        Intrinsics.checkNotNull(tickets6);
        for (TicketInfo ticketInfo : tickets6) {
            int i3 = i + 1;
            if (i < 2) {
                String strValueOf = String.valueOf(i3);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(ticketInfo.getCouponType());
                sb2.append(ticketInfo.getCouponRule());
                jSONObject.put(strValueOf, StringBuilderCache.release(sb2));
            }
            i = i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void addFlashSaleStatusInfo(android.content.Context r6, com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard r7, java.util.Map r8) {
        /*
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            if (r6 != 0) goto L8
            return
        L8:
            r1 = 1
            if (r7 == 0) goto L2f
            com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
            if (r0 == 0) goto L2f
            com.bytedance.locallife.live.model.GroupPurchaseFlashSale r0 = r0.getFlashSale()
            if (r0 == 0) goto L2f
            boolean r0 = r0.getNeedWarmUp()
            if (r0 != r1) goto L2f
            com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
            boolean r0 = X.C2343111Gh0.LJIJ(r0)
            if (r0 != 0) goto L2f
            java.lang.String r1 = "preheat"
        L29:
            java.lang.String r0 = "seckill_status"
            r8.put(r0, r1)
        L2e:
            return
        L2f:
            r6 = 0
            if (r7 == 0) goto La7
            com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
        L36:
            boolean r0 = X.C2343111Gh0.LJIJ(r0)
            r5 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            if (r0 == 0) goto L6c
            if (r7 == 0) goto L72
            com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
            if (r0 == 0) goto L6e
            com.bytedance.locallife.live.model.GroupPurchaseFlashSale r0 = r0.getFlashSale()
            if (r0 == 0) goto L6e
            long r1 = r0.getLeftQuantity()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L6c
            if (r7 == 0) goto La9
            com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
            if (r0 == 0) goto La9
            com.bytedance.locallife.live.model.GroupPurchaseFlashSale r0 = r0.getFlashSale()
            if (r0 == 0) goto La9
            float r0 = r0.getQuantityPercentage()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto La9
        L6c:
            if (r7 == 0) goto L72
        L6e:
            com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData r6 = r7.getCard_data()
        L72:
            boolean r0 = X.C2343111Gh0.LJIJ(r6)
            if (r0 == 0) goto L2e
            if (r7 == 0) goto La4
            com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
            if (r0 == 0) goto La4
            com.bytedance.locallife.live.model.GroupPurchaseFlashSale r0 = r0.getFlashSale()
            if (r0 == 0) goto La4
            long r1 = r0.getLeftQuantity()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto La4
            if (r7 == 0) goto L2e
            com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
            if (r0 == 0) goto L2e
            com.bytedance.locallife.live.model.GroupPurchaseFlashSale r0 = r0.getFlashSale()
            if (r0 == 0) goto L2e
            float r0 = r0.getQuantityPercentage()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L2e
        La4:
            java.lang.String r1 = "seckill_time_not_over"
            goto L29
        La7:
            r0 = r6
            goto L36
        La9:
            java.lang.String r1 = "seckill"
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt.addFlashSaleStatusInfo(android.content.Context, com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard, java.util.Map):void");
    }

    public static final void addXInfo(Context context, LiveGoodsShelvesCard liveGoodsShelvesCard, Map map) throws JSONException {
        LiveLocalLifeCardData card_data;
        String distanceInfoType;
        String deliveryTime;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        MutableLiveData<LiveGoodsShelvesResponse> mutableLiveData;
        LiveGoodsShelvesResponse value;
        int live_room_type;
        String distanceInfoType2;
        Intrinsics.checkNotNullParameter(map, "map");
        if (context != null && liveGoodsShelvesCard != null && (card_data = liveGoodsShelvesCard.getCard_data()) != null) {
            PoiInfo poi = card_data.getPoi();
            String deliveryTime2 = null;
            if (poi != null) {
                distanceInfoType = poi.getDistanceInfoType();
            } else {
                distanceInfoType = null;
            }
            if (C2340471Gck.LIZJ(distanceInfoType)) {
                PoiInfo poi2 = card_data.getPoi();
                if (poi2 != null) {
                    distanceInfoType2 = poi2.getDistanceInfoType();
                } else {
                    distanceInfoType2 = null;
                }
                map.put("distance_info_type", distanceInfoType2);
            }
            PoiInfo poi3 = card_data.getPoi();
            if (poi3 != null) {
                deliveryTime = poi3.getDeliveryTime();
            } else {
                deliveryTime = null;
            }
            if (C2340471Gck.LIZJ(deliveryTime)) {
                PoiInfo poi4 = card_data.getPoi();
                if (poi4 != null) {
                    deliveryTime2 = poi4.getDeliveryTime();
                }
                map.put("delivery_time", deliveryTime2);
            }
            if (card_data.getRightList() != null) {
                List<String> rightList = card_data.getRightList();
                if (rightList != null && rightList.isEmpty()) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                String uniqueKey = LiveLocalLifeViewModel.f8018O;
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
                if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.b) != null && (value = mutableLiveData.getValue()) != null && (((live_room_type = value.getLive_room_type()) == 2 || live_room_type == 1) && !C2343111Gh0.LJIJJ(card_data))) {
                    addXInfo$lambda$6$setServiceTag(card_data, jSONObject);
                }
                if (jSONObject.length() <= 0) {
                    return;
                }
                map.put("service_tag_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        }
    }

    public static final void sendFlashSaleShowLog(Context context, LiveGoodsShelvesCard liveGoodsShelvesCard, String isPoiShow) {
        LiveLocalLifeCardData card_data;
        String grouponId;
        String string;
        String string2;
        Map<String, String> extraMap;
        PoiInfo poi;
        LiveLocalLifeCardData card_data2;
        String string3;
        LiveLocalLifeCardData card_data3;
        Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
        String poiId = null;
        if (liveGoodsShelvesCard != null) {
            card_data = liveGoodsShelvesCard.getCard_data();
        } else {
            card_data = null;
        }
        Pair[] pairArr = new Pair[5];
        if (card_data != null) {
            grouponId = card_data.getGrouponId();
        } else {
            grouponId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", grouponId);
        String str = "";
        if (liveGoodsShelvesCard == null || (card_data3 = liveGoodsShelvesCard.getCard_data()) == null || (string = Integer.valueOf(card_data3.getProductType()).toString()) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("product_type", string);
        if (liveGoodsShelvesCard != null && (card_data2 = liveGoodsShelvesCard.getCard_data()) != null && (string3 = Integer.valueOf(card_data2.getProductBizline()).toString()) != null) {
            str = string3;
        }
        pairArr[2] = TuplesKt.to("product_bizline", str);
        if (liveGoodsShelvesCard != null) {
            string2 = Integer.valueOf(liveGoodsShelvesCard.getLocalOrder()).toString();
        } else {
            string2 = null;
        }
        pairArr[3] = TuplesKt.to("order", string2);
        pairArr[4] = TuplesKt.to("is_poi_show", isPoiShow);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
            if (card_data != null && (poi = card_data.getPoi()) != null) {
                poiId = poi.getPoiId();
            }
            mapMutableMapOf.put("poi_id", poiId);
        }
        addFlashSaleStatusInfo(context, liveGoodsShelvesCard, mapMutableMapOf);
        addCouponId(mapMutableMapOf, liveGoodsShelvesCard);
        addXInfo(context, liveGoodsShelvesCard, mapMutableMapOf);
        if (liveGoodsShelvesCard != null && (extraMap = liveGoodsShelvesCard.getExtraMap()) != null) {
            mapMutableMapOf.putAll(extraMap);
        }
        C2340411Gce.LIZ("live_life_project_seckill_card_show", mapMutableMapOf, true);
    }

    public static final String isPoiShow(LiveGoodsShelvesCard liveGoodsShelvesCard, int i, C1GSS c1gss, Boolean bool) {
        return getLocalLivePoiShow(liveGoodsShelvesCard, i, c1gss, bool);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0017, code lost:
    
        if (r4 != 2) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0039 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String getLocalLivePoiShow(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard r3, int r4, X.C1GSS r5, java.lang.Boolean r6) {
        /*
            java.lang.String r2 = "0"
            r1 = 1
            if (r4 != r1) goto L16
            if (r5 == 0) goto L3e
            boolean r0 = r5.LIZIZ()
            if (r0 != 0) goto L1b
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L19
            return r2
        L16:
            r0 = 2
            if (r4 == r0) goto L21
        L19:
            if (r5 == 0) goto L3e
        L1b:
            boolean r0 = r5.LIZIZ()
            if (r0 != r1) goto L3e
        L21:
            if (r3 == 0) goto L3c
            com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r3.getCard_data()
            if (r0 == 0) goto L3c
            com.bytedance.locallife.live.goodsshelves.bean.PoiInfo r0 = r0.getPoi()
            if (r0 == 0) goto L3c
            java.lang.String r0 = r0.getPoiName()
        L33:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L3b
            java.lang.String r2 = "1"
        L3b:
            return r2
        L3c:
            r0 = 0
            goto L33
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L21
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt.getLocalLivePoiShow(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard, int, X.1GSS, java.lang.Boolean):java.lang.String");
    }

    public static final void addCouponInfo(Map<String, String> map, LiveGoodsShelvesCard liveGoodsShelvesCard, Boolean bool, String str) {
        Integer numIsCouponProduct;
        int iIntValue;
        String ticketMerchantId;
        String couponType;
        String launchId;
        List<TicketInfo> tickets;
        TicketInfo ticketInfo;
        List<TicketInfo> tickets2;
        TicketInfo ticketInfo2;
        List<TicketInfo> tickets3;
        TicketInfo ticketInfo3;
        List<TicketInfo> tickets4;
        TicketInfo ticketInfo4;
        List<TicketInfo> tickets5;
        TicketInfo ticketInfo5;
        Integer couponStatus;
        DisplayControl displayControl;
        Intrinsics.checkNotNullParameter(map, "map");
        if (liveGoodsShelvesCard != null) {
            LiveLocalLifeCardData card_data = liveGoodsShelvesCard.getCard_data();
            String assignRecordId = null;
            if (card_data != null && (displayControl = card_data.getDisplayControl()) != null) {
                numIsCouponProduct = displayControl.isCouponProduct();
            } else {
                numIsCouponProduct = null;
            }
            map.put("is_coupon_product", String.valueOf(numIsCouponProduct));
            LiveLocalLifeCardData card_data2 = liveGoodsShelvesCard.getCard_data();
            if (card_data2 != null && (tickets5 = card_data2.getTickets()) != null && (ticketInfo5 = tickets5.get(0)) != null && (couponStatus = ticketInfo5.getCouponStatus()) != null) {
                iIntValue = couponStatus.intValue();
            } else {
                iIntValue = 3;
            }
            map.put("coupon_status", mapCouponStatusToStr(iIntValue));
            LiveLocalLifeCardData card_data3 = liveGoodsShelvesCard.getCard_data();
            if (card_data3 != null && (tickets4 = card_data3.getTickets()) != null && (ticketInfo4 = tickets4.get(0)) != null) {
                ticketMerchantId = ticketInfo4.getTicketMerchantId();
            } else {
                ticketMerchantId = null;
            }
            map.put("coupon_id", ticketMerchantId);
            LiveLocalLifeCardData card_data4 = liveGoodsShelvesCard.getCard_data();
            if (card_data4 != null && (tickets3 = card_data4.getTickets()) != null && (ticketInfo3 = tickets3.get(0)) != null) {
                couponType = ticketInfo3.getCouponType();
            } else {
                couponType = null;
            }
            map.put("coupon_type", couponType);
            LiveLocalLifeCardData card_data5 = liveGoodsShelvesCard.getCard_data();
            if (card_data5 != null && (tickets2 = card_data5.getTickets()) != null && (ticketInfo2 = tickets2.get(0)) != null) {
                launchId = ticketInfo2.getLaunchId();
            } else {
                launchId = null;
            }
            map.put("launch_id", launchId);
            LiveLocalLifeCardData card_data6 = liveGoodsShelvesCard.getCard_data();
            if (card_data6 != null && (tickets = card_data6.getTickets()) != null && (ticketInfo = tickets.get(0)) != null) {
                assignRecordId = ticketInfo.getAssignRecordId();
            }
            map.put("assign_record_id", assignRecordId);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                map.put("from_position", "life_icon_click");
            }
            if (Intrinsics.areEqual(str, "icon")) {
                map.put("coupon_position", "life_shelf");
            } else {
                if (!Intrinsics.areEqual(str, "coupon")) {
                    return;
                }
                map.put("coupon_position", "entry_coupon");
            }
        }
    }

    public static final void sendMemberExclusiveShow(Context context, LiveGoodsShelvesCard liveGoodsShelvesCard, String isPoiShow, String str) {
        LiveLocalLifeCardData card_data;
        String grouponId;
        String string;
        String string2;
        String string3;
        Map<String, String> extraMap;
        PoiInfo poi;
        LiveLocalLifeCardData card_data2;
        Long merchantAccountId;
        String string4;
        LiveLocalLifeCardData card_data3;
        LiveLocalLifeCardData card_data4;
        Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
        String poiId = null;
        if (liveGoodsShelvesCard != null) {
            card_data = liveGoodsShelvesCard.getCard_data();
        } else {
            card_data = null;
        }
        Pair[] pairArr = new Pair[8];
        if (card_data != null) {
            grouponId = card_data.getGrouponId();
        } else {
            grouponId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", grouponId);
        String str2 = "";
        if (liveGoodsShelvesCard == null || (card_data4 = liveGoodsShelvesCard.getCard_data()) == null || (string = Integer.valueOf(card_data4.getProductType()).toString()) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("product_type", string);
        if (liveGoodsShelvesCard == null || (card_data3 = liveGoodsShelvesCard.getCard_data()) == null || (string2 = Integer.valueOf(card_data3.getProductBizline()).toString()) == null) {
            string2 = "";
        }
        pairArr[2] = TuplesKt.to("product_bizline", string2);
        if (liveGoodsShelvesCard != null) {
            string3 = Integer.valueOf(liveGoodsShelvesCard.getLocalOrder()).toString();
        } else {
            string3 = null;
        }
        pairArr[3] = TuplesKt.to("order", string3);
        pairArr[4] = TuplesKt.to("is_poi_show", isPoiShow);
        pairArr[5] = TuplesKt.to("shelf_from_position", str);
        pairArr[6] = TuplesKt.to("entrance_type", "button");
        if (liveGoodsShelvesCard != null && (card_data2 = liveGoodsShelvesCard.getCard_data()) != null && (merchantAccountId = card_data2.getMerchantAccountId()) != null && (string4 = merchantAccountId.toString()) != null) {
            str2 = string4;
        }
        pairArr[7] = TuplesKt.to("life_account_id", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
            if (card_data != null && (poi = card_data.getPoi()) != null) {
                poiId = poi.getPoiId();
            }
            mapMutableMapOf.put("poi_id", poiId);
        }
        if (liveGoodsShelvesCard != null && (extraMap = liveGoodsShelvesCard.getExtraMap()) != null) {
            mapMutableMapOf.putAll(extraMap);
        }
        C2340411Gce.LIZ("life_member_entrance_show", mapMutableMapOf, true);
    }

    public static final void sendMinusSaleShow(Context context, LiveGoodsShelvesCard liveGoodsShelvesCard, String isPoiShow, String str) {
        LiveLocalLifeCardData card_data;
        String grouponId;
        String string;
        String string2;
        Map<String, String> extraMap;
        PoiInfo poi;
        LiveLocalLifeCardData card_data2;
        String string3;
        LiveLocalLifeCardData card_data3;
        Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
        String poiId = null;
        if (liveGoodsShelvesCard != null) {
            card_data = liveGoodsShelvesCard.getCard_data();
        } else {
            card_data = null;
        }
        Pair[] pairArr = new Pair[6];
        if (card_data != null) {
            grouponId = card_data.getGrouponId();
        } else {
            grouponId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", grouponId);
        String str2 = "";
        if (liveGoodsShelvesCard == null || (card_data3 = liveGoodsShelvesCard.getCard_data()) == null || (string = Integer.valueOf(card_data3.getProductType()).toString()) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("product_type", string);
        if (liveGoodsShelvesCard != null && (card_data2 = liveGoodsShelvesCard.getCard_data()) != null && (string3 = Integer.valueOf(card_data2.getProductBizline()).toString()) != null) {
            str2 = string3;
        }
        pairArr[2] = TuplesKt.to("product_bizline", str2);
        if (liveGoodsShelvesCard != null) {
            string2 = Integer.valueOf(liveGoodsShelvesCard.getLocalOrder()).toString();
        } else {
            string2 = null;
        }
        pairArr[3] = TuplesKt.to("order", string2);
        pairArr[4] = TuplesKt.to("is_poi_show", isPoiShow);
        pairArr[5] = TuplesKt.to("shelf_from_position", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
            if (card_data != null && (poi = card_data.getPoi()) != null) {
                poiId = poi.getPoiId();
            }
            mapMutableMapOf.put("poi_id", poiId);
        }
        addMinusSaleInfo(mapMutableMapOf, liveGoodsShelvesCard);
        addXInfo(context, liveGoodsShelvesCard, mapMutableMapOf);
        if (liveGoodsShelvesCard != null && (extraMap = liveGoodsShelvesCard.getExtraMap()) != null) {
            mapMutableMapOf.putAll(extraMap);
        }
        C2340411Gce.LIZ("live_life_project_card_exclusive_show", mapMutableMapOf, true);
    }

    public static final void addNearbyInfo(Map<String, String> map, LiveGoodsShelvesCard liveGoodsShelvesCard, Boolean bool, Integer num, String isPoiShow, boolean z) {
        String str;
        String str2;
        LiveLocalLifeCardData card_data;
        PoiInfo poi;
        String userDistance;
        PoiInfo poi2;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str = "nearby_switch_tab";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("shelf_show_type", str);
        if (num != null && num.intValue() == 2) {
            str2 = "nearby";
        } else {
            str2 = "all";
        }
        map.put("tab_name", str2);
        if (z && liveGoodsShelvesCard != null && (card_data = liveGoodsShelvesCard.getCard_data()) != null && (poi = card_data.getPoi()) != null && poi.getUserLocateScene() == 1 && Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
            LiveLocalLifeCardData card_data2 = liveGoodsShelvesCard.getCard_data();
            if (card_data2 == null || (poi2 = card_data2.getPoi()) == null || (userDistance = poi2.getUserDistance()) == null) {
                userDistance = "";
            }
            map.put("poi_distance", userDistance);
        }
    }

    public static final void sendExplainShow(Context context, LiveGoodsShelvesCard liveGoodsShelvesCard, String isPoiShow, String str, Boolean bool, Integer num, String str2, String str3) {
        LiveLocalLifeCardData card_data;
        String grouponId;
        String string;
        String grouponId2;
        String string2;
        Map<String, String> extraMap;
        PoiInfo poi;
        LiveLocalLifeCardData card_data2;
        String string3;
        LiveLocalLifeCardData card_data3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
        String poiId = null;
        if (liveGoodsShelvesCard != null) {
            card_data = liveGoodsShelvesCard.getCard_data();
        } else {
            card_data = null;
        }
        Pair[] pairArr = new Pair[9];
        if (card_data != null) {
            grouponId = card_data.getGrouponId();
        } else {
            grouponId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", grouponId);
        String str4 = "";
        if (liveGoodsShelvesCard == null || (card_data3 = liveGoodsShelvesCard.getCard_data()) == null || (string = Integer.valueOf(card_data3.getProductType()).toString()) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("product_type", string);
        if (liveGoodsShelvesCard != null && (card_data2 = liveGoodsShelvesCard.getCard_data()) != null && (string3 = Integer.valueOf(card_data2.getProductBizline()).toString()) != null) {
            str4 = string3;
        }
        pairArr[2] = TuplesKt.to("product_bizline", str4);
        if (card_data != null) {
            grouponId2 = card_data.getGrouponId();
        } else {
            grouponId2 = null;
        }
        pairArr[3] = TuplesKt.to("spu_id", grouponId2);
        if (liveGoodsShelvesCard != null) {
            string2 = Integer.valueOf(liveGoodsShelvesCard.getLocalOrder()).toString();
        } else {
            string2 = null;
        }
        pairArr[4] = TuplesKt.to("order", string2);
        pairArr[5] = TuplesKt.to("is_poi_show", isPoiShow);
        pairArr[6] = TuplesKt.to("explain_show_type", str);
        pairArr[7] = TuplesKt.to("page_source", str2);
        pairArr[8] = TuplesKt.to("shelf_from_position", str3);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
            if (card_data != null && (poi = card_data.getPoi()) != null) {
                poiId = poi.getPoiId();
            }
            mapMutableMapOf.put("poi_id", poiId);
        }
        addMpInfo(mapMutableMapOf, liveGoodsShelvesCard);
        addNearbyInfo(mapMutableMapOf, liveGoodsShelvesCard, bool, num, isPoiShow, false);
        addCouponInfo(mapMutableMapOf, liveGoodsShelvesCard, Boolean.TRUE, "icon");
        addXInfo(context, liveGoodsShelvesCard, mapMutableMapOf);
        if (liveGoodsShelvesCard != null && (extraMap = liveGoodsShelvesCard.getExtraMap()) != null) {
            mapMutableMapOf.putAll(extraMap);
        }
        C2340411Gce.LIZ("live_life_project_card_explain_show", mapMutableMapOf, true);
    }

    public static final void sendCardShowLog(String uniqueKey, Context context, LiveGoodsShelvesCard liveGoodsShelvesCard, String isPoiShow, String projectCardLocation, Boolean bool, Integer num, String str, String str2) {
        LiveLocalLifeCardData card_data;
        String grouponId;
        String grouponId2;
        String string;
        String string2;
        Map<String, String> extraMap;
        String str3;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        String poiId;
        PoiInfo poi;
        LiveLocalLifeCardData card_data2;
        String string3;
        LiveLocalLifeCardData card_data3;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
        Intrinsics.checkNotNullParameter(projectCardLocation, "projectCardLocation");
        if (liveGoodsShelvesCard != null) {
            card_data = liveGoodsShelvesCard.getCard_data();
        } else {
            card_data = null;
        }
        Pair[] pairArr = new Pair[9];
        if (card_data != null) {
            grouponId = card_data.getGrouponId();
        } else {
            grouponId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", grouponId);
        if (card_data != null) {
            grouponId2 = card_data.getGrouponId();
        } else {
            grouponId2 = null;
        }
        pairArr[1] = TuplesKt.to("spu_id", grouponId2);
        if (liveGoodsShelvesCard != null) {
            string = Integer.valueOf(liveGoodsShelvesCard.getLocalOrder()).toString();
        } else {
            string = null;
        }
        pairArr[2] = TuplesKt.to("order", string);
        pairArr[3] = TuplesKt.to("is_poi_show", isPoiShow);
        pairArr[4] = TuplesKt.to("project_card_location", projectCardLocation);
        String str4 = "";
        if (liveGoodsShelvesCard == null || (card_data3 = liveGoodsShelvesCard.getCard_data()) == null || (string2 = Integer.valueOf(card_data3.getProductType()).toString()) == null) {
            string2 = "";
        }
        pairArr[5] = TuplesKt.to("product_type", string2);
        if (liveGoodsShelvesCard != null && (card_data2 = liveGoodsShelvesCard.getCard_data()) != null && (string3 = Integer.valueOf(card_data2.getProductBizline()).toString()) != null) {
            str4 = string3;
        }
        pairArr[6] = TuplesKt.to("product_bizline", str4);
        pairArr[7] = TuplesKt.to("page_source", str);
        pairArr[8] = TuplesKt.to("shelf_from_position", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        addExtraLogInfo(mapMutableMapOf, liveGoodsShelvesCard);
        addImParam(uniqueKey, mapMutableMapOf);
        addMpInfo(mapMutableMapOf, liveGoodsShelvesCard);
        addRecommendInfo(mapMutableMapOf, liveGoodsShelvesCard);
        addNearbyInfo(mapMutableMapOf, liveGoodsShelvesCard, bool, num, isPoiShow, true);
        addXInfo(context, liveGoodsShelvesCard, mapMutableMapOf);
        addSalePointInfo(mapMutableMapOf, liveGoodsShelvesCard);
        if (Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
            if (card_data != null && (poi = card_data.getPoi()) != null) {
                poiId = poi.getPoiId();
            } else {
                poiId = null;
            }
            mapMutableMapOf.put("poi_id", poiId);
        }
        if (!C2342301Gfh.LJ()) {
            C1015800cQp c1015800cQp = new C1015800cQp("c7378.d0", null);
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
            if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) != null) {
                str3 = liveGoodsShelvesViewModelDl1.z;
            } else {
                str3 = null;
            }
            c1015800cQp.LIZIZ = str3;
            c1015800cQp.LIZJ.setAddBtmChain(true);
            C1015820cQr.LIZ(mapMutableMapOf, c1015800cQp);
        }
        addCouponInfo(mapMutableMapOf, liveGoodsShelvesCard, Boolean.TRUE, "icon");
        if (liveGoodsShelvesCard != null && (extraMap = liveGoodsShelvesCard.getExtraMap()) != null) {
            mapMutableMapOf.putAll(extraMap);
        }
        C2343161Gh5.LIZJ(uniqueKey, "mp_show", liveGoodsShelvesCard, isPoiShow, null);
        C2343111Gh0.LJ(uniqueKey, mapMutableMapOf);
        C2340411Gce.LIZ("live_life_project_card_show", mapMutableMapOf, true);
    }

    public static final void sendCardClickLog(String uniqueKey, Context context, LiveGoodsShelvesCard liveGoodsShelvesCard, String isPoiShow, String fromPosition, boolean z, String projectCardLocation, Boolean bool, Integer num, String str, String str2, String isExplainStatus) {
        String grouponId;
        String grouponId2;
        String string;
        String str3;
        String string2;
        Map<String, String> extraMap;
        String str4;
        String str5;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        String poiId;
        LiveLocalLifeCardData card_data;
        PoiInfo poi;
        LiveLocalLifeCardData card_data2;
        String string3;
        LiveLocalLifeCardData card_data3;
        LiveLocalLifeCardData card_data4;
        LiveLocalLifeCardData card_data5;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
        Intrinsics.checkNotNullParameter(fromPosition, "fromPosition");
        Intrinsics.checkNotNullParameter(projectCardLocation, "projectCardLocation");
        Intrinsics.checkNotNullParameter(isExplainStatus, "isExplainStatus");
        Pair[] pairArr = new Pair[12];
        if (liveGoodsShelvesCard != null && (card_data5 = liveGoodsShelvesCard.getCard_data()) != null) {
            grouponId = card_data5.getGrouponId();
        } else {
            grouponId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", grouponId);
        if (liveGoodsShelvesCard != null && (card_data4 = liveGoodsShelvesCard.getCard_data()) != null) {
            grouponId2 = card_data4.getGrouponId();
        } else {
            grouponId2 = null;
        }
        pairArr[1] = TuplesKt.to("spu_id", grouponId2);
        if (liveGoodsShelvesCard != null) {
            string = Integer.valueOf(liveGoodsShelvesCard.getLocalOrder()).toString();
        } else {
            string = null;
        }
        pairArr[2] = TuplesKt.to("order", string);
        pairArr[3] = TuplesKt.to("from_position", fromPosition);
        pairArr[4] = TuplesKt.to("is_poi_show", isPoiShow);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[5] = TuplesKt.to("is_seckill_status", str3);
        pairArr[6] = TuplesKt.to("project_card_location", projectCardLocation);
        String str6 = "";
        if (liveGoodsShelvesCard == null || (card_data3 = liveGoodsShelvesCard.getCard_data()) == null || (string2 = Integer.valueOf(card_data3.getProductType()).toString()) == null) {
            string2 = "";
        }
        pairArr[7] = TuplesKt.to("product_type", string2);
        if (liveGoodsShelvesCard != null && (card_data2 = liveGoodsShelvesCard.getCard_data()) != null && (string3 = Integer.valueOf(card_data2.getProductBizline()).toString()) != null) {
            str6 = string3;
        }
        pairArr[8] = TuplesKt.to("product_bizline", str6);
        pairArr[9] = TuplesKt.to("page_source", str);
        pairArr[10] = TuplesKt.to("shelf_from_position", str2);
        pairArr[11] = TuplesKt.to("is_explain_status", isExplainStatus);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
            if (liveGoodsShelvesCard != null && (card_data = liveGoodsShelvesCard.getCard_data()) != null && (poi = card_data.getPoi()) != null) {
                poiId = poi.getPoiId();
            } else {
                poiId = null;
            }
            mapMutableMapOf.put("poi_id", poiId);
        }
        addExtraLogInfo(mapMutableMapOf, liveGoodsShelvesCard);
        addImParam(uniqueKey, mapMutableMapOf);
        addMpInfo(mapMutableMapOf, liveGoodsShelvesCard);
        addFlashSaleStatusInfo(context, liveGoodsShelvesCard, mapMutableMapOf);
        addCouponId(mapMutableMapOf, liveGoodsShelvesCard);
        addRecommendInfo(mapMutableMapOf, liveGoodsShelvesCard);
        addNearbyInfo(mapMutableMapOf, liveGoodsShelvesCard, bool, num, isPoiShow, true);
        addXInfo(context, liveGoodsShelvesCard, mapMutableMapOf);
        addCouponInfo(mapMutableMapOf, liveGoodsShelvesCard, Boolean.FALSE, str);
        addSalePointInfo(mapMutableMapOf, liveGoodsShelvesCard);
        addMinusSaleInfo(mapMutableMapOf, liveGoodsShelvesCard);
        C2343111Gh0.LJ(uniqueKey, mapMutableMapOf);
        if (!C2342301Gfh.LJ()) {
            if (Intrinsics.areEqual(fromPosition, "button")) {
                str4 = "c7378.d2786";
            } else {
                str4 = "c7378.d1113";
            }
            C1015800cQp c1015800cQp = new C1015800cQp(str4, Boolean.TRUE);
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
            if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) != null) {
                str5 = liveGoodsShelvesViewModelDl1.z;
            } else {
                str5 = null;
            }
            c1015800cQp.LIZIZ = str5;
            c1015800cQp.LIZJ.setAddBtmChain(true);
            C1015820cQr.LIZ(mapMutableMapOf, c1015800cQp);
        }
        if (liveGoodsShelvesCard != null && (extraMap = liveGoodsShelvesCard.getExtraMap()) != null) {
            mapMutableMapOf.putAll(extraMap);
        }
        C2343161Gh5.LIZJ(uniqueKey, "mp_click", liveGoodsShelvesCard, isPoiShow, fromPosition);
        C2340411Gce.LIZ("live_life_project_click_card", mapMutableMapOf, true);
        if (Intrinsics.areEqual(fromPosition, "button")) {
            LiveLifeSaaSUtil.LJI().LIZJ("live_life_project_click_card", "landing_page", null);
        }
    }
}
