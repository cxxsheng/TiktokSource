package kotlin.jvm.internal;

import X.C0O4L;
import X.C0O4N;
import X.C0OM5;
import X.C0OOI;
import X.C0OP1;
import X.C0OT7;
import X.C0OTT;
import X.C0OV6;
import X.C2344151Gig;
import X.C622130OLo;
import android.content.Context;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.common.api.card.type.FromType;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.eventcenter.LiveEventCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.homepage.chunked.HomepageChunkedCallback;
import com.bytedance.forest.model.ResourceFrom;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public class ALambdaS20S2300000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S2300000_14 aLambdaS20S2300000_14) {
        Pair pairLIZ = C0O4L.LIZ(aLambdaS20S2300000_14.s0, aLambdaS20S2300000_14.s1, (Context) ((Ref.ObjectRef) aLambdaS20S2300000_14.l3).element, (C0O4N) aLambdaS20S2300000_14.l4);
        if (pairLIZ != null) {
            ((Function1) aLambdaS20S2300000_14.l2).invoke(pairLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S2300000_14 aLambdaS20S2300000_14) {
        ((HomepageChunkedCallback) aLambdaS20S2300000_14.l4).LIZ.LJFF.invoke(aLambdaS20S2300000_14.s0, (ECHybridNetworkVO) aLambdaS20S2300000_14.l3, aLambdaS20S2300000_14.s1, (HomePageDTO) aLambdaS20S2300000_14.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.util.Map] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S2300000_14 aLambdaS20S2300000_14) {
        Map<String, ? extends Map<String, String>> mapInvoke;
        LiveRoomParams liveRoomParamsLJJJIL;
        AbsBaseParams absBaseParamsBuildParams;
        ECRoomState eCRoomStateLJJJJZ;
        ECUIPromotion uiPromotion = (ECUIPromotion) aLambdaS20S2300000_14.l3;
        ILiveRoomInfo liveRoomInfo = (ILiveRoomInfo) aLambdaS20S2300000_14.l2;
        ExplainCardViewModel explainCardViewModel = (ExplainCardViewModel) aLambdaS20S2300000_14.l4;
        boolean z = explainCardViewModel.q;
        FromType fromType = explainCardViewModel.c;
        Function0<? extends Map<String, ? extends Map<String, String>>> function0 = explainCardViewModel.i;
        if (function0 != null) {
            mapInvoke = function0.invoke();
        } else {
            mapInvoke = null;
        }
        String str = aLambdaS20S2300000_14.s0;
        String itemBtm = ((ExplainCardViewModel) aLambdaS20S2300000_14.l4).f.getItemBtm();
        String carrierType = aLambdaS20S2300000_14.s1;
        C0OV6 contextController = ((ExplainCardViewModel) aLambdaS20S2300000_14.l4).g;
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        Intrinsics.checkNotNullParameter(liveRoomInfo, "liveRoomInfo");
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        Intrinsics.checkNotNullParameter(carrierType, "carrierType");
        Intrinsics.checkNotNullParameter(contextController, "contextController");
        String strRoomId = liveRoomInfo.roomId();
        int itemType = 0;
        if (fromType.isFromLive() && (eCRoomStateLJJJJZ = C2344151Gig.LIZJ(contextController, strRoomId).LJJJJZ()) != null) {
            itemType = eCRoomStateLJJJJZ.getItemType();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (fromType.isFromLive()) {
            objectRef.element = C622130OLo.LJIILJJIL(strRoomId, contextController.LJJIIZI());
            objectRef2.element = C0OM5.LIZJ(contextController, strRoomId);
        }
        Lazy<C0OTT> lazy = LiveEventCenter.LIZIZ;
        C0OOI.LIZ().sendEvent("product_show", new C0OT7(strRoomId, contextController.LJJIIZI(), uiPromotion, 2));
        if (EComABUtils.isRitTagBuryingOptEnable() && (liveRoomParamsLJJJIL = contextController.LJJJIL()) != null && (absBaseParamsBuildParams = liveRoomParamsLJJJIL.buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory(uiPromotion))) != null) {
            C0OP1.LIZJ(uiPromotion, absBaseParamsBuildParams, "live_popup_card", itemBtm, str);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = C0OM5.LIZLLL(uiPromotion, liveRoomInfo, z, itemType, mapInvoke, str, (Map) objectRef2.element, contextController, (String) objectRef.element, null, carrierType).LIZJ.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "getParams(...)");
        linkedHashMap.putAll(map);
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS20S2300000_14 r10) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS20S2300000_14.invoke$1(kotlin.jvm.internal.ALambdaS20S2300000_14):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S2300000_14(String str, String str2, ResourceFrom resourceFrom, Long l, ECHybridConfigDTO eCHybridConfigDTO, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = resourceFrom;
        this.l4 = l;
        this.l2 = eCHybridConfigDTO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S2300000_14(HomepageChunkedCallback homepageChunkedCallback, String str, ECHybridNetworkVO eCHybridNetworkVO, String str2, HomePageDTO homePageDTO, int i) {
        super(0);
        this.$t = i;
        this.l4 = homepageChunkedCallback;
        this.s0 = str;
        this.l3 = eCHybridNetworkVO;
        this.s1 = str2;
        this.l2 = homePageDTO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S2300000_14(ECUIPromotion eCUIPromotion, ILiveRoomInfo iLiveRoomInfo, ExplainCardViewModel explainCardViewModel, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = eCUIPromotion;
        this.l2 = iLiveRoomInfo;
        this.l4 = explainCardViewModel;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S2300000_14(String str, String str2, String str3, Ref.ObjectRef<Context> objectRef, C0O4N c0o4n, Function1<? super Pair<AnnieXLynxModel, AnnieXLynxView>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = str3;
        this.l4 = objectRef;
        this.l2 = c0o4n;
    }
}
