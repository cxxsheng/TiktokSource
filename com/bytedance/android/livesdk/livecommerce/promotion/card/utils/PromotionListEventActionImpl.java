package com.bytedance.android.livesdk.livecommerce.promotion.card.utils;

import X.C0ON2;
import X.C0OP1;
import X.C0OP6;
import X.C341870DLq;
import X.C622230OLy;
import X.C624970OWm;
import X.InterfaceC2351731Guu;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.ec.model.promotion.ECUILotteryInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPromotionBottomBanner;
import com.bytedance.android.ec.model.response.ECPromotionCartStepperInfo;
import com.bytedance.android.ec.model.response.action.ECShowPromotionCardGuide;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IReportEventIntercept;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImpl;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class PromotionListEventActionImpl implements C0ON2 {
    public final IReportEventIntercept LIZ;
    public final ECEventHistoryMap LIZIZ;

    public final void LJII(PromotionParams promotionParams) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        C0OP6 c0op6 = promotionParams.a;
        this.LIZIZ.doActionIfNotContains("livesdk_show_invalid_product", c0op6.getPromotionId(), new ALambdaS288S0300000_14(this, promotionParams, c0op6, 11));
    }

    public PromotionListEventActionImpl(IReportEventIntercept iReportEventIntercept, ECEventHistoryMap eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        this.LIZ = iReportEventIntercept;
        this.LIZIZ = eventMap;
    }

    @Override // X.C0ON2
    public final void LIZ(final PromotionParams promotionParams, final String str) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        AsyncTaskKt.asyncEventWithoutLibra("ECExplainReplayEntranceEvent", new Runnable() { // from class: X.0OJf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String authorId;
                LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
                C0OP6 c0op6 = promotionParams.a;
                Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
                ECUIPromotion eCUIPromotion = (ECUIPromotion) c0op6;
                PromotionListEventActionImpl promotionListEventActionImpl = this;
                C622230OLy c622230OLy = new C622230OLy("livesdk_explain_replay_entrance_show", promotionParams);
                if (liveRoomParams != null) {
                    authorId = liveRoomParams.getAuthorId();
                } else {
                    authorId = null;
                }
                String str2 = "";
                if (authorId == null) {
                    authorId = "";
                }
                c622230OLy.LIZJ("author_id", authorId);
                c622230OLy.LIZJ("commodity_id", eCUIPromotion.getPromotionId());
                c622230OLy.LIZJ("commodity_type", eCUIPromotion.getEventItemType());
                c622230OLy.LIZJ("product_id", eCUIPromotion.getProductId());
                c622230OLy.LIZ(!eCUIPromotion.getSingleSku() ? 1 : 0, "with_sku");
                String str3 = eCUIPromotion.fragmentId;
                if (str3 != null) {
                    str2 = str3;
                }
                c622230OLy.LIZJ("fragment_id", str2);
                c622230OLy.LIZLLL(eCUIPromotion.getEventParams());
                promotionListEventActionImpl.LJIIJ(c622230OLy, str);
            }
        });
    }

    @Override // X.C0ON2
    public final void LIZIZ(final PromotionParams promotionParams, final String str) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        AsyncTaskKt.asyncEventWithoutLibra("ECExplainReplayEntranceEvent", new Runnable() { // from class: X.0OJe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String authorId;
                LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
                C0OP6 c0op6 = promotionParams.a;
                Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
                ECUIPromotion eCUIPromotion = (ECUIPromotion) c0op6;
                PromotionListEventActionImpl promotionListEventActionImpl = this;
                C622230OLy c622230OLy = new C622230OLy("livesdk_explain_replay_entrance_click", promotionParams);
                if (liveRoomParams != null) {
                    authorId = liveRoomParams.getAuthorId();
                } else {
                    authorId = null;
                }
                String str2 = "";
                if (authorId == null) {
                    authorId = "";
                }
                c622230OLy.LIZJ("author_id", authorId);
                c622230OLy.LIZJ("commodity_id", eCUIPromotion.getPromotionId());
                c622230OLy.LIZJ("commodity_type", eCUIPromotion.getEventItemType());
                c622230OLy.LIZJ("product_id", eCUIPromotion.getProductId());
                c622230OLy.LIZ(!eCUIPromotion.getSingleSku() ? 1 : 0, "with_sku");
                String str3 = eCUIPromotion.fragmentId;
                if (str3 != null) {
                    str2 = str3;
                }
                c622230OLy.LIZJ("fragment_id", str2);
                c622230OLy.LIZLLL(eCUIPromotion.getEventParams());
                promotionListEventActionImpl.LJIIJ(c622230OLy, str);
            }
        });
    }

    @Override // X.C0ON2
    public final void LIZJ(final PromotionParams promotionParams, final String str) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        C0OP6 c0op6 = promotionParams.a;
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
        final ECUIPromotion eCUIPromotion = (ECUIPromotion) c0op6;
        AsyncTaskKt.asyncEventWithoutLibra("ExplainStatusClickEvent", new Runnable() { // from class: X.0OJc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String trackName;
                PromotionListEventActionImpl promotionListEventActionImpl = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livesdk_");
                ECPromotionBottomBanner eCPromotionBottomBanner = eCUIPromotion.bottomBanner;
                Map<String, String> trackParam = null;
                if (eCPromotionBottomBanner == null || (trackName = eCPromotionBottomBanner.getTrackName()) == null) {
                    trackName = "";
                }
                sb.append(trackName);
                sb.append("_click");
                C622230OLy c622230OLy = new C622230OLy(StringBuilderCache.release(sb), promotionParams);
                c622230OLy.LIZJ("product_id", eCUIPromotion.getProductId());
                ECPromotionBottomBanner eCPromotionBottomBanner2 = eCUIPromotion.bottomBanner;
                if (eCPromotionBottomBanner2 != null) {
                    trackParam = eCPromotionBottomBanner2.getTrackParam();
                }
                c622230OLy.LIZLLL(trackParam);
                promotionListEventActionImpl.LJIIJ(c622230OLy, str);
            }
        });
    }

    @Override // X.C0ON2
    public final void LIZLLL(final PromotionParams promotionParams, final String str) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        C0OP6 c0op6 = promotionParams.a;
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
        final ECUIPromotion eCUIPromotion = (ECUIPromotion) c0op6;
        AsyncTaskKt.asyncEventWithoutLibra("ExplainStatusShowEvent", new Runnable() { // from class: X.0OJd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String trackName;
                PromotionListEventActionImpl promotionListEventActionImpl = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livesdk_");
                ECPromotionBottomBanner eCPromotionBottomBanner = eCUIPromotion.bottomBanner;
                Map<String, String> trackParam = null;
                if (eCPromotionBottomBanner == null || (trackName = eCPromotionBottomBanner.getTrackName()) == null) {
                    trackName = "";
                }
                sb.append(trackName);
                sb.append("_show");
                C622230OLy c622230OLy = new C622230OLy(StringBuilderCache.release(sb), promotionParams);
                c622230OLy.LIZJ("product_id", eCUIPromotion.getProductId());
                ECPromotionBottomBanner eCPromotionBottomBanner2 = eCUIPromotion.bottomBanner;
                if (eCPromotionBottomBanner2 != null) {
                    trackParam = eCPromotionBottomBanner2.getTrackParam();
                }
                c622230OLy.LIZLLL(trackParam);
                promotionListEventActionImpl.LJIIJ(c622230OLy, str);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(X.C622230OLy r10, java.lang.String r11) {
        /*
            r9 = this;
            kotlin.jvm.internal.Ref$BooleanRef r2 = new kotlin.jvm.internal.Ref$BooleanRef
            r2.<init>()
            com.bytedance.android.livesdk.livecommerce.promotion.card.IReportEventIntercept r3 = r9.LIZ
            r6 = r11
            if (r3 == 0) goto L36
            java.lang.String r4 = r10.LIZ
            java.util.Map r5 = r10.LJFF()
            com.bytedance.android.ec.common.api.jump.model.AbsBaseParams r1 = r10.LIZIZ
            java.lang.Class<com.bytedance.android.ec.common.api.jump.model.PromotionParams> r0 = com.bytedance.android.ec.common.api.jump.model.PromotionParams.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            com.bytedance.android.ec.common.api.jump.model.AbsBaseParams r0 = r1.getParamsModel(r0)
            com.bytedance.android.ec.common.api.jump.model.PromotionParams r0 = (com.bytedance.android.ec.common.api.jump.model.PromotionParams) r0
            if (r0 == 0) goto L34
            X.0OP6 r7 = r0.a
        L22:
            kotlin.jvm.internal.ALambdaS634S0200000_14 r8 = new kotlin.jvm.internal.ALambdaS634S0200000_14
            r0 = 0
            r8.<init>(r2, r10, r0)
            boolean r1 = r3.LIZ(r4, r5, r6, r7, r8)
            r0 = 1
            if (r1 != r0) goto L36
        L2f:
            r2.element = r0
            if (r0 == 0) goto L38
            return
        L34:
            r7 = 0
            goto L22
        L36:
            r0 = 0
            goto L2f
        L38:
            r10.LJII(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImpl.LJIIJ(X.0OLy, java.lang.String):void");
    }

    public final void LJIIIZ(PromotionParams promotionParams, String str) throws JSONException {
        String roomId;
        String roomUniqueKey;
        String authorId;
        String actionType;
        String enterFromMerge;
        String roomId2;
        String authorId2;
        LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        C0OP6 c0op6 = promotionParams.a;
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
        ECUIPromotion eCUIPromotion = (ECUIPromotion) c0op6;
        boolean z = EntryController.T1;
        String enterMethod = null;
        if (liveRoomParams != null) {
            roomId = liveRoomParams.getRoomId();
            roomUniqueKey = liveRoomParams.getRoomUniqueKey();
        } else {
            roomId = null;
            roomUniqueKey = null;
        }
        InterfaceC2351731Guu interfaceC2351731GuuLJJLIIIJL = ControllerCenter.LJ(roomId, roomUniqueKey).LJJLIIIJL();
        if (interfaceC2351731GuuLJJLIIIJL != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("shop_id", eCUIPromotion.getShopId());
                jSONObject.put("product_id", eCUIPromotion.getProductId());
                jSONObject.put("promotion_id", eCUIPromotion.getPromotionId());
                if (liveRoomParams != null) {
                    authorId = liveRoomParams.getAuthorId();
                } else {
                    authorId = null;
                }
                String str2 = "";
                if (authorId == null) {
                    authorId = "";
                }
                jSONObject.put("anchor_id", authorId);
                if (C624970OWm.LJ()) {
                    if (liveRoomParams == null || (authorId2 = liveRoomParams.getAuthorId()) == null) {
                        authorId2 = "";
                    }
                    jSONObject.put("anchor_open_id", authorId2);
                }
                if (liveRoomParams != null && (roomId2 = liveRoomParams.getRoomId()) != null) {
                    str2 = roomId2;
                }
                jSONObject.put("room_id", str2);
                jSONObject.put("commodity_id", eCUIPromotion.getPromotionId());
                String eventItemType = eCUIPromotion.getEventItemType();
                if (eventItemType == null) {
                    eventItemType = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                jSONObject.put("commodity_type", eventItemType);
                String price = eCUIPromotion.price;
                Intrinsics.checkNotNullExpressionValue(price, "price");
                jSONObject.put("commodity_price", (int) (Float.parseFloat(price) * 100));
                if (liveRoomParams != null) {
                    actionType = liveRoomParams.getActionType();
                } else {
                    actionType = null;
                }
                jSONObject.put("action_type", actionType);
                if (liveRoomParams != null) {
                    enterFromMerge = liveRoomParams.getEnterFromMerge();
                } else {
                    enterFromMerge = null;
                }
                jSONObject.put("enter_from_merge", enterFromMerge);
                if (liveRoomParams != null) {
                    enterMethod = liveRoomParams.getEnterMethod();
                }
                jSONObject.put("enter_method", enterMethod);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.ut.pro59", "int1doclacar1fodouplu1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            interfaceC2351731GuuLJJLIIIJL.onClickPromotion("live_ad", str, "live", jSONObject);
        }
    }

    public final Map LJFF(PromotionParams promotionParams, String str) {
        C622230OLy c622230OLy;
        String roomId;
        String btmPageId;
        String activityId;
        int userActivityStatus;
        String buttonLabel;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        C0OP6 c0op6 = promotionParams.a;
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
        LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        PageParams pageParams = (PageParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
        String roomUniqueKey = null;
        if (c0op6.isLottery()) {
            c622230OLy = new C622230OLy("livesdk_unrec_show_product", promotionParams);
            ECUILotteryInfo lotteryInfo = c0op6.getLotteryInfo();
            if (lotteryInfo != null) {
                activityId = lotteryInfo.getActivityId();
            } else {
                activityId = null;
            }
            c622230OLy.LIZJ("lottery_activity_id", activityId);
            ECUILotteryInfo lotteryInfo2 = c0op6.getLotteryInfo();
            int lotteryType = 0;
            if (lotteryInfo2 != null) {
                userActivityStatus = lotteryInfo2.getUserActivityStatus();
            } else {
                userActivityStatus = 0;
            }
            c622230OLy.LIZ(userActivityStatus, "lottery_status");
            ECUILotteryInfo lotteryInfo3 = c0op6.getLotteryInfo();
            if (lotteryInfo3 != null) {
                buttonLabel = lotteryInfo3.getButtonLabel();
            } else {
                buttonLabel = null;
            }
            c622230OLy.LIZJ("button_status", buttonLabel);
            ECUILotteryInfo lotteryInfo4 = c0op6.getLotteryInfo();
            if (lotteryInfo4 != null) {
                lotteryType = lotteryInfo4.getLotteryType();
            }
            c622230OLy.LIZ(lotteryType, "lottery_type");
        } else {
            c622230OLy = new C622230OLy("livesdk_show_product", promotionParams);
            if (EComABUtils.isRitTagBuryingOptEnable()) {
                Pair pairLIZ = C0OP1.LIZ(c0op6);
                List list = (List) pairLIZ.getFirst();
                List list2 = (List) pairLIZ.getSecond();
                if (!list.isEmpty()) {
                    c622230OLy.LIZJ("tag_code_list", list.toString());
                }
                if (!list2.isEmpty()) {
                    c622230OLy.LIZJ("live_tag_list", list2.toString());
                }
            }
        }
        c622230OLy.LIZJ("bst_tag", "bst_tag");
        if (liveRoomParams != null) {
            roomId = liveRoomParams.getRoomId();
            roomUniqueKey = liveRoomParams.getRoomUniqueKey();
        } else {
            roomId = null;
        }
        c622230OLy.LIZJ("duration", ControllerCenter.LIZLLL(roomId, roomUniqueKey).LJJIZ());
        c622230OLy.LIZJ("bst_group_type", "live");
        c622230OLy.LIZ(c0op6.getStatus(), "ecom_goods_status");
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
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(c622230OLy.LJFF());
        return linkedHashMap2;
    }

    public final void LJI(boolean z, final PromotionParams promotionParams, final boolean z2, final String str) {
        final String str2;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        if (z) {
            str2 = "livesdk_close_product_long_press_guide";
        } else {
            str2 = "livesdk_show_product_long_press_guide";
        }
        AsyncTaskKt.asyncEventWithoutLibra(str2, new Runnable() { // from class: X.0ON4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, String> eventParams;
                String str3;
                PromotionParams promotionParams2 = promotionParams;
                C0OP6 c0op6 = promotionParams2.a;
                PromotionListEventActionImpl promotionListEventActionImpl = this;
                C622230OLy c622230OLy = new C622230OLy(str2, promotionParams2);
                ECShowPromotionCardGuide eCShowPromotionCardGuide = c0op6.getClientData().LJ;
                if (eCShowPromotionCardGuide != null) {
                    eventParams = eCShowPromotionCardGuide.getEventParams();
                } else {
                    eventParams = null;
                }
                c622230OLy.LIZLLL(eventParams);
                if (z2) {
                    str3 = "user";
                } else {
                    str3 = "auto";
                }
                c622230OLy.LIZJ("close_type", str3);
                promotionListEventActionImpl.LJIIJ(c622230OLy, str);
            }
        });
    }

    public final void LJ(final PromotionParams promotionParams, final boolean z, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        if (z) {
            AsyncTaskKt.asyncEventWithoutLibra("ECAddShopCartEvent", new Runnable() { // from class: X.0OMv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.LJIIIIZZ(promotionParams, z, str, str2);
                }
            });
            AsyncTaskKt.asyncEventWithoutLibra("doClickAddCartForDouPlus", new Runnable() { // from class: X.0OMw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.LJIIIZ(promotionParams, "add_to_cart");
                }
            });
        } else {
            AsyncTaskKt.asyncEventWithoutLibra("ECAddShopCartEvent", new Runnable() { // from class: X.0OMy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.LJIIIIZZ(promotionParams, z, str, str2);
                }
            });
        }
    }

    public final void LJIIIIZZ(PromotionParams promotionParams, boolean z, String str, String str2) {
        String str3;
        String str4;
        String btmPageId;
        ECPromotionCartStepperInfo eCPromotionCartStepperInfo;
        C0OP6 c0op6 = promotionParams.a;
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
        ECUIPromotion eCUIPromotion = (ECUIPromotion) c0op6;
        if (!eCUIPromotion.canShowAddCart()) {
            return;
        }
        int i = 1;
        int cartNum = 0;
        if (!eCUIPromotion.shouldShowStepper() ? !(!eCUIPromotion.getCanAddShopCart() || !eCUIPromotion.isOnSale() || eCUIPromotion.isFlash()) : !((eCPromotionCartStepperInfo = eCUIPromotion.stepperInfo) != null && eCPromotionCartStepperInfo.getDisableStepper())) {
            i = 0;
        }
        PageParams pageParams = (PageParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
        if (z) {
            str3 = "livesdk_click_add_to_cart";
        } else {
            str3 = "livesdk_show_add_to_cart";
        }
        C622230OLy c622230OLy = new C622230OLy(str3, promotionParams);
        c622230OLy.LIZJ("click_area", "live_list_card");
        if (eCUIPromotion.shouldShowStepper()) {
            str4 = "edit";
        } else {
            str4 = LiveAudienceAvatarConfig.DEFAULT;
        }
        c622230OLy.LIZJ("display_type", str4);
        ECPromotionCartStepperInfo eCPromotionCartStepperInfo2 = eCUIPromotion.stepperInfo;
        if (eCPromotionCartStepperInfo2 != null) {
            cartNum = eCPromotionCartStepperInfo2.getCartNum();
        }
        c622230OLy.LIZ(cartNum, "cart_num");
        c622230OLy.LIZ(i, "add_display_status");
        try {
            c622230OLy.LIZJ("cart_track", new JSONObject(eCUIPromotion.getTrackExtra()).optString("cart_track"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.ut.pro59", "int1doacar1eact", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        c622230OLy.LIZJ("ecom_pitaya_json_str", C341870DLq.LIZ(eCUIPromotion));
        c622230OLy.LIZJ("btm_id", str2);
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
        LJIIJ(c622230OLy, str);
    }
}
