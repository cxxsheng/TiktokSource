package kotlin.jvm.internal;

import X.C0A42;
import X.C0OL8;
import X.C0OOQ;
import X.C0OP6;
import X.C0OS0;
import X.C0OS1;
import X.C0OTZ;
import X.C0OV6;
import X.C0OXX;
import X.C1886280z4p;
import X.C1886380z4z;
import X.C2346411GmK;
import X.C624810OVw;
import X.InterfaceC1702306eo;
import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS362S0200000_12;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.ECJumpDestination;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.iron.navigate.IronNavigator;
import com.bytedance.android.livesdk.livecommerce.promotion.card.DefaultPromotionSimpleSku;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.utils.ECEnterRoomJumpLogUtils;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS7S1500000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S1500000_14 aLambdaS7S1500000_14, Object obj) {
        C1886280z4p c1886280z4p;
        List result = (List) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ImageRequest[] imageRequestArrLJIILJJIL = ImageExtensionsKt.LJIILJJIL(result, (C1886380z4z) aLambdaS7S1500000_14.l4, (ResizeOptions) aLambdaS7S1500000_14.l5, null, null, (Priority) aLambdaS7S1500000_14.l3, aLambdaS7S1500000_14.s0, null);
        if (imageRequestArrLJIILJJIL != null && imageRequestArrLJIILJJIL.length != 0 && (!false) && imageRequestArrLJIILJJIL != null) {
            C1886380z4z c1886380z4z = (C1886380z4z) aLambdaS7S1500000_14.l4;
            if ((c1886380z4z instanceof C1886280z4p) && (c1886280z4p = (C1886280z4p) c1886380z4z) != null) {
                c1886280z4p.LJIIIIZZ();
            }
            Observable observableCreate = Observable.create(new AOSubscribeS362S0200000_12(ArraysKt___ArraysKt.toList(imageRequestArrLJIILJJIL), (C1886380z4z) aLambdaS7S1500000_14.l4, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Disposable disposableSubscribe = SchedulerUtilKt.io2main(observableCreate).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS894S0100000_10((Function1) aLambdaS7S1500000_14.l1, (Function1<? super File, Unit>) 2), 2), new AConsumerS101S0100000_14((Function1) new ALambdaS893S0100000_9((Function1) aLambdaS7S1500000_14.l1, 5), 2));
            if (disposableSubscribe != null) {
                ((C0OL8) aLambdaS7S1500000_14.l2).LIZ(disposableSubscribe);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S1500000_14 aLambdaS7S1500000_14, Object obj) {
        C1886280z4p c1886280z4p;
        List result = (List) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ImageRequest[] imageRequestArrLJIILJJIL = ImageExtensionsKt.LJIILJJIL(result, (C1886380z4z) aLambdaS7S1500000_14.l4, (ResizeOptions) aLambdaS7S1500000_14.l5, null, null, (Priority) aLambdaS7S1500000_14.l3, aLambdaS7S1500000_14.s0, null);
        if (imageRequestArrLJIILJJIL != null && imageRequestArrLJIILJJIL.length != 0 && (!false) && imageRequestArrLJIILJJIL != null) {
            C1886380z4z c1886380z4z = (C1886380z4z) aLambdaS7S1500000_14.l4;
            if ((c1886380z4z instanceof C1886280z4p) && (c1886280z4p = (C1886280z4p) c1886380z4z) != null) {
                c1886280z4p.LJIIIIZZ();
            }
            Observable observableCreate = Observable.create(new AOSubscribeS362S0200000_12(ArraysKt___ArraysKt.toList(imageRequestArrLJIILJJIL), (C1886380z4z) aLambdaS7S1500000_14.l4, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Disposable disposableSubscribe = SchedulerUtilKt.io2main(observableCreate).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS894S0100000_10((Function1) aLambdaS7S1500000_14.l1, (Function1<? super File, Unit>) 3), 2), new AConsumerS101S0100000_14((Function1) new ALambdaS893S0100000_9((Function1) aLambdaS7S1500000_14.l1, 6), 2));
            if (disposableSubscribe != null) {
                ((C0OL8) aLambdaS7S1500000_14.l2).LIZ(disposableSubscribe);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S1500000_14 aLambdaS7S1500000_14, Object obj) throws JSONException {
        C0OXX c0oxxLIZIZ;
        C624810OVw c624810OVw;
        C0A42 c0a42LIZIZ;
        InterfaceC1702306eo<C624810OVw> interfaceC1702306eoCl1;
        C0OP6 c0op6 = (C0OP6) obj;
        if (c0op6 != null) {
            Context context = (Context) aLambdaS7S1500000_14.l3;
            String str = aLambdaS7S1500000_14.s0;
            JSONObject jSONObject = (JSONObject) aLambdaS7S1500000_14.l4;
            BtmModel btmModel = (BtmModel) aLambdaS7S1500000_14.l2;
            C0OXX c0oxx = (C0OXX) aLambdaS7S1500000_14.l1;
            IronNavigator.LIZ.getClass();
            if (context == null) {
                ECEnterRoomJumpLogUtils.LJFF(str, "ec_live_detail", "context is null.");
            } else {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                C0OV6 c0ov6LIZLLL = ControllerCenter.LIZLLL(null, null);
                C0OS1 c0os1 = C0OS0.LIZ;
                C2346411GmK c2346411GmKLJIILLIIL = c0ov6LIZLLL.LJIILLIIL();
                if (c2346411GmKLJIILLIIL == null || (interfaceC1702306eoCl1 = c2346411GmKLJIILLIIL.cl1()) == null || (c624810OVw = interfaceC1702306eoCl1.getValue()) == null) {
                    c624810OVw = new C624810OVw();
                }
                IPromotionJumpDispatcher iPromotionJumpDispatcherLIZ = C0OS0.LIZ(c624810OVw, null, DefaultPromotionSimpleSku.INSTANCE);
                if (c0op6.getExtraTransmissibleLogParams() == null) {
                    c0op6.setExtraTransmissibleLogParams(new JSONObject());
                }
                JSONObject extraTransmissibleLogParams = c0op6.getExtraTransmissibleLogParams();
                if (extraTransmissibleLogParams != null) {
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    }
                    StringExtensionsKt.putJSONString(extraTransmissibleLogParams, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                JSONObject extraTransmissibleLogParams2 = c0op6.getExtraTransmissibleLogParams();
                if (extraTransmissibleLogParams2 != null) {
                    extraTransmissibleLogParams2.put("ecom_scene_id", C0OTZ.LIZIZ());
                }
                ECJumpDestination jumpDestination = c0op6.getJumpDestination();
                if (jumpDestination != null) {
                    jumpDestination.setBlank(0);
                    jumpDestination.setButton(0);
                }
                PromotionParams promotionParamsLIZ = IronNavigator.LIZ(c0ov6LIZLLL, context, jSONObject, c0op6);
                if (ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2()) {
                    C0OP6 c0op62 = promotionParamsLIZ.a;
                    Intrinsics.checkNotNull(c0op62, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotionV2");
                    C0OOQ blank = ((ECUIPromotionV2) c0op62).getBlank();
                    if (blank != null && (c0a42LIZIZ = blank.LIZIZ()) != null) {
                        iPromotionJumpDispatcherLIZ.LIZIZ(0, 0, -1, context, btmModel, null, promotionParamsLIZ, c0a42LIZIZ, null, c0oxx, 2, "blank");
                    }
                } else {
                    iPromotionJumpDispatcherLIZ.LJII(context, "blank", promotionParamsLIZ, btmModel, c0oxx, null, null);
                }
                ECEnterRoomJumpLogUtils.LIZIZ(str, "ec_live_detail");
            }
        } else {
            String str2 = aLambdaS7S1500000_14.s0;
            C0OXX c0oxx2 = (C0OXX) aLambdaS7S1500000_14.l1;
            ECEnterRoomJumpLogUtils.LJFF(str2, "ec_live_detail", "promotion model is null.");
            if (c0oxx2 != null && (c0oxxLIZIZ = c0oxx2.LIZIZ("open_product_detail", "promotion_model_null", false, null, null, null)) != null) {
                c0oxxLIZIZ.LIZLLL(false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S1500000_14(Context context, String str, JSONObject jSONObject, JSONObject jSONObject2, BtmModel btmModel, C0OXX c0oxx, int i) {
        super(1);
        this.$t = i;
        this.l3 = context;
        this.s0 = str;
        this.l5 = jSONObject;
        this.l4 = jSONObject2;
        this.l2 = btmModel;
        this.l1 = c0oxx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S1500000_14(C1886380z4z c1886380z4z, C1886380z4z c1886380z4z2, ResizeOptions resizeOptions, Priority priority, String str, Function1<? super File, Unit> function1, C0OL8 c0ol8) {
        super(1);
        this.$t = c0ol8;
        this.l4 = c1886380z4z;
        this.l5 = c1886380z4z2;
        this.l3 = resizeOptions;
        this.s0 = priority;
        this.l1 = str;
        this.l2 = function1;
    }
}
