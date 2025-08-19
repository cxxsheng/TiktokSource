package com.bytedance.android.livesdk.livecommerce.iron.helper;

import X.AbstractC623850OSe;
import X.C0A42;
import X.C0OGU;
import X.C0OOI;
import X.C0OP6;
import X.C0OP7;
import X.C0OS8;
import X.C0OSQ;
import X.C0OTT;
import X.C0OXX;
import X.C0OY9;
import X.C0OYD;
import X.C336760D1z;
import X.C344900DXh;
import X.C358990Dva;
import X.C359000Dvb;
import X.C621210OIa;
import X.C621730OKa;
import X.C622090OLk;
import X.C622130OLo;
import X.C622200OLv;
import X.C623660ORl;
import X.C623810OSa;
import X.C623960OSp;
import X.C624010OSu;
import X.C625110OXa;
import X.InterfaceC19884712kM;
import X.InterfaceC623520OQx;
import X.InterfaceC623690ORo;
import Y.AConsumerS101S0100000_14;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.common.api.AddCartListener;
import com.bytedance.android.ec.common.api.abilities.IShoppingAbilitiesAdapter;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.IDispatcherListener;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.ECFloatWindowUtil;
import com.bytedance.android.ec.core.utils.FloatWindowScene;
import com.bytedance.android.ec.core.utils.LoginUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECAddCartParams;
import com.bytedance.android.ec.model.response.ECEditCartParams;
import com.bytedance.android.ec.model.response.ECJumpDestination;
import com.bytedance.android.ec.model.response.ECPromotionCheckResponse;
import com.bytedance.android.ec.model.response.StepperActionType;
import com.bytedance.android.ec.model.response.UltimateBuy;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.livesdk.livecommerce.eventcenter.LiveEventCenter;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.network.response.ECApplyCouponResponse;
import com.bytedance.android.livesdk.livecommerce.network.response.ECAskExplainResponse;
import com.bytedance.android.livesdk.livecommerce.playback.utils.LiveReplayPageOptEnums;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionSimpleSku;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemButtonModule$addCartListener$1;
import com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.ALambdaS19S1400000_14;
import kotlin.jvm.internal.ALambdaS22S0410000_14;
import kotlin.jvm.internal.ALambdaS2S2700000_14;
import kotlin.jvm.internal.ALambdaS3S0800000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS84S1300000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class PromotionJumpDispatcher implements IPromotionJumpDispatcher {
    public static final /* synthetic */ int LJII = 0;
    public final InterfaceC623690ORo LIZIZ;
    public final IDispatcherListener LIZJ;
    public final IPromotionSimpleSku LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final C621210OIa LJI;

    public static AbstractC623850OSe LJIILL(PageParams pageParams, C0OP6 c0op6) {
        String strOptString;
        AbstractC623850OSe abstractC623850OSe;
        JSONObject extraTransmissibleLogParams = c0op6.getExtraTransmissibleLogParams();
        if (extraTransmissibleLogParams != null) {
            strOptString = extraTransmissibleLogParams.optString("carrier_type");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "live_gift")) {
            return C623960OSp.LIZIZ;
        }
        if (pageParams != null && (abstractC623850OSe = pageParams.d) != null) {
            return abstractC623850OSe;
        }
        return C624010OSu.LIZIZ;
    }

    public static int LJJ(C0OP6 c0op6, String str) {
        Integer numValueOf;
        if (Intrinsics.areEqual(str, "matching_button")) {
            numValueOf = 10;
        } else if (!Intrinsics.areEqual(str, "button")) {
            ECJumpDestination jumpDestination = c0op6.getJumpDestination();
            if (jumpDestination != null) {
                numValueOf = Integer.valueOf(jumpDestination.getBlank());
            } else {
                return 0;
            }
        } else if (c0op6.shouldShowFindSimilar()) {
            numValueOf = 8;
        } else {
            ECJumpDestination jumpDestination2 = c0op6.getJumpDestination();
            if (jumpDestination2 != null) {
                numValueOf = Integer.valueOf(jumpDestination2.getButton());
            } else {
                return 0;
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final void LJIIIZ(ECPromotionCheckResponse eCPromotionCheckResponse, C0OP6 c0op6) throws JSONException {
        ECAddCartParams addCartParams;
        String trackExtra;
        JSONObject jSONObjectOrNull;
        String trackExtra2;
        JSONObject jSONObjectOrNull2;
        if (this.LJ && (addCartParams = eCPromotionCheckResponse.getAddCartParams()) != null && (trackExtra = addCartParams.getTrackExtra()) != null && trackExtra.length() > 0 && 1 != 0 && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(trackExtra)) != null) {
            String trackExtra3 = c0op6.getTrackExtra();
            if (trackExtra3.length() > 0 && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(trackExtra3)) != null) {
                Iterator<String> itKeys = jSONObjectOrNull.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObjectOrNull.opt(next);
                    if (objOpt != null) {
                        jSONObjectOrNull2.put(next, objOpt);
                    }
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                c0op6.setTrackExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return;
            }
            ECAddCartParams addCartParams2 = eCPromotionCheckResponse.getAddCartParams();
            if (addCartParams2 == null || (trackExtra2 = addCartParams2.getTrackExtra()) == null) {
                trackExtra2 = "";
            }
            c0op6.setTrackExtra(trackExtra2);
        }
    }

    public PromotionJumpDispatcher(InterfaceC623690ORo disposableScope, IDispatcherListener iDispatcherListener, IPromotionSimpleSku promotionSimpleSku) {
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(promotionSimpleSku, "promotionSimpleSku");
        this.LIZIZ = disposableScope;
        this.LIZJ = iDispatcherListener;
        this.LIZLLL = promotionSimpleSku;
        this.LJ = EComABUtils.enableCheckRespAppendPromotion();
        this.LJFF = EComABUtils.getPromotionSchemaOpt();
        this.LJI = new C621210OIa();
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void askExplain(Context context, PromotionParams promotionParams, Function1<? super Long, Unit> success) {
        final String secAuthorId;
        final String roomId;
        final String roomUniqueKey;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(success, "success");
        C0OP6 c0op6 = promotionParams.a;
        LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        final String promotionId = c0op6.getPromotionId();
        final String authorId = null;
        if (liveRoomParams != null) {
            authorId = liveRoomParams.getAuthorId();
            secAuthorId = liveRoomParams.getSecAuthorId();
            roomId = liveRoomParams.getRoomId();
            roomUniqueKey = liveRoomParams.getRoomUniqueKey();
        } else {
            secAuthorId = null;
            roomId = null;
            roomUniqueKey = null;
        }
        final String currentUserId = ECUserService.INSTANCE.getCurrentUserId();
        String str = C0OY9.LIZ;
        Disposable disposableSubscribe = C0OY9.LIZIZ(C0OYD.LJJIIJZLJL, new InterfaceC19884712kM<ECAskExplainResponse>() { // from class: X.0OXi
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<ECAskExplainResponse> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("promotion_id", promotionId));
                filterNullArrayList.add(C19884912kO.LIZ("user_id", currentUserId));
                filterNullArrayList.add(C19884912kO.LIZ("author_id", authorId));
                filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", secAuthorId));
                filterNullArrayList.add(C19884912kO.LIZ("room_id", roomId));
                filterNullArrayList.add(C19884912kO.LIZ("room_unique_key", roomUniqueKey));
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LJFF(C0OYD.LJJIIJZLJL, filterNullArrayList), ECAskExplainResponse.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(context, (Context) success, (Function1<? super Long, Unit>) 7), 16));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C623660ORl.LIZ(disposableSubscribe, this.LIZIZ);
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void clickLongPress(Context context, String clickArea, PromotionParams promotionParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        if (!EComABUtils.getLiveLongPressFindSimilarity()) {
            return;
        }
        ALambdaS487S0200000_14 aLambdaS487S0200000_14 = new ALambdaS487S0200000_14(context, promotionParams, 8);
        C0OP6 c0op6 = promotionParams.a;
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
        LJIIL(context, promotionParams, 2, 0, 1, c0op6.isFlash(), -1, null, false, null, null, null, new ALambdaS898S0100000_14(aLambdaS487S0200000_14, (Function1<? super byte[], Unit>) 50));
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LIZ(Context context, String schema, BtmModel btmModel, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(source, "source");
        LoginUtil.INSTANCE.checkLogin(context, source, new ALambdaS143S1200000_14(context, schema, btmModel, 6));
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void openFromShopPage(Context context, String str, LiveRoomParams liveRoomParams, BtmModel btmModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return;
        }
        LoginUtil.INSTANCE.checkLogin(context, new ALambdaS84S1300000_14(str, btmModel, liveRoomParams, context, 3));
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void open3DGoodPage(Context context, String str, BtmModel btmModel, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return;
        }
        if (z) {
            ECFloatWindowUtil.openLiveFloatWindow(context, "3dmodel_page", FloatWindowScene.SCENE_3D);
        }
        String strLJIJJLI = C622130OLo.LJIJJLI(str, "meta_params", new Pair("ecom_group_type", "live"));
        Intrinsics.checkNotNull(strLJIJJLI);
        LIZLLL(context, btmModel, null, null, strLJIJJLI, null);
    }

    public static void LJIIJ(Context context, String str, InterfaceC623520OQx interfaceC623520OQx, Function0 function0) {
        if (ECUserService.INSTANCE.isLogin()) {
            if (interfaceC623520OQx != null) {
                interfaceC623520OQx.LIZIZ("check_login", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_login", "true")), null, null);
            }
            function0.invoke();
        } else {
            if (interfaceC623520OQx != null) {
                interfaceC623520OQx.LIZIZ("check_login", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_login", "false")), null, null);
            }
            Activity activity = PluginHelper.getActivity(context);
            if (activity == null) {
                return;
            }
            LoginUtil.INSTANCE.checkLogin(activity, "live_detail", "livesdk_click_product", str, (Function0<Unit>) function0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIL(com.bytedance.android.ec.common.api.jump.model.AbsBaseParams r6, java.lang.String r7, java.lang.String r8, com.bytedance.android.btm.api.model.BtmModel r9) {
        /*
            com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils r5 = com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils.INSTANCE
            boolean r0 = r5.getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD()
            if (r0 == 0) goto L62
            r2 = 0
            if (r6 == 0) goto L7f
            java.lang.Class<com.bytedance.android.ec.common.api.jump.model.PageParams> r0 = com.bytedance.android.ec.common.api.jump.model.PageParams.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            com.bytedance.android.ec.common.api.jump.model.AbsBaseParams r3 = r6.getParamsModel(r0)
            com.bytedance.android.ec.common.api.jump.model.PageParams r3 = (com.bytedance.android.ec.common.api.jump.model.PageParams) r3
            if (r3 == 0) goto L80
            com.bytedance.android.ec.common.api.jump.EcomEntranceForm r1 = r3.getEcomEntranceForm()
        L1d:
            com.bytedance.android.ec.common.api.jump.EcomEntranceForm$LivePopupCard r0 = com.bytedance.android.ec.common.api.jump.EcomEntranceForm.LivePopupCard.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L63
            java.lang.String r4 = "livesdk_popup_card"
        L27:
            X.0OLy r3 = new X.0OLy
            java.lang.String r1 = "ecom_module_click"
            com.bytedance.android.ec.common.api.jump.model.AbsBaseParams r0 = com.bytedance.android.ec.common.api.jump.model.BaseParamsKt.orEmpty(r6)
            r3.<init>(r1, r0)
            java.lang.String r1 = "page_name"
            java.lang.String r0 = "livesdk_live_room"
            r3.LIZJ(r1, r0)
            java.lang.String r0 = "module_name"
            r3.LIZJ(r0, r4)
            java.lang.String r0 = "click_area"
            r3.LIZJ(r0, r7)
            java.lang.Integer r1 = r5.getEC_LIVE_REPORT_PLATFORM_MAX_LENGTH()
            java.lang.String r0 = "<get-EC_LIVE_REPORT_PLATFORM_MAX_LENGTH>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.intValue()
            java.lang.String r1 = kotlin.text.StringsKt.take(r8, r0)
            java.lang.String r0 = "schema"
            r3.LIZJ(r0, r1)
            if (r9 == 0) goto L5f
            java.lang.String r2 = r9.getBtm()
        L5f:
            r3.LJII(r2)
        L62:
            return
        L63:
            com.bytedance.android.ec.common.api.jump.EcomEntranceForm$LiveListCard r0 = com.bytedance.android.ec.common.api.jump.EcomEntranceForm.LiveListCard.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6e
            java.lang.String r4 = "livesdk_live_list"
            goto L27
        L6e:
            if (r3 == 0) goto L7c
            com.bytedance.android.ec.common.api.jump.EcomEntranceForm r0 = r3.getEcomEntranceForm()
            if (r0 == 0) goto L7c
            java.lang.String r4 = r0.getValue()
            if (r4 != 0) goto L27
        L7c:
            java.lang.String r4 = ""
            goto L27
        L7f:
            r3 = r2
        L80:
            r1 = r2
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher.LJIL(com.bytedance.android.ec.common.api.jump.model.AbsBaseParams, java.lang.String, java.lang.String, com.bytedance.android.btm.api.model.BtmModel):void");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LJI(Context context, PromotionParams promotionParams, BtmModel btmModel, InterfaceC623520OQx interfaceC623520OQx) throws JSONException {
        String roomId;
        String authorId;
        String secAuthorId;
        String followStatus;
        String str;
        String btm;
        String sourcePage;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        C0OP6 c0op6 = promotionParams.a;
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
        ECUIPromotion eCUIPromotion = (ECUIPromotion) c0op6;
        PageParams pageParams = (PageParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
        LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        Uri.Builder builderBuildUpon = Uri.parse("sslocal://shopping/playback/").buildUpon();
        boolean z = false;
        if (EComABUtils.replayPreloadEnable() && (str2 = eCUIPromotion.commentaryVideoData) != null && str2.length() != 0) {
            builderBuildUpon.appendQueryParameter("video_data", eCUIPromotion.commentaryVideoData);
        }
        builderBuildUpon.appendQueryParameter("promotion_id", eCUIPromotion.getPromotionId());
        String btmPageId = null;
        if (liveRoomParams != null) {
            roomId = liveRoomParams.getRoomId();
        } else {
            roomId = null;
        }
        String str3 = "";
        if (roomId == null) {
            roomId = "";
        }
        builderBuildUpon.appendQueryParameter("room_id", roomId);
        if (liveRoomParams == null || (authorId = liveRoomParams.getAuthorId()) == null) {
            authorId = "";
        }
        builderBuildUpon.appendQueryParameter("author_id", authorId);
        if (liveRoomParams == null || (secAuthorId = liveRoomParams.getSecAuthorId()) == null) {
            secAuthorId = "";
        }
        builderBuildUpon.appendQueryParameter("sec_author_id", secAuthorId);
        String str4 = eCUIPromotion.fragmentId;
        if (str4 == null) {
            str4 = "";
        }
        builderBuildUpon.appendQueryParameter("fragment_id", str4);
        builderBuildUpon.appendQueryParameter("enter_scene", "live");
        if (ECSettingKeys.getEC_LIVE_REPLAY_PAGE_OPT() == LiveReplayPageOptEnums.MULTI_CARD.getTrial()) {
            z = true;
        }
        if (z) {
            builderBuildUpon.appendQueryParameter("enable_multi_card", ProfileManager.VERSION);
        }
        if (liveRoomParams == null || (followStatus = liveRoomParams.getFollowStatus()) == null) {
            followStatus = "";
        }
        builderBuildUpon.appendQueryParameter("follow_status", followStatus);
        JSONObject entranceInfo = promotionParams.getEntranceInfo();
        entranceInfo.put("carrier_type", EcomEntranceForm.ReplayPopupCard.INSTANCE.getValue());
        entranceInfo.put("ecom_group_type", "live");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(entranceInfo);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        builderBuildUpon.appendQueryParameter("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        Map<String, String> eventParams = eCUIPromotion.getEventParams();
        if (eventParams != null) {
            for (Map.Entry<String, String> entry : eventParams.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
        }
        if (!eCUIPromotion.getSingleSku()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builderBuildUpon.appendQueryParameter("with_sku", str);
        builderBuildUpon.appendQueryParameter("ecom_entrance_form", "live_list_card");
        builderBuildUpon.appendQueryParameter("commodity_type", eCUIPromotion.getEventItemType());
        if (liveRoomParams != null && (sourcePage = liveRoomParams.getSourcePage()) != null) {
            str3 = sourcePage;
        }
        builderBuildUpon.appendQueryParameter("source_page", str3);
        builderBuildUpon.appendQueryParameter("from_live", ProfileManager.VERSION);
        if (pageParams != null) {
            btm = pageParams.getBtm();
            btmPageId = pageParams.getBtmPageId();
        } else {
            btm = null;
        }
        UtilityKotlinExtentionsKt.LIZLLL(btm, btmPageId, new ALambdaS951S0100000_14(builderBuildUpon, 7));
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LIZLLL(context, btmModel, promotionParams, interfaceC623520OQx, string, null);
    }

    public static void LJIIJJI(PromotionJumpDispatcher promotionJumpDispatcher, Context context, String str, InterfaceC623520OQx interfaceC623520OQx, Function1 function1) {
        promotionJumpDispatcher.getClass();
        LJIIJ(context, str, interfaceC623520OQx, new ALambdaS22S0410000_14(promotionJumpDispatcher, (PromotionJumpDispatcher) context, (Context) true, (boolean) interfaceC623520OQx, (InterfaceC623520OQx) function1, (Function1<? super Boolean, Unit>) 0));
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void preloadPromotionDetail(Context context, PromotionParams promotionParams, String str, boolean z, BtmModel btmModel) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        if (context == null) {
            return;
        }
        PromotionDetailSchemaHelper.LIZ.getClass();
        String strLIZ = PromotionDetailSchemaHelper.LIZ(promotionParams, str, z, btmModel, 0);
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            if (btmModel != null) {
                btmModel.getPageFinder();
            }
            eCLocalService.LIZLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("preLoadDetailSchema", strLIZ)));
        }
        ECLogService.INSTANCE.tag("PromotionJumpDispatcher").i("do preloadPromotionDetail");
        IShoppingAbilitiesAdapter iShoppingAbilitiesAdapter = (IShoppingAbilitiesAdapter) ECSdk.INSTANCE.getService(IShoppingAbilitiesAdapter.class);
        if (iShoppingAbilitiesAdapter != null) {
            IShoppingAbilitiesAdapter.DefaultImpls.preloadPdpBySchema$default(iShoppingAbilitiesAdapter, context, strLIZ, null, false, 12, null);
        }
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LJFF(final Context context, final PromotionParams promotionParams, final BtmModel btmModel, final ListItemButtonModule$addCartListener$1 listItemButtonModule$addCartListener$1, final View view, final Pair pair) {
        final String str = "button";
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        if (context == null) {
            return;
        }
        LJIIJJI(this, context, "list_card_addcart", null, new Function1<Boolean, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher$clickAddCart$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                String roomId;
                String roomUniqueKey;
                if (bool.booleanValue()) {
                    C0OP6 c0op6 = promotionParams.a;
                    Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
                    ECUIPromotion eCUIPromotion = (ECUIPromotion) c0op6;
                    LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
                    promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
                    Lazy<C0OTT> lazy = LiveEventCenter.LIZIZ;
                    C0OTT c0ottLIZ = C0OOI.LIZ();
                    if (liveRoomParams != null) {
                        roomId = liveRoomParams.getRoomId();
                        roomUniqueKey = liveRoomParams.getRoomUniqueKey();
                    } else {
                        roomId = null;
                        roomUniqueKey = null;
                    }
                    c0ottLIZ.sendEvent("product_click", new C623810OSa(roomId, roomUniqueKey, eCUIPromotion, 3));
                    C0OS8 c0os8 = new C0OS8(this, context, str, promotionParams, btmModel, view, pair, eCUIPromotion, listItemButtonModule$addCartListener$1);
                    ECJumpDestination jumpDestination = eCUIPromotion.getJumpDestination();
                    if (jumpDestination != null && jumpDestination.getSkipCheck()) {
                        c0os8.LIZ(eCUIPromotion.addCartParams, null);
                    } else {
                        PromotionJumpDispatcher promotionJumpDispatcher = this;
                        Context context2 = context;
                        PromotionParams promotionParams2 = promotionParams;
                        boolean zIsFlash = eCUIPromotion.isFlash();
                        BtmModel btmModel2 = btmModel;
                        promotionJumpDispatcher.LJIIL(context2, promotionParams2, 3, 0, 0, zIsFlash, -1, null, false, btmModel2, null, null, new ALambdaS3S0800000_14(this, (PromotionJumpDispatcher) eCUIPromotion, (ECUIPromotion) context, (Context) promotionParams, (PromotionParams) btmModel2, (BtmModel) view, (View) pair, (Pair<Integer, Integer>) c0os8, (C0OS8) 0));
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LIZLLL(Context context, BtmModel btmModel, PromotionParams promotionParams, InterfaceC623520OQx interfaceC623520OQx, String schema, String str) {
        C0OXX c0oxxLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        String strLIZIZ = BtmUtilsKt.LIZIZ(schema, btmModel);
        if (interfaceC623520OQx != null && (c0oxxLIZIZ = interfaceC623520OQx.LIZIZ("open_schema", null, true, null, null, strLIZIZ)) != null) {
            c0oxxLIZIZ.LIZLLL(false);
        }
        TransmitHandler transmitHandler = C0OP7.LIZ;
        C625110OXa.LIZIZ(context, strLIZIZ);
        LJIL(promotionParams, str, strLIZIZ, btmModel);
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void openMall(Context context, LiveRoomParams liveRoomParams, String str, String str2, BtmModel btmModel, List<String> list, String str3) {
        String roomId;
        String roomUniqueKey;
        Map<String, String> mapEmptyMap;
        Map<String, String> mapEmptyMap2;
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = null;
        Map<String, String> chainParams = null;
        if (liveRoomParams != null) {
            roomId = liveRoomParams.getRoomId();
            roomUniqueKey = liveRoomParams.getRoomUniqueKey();
        } else {
            roomId = null;
            roomUniqueKey = null;
        }
        if (str2 != null) {
            if (liveRoomParams != null) {
                chainParams = liveRoomParams.getChainParams();
            }
            BtmUtilsKt.LIZ(btmModel, chainParams);
            strLIZIZ = BtmUtilsKt.LIZIZ(str2, btmModel);
        }
        if (liveRoomParams == null || (mapEmptyMap = liveRoomParams.getEcomLiveParams()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        if (liveRoomParams == null || (mapEmptyMap2 = liveRoomParams.getReportParams()) == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        C621730OKa.LIZ(context, roomId, roomUniqueKey, strLIZIZ, str3, null, null, mapEmptyMap, mapEmptyMap2, 96);
    }

    public static void LJIIIIZZ(Context context, PromotionParams promotionParams, final AddCartListener addCartListener, BtmModel btmModel, final InterfaceC623520OQx interfaceC623520OQx, String str, String str2) throws JSONException {
        String btmPageId;
        String authorId;
        boolean z;
        Function0<Boolean> function0IsHourArrivedRoom;
        String trackExtra = str2;
        if (interfaceC623520OQx != null) {
            interfaceC623520OQx.LIZIZ("add_cart_directly", null, true, null, null, null);
        }
        C0OP6 c0op6 = promotionParams.a;
        LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        final PageParams pageParams = (PageParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
        String secAuthorId = null;
        if (pageParams != null) {
            btmPageId = pageParams.getBtmPageId();
        } else {
            btmPageId = null;
        }
        JSONObject addToCartEntranceInfo = promotionParams.getAddToCartEntranceInfo();
        addToCartEntranceInfo.put("product_id", c0op6.getProductId());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(addToCartEntranceInfo);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        String originType = c0op6.getOriginType();
        String str3 = "";
        if (originType == null) {
            originType = "";
        }
        String originId = c0op6.getOriginId();
        if (originId == null) {
            originId = "";
        }
        String promotionId = c0op6.getPromotionId();
        String productId = c0op6.getProductId();
        if (liveRoomParams == null || (authorId = liveRoomParams.getAuthorId()) == null) {
            authorId = "";
        }
        if (liveRoomParams != null) {
            secAuthorId = liveRoomParams.getSecAuthorId();
            String roomId = liveRoomParams.getRoomId();
            if (roomId != null) {
                str3 = roomId;
            }
        }
        String shopId = c0op6.getShopId();
        if (trackExtra == null) {
            trackExtra = c0op6.getTrackExtra();
        }
        boolean zAreEqual = Intrinsics.areEqual(c0op6.getIsGroupBuying(), ProfileManager.VERSION);
        boolean z2 = !ECDisplayUtils.LIZJ(context);
        if (liveRoomParams != null && (function0IsHourArrivedRoom = liveRoomParams.isHourArrivedRoom()) != null && function0IsHourArrivedRoom.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        String channelId = c0op6.getChannelId();
        Integer channelType = c0op6.getChannelType();
        BtmUtilsKt.LIZ(btmModel, promotionParams.getChainParams());
        C344900DXh.LIZ(context, 0, originType, originId, promotionId, productId, authorId, secAuthorId, str3, shopId, trackExtra, zAreEqual, z2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str, z, btmPageId, btmModel, channelId, channelType, new AddCartListener() { // from class: X.0OQX
            @Override // com.bytedance.android.ec.common.api.AddCartListener
            public final boolean needHelperFailedToast() {
                return AddCartListener.DefaultImpls.needHelperFailedToast(this);
            }

            @Override // com.bytedance.android.ec.common.api.AddCartListener
            public final AbstractC623850OSe liveAddCartSourcePage() {
                PageParams pageParams2 = pageParams;
                if (pageParams2 != null) {
                    return pageParams2.d;
                }
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.AddCartListener
            public final void onFailed() {
                C0OXX c0oxxLIZIZ;
                InterfaceC623520OQx interfaceC623520OQx2 = interfaceC623520OQx;
                if (interfaceC623520OQx2 != null && (c0oxxLIZIZ = interfaceC623520OQx2.LIZIZ("add_cart_directly_failed", null, false, null, null, null)) != null) {
                    c0oxxLIZIZ.LIZLLL(false);
                }
            }

            @Override // com.bytedance.android.ec.common.api.AddCartListener
            public final void onSuccess(int i, String str4, String str5, String str6, Integer num, String str7, String str8, Integer num2, String addType) {
                C0OXX c0oxxLIZIZ;
                Intrinsics.checkNotNullParameter(addType, "addType");
                AddCartListener addCartListener2 = addCartListener;
                if (addCartListener2 != null) {
                    AddCartListener.DefaultImpls.onSuccess$default(addCartListener2, i, str4, str5, str6, num, str7, str8, num2, null, 256, null);
                }
                InterfaceC623520OQx interfaceC623520OQx2 = interfaceC623520OQx;
                if (interfaceC623520OQx2 != null && (c0oxxLIZIZ = interfaceC623520OQx2.LIZIZ("add_cart_directly_success", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("product_id", str4)), null, null)) != null) {
                    c0oxxLIZIZ.LIZLLL(false);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0107 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0108  */
    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final com.bytedance.android.ec.common.api.jump.model.PromotionParams r30, final java.lang.String r31, final boolean r32, final java.lang.String r33, final com.bytedance.android.btm.api.model.BtmItemBuilder r34, final android.view.View r35, final boolean r36) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher.LIZJ(com.bytedance.android.ec.common.api.jump.model.PromotionParams, java.lang.String, boolean, java.lang.String, com.bytedance.android.btm.api.model.BtmItemBuilder, android.view.View, boolean):void");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LJ(Context context, PromotionParams promotionParams, String str, boolean z, BtmModel btmModel, InterfaceC623520OQx interfaceC623520OQx, int i) {
        BcmParams bcm;
        C0OXX c0oxxLIZIZ;
        C0OXX c0oxxLIZIZ2;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        if (interfaceC623520OQx != null) {
            interfaceC623520OQx.LIZIZ("open_product_detail", null, true, null, null, null);
        }
        if (context == null) {
            if (interfaceC623520OQx != null && (c0oxxLIZIZ2 = interfaceC623520OQx.LIZIZ("open_product_detail", "context_is_null", false, null, null, null)) != null) {
                c0oxxLIZIZ2.LIZLLL(false);
                return;
            }
            return;
        }
        IDispatcherListener iDispatcherListener = this.LIZJ;
        if (iDispatcherListener != null && iDispatcherListener.LJII(context, btmModel, false)) {
            if (interfaceC623520OQx != null && (c0oxxLIZIZ = interfaceC623520OQx.LIZIZ("open_product_detail_intercepted", null, true, null, null, null)) != null) {
                c0oxxLIZIZ.LIZLLL(false);
                return;
            }
            return;
        }
        PromotionDetailSchemaHelper.LIZ.getClass();
        String strLIZ = PromotionDetailSchemaHelper.LIZ(promotionParams, str, z, btmModel, i);
        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(strLIZ);
        if (Intrinsics.areEqual(urlBuilderV2.getMMap().get("fullscreen"), ProfileManager.VERSION) || Intrinsics.areEqual(urlBuilderV2.getMMap().get("fullscreen"), "true")) {
            promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(C622090OLk.class));
            ECSdk.INSTANCE.getService(IAdapterService.class, new ALambdaS898S0100000_14(context, 53));
        }
        String authorId = null;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PromotionJumpDispatcher$reportAdParams$1(strLIZ, null), 2, null);
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            if (btmModel != null) {
                btmModel.getPageFinder();
            }
            eCLocalService.LIZLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("detailSchema", strLIZ)));
        }
        LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        if (btmModel != null && (bcm = btmModel.getBcm()) != null) {
            if (liveRoomParams != null) {
                authorId = liveRoomParams.getAuthorId();
            }
            bcm.put("author_id", authorId);
        }
        if (interfaceC623520OQx != null) {
            interfaceC623520OQx.LIZIZ("open_product_detail", null, true, MapsKt__MapsKt.mapOf(TuplesKt.to("click_area", str), TuplesKt.to("force_fullscreen", String.valueOf(z))), null, null);
        }
        LIZLLL(context, btmModel, promotionParams, interfaceC623520OQx, strLIZ, str);
        IDispatcherListener iDispatcherListener2 = this.LIZJ;
        if (iDispatcherListener2 != null) {
            iDispatcherListener2.afterOpenPromotionDetail();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x019b  */
    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final android.content.Context r34, final java.lang.String r35, final com.bytedance.android.ec.common.api.jump.model.PromotionParams r36, final com.bytedance.android.btm.api.model.BtmModel r37, X.InterfaceC623520OQx r38, final android.view.View r39, final kotlin.Pair r40) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher.LJII(android.content.Context, java.lang.String, com.bytedance.android.ec.common.api.jump.model.PromotionParams, com.bytedance.android.btm.api.model.BtmModel, X.0OQx, android.view.View, kotlin.Pair):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:13|(1:15)(1:39)|16|(1:18)(1:38)|19|(2:21|(1:23))(0)|(1:25)(1:37)|26|(1:30)|31|(1:35)|36|(2:149|40)|(31:42|(1:44)|147|45|155|46|141|(1:48)(1:49)|140|54|(15:(1:58)|69|(1:73)|74|(1:78)|79|(1:82)|83|(3:87|(2:90|88)|157)|(1:92)|93|(1:95)|96|(4:153|102|(6:105|145|106|160|159|103)|158)|111)(1:63)|64|(1:68)|69|(2:71|73)|74|(2:76|78)|79|(1:82)|83|(4:85|87|(1:88)|157)|(0)|93|(0)|96|(7:98|100|153|102|(1:103)|158|111)(6:100|153|102|(1:103)|158|111)|128|(2:130|(1:132)(2:138|139))(1:137)|(1:134)|135|136)|112|143|113|(2:(5:117|151|118|163|115)|162)|128|(0)(0)|(0)|135|136) */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02ca, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0261 A[Catch: JSONException -> 0x02cc, PHI: r0
      0x0261: PHI (r0v43 java.lang.String) = (r0v42 java.lang.String), (r0v50 java.lang.String) binds: [B:97:0x0259, B:99:0x025f] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {JSONException -> 0x02cc, blocks: (B:45:0x013f, B:54:0x016c, B:59:0x0174, B:61:0x017a, B:63:0x0182, B:64:0x018c, B:66:0x0192, B:68:0x019a, B:69:0x01a6, B:71:0x01ac, B:73:0x01b4, B:74:0x01b9, B:76:0x01bf, B:78:0x01c7, B:79:0x01d5, B:82:0x01e7, B:85:0x01f3, B:87:0x01f9, B:88:0x0200, B:90:0x0206, B:92:0x021d, B:93:0x022e, B:95:0x023c, B:96:0x0249, B:98:0x025b, B:111:0x029a, B:100:0x0261, B:110:0x0292, B:53:0x0162, B:112:0x02a6, B:102:0x0267, B:103:0x0273, B:105:0x0279, B:108:0x0288), top: B:147:0x013f, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0279 A[Catch: Exception -> 0x0291, TRY_LEAVE, TryCatch #6 {Exception -> 0x0291, blocks: (B:102:0x0267, B:103:0x0273, B:105:0x0279, B:108:0x0288, B:106:0x027f), top: B:153:0x0267, outer: #3, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ac A[Catch: JSONException -> 0x02cc, TryCatch #3 {JSONException -> 0x02cc, blocks: (B:45:0x013f, B:54:0x016c, B:59:0x0174, B:61:0x017a, B:63:0x0182, B:64:0x018c, B:66:0x0192, B:68:0x019a, B:69:0x01a6, B:71:0x01ac, B:73:0x01b4, B:74:0x01b9, B:76:0x01bf, B:78:0x01c7, B:79:0x01d5, B:82:0x01e7, B:85:0x01f3, B:87:0x01f9, B:88:0x0200, B:90:0x0206, B:92:0x021d, B:93:0x022e, B:95:0x023c, B:96:0x0249, B:98:0x025b, B:111:0x029a, B:100:0x0261, B:110:0x0292, B:53:0x0162, B:112:0x02a6, B:102:0x0267, B:103:0x0273, B:105:0x0279, B:108:0x0288), top: B:147:0x013f, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01bf A[Catch: JSONException -> 0x02cc, TryCatch #3 {JSONException -> 0x02cc, blocks: (B:45:0x013f, B:54:0x016c, B:59:0x0174, B:61:0x017a, B:63:0x0182, B:64:0x018c, B:66:0x0192, B:68:0x019a, B:69:0x01a6, B:71:0x01ac, B:73:0x01b4, B:74:0x01b9, B:76:0x01bf, B:78:0x01c7, B:79:0x01d5, B:82:0x01e7, B:85:0x01f3, B:87:0x01f9, B:88:0x0200, B:90:0x0206, B:92:0x021d, B:93:0x022e, B:95:0x023c, B:96:0x0249, B:98:0x025b, B:111:0x029a, B:100:0x0261, B:110:0x0292, B:53:0x0162, B:112:0x02a6, B:102:0x0267, B:103:0x0273, B:105:0x0279, B:108:0x0288), top: B:147:0x013f, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f3 A[Catch: JSONException -> 0x02cc, TRY_ENTER, TryCatch #3 {JSONException -> 0x02cc, blocks: (B:45:0x013f, B:54:0x016c, B:59:0x0174, B:61:0x017a, B:63:0x0182, B:64:0x018c, B:66:0x0192, B:68:0x019a, B:69:0x01a6, B:71:0x01ac, B:73:0x01b4, B:74:0x01b9, B:76:0x01bf, B:78:0x01c7, B:79:0x01d5, B:82:0x01e7, B:85:0x01f3, B:87:0x01f9, B:88:0x0200, B:90:0x0206, B:92:0x021d, B:93:0x022e, B:95:0x023c, B:96:0x0249, B:98:0x025b, B:111:0x029a, B:100:0x0261, B:110:0x0292, B:53:0x0162, B:112:0x02a6, B:102:0x0267, B:103:0x0273, B:105:0x0279, B:108:0x0288), top: B:147:0x013f, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0206 A[Catch: JSONException -> 0x02cc, LOOP:0: B:88:0x0200->B:90:0x0206, LOOP_END, TryCatch #3 {JSONException -> 0x02cc, blocks: (B:45:0x013f, B:54:0x016c, B:59:0x0174, B:61:0x017a, B:63:0x0182, B:64:0x018c, B:66:0x0192, B:68:0x019a, B:69:0x01a6, B:71:0x01ac, B:73:0x01b4, B:74:0x01b9, B:76:0x01bf, B:78:0x01c7, B:79:0x01d5, B:82:0x01e7, B:85:0x01f3, B:87:0x01f9, B:88:0x0200, B:90:0x0206, B:92:0x021d, B:93:0x022e, B:95:0x023c, B:96:0x0249, B:98:0x025b, B:111:0x029a, B:100:0x0261, B:110:0x0292, B:53:0x0162, B:112:0x02a6, B:102:0x0267, B:103:0x0273, B:105:0x0279, B:108:0x0288), top: B:147:0x013f, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x021d A[Catch: JSONException -> 0x02cc, TryCatch #3 {JSONException -> 0x02cc, blocks: (B:45:0x013f, B:54:0x016c, B:59:0x0174, B:61:0x017a, B:63:0x0182, B:64:0x018c, B:66:0x0192, B:68:0x019a, B:69:0x01a6, B:71:0x01ac, B:73:0x01b4, B:74:0x01b9, B:76:0x01bf, B:78:0x01c7, B:79:0x01d5, B:82:0x01e7, B:85:0x01f3, B:87:0x01f9, B:88:0x0200, B:90:0x0206, B:92:0x021d, B:93:0x022e, B:95:0x023c, B:96:0x0249, B:98:0x025b, B:111:0x029a, B:100:0x0261, B:110:0x0292, B:53:0x0162, B:112:0x02a6, B:102:0x0267, B:103:0x0273, B:105:0x0279, B:108:0x0288), top: B:147:0x013f, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x023c A[Catch: JSONException -> 0x02cc, TryCatch #3 {JSONException -> 0x02cc, blocks: (B:45:0x013f, B:54:0x016c, B:59:0x0174, B:61:0x017a, B:63:0x0182, B:64:0x018c, B:66:0x0192, B:68:0x019a, B:69:0x01a6, B:71:0x01ac, B:73:0x01b4, B:74:0x01b9, B:76:0x01bf, B:78:0x01c7, B:79:0x01d5, B:82:0x01e7, B:85:0x01f3, B:87:0x01f9, B:88:0x0200, B:90:0x0206, B:92:0x021d, B:93:0x022e, B:95:0x023c, B:96:0x0249, B:98:0x025b, B:111:0x029a, B:100:0x0261, B:110:0x0292, B:53:0x0162, B:112:0x02a6, B:102:0x0267, B:103:0x0273, B:105:0x0279, B:108:0x0288), top: B:147:0x013f, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x025b A[Catch: JSONException -> 0x02cc, TryCatch #3 {JSONException -> 0x02cc, blocks: (B:45:0x013f, B:54:0x016c, B:59:0x0174, B:61:0x017a, B:63:0x0182, B:64:0x018c, B:66:0x0192, B:68:0x019a, B:69:0x01a6, B:71:0x01ac, B:73:0x01b4, B:74:0x01b9, B:76:0x01bf, B:78:0x01c7, B:79:0x01d5, B:82:0x01e7, B:85:0x01f3, B:87:0x01f9, B:88:0x0200, B:90:0x0206, B:92:0x021d, B:93:0x022e, B:95:0x023c, B:96:0x0249, B:98:0x025b, B:111:0x029a, B:100:0x0261, B:110:0x0292, B:53:0x0162, B:112:0x02a6, B:102:0x0267, B:103:0x0273, B:105:0x0279, B:108:0x0288), top: B:147:0x013f, inners: #6 }] */
    /* JADX WARN: Type inference failed for: r0v32, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v79 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r25v1, types: [X.0DjD] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(final android.content.Context r41, final com.bytedance.android.ec.common.api.jump.model.PromotionParams r42, com.bytedance.android.ec.model.response.ECEditCartParams r43, final com.bytedance.android.ec.model.response.StepperActionType r44, final int r45, com.bytedance.android.btm.api.model.BtmModel r46, final com.bytedance.android.ec.common.api.AddCartListener r47) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher.LJIILJJIL(android.content.Context, com.bytedance.android.ec.common.api.jump.model.PromotionParams, com.bytedance.android.ec.model.response.ECEditCartParams, com.bytedance.android.ec.model.response.StepperActionType, int, com.bytedance.android.btm.api.model.BtmModel, com.bytedance.android.ec.common.api.AddCartListener):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJJLI(final android.content.Context r47, com.bytedance.android.ec.model.response.ECPromotionCheckResponse r48, final com.bytedance.android.ec.model.promotion.ECUIPromotion r49, final com.bytedance.android.ec.common.api.jump.model.PromotionParams r50, final com.bytedance.android.btm.api.model.BtmModel r51, final X.InterfaceC623520OQx r52, final android.view.View r53, final kotlin.Pair<java.lang.Integer, java.lang.Integer> r54) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher.LJIJJLI(android.content.Context, com.bytedance.android.ec.model.response.ECPromotionCheckResponse, com.bytedance.android.ec.model.promotion.ECUIPromotion, com.bytedance.android.ec.common.api.jump.model.PromotionParams, com.bytedance.android.btm.api.model.BtmModel, X.0OQx, android.view.View, kotlin.Pair):boolean");
    }

    public final void LJIJ(Context context, String str, int i, PromotionParams promotionParams, String str2, String str3, IChainMonitor iChainMonitor, BtmModel btmModel, InterfaceC623520OQx interfaceC623520OQx) {
        IECBuyNowService buyNowService;
        C0OXX c0oxxLIZIZ;
        IECBuyNowService buyNowService2;
        IECBuyNowService buyNowService3;
        String btm;
        C0OXX c0oxxLIZIZ2;
        final String roomId;
        final String authorId;
        final String secAuthorId;
        if (interfaceC623520OQx != null) {
            interfaceC623520OQx.LIZIZ("jump_to_order", null, true, null, null, null);
        }
        PromotionJumpDispatcher promotionJumpDispatcher = this;
        IDispatcherListener iDispatcherListener = promotionJumpDispatcher.LIZJ;
        if (iDispatcherListener != null) {
            iDispatcherListener.LIZJ(context, btmModel);
        }
        C0OP6 c0op6 = promotionParams.a;
        if (interfaceC623520OQx != null) {
            interfaceC623520OQx.LIZIZ("jump_to_order_inner", null, true, MapsKt__MapsKt.mapOf(TuplesKt.to("order_url", str3), TuplesKt.to("is_auto_coupon", String.valueOf(c0op6.isAutoApplyCoupon()))), null, null);
        }
        String requestForOriginBuyNow = null;
        if (c0op6.isAutoApplyCoupon()) {
            if (iChainMonitor != null) {
                iChainMonitor.addPoint(ChainPoint.AUTO_COUPON_START, Long.valueOf(System.currentTimeMillis()));
            }
            ALambdaS2S2700000_14 aLambdaS2S2700000_14 = new ALambdaS2S2700000_14(iChainMonitor, str3, promotionParams, str2, btmModel, promotionJumpDispatcher, c0op6, interfaceC623520OQx, context, 1);
            try {
                CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
                String strCreateDurationMonitor = commerceMonitorManager.createDurationMonitor(MonitorScenes.EC_SKU_COUPON_APPLY_API_DURATION, null);
                commerceMonitorManager.setCategory(strCreateDurationMonitor, Scene.SCENE_SERVICE, "live");
                commerceMonitorManager.setCategory(strCreateDurationMonitor, "type", "single");
                commerceMonitorManager.setCategory(strCreateDurationMonitor, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "coupon/apply/auto/");
                commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.API_DURATION, null);
                C0OP6 c0op62 = promotionParams.a;
                LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
                if (interfaceC623520OQx != null) {
                    interfaceC623520OQx.LIZIZ("req_apply_coupon", null, true, MapsKt__MapsKt.mapOf(TuplesKt.to("promotion_id", c0op62.getPromotionId()), TuplesKt.to("product_id", c0op62.getProductId()), TuplesKt.to("shop_id", c0op62.getShopId())), null, null);
                }
                if (liveRoomParams == null) {
                    roomId = null;
                    authorId = null;
                    secAuthorId = null;
                } else {
                    roomId = liveRoomParams.getRoomId();
                    authorId = liveRoomParams.getAuthorId();
                    secAuthorId = liveRoomParams.getSecAuthorId();
                    requestForOriginBuyNow = liveRoomParams.getEcomSceneId();
                }
                final String shopId = c0op62.getShopId();
                final String productId = c0op62.getProductId();
                final String promotionId = c0op62.getPromotionId();
                final String strValueOf = String.valueOf((int) (Float.parseFloat(c0op62.mo263getPrice()) * 100));
                String str4 = C0OY9.LIZ;
                final String str5 = requestForOriginBuyNow;
                Disposable disposableSubscribe = C0OY9.LIZIZ(C0OYD.LJJIII, new InterfaceC19884712kM<ECApplyCouponResponse>() { // from class: X.0OXd
                    @Override // X.InterfaceC19884712kM
                    public final C21386718g2<ECApplyCouponResponse> execute() {
                        String strLJFF;
                        FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                        C0OV6.LJJIJIL();
                        filterNullArrayList.add(C19884912kO.LIZ("price", strValueOf));
                        filterNullArrayList.add(C19884912kO.LIZ("product_id", productId));
                        filterNullArrayList.add(C19884912kO.LIZ("promotion_id", promotionId));
                        filterNullArrayList.add(C19884912kO.LIZ("shop_id", shopId));
                        filterNullArrayList.add(C19884912kO.LIZ("room_id", roomId));
                        filterNullArrayList.add(C19884912kO.LIZ("author_id", authorId));
                        filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", secAuthorId));
                        filterNullArrayList.add(C19884912kO.LIZ("ecom_scene_id", str5));
                        filterNullArrayList.add(C19884912kO.LIZ("author_open_id", authorId));
                        Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
                        if (C624970OWm.LJII()) {
                            strLJFF = C0OY9.LJFF(C0OYD.LJJIIJ, filterNullArrayList);
                        } else {
                            strLJFF = C0OY9.LJFF(C0OYD.LJJIII, filterNullArrayList);
                        }
                        return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, strLJFF, ECApplyCouponResponse.class), mapLIZ, null);
                    }
                }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS19S1400000_14(strCreateDurationMonitor, (String) context, (Context) promotionJumpDispatcher, (PromotionJumpDispatcher) interfaceC623520OQx, (InterfaceC623520OQx) aLambdaS2S2700000_14, (Function0<Unit>) 1), 16), new AConsumerS101S0100000_14((Function1) new ALambdaS19S1400000_14(strCreateDurationMonitor, (String) context, (Context) promotionJumpDispatcher, (PromotionJumpDispatcher) interfaceC623520OQx, (InterfaceC623520OQx) aLambdaS2S2700000_14, (Function0<Unit>) 2), 16));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C0OGU.LIZIZ(disposableSubscribe);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.h.pro25", "autapp1cou1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        } else {
            if (iChainMonitor != null) {
                IChainMonitor.DefaultImpls.addPoint$default(iChainMonitor, ChainPoint.CREATE_SCHEMA_START, null, 2, null);
            }
            IOrderSchema iOrderSchemaLIZ = C622200OLv.LIZ(str3, promotionParams, str2, btmModel, 0, 0);
            if (iOrderSchemaLIZ == null) {
                if (interfaceC623520OQx != null && (c0oxxLIZIZ2 = interfaceC623520OQx.LIZIZ("jump_to_order_inner", "schema_is_null", false, null, null, null)) != null) {
                    c0oxxLIZIZ2.LIZLLL(false);
                }
            } else {
                String productId2 = c0op6.getProductId();
                String str6 = "";
                if (productId2 == null) {
                    productId2 = "";
                }
                String promotionId2 = c0op6.getPromotionId();
                if (promotionId2 == null) {
                    promotionId2 = "";
                }
                String eventItemType = c0op6.getEventItemType();
                if (eventItemType != null) {
                    str6 = eventItemType;
                }
                List<PromotionBenefitLabel> benefitLabels = c0op6.getBenefitLabels();
                PromotionDetailSchemaHelper.LIZ.getClass();
                C336760D1z.LIZ(iOrderSchemaLIZ, productId2, promotionId2, str6, benefitLabels, PromotionDetailSchemaHelper.LIZ(promotionParams, "blank", false, null, 0));
                if (iChainMonitor != null) {
                    IChainMonitor.DefaultImpls.addPoint$default(iChainMonitor, ChainPoint.CREATE_SCHEMA_END, null, 2, null);
                }
                ECSdk eCSdk = ECSdk.INSTANCE;
                IEShoppingService iEShoppingService = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
                if (iEShoppingService != null && (buyNowService3 = iEShoppingService.getBuyNowService()) != null) {
                    if (btmModel != null) {
                        btm = btmModel.getBtm();
                    } else {
                        btm = null;
                    }
                    buyNowService3.reportEnterSubmitOrders(iOrderSchemaLIZ, btm);
                }
                if (iChainMonitor != null) {
                    iChainMonitor.checkSchema(iOrderSchemaLIZ);
                }
                if (iOrderSchemaLIZ.isNativeBuyNow()) {
                    IEShoppingService iEShoppingService2 = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
                    if (iEShoppingService2 != null && (buyNowService2 = iEShoppingService2.getBuyNowService()) != null) {
                        buyNowService2.openBuyNowPage(context, iOrderSchemaLIZ);
                    }
                    if (interfaceC623520OQx != null && (c0oxxLIZIZ = interfaceC623520OQx.LIZIZ("open_buy_now", null, true, null, null, null)) != null) {
                        c0oxxLIZIZ.LIZLLL(false);
                    }
                    if (i == 2) {
                        IEShoppingService iEShoppingService3 = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
                        if (iEShoppingService3 != null && (buyNowService = iEShoppingService3.getBuyNowService()) != null) {
                            requestForOriginBuyNow = buyNowService.getRequestForOriginBuyNow(iOrderSchemaLIZ);
                        }
                        promotionJumpDispatcher.LJI.LIZ(str, requestForOriginBuyNow);
                    }
                } else {
                    promotionJumpDispatcher = promotionJumpDispatcher;
                    promotionJumpDispatcher.LIZLLL(context, btmModel, promotionParams, interfaceC623520OQx, iOrderSchemaLIZ.formatToUrl(), str2);
                }
            }
        }
        IDispatcherListener iDispatcherListener2 = promotionJumpDispatcher.LIZJ;
        if (iDispatcherListener2 != null) {
            iDispatcherListener2.LIZLLL();
        }
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void clickStepperCart(final Context context, final PromotionParams promotionParams, String str, final BtmModel btmModel, final AddCartListener addCartListener, BtmItemBuilder btmItemBuilder, final View view, final StepperActionType stepperAction, int i, final int i2) {
        String str2;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(stepperAction, "stepperAction");
        if (context == null) {
            return;
        }
        int i3 = C0OSQ.LIZIZ[stepperAction.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                str2 = "list_card_subcart";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str2 = "list_card_addcart";
        }
        LJIIJJI(this, context, str2, null, new Function1<Boolean, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher.clickStepperCart.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                String roomId;
                int i4;
                if (bool.booleanValue()) {
                    C0OP6 c0op6 = promotionParams.a;
                    Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
                    final ECUIPromotion eCUIPromotion = (ECUIPromotion) c0op6;
                    LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
                    Lazy<C0OTT> lazy = LiveEventCenter.LIZIZ;
                    C0OTT c0ottLIZ = C0OOI.LIZ();
                    String roomUniqueKey = null;
                    if (liveRoomParams != null) {
                        roomId = liveRoomParams.getRoomId();
                        roomUniqueKey = liveRoomParams.getRoomUniqueKey();
                    } else {
                        roomId = null;
                    }
                    c0ottLIZ.sendEvent("product_click", new C623810OSa(roomId, roomUniqueKey, eCUIPromotion, 3));
                    int i5 = C359000Dvb.LIZ[stepperAction.ordinal()];
                    if (i5 != 1) {
                        if (i5 == 2) {
                            i4 = 5;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        i4 = 4;
                    }
                    PromotionJumpDispatcher promotionJumpDispatcher = this;
                    Context context2 = context;
                    PromotionParams promotionParams2 = promotionParams;
                    int i6 = i2;
                    boolean zIsFlash = eCUIPromotion.isFlash();
                    final BtmModel btmModel2 = btmModel;
                    final PromotionJumpDispatcher promotionJumpDispatcher2 = this;
                    final Context context3 = context;
                    final PromotionParams promotionParams3 = promotionParams;
                    final View view2 = view;
                    final StepperActionType stepperActionType = stepperAction;
                    final int i7 = i2;
                    final AddCartListener addCartListener2 = addCartListener;
                    promotionJumpDispatcher.LJIIL(context2, promotionParams2, i4, i6, 0, zIsFlash, -1, null, false, btmModel2, null, null, new Function1<ECPromotionCheckResponse, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher.clickStepperCart.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(ECPromotionCheckResponse eCPromotionCheckResponse) throws JSONException {
                            ECPromotionCheckResponse checkResp = eCPromotionCheckResponse;
                            Intrinsics.checkNotNullParameter(checkResp, "checkResp");
                            promotionJumpDispatcher2.LJIIIZ(checkResp, eCUIPromotion);
                            if (!promotionJumpDispatcher2.LJIJJLI(context3, checkResp, eCUIPromotion, promotionParams3, btmModel2, null, view2, null)) {
                                UltimateBuy ultimateBuy = checkResp.getUltimateBuy();
                                if (ultimateBuy != null) {
                                    ultimateBuy.getSkuParams();
                                }
                                if (eCUIPromotion.getSingleSku()) {
                                    ECEditCartParams editCartParams = checkResp.getEditCartParams();
                                    if (editCartParams != null) {
                                        promotionJumpDispatcher2.LJIILJJIL(context3, promotionParams3, editCartParams, stepperActionType, i7, btmModel2, addCartListener2);
                                    } else {
                                        StepperActionType stepperActionType2 = stepperActionType;
                                        Context context4 = context3;
                                        int i8 = C358990Dva.LIZ[stepperActionType2.ordinal()];
                                        if (i8 != 1) {
                                            if (i8 == 2) {
                                                UIUtils.displayToast(context4, PluginResourcesKt.string(context4, R.string.__res_0x7f112969));
                                            } else {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        } else {
                                            UIUtils.displayToast(context4, PluginResourcesKt.string(context4, R.string.__res_0x7f11270e));
                                        }
                                    }
                                } else {
                                    int i9 = C358990Dva.LIZ[stepperActionType.ordinal()];
                                    if (i9 != 1) {
                                        if (i9 == 2) {
                                            Context context5 = context3;
                                            UIUtils.displayToast(context5, PluginResourcesKt.string(context5, R.string.__res_0x7f112968));
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } else {
                                        promotionJumpDispatcher2.LJIJI(context3, "", 0, 1, promotionParams3, btmModel2, checkResp.getUltimateBuy(), null, null, null, null);
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x071b A[PHI: r78
      0x071b: PHI (r78v1 java.lang.Integer) = (r78v0 java.lang.Integer), (r78v7 java.lang.Integer) binds: [B:285:0x055e, B:290:0x0572] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0721 A[PHI: r62 r78
      0x0721: PHI (r62v1 java.lang.String) = (r62v0 java.lang.String), (r62v5 java.lang.String), (r62v5 java.lang.String) binds: [B:346:0x071d, B:293:0x057c, B:295:0x0582] A[DONT_GENERATE, DONT_INLINE]
      0x0721: PHI (r78v2 java.lang.Integer) = (r78v1 java.lang.Integer), (r78v6 java.lang.Integer), (r78v6 java.lang.Integer) binds: [B:346:0x071d, B:293:0x057c, B:295:0x0582] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0727 A[PHI: r62 r78 r124
      0x0727: PHI (r62v2 java.lang.String) = (r62v1 java.lang.String), (r62v4 java.lang.String), (r62v4 java.lang.String) binds: [B:349:0x0723, B:298:0x058c, B:300:0x0592] A[DONT_GENERATE, DONT_INLINE]
      0x0727: PHI (r78v3 java.lang.Integer) = (r78v2 java.lang.Integer), (r78v5 java.lang.Integer), (r78v5 java.lang.Integer) binds: [B:349:0x0723, B:298:0x058c, B:300:0x0592] A[DONT_GENERATE, DONT_INLINE]
      0x0727: PHI (r124v1 java.lang.String) = (r124v0 java.lang.String), (r124v4 java.lang.String), (r124v4 java.lang.String) binds: [B:349:0x0723, B:298:0x058c, B:300:0x0592] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0731 A[PHI: r2
      0x0731: PHI (r2v25 int) = (r2v24 int), (r2v41 int), (r2v41 int) binds: [B:353:0x072d, B:281:0x0552, B:283:0x0558] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0746  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(android.content.Context r143, java.lang.String r144, int r145, int r146, com.bytedance.android.ec.common.api.jump.model.PromotionParams r147, com.bytedance.android.btm.api.model.BtmModel r148, com.bytedance.android.ec.model.response.UltimateBuy r149, android.view.View r150, kotlin.Pair<java.lang.Integer, java.lang.Integer> r151, X.InterfaceC623520OQx r152, com.bytedance.android.shopping.data.api.IChainMonitor r153) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher.LJIJI(android.content.Context, java.lang.String, int, int, com.bytedance.android.ec.common.api.jump.model.PromotionParams, com.bytedance.android.btm.api.model.BtmModel, com.bytedance.android.ec.model.response.UltimateBuy, android.view.View, kotlin.Pair, X.0OQx, com.bytedance.android.shopping.data.api.IChainMonitor):void");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher
    public final void LIZIZ(int i, int i2, int i3, Context context, BtmModel btmModel, AddCartListener addCartListener, PromotionParams promotionParams, C0A42 action, ILivePromotionCard iLivePromotionCard, InterfaceC623520OQx interfaceC623520OQx, Integer num, String clickArea) throws JSONException {
        C0OXX c0oxxLIZIZ;
        IECUserTrackerService iECUserTrackerService;
        IECUserTrackerMarketingService marketingService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(action, "action");
        if (interfaceC623520OQx != null) {
            interfaceC623520OQx.LIZ(promotionParams);
        }
        if (Intrinsics.areEqual(clickArea, "button") && (iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class)) != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
            marketingService.postAction("live_click_purchase", PostActionType.DO, "live");
        }
        IDispatcherListener iDispatcherListener = this.LIZJ;
        if (iDispatcherListener != null && iDispatcherListener.LJIIIZ(clickArea, btmModel)) {
            if (interfaceC623520OQx != null && (c0oxxLIZIZ = interfaceC623520OQx.LIZIZ("click_from_explain_card_enter_room", null, true, null, null, null)) != null) {
                c0oxxLIZIZ.LIZLLL(false);
                return;
            }
            return;
        }
        IDispatcherListener iDispatcherListener2 = this.LIZJ;
        if (iDispatcherListener2 != null) {
            iDispatcherListener2.LIZ(promotionParams, clickArea);
        }
        LJIILLIIL(i, i2, i3, context, btmModel, addCartListener, promotionParams, action, iLivePromotionCard, interfaceC623520OQx, num, clickArea);
        IDispatcherListener iDispatcherListener3 = this.LIZJ;
        if (iDispatcherListener3 != null) {
            iDispatcherListener3.LIZIZ(promotionParams, clickArea);
        }
        ECLiveEventHelper.LIZIZ = promotionParams;
        ECLiveEventHelper.LIZJ = this;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:86:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0240  */
    /* JADX WARN: Type inference failed for: r11v8, types: [X.0OSS] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(final int r33, final int r34, final int r35, final android.content.Context r36, final com.bytedance.android.btm.api.model.BtmModel r37, final com.bytedance.android.ec.common.api.AddCartListener r38, final com.bytedance.android.ec.common.api.jump.model.PromotionParams r39, X.C0A42 r40, final com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard r41, X.InterfaceC623520OQx r42, final java.lang.Integer r43, final java.lang.String r44) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher.LJIILLIIL(int, int, int, android.content.Context, com.bytedance.android.btm.api.model.BtmModel, com.bytedance.android.ec.common.api.AddCartListener, com.bytedance.android.ec.common.api.jump.model.PromotionParams, X.0A42, com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard, X.0OQx, java.lang.Integer, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIZILJ(final com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher r31, final android.content.Context r32, final java.lang.String r33, final java.lang.String r34, int r35, final com.bytedance.android.ec.common.api.jump.model.PromotionParams r36, final com.bytedance.android.ec.model.response.ECPromotionCheckResponse r37, com.bytedance.android.btm.api.model.BtmModel r38, android.view.View r39, kotlin.Pair r40, com.bytedance.android.shopping.data.api.IChainMonitor r41, X.InterfaceC623520OQx r42, int r43) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher.LJIIZILJ(com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher, android.content.Context, java.lang.String, java.lang.String, int, com.bytedance.android.ec.common.api.jump.model.PromotionParams, com.bytedance.android.ec.model.response.ECPromotionCheckResponse, com.bytedance.android.btm.api.model.BtmModel, android.view.View, kotlin.Pair, com.bytedance.android.shopping.data.api.IChainMonitor, X.0OQx, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0082 A[PHI: r21
      0x0082: PHI (r21v4 java.util.Map<java.lang.String, java.lang.String>) = (r21v0 java.util.Map<java.lang.String, java.lang.String>), (r21v5 java.util.Map<java.lang.String, java.lang.String>) binds: [B:57:0x01e5, B:15:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01df  */
    /* JADX WARN: Type inference failed for: r27v0, types: [X.0OSA] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(final android.content.Context r40, final com.bytedance.android.ec.common.api.jump.model.PromotionParams r41, int r42, int r43, int r44, boolean r45, int r46, java.lang.String r47, boolean r48, final com.bytedance.android.btm.api.model.BtmModel r49, final java.lang.String r50, final X.InterfaceC623520OQx r51, final kotlin.jvm.functions.Function1<? super com.bytedance.android.ec.model.response.ECPromotionCheckResponse, kotlin.Unit> r52) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher.LJIIL(android.content.Context, com.bytedance.android.ec.common.api.jump.model.PromotionParams, int, int, int, boolean, int, java.lang.String, boolean, com.bytedance.android.btm.api.model.BtmModel, java.lang.String, X.0OQx, kotlin.jvm.functions.Function1):void");
    }
}
