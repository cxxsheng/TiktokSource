package kotlin.jvm.internal;

import X.C0OV6;
import X.C0OX1;
import X.C0OXC;
import X.C1365450lWm;
import X.C2344151Gig;
import X.C2346411GmK;
import X.InterfaceC1162204Zt;
import android.view.View;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.strategy.IStrategyService;
import com.bytedance.android.ec.core.utils.OptCardUtil;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public class ALambdaS102S0210000_14 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS102S0210000_14 aLambdaS102S0210000_14, Object obj, Object obj2) {
        C2346411GmK c2346411GmKLJIILLIIL;
        C0OX1 c0ox1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRl1;
        IStrategyService strategyService;
        final View view = (View) obj;
        final Function0 onAnimEnd = (Function0) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        if (((ExplainCardViewModel) aLambdaS102S0210000_14.l0).gl1()) {
            if (((ExplainCardWidgetController) aLambdaS102S0210000_14.l1).LJII.LJIL()) {
                c2346411GmKLJIILLIIL = ((ExplainCardWidgetController) aLambdaS102S0210000_14.l1).LJII.LJIILLIIL();
            } else {
                c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
            }
            if (c2346411GmKLJIILLIIL == null || !c2346411GmKLJIILLIIL.isCleared()) {
                OptCardUtil.debug(null, "set bottom card visible");
                if (c2346411GmKLJIILLIIL != null && (interfaceC1162204ZtRl1 = c2346411GmKLJIILLIIL.rl1()) != null) {
                    interfaceC1162204ZtRl1.setValue(Boolean.TRUE);
                }
                if (C0OXC.LJIIIZ && (c0ox1 = ((ExplainCardWidgetController) aLambdaS102S0210000_14.l1).LJIIJ) != null) {
                    c0ox1.LJII(true);
                }
            }
            final ExplainCardWidgetController explainCardWidgetController = (ExplainCardWidgetController) aLambdaS102S0210000_14.l1;
            final boolean z = aLambdaS102S0210000_14.z2;
            Runnable runnable = new Runnable() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController$showExplainCard$2$onlineAnim$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (explainCardWidgetController.LJII() || (!z && ExplainCardWidgetController.LJJIII.getValue().booleanValue())) {
                        View view2 = view;
                        view2.setAlpha(1.0f);
                        view2.setScaleX(1.0f);
                        view2.setScaleY(1.0f);
                        onAnimEnd.invoke();
                        return;
                    }
                    ExplainCardWidgetController explainCardWidgetController2 = explainCardWidgetController;
                    C1365450lWm.LIZJ(view, explainCardWidgetController2.LJII, onAnimEnd, new ALambdaS845S0100000_14(explainCardWidgetController2, 206));
                }
            };
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (strategyService = iAdapterService.getStrategyService()) != null) {
                strategyService.getDecision("ecom_disable_explain_card_anim", -1, new ALambdaS10S0410000_14(aLambdaS102S0210000_14.z2, (boolean) runnable, (Runnable) view, (View) onAnimEnd, (Function0<Unit>) aLambdaS102S0210000_14.l1, (ExplainCardWidgetController) 1), new ALambdaS845S0100000_14(runnable, 205));
            } else {
                runnable.run();
            }
        } else {
            C1365450lWm.LIZLLL(view, ((ExplainCardWidgetController) aLambdaS102S0210000_14.l1).LJII.LJIL(), onAnimEnd);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS102S0210000_14 aLambdaS102S0210000_14, Object obj, Object obj2) {
        String strRoomId;
        C0OX1 c0ox1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRl1;
        IStrategyService strategyService;
        final View view = (View) obj;
        final Function0 onAnimEnd = (Function0) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        if (((ExplainCardViewModel) aLambdaS102S0210000_14.l0).gl1()) {
            RelatedCardWidgetController relatedCardWidgetController = (RelatedCardWidgetController) aLambdaS102S0210000_14.l1;
            C0OV6 c0ov6 = relatedCardWidgetController.LJI;
            ILiveRoomInfo iLiveRoomInfo = relatedCardWidgetController.LIZIZ;
            if (iLiveRoomInfo != null) {
                strRoomId = iLiveRoomInfo.roomId();
            } else {
                strRoomId = null;
            }
            C2346411GmK c2346411GmKLJIILLIIL = C2344151Gig.LIZJ(c0ov6, strRoomId).LJIILLIIL();
            if (c2346411GmKLJIILLIIL == null || !c2346411GmKLJIILLIIL.isCleared()) {
                OptCardUtil.debug(null, "set bottom card visible");
                if (c2346411GmKLJIILLIIL != null && (interfaceC1162204ZtRl1 = c2346411GmKLJIILLIIL.rl1()) != null) {
                    interfaceC1162204ZtRl1.setValue(Boolean.TRUE);
                }
                if (C0OXC.LJIIIZ && (c0ox1 = ((RelatedCardWidgetController) aLambdaS102S0210000_14.l1).LJIIIIZZ) != null) {
                    c0ox1.LJII(true);
                }
            }
            final RelatedCardWidgetController relatedCardWidgetController2 = (RelatedCardWidgetController) aLambdaS102S0210000_14.l1;
            final boolean z = aLambdaS102S0210000_14.z2;
            Runnable runnable = new Runnable() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController$showExplainCard$2$onlineAnim$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (relatedCardWidgetController2.LJIIIIZZ() || (!z && ExplainCardWidgetController.LJJIII.getValue().booleanValue())) {
                        View view2 = view;
                        view2.setAlpha(1.0f);
                        view2.setScaleX(1.0f);
                        view2.setScaleY(1.0f);
                        onAnimEnd.invoke();
                        return;
                    }
                    C1365450lWm.LIZJ(view, relatedCardWidgetController2.LJI, onAnimEnd, AFLambdaS311S0000000_14.get$arr$(195));
                }
            };
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (strategyService = iAdapterService.getStrategyService()) != null) {
                strategyService.getDecision("ecom_disable_explain_card_anim", -1, new ALambdaS10S0410000_14(aLambdaS102S0210000_14.z2, (boolean) runnable, (Runnable) view, (View) onAnimEnd, (Function0<Unit>) aLambdaS102S0210000_14.l1, (RelatedCardWidgetController) 2), new ALambdaS845S0100000_14(runnable, 215));
            } else {
                runnable.run();
            }
        } else {
            C1365450lWm.LIZLLL(view, ((RelatedCardWidgetController) aLambdaS102S0210000_14.l1).LJI.LJIL(), onAnimEnd);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0210000_14(ExplainCardViewModel explainCardViewModel, ExplainCardWidgetController explainCardWidgetController, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = explainCardViewModel;
        this.l1 = explainCardWidgetController;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S0210000_14(ExplainCardViewModel explainCardViewModel, RelatedCardWidgetController relatedCardWidgetController, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = explainCardViewModel;
        this.l1 = relatedCardWidgetController;
        this.z2 = z;
    }
}
