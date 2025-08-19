package kotlin.jvm.internal;

import X.C0OP6;
import X.C0OXX;
import X.C336760D1z;
import X.C622130OLo;
import X.C622200OLv;
import X.InterfaceC623520OQx;
import android.content.Context;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionDetailSchemaHelper;
import com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public class ALambdaS2S2700000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2700000_14 aLambdaS2S2700000_14) {
        EcomEntranceForm ecomEntranceForm;
        String value;
        String authorId;
        String groupId;
        PageParams pageParams = (PageParams) aLambdaS2S2700000_14.l6;
        String roomId = null;
        if (pageParams != null) {
            ecomEntranceForm = pageParams.getEcomEntranceForm();
        } else {
            ecomEntranceForm = null;
        }
        String str = aLambdaS2S2700000_14.s1;
        Pair[] pairArr = new Pair[4];
        if (ecomEntranceForm != null) {
            value = ecomEntranceForm.getValue();
        } else {
            value = null;
        }
        pairArr[0] = new Pair("ecom_entrance_form", value);
        LiveRoomParams liveRoomParams = (LiveRoomParams) aLambdaS2S2700000_14.l5;
        if (liveRoomParams != null) {
            authorId = liveRoomParams.getAuthorId();
        } else {
            authorId = null;
        }
        pairArr[1] = new Pair("author_id", authorId);
        LiveRoomParams liveRoomParams2 = (LiveRoomParams) aLambdaS2S2700000_14.l5;
        if (liveRoomParams2 != null) {
            groupId = liveRoomParams2.getGroupId();
        } else {
            groupId = null;
        }
        pairArr[2] = new Pair("group_id", groupId);
        LiveRoomParams liveRoomParams3 = (LiveRoomParams) aLambdaS2S2700000_14.l5;
        if (liveRoomParams3 != null) {
            roomId = liveRoomParams3.getRoomId();
        }
        pairArr[3] = new Pair("room_id", roomId);
        String strLJIJJLI = C622130OLo.LJIJJLI(str, "meta_param", pairArr);
        PromotionJumpDispatcher promotionJumpDispatcher = (PromotionJumpDispatcher) aLambdaS2S2700000_14.l8;
        Context context = (Context) aLambdaS2S2700000_14.l4;
        Intrinsics.checkNotNull(strLJIJJLI);
        promotionJumpDispatcher.LIZLLL(context, (BtmModel) aLambdaS2S2700000_14.l3, (PromotionParams) aLambdaS2S2700000_14.l7, (InterfaceC623520OQx) aLambdaS2S2700000_14.l2, strLJIJJLI, aLambdaS2S2700000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2700000_14 aLambdaS2S2700000_14) {
        IECBuyNowService buyNowService;
        C0OXX c0oxxLIZIZ;
        IECBuyNowService buyNowService2;
        C0OXX c0oxxLIZIZ2;
        IChainMonitor iChainMonitor = (IChainMonitor) aLambdaS2S2700000_14.l4;
        if (iChainMonitor != null) {
            iChainMonitor.addPoint(ChainPoint.AUTO_COUPON_END, Long.valueOf(System.currentTimeMillis()));
        }
        IChainMonitor iChainMonitor2 = (IChainMonitor) aLambdaS2S2700000_14.l4;
        String btm = null;
        if (iChainMonitor2 != null) {
            IChainMonitor.DefaultImpls.addPoint$default(iChainMonitor2, ChainPoint.DELAY_START, null, 2, null);
        }
        IChainMonitor iChainMonitor3 = (IChainMonitor) aLambdaS2S2700000_14.l4;
        if (iChainMonitor3 != null) {
            IChainMonitor.DefaultImpls.addPoint$default(iChainMonitor3, ChainPoint.DELAY_END, null, 2, null);
        }
        IChainMonitor iChainMonitor4 = (IChainMonitor) aLambdaS2S2700000_14.l4;
        if (iChainMonitor4 != null) {
            IChainMonitor.DefaultImpls.addPoint$default(iChainMonitor4, ChainPoint.CREATE_SCHEMA_START, null, 2, null);
        }
        IOrderSchema iOrderSchemaLIZ = C622200OLv.LIZ(aLambdaS2S2700000_14.s1, (PromotionParams) aLambdaS2S2700000_14.l7, aLambdaS2S2700000_14.s0, (BtmModel) aLambdaS2S2700000_14.l3, 0, 0);
        if (iOrderSchemaLIZ == null) {
            InterfaceC623520OQx interfaceC623520OQx = (InterfaceC623520OQx) aLambdaS2S2700000_14.l2;
            if (interfaceC623520OQx != null && (c0oxxLIZIZ2 = interfaceC623520OQx.LIZIZ("jump_to_order_inner", "schema_is_null", false, null, null, null)) != null) {
                c0oxxLIZIZ2.LIZLLL(false);
            }
        } else {
            String productId = ((C0OP6) aLambdaS2S2700000_14.l6).getProductId();
            String str = "";
            if (productId == null) {
                productId = "";
            }
            String promotionId = ((C0OP6) aLambdaS2S2700000_14.l6).getPromotionId();
            if (promotionId == null) {
                promotionId = "";
            }
            String eventItemType = ((C0OP6) aLambdaS2S2700000_14.l6).getEventItemType();
            if (eventItemType != null) {
                str = eventItemType;
            }
            List<PromotionBenefitLabel> benefitLabels = ((C0OP6) aLambdaS2S2700000_14.l6).getBenefitLabels();
            PromotionDetailSchemaHelper promotionDetailSchemaHelper = PromotionDetailSchemaHelper.LIZ;
            PromotionParams promotionParams = (PromotionParams) aLambdaS2S2700000_14.l7;
            promotionDetailSchemaHelper.getClass();
            C336760D1z.LIZ(iOrderSchemaLIZ, productId, promotionId, str, benefitLabels, PromotionDetailSchemaHelper.LIZ(promotionParams, "blank", false, null, 0));
            IChainMonitor iChainMonitor5 = (IChainMonitor) aLambdaS2S2700000_14.l4;
            if (iChainMonitor5 != null) {
                IChainMonitor.DefaultImpls.addPoint$default(iChainMonitor5, ChainPoint.CREATE_SCHEMA_END, null, 2, null);
            }
            IChainMonitor iChainMonitor6 = (IChainMonitor) aLambdaS2S2700000_14.l4;
            if (iChainMonitor6 != null) {
                iChainMonitor6.checkSchema(iOrderSchemaLIZ);
            }
            ECSdk eCSdk = ECSdk.INSTANCE;
            IEShoppingService iEShoppingService = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
            if (iEShoppingService != null && (buyNowService2 = iEShoppingService.getBuyNowService()) != null) {
                BtmModel btmModel = (BtmModel) aLambdaS2S2700000_14.l3;
                if (btmModel != null) {
                    btm = btmModel.getBtm();
                }
                buyNowService2.reportEnterSubmitOrders(iOrderSchemaLIZ, btm);
            }
            if (iOrderSchemaLIZ.isNativeBuyNow()) {
                InterfaceC623520OQx interfaceC623520OQx2 = (InterfaceC623520OQx) aLambdaS2S2700000_14.l2;
                if (interfaceC623520OQx2 != null && (c0oxxLIZIZ = interfaceC623520OQx2.LIZIZ("open_buy_now", null, true, null, null, null)) != null) {
                    c0oxxLIZIZ.LIZLLL(false);
                }
                IEShoppingService iEShoppingService2 = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
                if (iEShoppingService2 != null && (buyNowService = iEShoppingService2.getBuyNowService()) != null) {
                    buyNowService.openBuyNowPage((Context) aLambdaS2S2700000_14.l5, iOrderSchemaLIZ);
                }
            } else {
                ((PromotionJumpDispatcher) aLambdaS2S2700000_14.l8).LIZLLL((Context) aLambdaS2S2700000_14.l5, (BtmModel) aLambdaS2S2700000_14.l3, (PromotionParams) aLambdaS2S2700000_14.l7, (InterfaceC623520OQx) aLambdaS2S2700000_14.l2, iOrderSchemaLIZ.formatToUrl(), aLambdaS2S2700000_14.s0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2700000_14(IChainMonitor iChainMonitor, String str, PromotionParams promotionParams, String str2, BtmModel btmModel, PromotionJumpDispatcher promotionJumpDispatcher, C0OP6 c0op6, InterfaceC623520OQx interfaceC623520OQx, Context context, int i) {
        super(0);
        this.$t = i;
        this.l4 = iChainMonitor;
        this.s1 = str;
        this.l7 = promotionParams;
        this.s0 = str2;
        this.l3 = btmModel;
        this.l8 = promotionJumpDispatcher;
        this.l6 = c0op6;
        this.l2 = interfaceC623520OQx;
        this.l5 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2700000_14(PageParams pageParams, String str, LiveRoomParams liveRoomParams, PromotionJumpDispatcher promotionJumpDispatcher, Context context, BtmModel btmModel, PromotionParams promotionParams, String str2, InterfaceC623520OQx interfaceC623520OQx, int i) {
        super(0);
        this.$t = i;
        this.l6 = pageParams;
        this.s1 = str;
        this.l5 = liveRoomParams;
        this.l8 = promotionJumpDispatcher;
        this.l4 = context;
        this.l3 = btmModel;
        this.l7 = promotionParams;
        this.s0 = str2;
        this.l2 = interfaceC623520OQx;
    }
}
