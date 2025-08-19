package kotlin.jvm.internal;

import X.C0OGU;
import X.C0OM5;
import X.C0OP6;
import X.C0OQA;
import X.C0OV6;
import X.C0OWG;
import X.C0OWH;
import X.C0OY9;
import X.C1490130ols;
import X.C2344151Gig;
import X.C2346411GmK;
import X.C622090OLk;
import X.C624550OUw;
import Y.AConsumerS101S0100000_14;
import android.content.Context;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.common.api.card.type.FromType;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper;
import com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper$openOrder$2$1;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS53S2200000_14 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.util.Map] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS53S2200000_14 aLambdaS53S2200000_14, Object obj, Object obj2) {
        final String itemBtm;
        final Map<String, ? extends Map<String, String>> mapInvoke;
        final String ifClearModeValueWithIntroCardShow;
        ECRoomState eCRoomStateLJJJJZ;
        final ECUIPromotion uiPromotion = (ECUIPromotion) obj;
        final ILiveRoomInfo liveRoomInfo = (ILiveRoomInfo) obj2;
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        Intrinsics.checkNotNullParameter(liveRoomInfo, "liveRoomInfo");
        String str = aLambdaS53S2200000_14.s1;
        if (Intrinsics.areEqual(str, "button")) {
            itemBtm = ((ExplainCardViewModel) aLambdaS53S2200000_14.l3).f.getButtonBtm();
        } else if (Intrinsics.areEqual(str, "matching_button")) {
            itemBtm = ((ExplainCardViewModel) aLambdaS53S2200000_14.l3).f.getMatchingBtm();
        } else {
            itemBtm = ((ExplainCardViewModel) aLambdaS53S2200000_14.l3).f.getItemBtm();
        }
        final String clickArea = aLambdaS53S2200000_14.s1;
        ExplainCardViewModel explainCardViewModel = (ExplainCardViewModel) aLambdaS53S2200000_14.l3;
        final boolean z = explainCardViewModel.q;
        final FromType fromType = explainCardViewModel.c;
        Function0<? extends Map<String, ? extends Map<String, String>>> function0 = explainCardViewModel.i;
        if (function0 != null) {
            mapInvoke = function0.invoke();
        } else {
            mapInvoke = null;
        }
        final BtmItemBuilder btmItemBuilder = (BtmItemBuilder) aLambdaS53S2200000_14.l2;
        final String str2 = aLambdaS53S2200000_14.s0;
        final C0OV6 roomContextController = ((ExplainCardViewModel) aLambdaS53S2200000_14.l3).g;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        String strRoomId = liveRoomInfo.roomId();
        if (fromType.isFromLive() && (eCRoomStateLJJJJZ = C2344151Gig.LIZJ(roomContextController, strRoomId).LJJJJZ()) != null) {
            eCRoomStateLJJJJZ.getItemType();
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (fromType.isFromLive()) {
            objectRef.element = Boolean.valueOf(C0OM5.LIZIZ(roomContextController, strRoomId));
            objectRef2.element = C0OM5.LIZJ(roomContextController, strRoomId);
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService == null || (ifClearModeValueWithIntroCardShow = iAdapterService.getIfClearModeValueWithIntroCardShow()) == null) {
                ifClearModeValueWithIntroCardShow = "0";
            }
        } else {
            ifClearModeValueWithIntroCardShow = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        C0OM5.LIZ("ExplainProductEntranceClickEvent", new Runnable() { // from class: X.0OQe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str3;
                C623360OQh c623360OQh = new C623360OQh(liveRoomInfo.broadcastId(), liveRoomInfo.roomId(), "live_popup_card", clickArea, roomContextController);
                c623360OQh.LJIIL(uiPromotion.getPromotionId(), uiPromotion.getEventItemType(), uiPromotion.getProductId(), uiPromotion.getEventParams(), uiPromotion.getExtraEventParams());
                c623360OQh.LIZLLL("label_name", uiPromotion.getTrackLabelName());
                c623360OQh.LIZIZ(z ? 1 : 0, "has_flash_notice");
                String labelNameLive = uiPromotion.getLabelNameLive();
                Intrinsics.checkNotNullExpressionValue(labelNameLive, "getLabelNameLive(...)");
                c623360OQh.LIZLLL("label_name_live", labelNameLive);
                c623360OQh.LIZLLL("base_verified_category", uiPromotion.getBaseVerifiedCategory());
                BtmItemBuilder btmItemBuilder2 = btmItemBuilder;
                if (btmItemBuilder2 != null) {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilderCopy = btmItemBuilder2.copy();
                    btmItemBuilderCopy.setEnterPage(false);
                    c623360OQh.LIZLLL("btm_id", btmSDK.createBtmId(btmItemBuilderCopy.build()));
                }
                c623360OQh.LJIIJ(str2);
                if (fromType.isFromLive()) {
                    Boolean bool = objectRef.element;
                    if (bool != null) {
                        C0OV6 c0ov6 = roomContextController;
                        if (bool.booleanValue()) {
                            str3 = "0";
                        } else {
                            str3 = ProfileManager.VERSION;
                        }
                        c623360OQh.LIZLLL("screen_type", str3);
                        c623360OQh.LIZLLL("is_preview", String.valueOf(c0ov6.LJIL()));
                    }
                    c623360OQh.LJIIJJI(objectRef2.element);
                    if (roomContextController.LJIL()) {
                        roomContextController.LJIILJJIL().sendLogger("livesdk_preview_guide_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("module_name", "ecommerce_info_card")));
                    }
                }
                String str4 = ifClearModeValueWithIntroCardShow;
                if (!c623360OQh.LIZJ.LJI("if_clear_mode").booleanValue()) {
                    c623360OQh.LIZLLL("if_clear_mode", str4);
                }
                c623360OQh.LJIIIZ(mapInvoke);
                c623360OQh.LJIIIIZZ(itemBtm, str2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS53S2200000_14 aLambdaS53S2200000_14, Object obj, Object obj2) {
        C0OP6 c0op6;
        final String promotionId;
        LiveRoomParams liveRoomParams;
        PageParams pageParams;
        C622090OLk c622090OLk;
        EcomEntranceForm ecomEntranceForm;
        String authorId;
        String secAuthorId;
        String roomId;
        String roomUniqueKey;
        String value;
        Map<String, String> map;
        Map<String, String> mapEmptyMap;
        String str;
        String str2;
        String ecomSceneId;
        final boolean z;
        int iLIZ;
        PromotionParams promotionParams;
        JSONObject entranceInfo;
        String displayRoomId;
        final Context context = (Context) obj;
        C2346411GmK ecContext = (C2346411GmK) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        PromotionParams promotionParams2 = ECLiveEventHelper.LIZIZ;
        if (promotionParams2 != null && (c0op6 = promotionParams2.a) != null && (promotionId = c0op6.getPromotionId()) != null) {
            C624550OUw c624550OUw = new C624550OUw(ecContext, ControllerCenter.LIZLLL(null, null));
            PromotionParams promotionParams3 = ECLiveEventHelper.LIZIZ;
            if (promotionParams3 != null) {
                liveRoomParams = (LiveRoomParams) promotionParams3.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
            } else {
                liveRoomParams = null;
            }
            PromotionParams promotionParams4 = ECLiveEventHelper.LIZIZ;
            if (promotionParams4 != null) {
                pageParams = (PageParams) promotionParams4.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
            } else {
                pageParams = null;
            }
            PromotionParams promotionParams5 = ECLiveEventHelper.LIZIZ;
            if (promotionParams5 != null) {
                c622090OLk = (C622090OLk) promotionParams5.getParamsModel(Reflection.getOrCreateKotlinClass(C622090OLk.class));
            } else {
                c622090OLk = null;
            }
            if (pageParams != null) {
                ecomEntranceForm = pageParams.getEcomEntranceForm();
            } else {
                ecomEntranceForm = null;
            }
            if (liveRoomParams != null) {
                authorId = liveRoomParams.getAuthorId();
            } else {
                authorId = null;
            }
            String str3 = "";
            if (authorId == null) {
                authorId = "";
            }
            if (liveRoomParams == null || (secAuthorId = liveRoomParams.getSecAuthorId()) == null) {
                secAuthorId = "";
            }
            if (liveRoomParams == null || (roomId = liveRoomParams.getRoomId()) == null) {
                roomId = "";
            }
            if (liveRoomParams == null || (roomUniqueKey = liveRoomParams.getRoomUniqueKey()) == null) {
                roomUniqueKey = "";
            }
            if (liveRoomParams != null && (displayRoomId = liveRoomParams.getDisplayRoomId()) != null) {
                str3 = displayRoomId;
            }
            ECEventUtilsV2 eCEventUtilsV2 = ECEventUtilsV2.LIZ;
            if (ecomEntranceForm != null) {
                value = ecomEntranceForm.getValue();
            } else {
                value = null;
            }
            PromotionParams promotionParams6 = ECLiveEventHelper.LIZIZ;
            if (promotionParams6 != null && (entranceInfo = promotionParams6.getEntranceInfo()) != null) {
                map = StringExtensionsKt.toMap(entranceInfo);
            } else {
                map = null;
            }
            if (liveRoomParams == null || (mapEmptyMap = liveRoomParams.getEcomLiveParamsEventParams()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            if (c622090OLk != null) {
                str = c622090OLk.a;
                str2 = c622090OLk.b;
            } else {
                str = null;
                str2 = null;
            }
            if (liveRoomParams != null) {
                ecomSceneId = liveRoomParams.getEcomSceneId();
            } else {
                ecomSceneId = null;
            }
            eCEventUtilsV2.getClass();
            String strLIZIZ = ECEventUtilsV2.LIZIZ(value, str, str2, ecomSceneId, map, mapEmptyMap);
            if (ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2() && (promotionParams = ECLiveEventHelper.LIZIZ) != null && promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(C622090OLk.class)) != null) {
                z = true;
            } else {
                z = false;
            }
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1490130ols(null, promotionId, null, 5));
            String strRoomId = c624550OUw.roomId();
            String strLIZ = c624550OUw.LIZ();
            C0OWG c0owgLJLIIIL = ControllerCenter.LJIIIIZZ(strRoomId, strLIZ).LJLIIIL();
            if (c0owgLJLIIIL != null && c0owgLJLIIIL.isDialogShowing()) {
                iLIZ = C0OWH.LIZ(strRoomId, strLIZ);
            } else {
                iLIZ = 73;
            }
            Observable observableObserveOn = C0OY9.LJIIIIZZ(32, RangesKt___RangesKt.coerceIn(iLIZ, 0, 100), authorId, secAuthorId, roomId, roomUniqueKey, str3, strLIZIZ, null, null, listListOf, null, z).observeOn(AndroidSchedulers.mainThread());
            final String str4 = aLambdaS53S2200000_14.s1;
            final String str5 = aLambdaS53S2200000_14.s0;
            final ECLiveEventHelper$openOrder$2$1 eCLiveEventHelper$openOrder$2$1 = (ECLiveEventHelper$openOrder$2$1) aLambdaS53S2200000_14.l3;
            final JSONObject jSONObject = (JSONObject) aLambdaS53S2200000_14.l2;
            Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS101S0100000_14((Function1) new Function1<C0OQA, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper$openOrder$2$1$onReceiveJsEvent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:71:0x017a  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C0OQA r23) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 384
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper$openOrder$2$1$onReceiveJsEvent$1$1.invoke(java.lang.Object):java.lang.Object");
                }
            }, 25), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(91), 25));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C0OGU.LIZIZ(disposableSubscribe);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S2200000_14(String str, String str2, ECLiveEventHelper$openOrder$2$1 eCLiveEventHelper$openOrder$2$1, JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = eCLiveEventHelper$openOrder$2$1;
        this.l2 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S2200000_14(String str, ExplainCardViewModel explainCardViewModel, BtmItemBuilder btmItemBuilder, String str2, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.l3 = explainCardViewModel;
        this.l2 = btmItemBuilder;
        this.s0 = str2;
    }
}
