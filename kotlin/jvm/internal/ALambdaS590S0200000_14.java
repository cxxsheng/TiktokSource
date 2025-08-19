package kotlin.jvm.internal;

import X.C0A42;
import X.C0NL6;
import X.C0NPE;
import X.C0OIQ;
import X.C0OIR;
import X.C0ONW;
import X.C0OP6;
import X.C0OXX;
import X.C1365450lWm;
import X.C2346411GmK;
import X.C291470BNu;
import X.C597400NOl;
import X.C597640NPj;
import X.C621580OJl;
import X.C621730OKa;
import X.C622630ONm;
import X.C622680ONr;
import X.InterfaceC1162704Zy;
import X.InterfaceC622650ONo;
import X.InterfaceC623520OQx;
import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.strategy.IStrategyService;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.iron.helper.IronAiClientPreloadPdpController;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.ECFlagShipReputationView;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemBottomModule;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2$containerAbility$1$eventAction$1;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardBottomComponent;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardBottomComponent$updateProductBottom$1$btm$1;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardBottomComponent$updateProductBottom$2$btm$1;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.PromotionCardProductRefreshHandler;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS590S0200000_14 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS590S0200000_14(C597400NOl c597400NOl, C597400NOl c597400NOl2, C0NL6<? extends C0NPE> c0nl6) {
        super(2);
        this.$t = c0nl6;
        this.l1 = c597400NOl;
        this.l0 = c597400NOl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS590S0200000_14(C0ONW c0onw, PromotionCardImageComponent promotionCardImageComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0onw;
        this.l1 = promotionCardImageComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS590S0200000_14(Context context, ExplainCardViewModel explainCardViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
        this.l1 = explainCardViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS590S0200000_14(ExplainCardViewModel explainCardViewModel, ExplainCardWidgetController explainCardWidgetController, int i) {
        super(2);
        this.$t = i;
        this.l0 = explainCardViewModel;
        this.l1 = explainCardWidgetController;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS590S0200000_14(ListItemBottomModule listItemBottomModule, ECUIPromotion eCUIPromotion, int i) {
        super(2);
        this.$t = i;
        this.l1 = listItemBottomModule;
        this.l0 = eCUIPromotion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS590S0200000_14(JSONObject jSONObject, ECBaseBridgeMethod.IReturn iReturn, int i) {
        super(2);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = iReturn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS590S0200000_14(ECFlagShipReputationView eCFlagShipReputationView, C0OIQ c0oiq, int i) {
        super(2);
        this.$t = i;
        this.l1 = eCFlagShipReputationView;
        this.l0 = c0oiq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS590S0200000_14 aLambdaS590S0200000_14, Object obj, Object obj2) {
        Context context = (Context) obj;
        String schema = (String) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        String strOptString = ((JSONObject) aLambdaS590S0200000_14.l1).optString("needActionParamsType");
        if (strOptString == null) {
            strOptString = "recommend_info_basic";
        }
        C621730OKa.LIZ(context, null, null, schema, strOptString, null, null, null, null, 480);
        ((ECBaseBridgeMethod.IReturn) aLambdaS590S0200000_14.l0).onSuccess(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS590S0200000_14 aLambdaS590S0200000_14, Object obj, Object obj2) {
        IPromotionJumpDispatcher jumpHelper = (IPromotionJumpDispatcher) obj;
        ECUIPromotion promotion = (ECUIPromotion) obj2;
        Intrinsics.checkNotNullParameter(jumpHelper, "jumpHelper");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        ECLogService.INSTANCE.tag("BottomRightCardManager").i("start preload");
        jumpHelper.preloadPromotionDetail((Context) aLambdaS590S0200000_14.l0, ((ExplainCardViewModel) aLambdaS590S0200000_14.l1).al1(promotion), "blank", ECDisplayUtils.LIZJ((Context) aLambdaS590S0200000_14.l0), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS590S0200000_14 aLambdaS590S0200000_14, Object obj, Object obj2) {
        IPromotionJumpDispatcher jumpHelper = (IPromotionJumpDispatcher) obj;
        ECUIPromotion promotion = (ECUIPromotion) obj2;
        Intrinsics.checkNotNullParameter(jumpHelper, "jumpHelper");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        ECLogService.INSTANCE.tag("RelatedCardWidgetController").i("start preload");
        jumpHelper.preloadPromotionDetail((Context) aLambdaS590S0200000_14.l0, ((ExplainCardViewModel) aLambdaS590S0200000_14.l1).al1(promotion), "blank", ECDisplayUtils.LIZJ((Context) aLambdaS590S0200000_14.l0), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS590S0200000_14 aLambdaS590S0200000_14, Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        Map<String, String> map = (Map) obj2;
        C597640NPj c597640NPj = ((C597400NOl) aLambdaS590S0200000_14.l1).LIZIZ.get((C0NL6) aLambdaS590S0200000_14.l0);
        if (c597640NPj != null) {
            c597640NPj.LIZIZ = jLongValue;
        }
        C597640NPj c597640NPj2 = ((C597400NOl) aLambdaS590S0200000_14.l1).LIZIZ.get((C0NL6) aLambdaS590S0200000_14.l0);
        if (c597640NPj2 != null) {
            c597640NPj2.LIZLLL = map;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS590S0200000_14 aLambdaS590S0200000_14, Object obj, Object obj2) {
        InterfaceC623520OQx interfaceC623520OQx;
        C0OXX c0oxxLIZIZ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (!zBooleanValue && (interfaceC623520OQx = (InterfaceC623520OQx) aLambdaS590S0200000_14.l1) != null && (c0oxxLIZIZ = interfaceC623520OQx.LIZIZ("check_login_result", "check_login_not_confirm", false, null, null, null)) != null) {
            c0oxxLIZIZ.LIZLLL(false);
        }
        ((Function1) aLambdaS590S0200000_14.l0).invoke(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS590S0200000_14 aLambdaS590S0200000_14, Object obj, Object obj2) {
        int iLIZJ;
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((ECFlagShipReputationView) aLambdaS590S0200000_14.l1).a.getLayoutParams().width = iIntValue;
        ECDraweeView eCDraweeView = ((ECFlagShipReputationView) aLambdaS590S0200000_14.l1).b;
        C0OIR c0oir = ((C0OIQ) aLambdaS590S0200000_14.l0).LJFF;
        if (c0oir != null) {
            iLIZJ = UtilityKotlinExtentionsKt.LIZJ(Long.valueOf(c0oir.LJFF));
        } else {
            iLIZJ = 0;
        }
        C291470BNu.LJ(eCDraweeView, iLIZJ + iIntValue);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS590S0200000_14(IronAiClientPreloadPdpController ironAiClientPreloadPdpController, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = ironAiClientPreloadPdpController;
        this.l0 = context;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS590S0200000_14 aLambdaS590S0200000_14, Object obj, Object obj2) {
        IPromotionJumpDispatcher newJumpHelper = (IPromotionJumpDispatcher) obj;
        C0OP6 uiPromotion = (C0OP6) obj2;
        Intrinsics.checkNotNullParameter(newJumpHelper, "newJumpHelper");
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        ECLogService.INSTANCE.tag("IronAiClientPreloadPdpController").i("start preload");
        AbsBaseParams absBaseParams = ((IronAiClientPreloadPdpController) aLambdaS590S0200000_14.l1).LIZJ;
        if (absBaseParams == null) {
            absBaseParams = BaseParams.INSTANCE;
        }
        newJumpHelper.preloadPromotionDetail((Context) aLambdaS590S0200000_14.l0, (PromotionParams) absBaseParams.buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory(uiPromotion)), "blank", ECDisplayUtils.LIZJ((Context) aLambdaS590S0200000_14.l0), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS590S0200000_14 aLambdaS590S0200000_14, Object obj, Object obj2) {
        InterfaceC1162704Zy<ECUIPromotion> interfaceC1162704ZyHl1;
        InterfaceC1162704Zy<ECUIPromotion> interfaceC1162704ZyHl12;
        ECUIPromotion newPromotion = (ECUIPromotion) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(newPromotion, "newPromotion");
        if (((PromotionCardProductRefreshHandler) aLambdaS590S0200000_14.l1).LIZJ.LJII().LJIL()) {
            C2346411GmK c2346411GmKLJIILLIIL = ((PromotionCardProductRefreshHandler) aLambdaS590S0200000_14.l1).LIZJ.LJII().LJIILLIIL();
            if (c2346411GmKLJIILLIIL != null && (interfaceC1162704ZyHl12 = c2346411GmKLJIILLIIL.hl1()) != null) {
                interfaceC1162704ZyHl12.setValue(newPromotion);
            }
        } else {
            C2346411GmK c2346411GmKLJIILLIIL2 = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
            if (c2346411GmKLJIILLIIL2 != null && (interfaceC1162704ZyHl1 = c2346411GmKLJIILLIIL2.hl1()) != null) {
                interfaceC1162704ZyHl1.setValue(newPromotion);
            }
        }
        ((Function2) aLambdaS590S0200000_14.l0).invoke(newPromotion, Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS590S0200000_14 aLambdaS590S0200000_14, Object obj, Object obj2) {
        String strAppendIndexIfInList;
        IPromotionJumpDispatcher iPromotionJumpDispatcher;
        LivePromotionCardArgument.BtmInfo btmInfo;
        View view = (View) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        LivePromotionCardArgs livePromotionCardArgs = ((ListItemBottomModule) aLambdaS590S0200000_14.l1).b;
        C621580OJl c621580OJl = null;
        if (livePromotionCardArgs != null && (btmInfo = livePromotionCardArgs.getBtmInfo()) != null) {
            strAppendIndexIfInList = btmInfo.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemBottomModule$updateProductBottom$1$3$btm$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj3) {
                    return ((LivePromotionCardArgument.BtmInfo) obj3).getMatchingBtm();
                }
            }, ((ECUIPromotion) aLambdaS590S0200000_14.l0).getIronIndex());
        } else {
            strAppendIndexIfInList = null;
        }
        ListItemBottomModule listItemBottomModule = (ListItemBottomModule) aLambdaS590S0200000_14.l1;
        LivePromotionCardArgs livePromotionCardArgs2 = listItemBottomModule.b;
        if (livePromotionCardArgs2 != null && (iPromotionJumpDispatcher = livePromotionCardArgs2.LJI) != null) {
            C621580OJl c621580OJl2 = listItemBottomModule.a;
            if (c621580OJl2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promotionParams");
                c621580OJl2 = null;
            }
            livePromotionCardArgs2.LIZ(c621580OJl2, "matching_button", true, strAppendIndexIfInList, null, view);
            Context context = listItemBottomModule.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C621580OJl c621580OJl3 = listItemBottomModule.a;
            if (c621580OJl3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promotionParams");
            } else {
                c621580OJl = c621580OJl3;
            }
            iPromotionJumpDispatcher.LJII(context, "matching_button", c621580OJl.b, BtmUtilsKt.LIZLLL(PageFinder.via((View) listItemBottomModule), strAppendIndexIfInList), null, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS590S0200000_14 aLambdaS590S0200000_14, Object obj, Object obj2) {
        String strAppendIndexIfInList;
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ;
        LivePromotionCardArgument.BtmInfo btmInfo;
        int iIntValue = ((Number) obj).intValue();
        String type = (String) obj2;
        Intrinsics.checkNotNullParameter(type, "type");
        LivePromotionCardArgsV2 livePromotionCardArgsV2 = ((PromotionCardImageComponent) aLambdaS590S0200000_14.l1).a;
        if (livePromotionCardArgsV2 != null && (btmInfo = livePromotionCardArgsV2.getBtmInfo()) != null) {
            strAppendIndexIfInList = btmInfo.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent$inflateAuctionAtmosphereView$1$1$auctionAtmosphereBtmModel$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj3) {
                    return ((LivePromotionCardArgument.BtmInfo) obj3).LJIIJ;
                }
            }, iIntValue);
        } else {
            strAppendIndexIfInList = null;
        }
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) aLambdaS590S0200000_14.l0), strAppendIndexIfInList);
        InterfaceC622650ONo interfaceC622650ONo = ((PromotionCardImageComponent) aLambdaS590S0200000_14.l1).b;
        if (interfaceC622650ONo != null && (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ = interfaceC622650ONo.LIZIZ()) != null) {
            livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ.LJIIIIZZ(type, btmModelLIZLLL);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS590S0200000_14 r8, java.lang.Object r9, java.lang.Object r10) {
        /*
            java.lang.Number r9 = (java.lang.Number) r9
            long r3 = r9.longValue()
            java.lang.Number r10 = (java.lang.Number) r10
            long r1 = r10.longValue()
            java.lang.Object r0 = r8.l0
            X.0ONW r0 = (X.C0ONW) r0
            X.0OIG r0 = r0.LIZJ
            java.util.Map<com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName, com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig$Style> r5 = r0.a
            com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName r0 = com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName.ImageAreaStatusTag
            java.lang.Object r0 = r5.get(r0)
            com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig$Style r0 = (com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig.Style) r0
            if (r0 == 0) goto L6c
            com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig$Layout r0 = r0.getLayout()
            if (r0 == 0) goto L6c
            int r0 = r0.getHeight()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            int r0 = r5.intValue()
            if (r0 <= 0) goto L6c
            int r7 = r5.intValue()
        L36:
            r5 = 0
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L69
            float r6 = (float) r7
            float r5 = (float) r1
            float r6 = r6 / r5
            java.lang.Object r0 = r8.l1
            com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent r0 = (com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent) r0
            com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView r0 = r0.f
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            java.lang.Object r1 = r8.l1
            com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent r1 = (com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent) r1
            float r0 = (float) r3
            float r0 = r0 * r6
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r0)
            r2.width = r0
            float r5 = r5 * r6
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r0)
            r2.height = r0
            com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView r0 = r1.f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r2)
        L69:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6c:
            r7 = 19
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS590S0200000_14.invoke$8(kotlin.jvm.internal.ALambdaS590S0200000_14, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS590S0200000_14 aLambdaS590S0200000_14, Object obj, Object obj2) {
        IStrategyService strategyService;
        final View view = (View) obj;
        final Function0 onAnimEnd = (Function0) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        if (((ExplainCardViewModel) aLambdaS590S0200000_14.l0).j.getValue() == null) {
            onAnimEnd.invoke();
        } else if (((ExplainCardViewModel) aLambdaS590S0200000_14.l0).gl1()) {
            final ExplainCardWidgetController explainCardWidgetController = (ExplainCardWidgetController) aLambdaS590S0200000_14.l1;
            Runnable runnable = new Runnable() { // from class: X.0OWy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (explainCardWidgetController.LJII()) {
                        onAnimEnd.invoke();
                    } else {
                        C1365450lWm.LIZ(view, explainCardWidgetController.LJII, onAnimEnd);
                    }
                }
            };
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (strategyService = iAdapterService.getStrategyService()) != null) {
                strategyService.getDecision("ecom_disable_explain_card_anim", -1, new ALambdaS92S0400000_14(onAnimEnd, (Function0<Unit>) aLambdaS590S0200000_14.l1, (ExplainCardWidgetController) view, (View) runnable, (Runnable) 6), new ALambdaS845S0100000_14(runnable, 203));
            } else {
                runnable.run();
            }
        } else {
            C1365450lWm.LIZIZ(view, onAnimEnd);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS590S0200000_14(PromotionCardBottomComponent promotionCardBottomComponent, C622630ONm c622630ONm, int i) {
        super(2);
        this.$t = i;
        this.l1 = promotionCardBottomComponent;
        this.l0 = c622630ONm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS590S0200000_14 aLambdaS590S0200000_14, Object obj, Object obj2) {
        String strAppendIndexIfInList;
        C0OXX c0oxxLIZIZ;
        ILivePromotionCardContainerHandler containerHandler;
        InterfaceC623520OQx interfaceC623520OQxLJ;
        LivePromotionCardArgument.BtmInfo btmInfo;
        int i;
        View view = (View) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        LivePromotionCardArgsV2 livePromotionCardArgsV2 = ((PromotionCardBottomComponent) aLambdaS590S0200000_14.l1).b;
        C0OXX c0oxxLIZIZ2 = null;
        if (livePromotionCardArgsV2 != null && (btmInfo = livePromotionCardArgsV2.getBtmInfo()) != null) {
            PromotionCardBottomComponent$updateProductBottom$1$btm$1 promotionCardBottomComponent$updateProductBottom$1$btm$1 = new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardBottomComponent$updateProductBottom$1$btm$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj3) {
                    return ((LivePromotionCardArgument.BtmInfo) obj3).getMatchingBtm();
                }
            };
            C622680ONr c622680ONr = ((PromotionCardBottomComponent) aLambdaS590S0200000_14.l1).a;
            if (c622680ONr != null) {
                i = c622680ONr.LIZLLL;
            } else {
                i = 0;
            }
            strAppendIndexIfInList = btmInfo.appendIndexIfInList(promotionCardBottomComponent$updateProductBottom$1$btm$1, i);
        } else {
            strAppendIndexIfInList = null;
        }
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) aLambdaS590S0200000_14.l1), strAppendIndexIfInList);
        LivePromotionCardArgsV2 livePromotionCardArgsV22 = ((PromotionCardBottomComponent) aLambdaS590S0200000_14.l1).b;
        if (livePromotionCardArgsV22 != null && (containerHandler = livePromotionCardArgsV22.getContainerHandler()) != null && (interfaceC623520OQxLJ = containerHandler.LJ(btmModelLIZLLL)) != null) {
            c0oxxLIZIZ2 = interfaceC623520OQxLJ.LIZIZ("click_product_bottom", null, true, MapsKt__MapsKt.mapOf(TuplesKt.to("click_area", "product_bottom"), TuplesKt.to("extend_type", String.valueOf(((C622630ONm) aLambdaS590S0200000_14.l0).LJ()))), null, null);
        }
        InterfaceC622650ONo interfaceC622650ONo = ((PromotionCardBottomComponent) aLambdaS590S0200000_14.l1).c;
        if (interfaceC622650ONo != null) {
            interfaceC622650ONo.LIZLLL("matching_button", true, strAppendIndexIfInList, null, view);
        }
        C0A42 c0a42LIZ = ((C622630ONm) aLambdaS590S0200000_14.l0).LIZ();
        if (c0a42LIZ != null) {
            PromotionCardBottomComponent promotionCardBottomComponent = (PromotionCardBottomComponent) aLambdaS590S0200000_14.l1;
            if (c0oxxLIZIZ2 != null) {
                c0oxxLIZIZ2.LIZIZ("check_product_bottom", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", c0a42LIZ)), null, null);
            }
            InterfaceC622650ONo interfaceC622650ONo2 = promotionCardBottomComponent.c;
            if (interfaceC622650ONo2 != null) {
                interfaceC622650ONo2.LIZ("matching_button", null, c0a42LIZ, 0, 0, null, btmModelLIZLLL, c0oxxLIZIZ2);
            }
        } else if (c0oxxLIZIZ2 != null && (c0oxxLIZIZ = c0oxxLIZIZ2.LIZIZ("check_product_bottom", "action_is_null", false, null, null, null)) != null) {
            c0oxxLIZIZ.LIZLLL(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS590S0200000_14 aLambdaS590S0200000_14, Object obj, Object obj2) {
        String strAppendIndexIfInList;
        C0OXX c0oxxLIZIZ;
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ;
        ILivePromotionCardContainerHandler containerHandler;
        InterfaceC623520OQx interfaceC623520OQxLJ;
        LivePromotionCardArgument.BtmInfo btmInfo;
        int i;
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        LivePromotionCardArgsV2 livePromotionCardArgsV2 = ((PromotionCardBottomComponent) aLambdaS590S0200000_14.l1).b;
        C0OXX c0oxxLIZIZ2 = null;
        if (livePromotionCardArgsV2 != null && (btmInfo = livePromotionCardArgsV2.getBtmInfo()) != null) {
            PromotionCardBottomComponent$updateProductBottom$2$btm$1 promotionCardBottomComponent$updateProductBottom$2$btm$1 = new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardBottomComponent$updateProductBottom$2$btm$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj3) {
                    return ((LivePromotionCardArgument.BtmInfo) obj3).getGivenProductBtm();
                }
            };
            C622680ONr c622680ONr = ((PromotionCardBottomComponent) aLambdaS590S0200000_14.l1).a;
            if (c622680ONr != null) {
                i = c622680ONr.LIZLLL;
            } else {
                i = 0;
            }
            strAppendIndexIfInList = btmInfo.appendIndexIfInList(promotionCardBottomComponent$updateProductBottom$2$btm$1, i);
        } else {
            strAppendIndexIfInList = null;
        }
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) aLambdaS590S0200000_14.l1), strAppendIndexIfInList);
        LivePromotionCardArgsV2 livePromotionCardArgsV22 = ((PromotionCardBottomComponent) aLambdaS590S0200000_14.l1).b;
        if (livePromotionCardArgsV22 != null && (containerHandler = livePromotionCardArgsV22.getContainerHandler()) != null && (interfaceC623520OQxLJ = containerHandler.LJ(btmModelLIZLLL)) != null) {
            c0oxxLIZIZ2 = interfaceC623520OQxLJ.LIZIZ("click_product_bottom", null, true, MapsKt__MapsKt.mapOf(TuplesKt.to("click_area", "product_bottom"), TuplesKt.to("extend_type", String.valueOf(((C622630ONm) aLambdaS590S0200000_14.l0).LJ()))), null, null);
        }
        InterfaceC622650ONo interfaceC622650ONo = ((PromotionCardBottomComponent) aLambdaS590S0200000_14.l1).c;
        if (interfaceC622650ONo != null && (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ = interfaceC622650ONo.LIZIZ()) != null) {
            livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ.LIZIZ(iIntValue);
        }
        C0A42 c0a42LIZ = ((C622630ONm) aLambdaS590S0200000_14.l0).LIZ();
        if (c0a42LIZ != null) {
            PromotionCardBottomComponent promotionCardBottomComponent = (PromotionCardBottomComponent) aLambdaS590S0200000_14.l1;
            if (c0oxxLIZIZ2 != null) {
                c0oxxLIZIZ2.LIZIZ("check_product_bottom", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", c0a42LIZ)), null, null);
            }
            InterfaceC622650ONo interfaceC622650ONo2 = promotionCardBottomComponent.c;
            if (interfaceC622650ONo2 != null) {
                interfaceC622650ONo2.LIZ("matching_button", null, c0a42LIZ, 0, 0, null, btmModelLIZLLL, c0oxxLIZIZ2);
            }
        } else if (c0oxxLIZIZ2 != null && (c0oxxLIZIZ = c0oxxLIZIZ2.LIZIZ("check_product_bottom", "action_is_null", false, null, null, null)) != null) {
            c0oxxLIZIZ.LIZLLL(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS590S0200000_14(PromotionCardProductRefreshHandler promotionCardProductRefreshHandler, PromotionCardProductRefreshHandler promotionCardProductRefreshHandler2, Function2<? super ECUIPromotion, ? super Integer, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = promotionCardProductRefreshHandler;
        this.l0 = promotionCardProductRefreshHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS590S0200000_14(PromotionCardImageComponent promotionCardImageComponent, AuctionHotAtmosphereView auctionHotAtmosphereView, int i) {
        super(2);
        this.$t = i;
        this.l1 = promotionCardImageComponent;
        this.l0 = auctionHotAtmosphereView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS590S0200000_14(InterfaceC623520OQx interfaceC623520OQx, InterfaceC623520OQx interfaceC623520OQx2, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = interfaceC623520OQx;
        this.l0 = interfaceC623520OQx2;
    }
}
