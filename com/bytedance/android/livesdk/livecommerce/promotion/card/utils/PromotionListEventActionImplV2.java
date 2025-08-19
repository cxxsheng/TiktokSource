package com.bytedance.android.livesdk.livecommerce.promotion.card.utils;

import X.C0OJZ;
import X.C0ON2;
import X.C0ON6;
import X.C0ONH;
import X.C0ONV;
import X.C0ONX;
import X.C0OOL;
import X.C0OP1;
import X.C0OP6;
import X.C341870DLq;
import X.C622230OLy;
import X.C622520ONb;
import X.C622630ONm;
import X.C624970OWm;
import X.InterfaceC2351731Guu;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.ECPromotionCartStepperInfo;
import com.bytedance.android.ec.model.response.action.ECShowPromotionCardGuide;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IReportEventIntercept;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImplV2;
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
import kotlin.jvm.internal.ALambdaS84S1300000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class PromotionListEventActionImplV2 implements C0ON2 {
    public final IReportEventIntercept LIZ;
    public final ECEventHistoryMap LIZIZ;

    public final void LJII(PromotionParams promotionParams) {
        C0ONH c0onhLIZIZ;
        C0OJZ c0ojzLJ;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        C0OP6 c0op6 = promotionParams.a;
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotionV2");
        ECUIPromotionV2 eCUIPromotionV2 = (ECUIPromotionV2) c0op6;
        C0OOL purchase = eCUIPromotionV2.getPurchase();
        if (purchase != null && (c0onhLIZIZ = purchase.LIZIZ()) != null && (c0ojzLJ = c0onhLIZIZ.LJ()) != null) {
            Map<String, String> mapLIZIZ = c0ojzLJ.LIZIZ();
            String strLIZ = c0ojzLJ.LIZ();
            if (strLIZ != null) {
                this.LIZIZ.doActionIfNotContains(strLIZ, eCUIPromotionV2.getPromotionId(), new ALambdaS84S1300000_14(this, (PromotionListEventActionImplV2) strLIZ, (String) promotionParams, (PromotionParams) mapLIZIZ, (Map<String, String>) 6));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    public final void LJIIIIZZ(final PromotionParams promotionParams) {
        List<C622520ONb> listLJFF;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        C0OP6 c0op6 = promotionParams.a;
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotionV2");
        final ECUIPromotionV2 eCUIPromotionV2 = (ECUIPromotionV2) c0op6;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C0ONV image = eCUIPromotionV2.getImage();
        if (image != null && (listLJFF = image.LJFF()) != null) {
            Iterator<T> it = listLJFF.iterator();
            while (it.hasNext()) {
                ?? LIZJ = ((C622520ONb) it.next()).LIZJ();
                if (LIZJ != 0) {
                    objectRef.element = LIZJ;
                }
            }
        }
        AsyncTaskKt.asyncEventWithoutLibra("doShowHaveSeenLabelEvent", new Runnable() { // from class: X.0OJu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PromotionListEventActionImplV2 promotionListEventActionImplV2 = this.a;
                C622230OLy c622230OLy = new C622230OLy("livesdk_show_have_seen_label", promotionParams);
                c622230OLy.LIZJ("product_id", eCUIPromotionV2.getProductId());
                c622230OLy.LIZJ("tag_name", objectRef.element);
                promotionListEventActionImplV2.LJIIL(c622230OLy, null);
            }
        });
    }

    public final void LJIIIZ(PromotionParams promotionParams) {
        ECUIPromotionV2 eCUIPromotionV2;
        C622630ONm extend;
        String strRelease;
        C0OJZ c0ojzLJIIIZ;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        C0OP6 c0op6 = promotionParams.a;
        String strLIZ = null;
        if ((c0op6 instanceof ECUIPromotionV2) && (eCUIPromotionV2 = (ECUIPromotionV2) c0op6) != null && (extend = eCUIPromotionV2.getExtend()) != null && extend.LIZJ() != null) {
            C622630ONm extend2 = eCUIPromotionV2.getExtend();
            if (extend2 != null && (c0ojzLJIIIZ = extend2.LJIIIZ()) != null) {
                strLIZ = c0ojzLJIIIZ.LIZ();
            }
            if (strLIZ != null && strLIZ.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livesdk_show_");
                sb.append(strLIZ);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            this.LIZIZ.doActionIfNotContains("livesdk_show_list_product_bottom", eCUIPromotionV2.getPromotionId(), new ALambdaS84S1300000_14("livesdk_show_list_product_bottom", this, promotionParams, eCUIPromotionV2, 7));
            if (strRelease.length() > 0) {
                this.LIZIZ.doActionIfNotContains(strRelease, eCUIPromotionV2.getPromotionId(), new ALambdaS84S1300000_14(strRelease, this, promotionParams, eCUIPromotionV2, 8));
            }
        }
    }

    public PromotionListEventActionImplV2(IReportEventIntercept iReportEventIntercept, ECEventHistoryMap eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        this.LIZ = iReportEventIntercept;
        this.LIZIZ = eventMap;
    }

    @Override // X.C0ON2
    public final void LIZ(final PromotionParams promotionParams, final String str) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        AsyncTaskKt.asyncEventWithoutLibra("ECExplainReplayEntranceEvent", new Runnable() { // from class: X.0OJj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZ;
                String authorId;
                C0ONX c0onxLIZJ;
                C0OJZ c0ojzLJI;
                C0ONX c0onxLIZJ2;
                C0OJZ c0ojzLJI2;
                LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
                C0OP6 c0op6 = promotionParams.a;
                Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotionV2");
                ECUIPromotionV2 eCUIPromotionV2 = (ECUIPromotionV2) c0op6;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livesdk_");
                C0ONV image = eCUIPromotionV2.getImage();
                Map<String, String> mapLIZIZ = null;
                if (image != null && (c0onxLIZJ2 = image.LIZJ()) != null && (c0ojzLJI2 = c0onxLIZJ2.LJI()) != null) {
                    strLIZ = c0ojzLJI2.LIZ();
                } else {
                    strLIZ = null;
                }
                String str2 = "";
                if (strLIZ == null) {
                    strLIZ = "";
                }
                sb.append(strLIZ);
                sb.append("_show");
                String strRelease = StringBuilderCache.release(sb);
                C0ONV image2 = eCUIPromotionV2.getImage();
                if (image2 != null && (c0onxLIZJ = image2.LIZJ()) != null && (c0ojzLJI = c0onxLIZJ.LJI()) != null) {
                    mapLIZIZ = c0ojzLJI.LIZIZ();
                }
                PromotionListEventActionImplV2 promotionListEventActionImplV2 = this;
                C622230OLy c622230OLy = new C622230OLy(strRelease, promotionParams);
                if (liveRoomParams != null && (authorId = liveRoomParams.getAuthorId()) != null) {
                    str2 = authorId;
                }
                c622230OLy.LIZJ("author_id", str2);
                c622230OLy.LIZJ("commodity_id", eCUIPromotionV2.getPromotionId());
                c622230OLy.LIZJ("commodity_type", eCUIPromotionV2.getEventItemType());
                c622230OLy.LIZJ("product_id", eCUIPromotionV2.getProductId());
                c622230OLy.LIZ(!eCUIPromotionV2.getSingleSku() ? 1 : 0, "with_sku");
                c622230OLy.LIZLLL(mapLIZIZ);
                c622230OLy.LIZLLL(eCUIPromotionV2.getEventParams());
                promotionListEventActionImplV2.LJIIL(c622230OLy, str);
            }
        });
    }

    @Override // X.C0ON2
    public final void LIZIZ(final PromotionParams promotionParams, final String str) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        AsyncTaskKt.asyncEventWithoutLibra("ECExplainReplayEntranceEvent", new Runnable() { // from class: X.0OJi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZ;
                String authorId;
                C0ONX c0onxLIZJ;
                C0OJZ c0ojzLJI;
                C0ONX c0onxLIZJ2;
                C0OJZ c0ojzLJI2;
                LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
                C0OP6 c0op6 = promotionParams.a;
                Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotionV2");
                ECUIPromotionV2 eCUIPromotionV2 = (ECUIPromotionV2) c0op6;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livesdk_");
                C0ONV image = eCUIPromotionV2.getImage();
                Map<String, String> mapLIZIZ = null;
                if (image != null && (c0onxLIZJ2 = image.LIZJ()) != null && (c0ojzLJI2 = c0onxLIZJ2.LJI()) != null) {
                    strLIZ = c0ojzLJI2.LIZ();
                } else {
                    strLIZ = null;
                }
                String str2 = "";
                if (strLIZ == null) {
                    strLIZ = "";
                }
                sb.append(strLIZ);
                sb.append("_click");
                String strRelease = StringBuilderCache.release(sb);
                C0ONV image2 = eCUIPromotionV2.getImage();
                if (image2 != null && (c0onxLIZJ = image2.LIZJ()) != null && (c0ojzLJI = c0onxLIZJ.LJI()) != null) {
                    mapLIZIZ = c0ojzLJI.LIZIZ();
                }
                PromotionListEventActionImplV2 promotionListEventActionImplV2 = this;
                C622230OLy c622230OLy = new C622230OLy(strRelease, promotionParams);
                if (liveRoomParams != null && (authorId = liveRoomParams.getAuthorId()) != null) {
                    str2 = authorId;
                }
                c622230OLy.LIZJ("author_id", str2);
                c622230OLy.LIZJ("commodity_id", eCUIPromotionV2.getPromotionId());
                c622230OLy.LIZJ("commodity_type", eCUIPromotionV2.getEventItemType());
                c622230OLy.LIZJ("product_id", eCUIPromotionV2.getProductId());
                c622230OLy.LIZ(!eCUIPromotionV2.getSingleSku() ? 1 : 0, "with_sku");
                c622230OLy.LIZLLL(mapLIZIZ);
                c622230OLy.LIZLLL(eCUIPromotionV2.getEventParams());
                promotionListEventActionImplV2.LJIIL(c622230OLy, str);
            }
        });
    }

    @Override // X.C0ON2
    public final void LIZLLL(final PromotionParams promotionParams, final String str) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        C0OP6 c0op6 = promotionParams.a;
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotionV2");
        final ECUIPromotionV2 eCUIPromotionV2 = (ECUIPromotionV2) c0op6;
        AsyncTaskKt.asyncEventWithoutLibra("ExplainStatusShowEvent", new Runnable() { // from class: X.0OJk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZ;
                C0ONX c0onxLIZJ;
                C0OJZ c0ojzLJI;
                C0ONX c0onxLIZJ2;
                C0OJZ c0ojzLJI2;
                C0ONV image = eCUIPromotionV2.getImage();
                Map<String, String> mapLIZIZ = null;
                if (image == null || (c0onxLIZJ2 = image.LIZJ()) == null || (c0ojzLJI2 = c0onxLIZJ2.LJI()) == null || (strLIZ = c0ojzLJI2.LIZ()) == null) {
                    strLIZ = "";
                }
                C0ONV image2 = eCUIPromotionV2.getImage();
                if (image2 != null && (c0onxLIZJ = image2.LIZJ()) != null && (c0ojzLJI = c0onxLIZJ.LJI()) != null) {
                    mapLIZIZ = c0ojzLJI.LIZIZ();
                }
                PromotionListEventActionImplV2 promotionListEventActionImplV2 = this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livesdk_");
                sb.append(strLIZ);
                sb.append("_show");
                C622230OLy c622230OLy = new C622230OLy(StringBuilderCache.release(sb), promotionParams);
                c622230OLy.LIZJ("product_id", eCUIPromotionV2.getProductId());
                c622230OLy.LIZLLL(mapLIZIZ);
                promotionListEventActionImplV2.LJIIL(c622230OLy, str);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(X.C622230OLy r10, java.lang.String r11) {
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
            r0 = 1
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImplV2.LJIIL(X.0OLy, java.lang.String):void");
    }

    @Override // X.C0ON2
    public final void LIZJ(final PromotionParams promotionParams, final String str) {
        final String strLIZ;
        C0ONX c0onxLIZJ;
        C0OJZ c0ojzLJI;
        C0ONX c0onxLIZJ2;
        C0OJZ c0ojzLJI2;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        C0OP6 c0op6 = promotionParams.a;
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotionV2");
        final ECUIPromotionV2 eCUIPromotionV2 = (ECUIPromotionV2) c0op6;
        C0ONV image = eCUIPromotionV2.getImage();
        final Map<String, String> mapLIZIZ = null;
        if (image == null || (c0onxLIZJ2 = image.LIZJ()) == null || (c0ojzLJI2 = c0onxLIZJ2.LJI()) == null || (strLIZ = c0ojzLJI2.LIZ()) == null) {
            strLIZ = "";
        }
        C0ONV image2 = eCUIPromotionV2.getImage();
        if (image2 != null && (c0onxLIZJ = image2.LIZJ()) != null && (c0ojzLJI = c0onxLIZJ.LJI()) != null) {
            mapLIZIZ = c0ojzLJI.LIZIZ();
        }
        AsyncTaskKt.asyncEventWithoutLibra("ExplainStatusClickEvent", new Runnable() { // from class: X.0OJs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PromotionListEventActionImplV2 promotionListEventActionImplV2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livesdk_");
                sb.append(strLIZ);
                sb.append("_click");
                C622230OLy c622230OLy = new C622230OLy(StringBuilderCache.release(sb), promotionParams);
                c622230OLy.LIZJ("product_id", eCUIPromotionV2.getProductId());
                c622230OLy.LIZLLL(mapLIZIZ);
                promotionListEventActionImplV2.LJIIL(c622230OLy, str);
            }
        });
    }

    public final void LJIIJJI(PromotionParams promotionParams, String str) throws JSONException {
        String roomId;
        String roomUniqueKey;
        String authorId;
        String actionType;
        String enterFromMerge;
        String roomId2;
        String authorId2;
        LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        C0OP6 c0op6 = promotionParams.a;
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
                jSONObject.put("shop_id", c0op6.getShopId());
                jSONObject.put("product_id", c0op6.getProductId());
                jSONObject.put("promotion_id", c0op6.getPromotionId());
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
                jSONObject.put("commodity_id", c0op6.getPromotionId());
                String eventItemType = c0op6.getEventItemType();
                if (eventItemType == null) {
                    eventItemType = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                jSONObject.put("commodity_type", eventItemType);
                jSONObject.put("commodity_price", (int) (Float.parseFloat(c0op6.mo263getPrice()) * 100));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.ut.pro61", "int1doclacar1fodouplu1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            interfaceC2351731GuuLJJLIIIJL.onClickPromotion("live_ad", str, "live", jSONObject);
        }
    }

    public final Map LJFF(PromotionParams promotionParams, String str) {
        String strLIZ;
        C622230OLy c622230OLy;
        String roomId;
        String btmPageId;
        C0OJZ c0ojzLIZJ;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        C0OP6 c0op6 = promotionParams.a;
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotionV2");
        ECUIPromotionV2 eCUIPromotionV2 = (ECUIPromotionV2) c0op6;
        LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        PageParams pageParams = (PageParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
        C0ON6 track = eCUIPromotionV2.getTrack();
        String roomUniqueKey = null;
        if (track == null || (c0ojzLIZJ = track.LIZJ()) == null || (strLIZ = c0ojzLIZJ.LIZ()) == null) {
            strLIZ = "";
        }
        if (Intrinsics.areEqual(strLIZ, "livesdk_show_product")) {
            c622230OLy = new C622230OLy(strLIZ, promotionParams);
            if (EComABUtils.isRitTagBuryingOptEnable()) {
                Pair pairLIZ = C0OP1.LIZ(eCUIPromotionV2);
                List list = (List) pairLIZ.getFirst();
                List list2 = (List) pairLIZ.getSecond();
                if (!list.isEmpty()) {
                    c622230OLy.LIZJ("tag_code_list", list.toString());
                }
                if (!list2.isEmpty()) {
                    c622230OLy.LIZJ("live_tag_list", list2.toString());
                }
            }
        } else {
            c622230OLy = new C622230OLy(strLIZ, promotionParams);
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
        c622230OLy.LIZ(eCUIPromotionV2.getStatus(), "ecom_goods_status");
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
        AsyncTaskKt.asyncEventWithoutLibra(str2, new Runnable() { // from class: X.0ON5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, String> eventParams;
                String str3;
                PromotionParams promotionParams2 = promotionParams;
                C0OP6 c0op6 = promotionParams2.a;
                PromotionListEventActionImplV2 promotionListEventActionImplV2 = this;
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
                promotionListEventActionImplV2.LJIIL(c622230OLy, str);
            }
        });
    }

    public final void LJ(final PromotionParams promotionParams, final boolean z, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        if (z) {
            AsyncTaskKt.asyncEventWithoutLibra("ECAddShopCartEvent", new Runnable() { // from class: X.0OMz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.LJIIJ(promotionParams, z, str, str2);
                }
            });
            AsyncTaskKt.asyncEventWithoutLibra("doClickAddCartForDouPlus", new Runnable() { // from class: X.0OMx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.LJIIJJI(promotionParams, "add_to_cart");
                }
            });
        } else {
            AsyncTaskKt.asyncEventWithoutLibra("ECAddShopCartEvent", new Runnable() { // from class: X.0ON0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.LJIIJ(promotionParams, z, str, str2);
                }
            });
        }
    }

    public final void LJIIJ(PromotionParams promotionParams, boolean z, String str, String str2) {
        String str3;
        String str4;
        String btmPageId;
        ECPromotionCartStepperInfo stepperInfo;
        C0OP6 c0op6 = promotionParams.a;
        if (!c0op6.canShowAddCart()) {
            return;
        }
        int i = 1;
        int cartNum = 0;
        if (!c0op6.shouldShowStepper() ? !(!c0op6.getCanAddShopCart() || !c0op6.isOnSale() || c0op6.isFlash()) : !((stepperInfo = c0op6.getStepperInfo()) != null && stepperInfo.getDisableStepper())) {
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
        if (c0op6.shouldShowStepper()) {
            str4 = "edit";
        } else {
            str4 = LiveAudienceAvatarConfig.DEFAULT;
        }
        c622230OLy.LIZJ("display_type", str4);
        ECPromotionCartStepperInfo stepperInfo2 = c0op6.getStepperInfo();
        if (stepperInfo2 != null) {
            cartNum = stepperInfo2.getCartNum();
        }
        c622230OLy.LIZ(cartNum, "cart_num");
        c622230OLy.LIZ(i, "add_display_status");
        try {
            c622230OLy.LIZJ("cart_track", new JSONObject(c0op6.getTrackExtra()).optString("cart_track"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.ut.pro61", "int1doacar1eact", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        c622230OLy.LIZJ("ecom_pitaya_json_str", C341870DLq.LIZ(c0op6));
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
        LJIIL(c622230OLy, str);
    }
}
