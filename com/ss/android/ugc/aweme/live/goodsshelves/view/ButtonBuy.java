package com.ss.android.ugc.aweme.live.goodsshelves.view;

import X.C0XNL;
import X.C1008860cFd;
import X.C1512330pLg;
import X.C1FZO;
import X.C1GAC;
import X.C1GS9;
import X.C2340441Gch;
import X.C2340461Gcj;
import X.C2340541Gcr;
import X.C2343061Ggv;
import X.C2343121Gh1;
import X.C857530Xdk;
import Y.ACListenerS87S0100000_51;
import Y.AConsumerS138S0100000_51;
import Y.ATListenerS655S0100000_51;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.api.Api;
import com.ss.android.ugc.aweme.live.api.GroupPurchaseApi;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.DisplayControl;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.MiniCardExtra;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.TicketInfo;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ButtonBuy extends DmtTextView {
    public LiveLocalLifeCardData a;
    public LiveGoodsShelvesCard b;
    public String c;
    public boolean d;
    public Function0<Unit> e;
    public boolean f;
    public boolean g;
    public int h;
    public C1GS9 i;
    public LiveGoodsShelvesViewModel j;

    public final void LJJI() {
        List<TicketInfo> tickets;
        TicketInfo ticketInfo;
        Integer couponStatus;
        String str;
        LiveLocalLifeCardData liveLocalLifeCardData = this.a;
        if (liveLocalLifeCardData != null && (tickets = liveLocalLifeCardData.getTickets()) != null && (ticketInfo = tickets.get(0)) != null) {
            if (Intrinsics.areEqual(ticketInfo.getSupportAutoCollect(), Boolean.TRUE)) {
                Api api = GroupPurchaseApi.LIZ;
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.j;
                if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
                    str = "";
                }
                Intrinsics.checkNotNull(GroupPurchaseApi.LIZ(str, ticketInfo.getTicketMerchantId(), ticketInfo.getLaunchId(), ticketInfo.getAssignRecordId(), String.valueOf(ticketInfo.getCouponTypeNumber()), ticketInfo.getBenefitId(), ticketInfo.getBenefitType(), ticketInfo.getLaunchType(), ticketInfo.getIdempotentId(), ticketInfo.getLaunchIdV2(), null, 1024).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS523S0200000_51(this, ticketInfo, 38), 40), new AConsumerS138S0100000_51((Function1) new ALambdaS523S0200000_51(this, ticketInfo, 39), 40)));
                return;
            }
            if (ticketInfo != null && (couponStatus = ticketInfo.getCouponStatus()) != null && couponStatus.intValue() == 2) {
                LJJ(true);
                return;
            }
        }
        LJJ(false);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.v.ButtonBuy", "com_ss_android_ugc_aweme_live_goodsshelves_view_ButtonBuy_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJ(boolean z) {
        FragmentActivity fragmentActivity;
        String str;
        boolean z2;
        String str2;
        String web_url;
        String cardId;
        String str3;
        String str4;
        String strLJ;
        String str5;
        String cardId2;
        String component_id;
        String str6;
        String component_id2;
        String str7;
        String request_id;
        String cli_extra;
        String str8;
        String str9;
        String place_order_url;
        String str10;
        String grouponId;
        String str11;
        List<String> listFl1;
        String component_id3;
        String str12;
        String str13;
        String place_order_url2;
        String app_id;
        MiniCardExtra mini_card_extra;
        MiniCardExtra mini_card_extra2;
        String component_id4;
        Context context = getContext();
        GoodsShelvesDialogFragment goodsShelvesDialogFragment = null;
        app_name = null;
        String app_name = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.j;
            String str14 = "";
            if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
                str = "";
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(str);
            if (liveLocalLifeViewModelLIZ != null) {
                liveLocalLifeViewModelLIZ.C = z;
            }
            LiveGoodsShelvesCard liveGoodsShelvesCard = this.b;
            if (liveGoodsShelvesCard != null && liveGoodsShelvesCard.getLive_card_type() == 20) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("confirm_enter_page", "livebroadcasting"), TuplesKt.to("confirm_enter_method", "click_shelf_card_mini"));
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.j;
                if (liveGoodsShelvesViewModel2 == null || (str12 = liveGoodsShelvesViewModel2.a) == null) {
                    str12 = "";
                }
                LiveGoodsShelvesCard liveGoodsShelvesCard2 = this.b;
                Intrinsics.checkNotNull(mapMapOf, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                C1GS9 c1gs9 = this.i;
                int i = this.h;
                C2343121Gh1.LIZJ(str12, liveGoodsShelvesCard2, (HashMap) mapMapOf, c1gs9, i, C2343121Gh1.LJIIZILJ(this.b, i), null);
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModel3 = this.j;
                if (liveGoodsShelvesViewModel3 == null || (str13 = liveGoodsShelvesViewModel3.a) == null) {
                    str13 = "";
                }
                LiveGoodsShelvesCard liveGoodsShelvesCard3 = this.b;
                if (liveGoodsShelvesCard3 != null) {
                    place_order_url2 = liveGoodsShelvesCard3.getPlace_order_url();
                } else {
                    place_order_url2 = null;
                }
                LiveGoodsShelvesCard liveGoodsShelvesCard4 = this.b;
                if (liveGoodsShelvesCard4 != null && (component_id4 = liveGoodsShelvesCard4.getComponent_id()) != null) {
                    str14 = component_id4;
                }
                LiveGoodsShelvesCard liveGoodsShelvesCard5 = this.b;
                if (liveGoodsShelvesCard5 != null && (mini_card_extra2 = liveGoodsShelvesCard5.getMini_card_extra()) != null) {
                    app_id = mini_card_extra2.getApp_id();
                } else {
                    app_id = null;
                }
                LiveGoodsShelvesCard liveGoodsShelvesCard6 = this.b;
                if (liveGoodsShelvesCard6 != null && (mini_card_extra = liveGoodsShelvesCard6.getMini_card_extra()) != null) {
                    app_name = mini_card_extra.getApp_name();
                }
                C2343061Ggv.LJFF(str13, fragmentActivity, place_order_url2, "shelf_card", str14, "button", app_id, app_name, mapMapOf);
                return;
            }
            LiveLocalLifeCardData liveLocalLifeCardData = this.a;
            if (liveLocalLifeCardData == null) {
                return;
            }
            C2340541Gcr c2340541Gcr = C2340541Gcr.LIZ;
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel4 = this.j;
            if (liveGoodsShelvesViewModel4 == null || (str2 = liveGoodsShelvesViewModel4.a) == null) {
                str2 = "";
            }
            Number numberLIZ = C1GAC.LIZ(this.i);
            c2340541Gcr.getClass();
            C2340541Gcr.LIZIZ(str2, "button", numberLIZ, null);
            LiveGoodsShelvesCard liveGoodsShelvesCard7 = this.b;
            if (liveGoodsShelvesCard7 == null || (web_url = liveGoodsShelvesCard7.getPlace_order_url()) == null || web_url.length() == 0) {
                LiveGoodsShelvesCard liveGoodsShelvesCard8 = this.b;
                if (liveGoodsShelvesCard8 != null) {
                    web_url = liveGoodsShelvesCard8.getWeb_url();
                } else {
                    web_url = null;
                }
            }
            GroupPurchaseFlashSale flashSale = liveLocalLifeCardData.getFlashSale();
            LiveGoodsShelvesCard liveGoodsShelvesCard9 = this.b;
            if (liveGoodsShelvesCard9 != null) {
                cardId = liveGoodsShelvesCard9.getCardId();
            } else {
                cardId = null;
            }
            JSONObject jSONObjectLIZIZ = C2343061Ggv.LIZIZ(web_url, flashSale, cardId);
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel5 = this.j;
            if (liveGoodsShelvesViewModel5 == null || (str3 = liveGoodsShelvesViewModel5.a) == null) {
                str3 = "";
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(str3);
            if (liveLocalLifeViewModelLIZ2 != null) {
                goodsShelvesDialogFragment = liveLocalLifeViewModelLIZ2.G;
            }
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel6 = this.j;
            if (liveGoodsShelvesViewModel6 == null || (str4 = liveGoodsShelvesViewModel6.a) == null) {
                str4 = "";
            }
            LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(str4);
            if (goodsShelvesDialogFragment != null) {
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("life_req_id", liveLocalLifeRoomInfoLJFF.getRequestId());
                pairArr[1] = TuplesKt.to("life_room_id", liveLocalLifeRoomInfoLJFF.getRoomId());
                LiveGoodsShelvesCard liveGoodsShelvesCard10 = this.b;
                if (liveGoodsShelvesCard10 == null || (component_id3 = liveGoodsShelvesCard10.getComponent_id()) == null) {
                    component_id3 = "";
                }
                pairArr[2] = TuplesKt.to("life_product_id", component_id3);
                strLJ = C1008860cFd.LJ(goodsShelvesDialogFragment, "c7378.d2786", MapsKt__MapsKt.mutableMapOf(pairArr), null, false, 28);
            } else {
                strLJ = null;
            }
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel7 = this.j;
            if (liveGoodsShelvesViewModel7 == null || (str5 = liveGoodsShelvesViewModel7.a) == null) {
                str5 = "";
            }
            LiveGoodsShelvesCard liveGoodsShelvesCard11 = this.b;
            if (liveGoodsShelvesCard11 != null) {
                cardId2 = liveGoodsShelvesCard11.getCardId();
            } else {
                cardId2 = null;
            }
            LiveGoodsShelvesCard liveGoodsShelvesCard12 = this.b;
            if (liveGoodsShelvesCard12 != null) {
                component_id = liveGoodsShelvesCard12.getComponent_id();
            } else {
                component_id = null;
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            LiveGoodsShelvesCard liveGoodsShelvesCard13 = this.b;
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel8 = this.j;
            if (liveGoodsShelvesViewModel8 == null || (str6 = liveGoodsShelvesViewModel8.a) == null) {
                str6 = "";
            }
            String actualAmount = null;
            HashMap mapLIZIZ = C2340441Gch.LIZIZ(str6, null);
            if (liveGoodsShelvesCard13 == null || (component_id2 = liveGoodsShelvesCard13.getComponent_id()) == null) {
                component_id2 = "";
            }
            mapLIZIZ.put("product_id", component_id2);
            mapLIZIZ.put("confirm_enter_page", "livebroadcasting");
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel9 = this.j;
            if (liveGoodsShelvesViewModel9 == null || (str7 = liveGoodsShelvesViewModel9.a) == null) {
                str7 = "";
            }
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            mapLIZIZ.put("confirm_enter_method", C2343121Gh1.LJIIJJI(str7, context2));
            mapLIZIZ.put("is_recommend_product", "0");
            mapLIZIZ.put("is_recommend_product", "0");
            if (liveGoodsShelvesCard13 == null || (request_id = liveGoodsShelvesCard13.getRequest_id()) == null) {
                request_id = "";
            }
            mapLIZIZ.put("spu_rec_req_id", request_id);
            if (liveGoodsShelvesCard13 == null || (cli_extra = liveGoodsShelvesCard13.getCli_extra()) == null) {
                cli_extra = "";
            }
            mapLIZIZ.put("server_parameter", cli_extra);
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel10 = this.j;
            if (liveGoodsShelvesViewModel10 == null || (str8 = liveGoodsShelvesViewModel10.a) == null) {
                str8 = "";
            }
            C1GS9 c1gs92 = this.i;
            int i2 = this.h;
            C2343121Gh1.LIZJ(str8, liveGoodsShelvesCard13, mapLIZIZ, c1gs92, i2, C2343121Gh1.LJIIZILJ(liveGoodsShelvesCard13, i2), null);
            C2343121Gh1.LJII(liveGoodsShelvesCard13, mapLIZIZ);
            C1GS9 c1gs93 = this.i;
            if (c1gs93 != null) {
                str9 = c1gs93.LIZ;
            } else {
                str9 = null;
            }
            C2343121Gh1.LIZ(liveGoodsShelvesCard13, mapLIZIZ, str9, false);
            String strLIZ = C2340441Gch.LIZ(mapLIZIZ);
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel11 = this.j;
            if (liveGoodsShelvesViewModel11 != null && (listFl1 = liveGoodsShelvesViewModel11.fl1()) != null) {
                listFl1.add(strLIZ);
            }
            LiveGoodsShelvesCard liveGoodsShelvesCard14 = this.b;
            if (liveGoodsShelvesCard14 != null) {
                place_order_url = liveGoodsShelvesCard14.getPlace_order_url();
            } else {
                place_order_url = null;
            }
            String strLIZJ = C2343061Ggv.LIZJ(str5, cardId2, component_id, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "shelf", strLIZ, place_order_url, strLJ);
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel12 = this.j;
            if (liveGoodsShelvesViewModel12 == null || (str10 = liveGoodsShelvesViewModel12.a) == null) {
                str10 = "";
            }
            LiveLocalLifeCardData liveLocalLifeCardData2 = this.a;
            if (liveLocalLifeCardData2 != null) {
                grouponId = liveLocalLifeCardData2.getGrouponId();
            } else {
                grouponId = null;
            }
            LiveLocalLifeCardData liveLocalLifeCardData3 = this.a;
            if (liveLocalLifeCardData3 != null) {
                actualAmount = liveLocalLifeCardData3.getActualAmount();
            }
            C2340441Gch.LJ(str10, grouponId, actualAmount);
            SmartRouter.buildRoute(fragmentActivity, strLIZJ).open();
            PoiServiceImpl.LLJJJJLIIL().LLIILII(Uri.parse(strLIZJ));
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel13 = this.j;
            if (liveGoodsShelvesViewModel13 != null && (str11 = liveGoodsShelvesViewModel13.a) != null) {
                str14 = str11;
            }
            C1512330pLg.LIZ(str14, "enterLifeOrderPage", "shelf_button", strLIZJ);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ButtonBuy(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonBuy(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = "0";
        this.h = 1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C1FZO.LIZIZ(4));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        setBackground(gradientDrawable);
        setTextSize(1, 13.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS87S0100000_51(this, 9));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS655S0100000_51(this, 1));
    }

    public final void LJIL(LiveLocalLifeCardData liveLocalLifeCardData, LiveGoodsShelvesCard liveGoodsShelvesCard, Function0 onItemClick, String isPoiShow, boolean z, int i, C1GS9 c1gs9, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        LiveLocalLifeCardData liveLocalLifeCardData2;
        Long stock;
        String buyButtonText;
        TicketInfo ticketInfo;
        float f;
        LiveLocalLifeCardData liveLocalLifeCardData3;
        LiveLocalLifeCardData liveLocalLifeCardData4;
        GroupPurchaseFlashSale flashSale;
        Long stock2;
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
        this.a = liveLocalLifeCardData;
        this.b = liveGoodsShelvesCard;
        this.e = onItemClick;
        this.c = isPoiShow;
        this.f = false;
        this.g = z;
        this.h = i;
        this.i = c1gs9;
        this.j = liveGoodsShelvesViewModel;
        if (liveLocalLifeCardData == null) {
            return;
        }
        boolean z2 = true;
        if (!C2343121Gh1.LJIJ(liveLocalLifeCardData) ? (liveLocalLifeCardData2 = this.a) == null || (stock = liveLocalLifeCardData2.getStock()) == null || stock.longValue() != 0 : ((liveLocalLifeCardData3 = this.a) == null || (stock2 = liveLocalLifeCardData3.getStock()) == null || stock2.longValue() != 0) && ((liveLocalLifeCardData4 = this.a) == null || (flashSale = liveLocalLifeCardData4.getFlashSale()) == null || flashSale.getLeftQuantity() != 0)) {
            z2 = false;
        }
        this.d = z2;
        DisplayControl displayControl = liveLocalLifeCardData.getDisplayControl();
        String strLIZIZ = null;
        if (displayControl != null) {
            buyButtonText = displayControl.getBuyButtonText();
        } else {
            buyButtonText = null;
        }
        if (!TextUtils.isEmpty(buyButtonText)) {
            DisplayControl displayControl2 = liveLocalLifeCardData.getDisplayControl();
            if (displayControl2 != null) {
                strLIZIZ = displayControl2.getBuyButtonText();
            }
        } else if (!C2343121Gh1.LJIJJLI(liveLocalLifeCardData)) {
            strLIZIZ = C2340461Gcj.LIZIZ(R.string.__res_0x7f115258);
        } else if (this.d) {
            strLIZIZ = C2340461Gcj.LIZIZ(R.string.__res_0x7f115259);
        } else {
            List<TicketInfo> tickets = liveLocalLifeCardData.getTickets();
            if (tickets != null && (ticketInfo = tickets.get(0)) != null) {
                strLIZIZ = ticketInfo.getPostTicketPrice();
            }
            if (C2340461Gcj.LIZJ(strLIZIZ)) {
                strLIZIZ = C2340461Gcj.LIZIZ(R.string.__res_0x7f11525a);
            } else {
                strLIZIZ = C2340461Gcj.LIZIZ(R.string.__res_0x7f115257);
            }
        }
        setText(strLIZIZ);
        if (!this.d && C2343121Gh1.LJIJJLI(liveLocalLifeCardData)) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        setAlpha(f);
    }
}
