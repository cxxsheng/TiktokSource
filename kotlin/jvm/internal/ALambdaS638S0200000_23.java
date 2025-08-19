package kotlin.jvm.internal;

import X.C1011000cJ5;
import X.C1012160cKx;
import X.C2197008cP;
import X.C991940boL;
import X.C996690bw0;
import X.InterfaceC985870beY;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.locallife.aweme.groupon.basic.ui.NearbyLongClickFrameLayout;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2FeedbackPresent;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LynxPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer;
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardWithLynxModulePresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes17.dex */
public class ALambdaS638S0200000_23 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS638S0200000_23(ViewGroup viewGroup, C1011000cJ5 c1011000cJ5, int i) {
        super(3);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = c1011000cJ5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS638S0200000_23(C991940boL c991940boL, NearbyC2FeedbackPresent nearbyC2FeedbackPresent, int i) {
        super(3);
        this.$t = i;
        this.l1 = c991940boL;
        this.l0 = nearbyC2FeedbackPresent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS638S0200000_23(ViewGroup viewGroup, PoiDetailCardWithLynxModulePresenter poiDetailCardWithLynxModulePresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = poiDetailCardWithLynxModulePresenter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS638S0200000_23 aLambdaS638S0200000_23, Object obj, Object obj2, Object obj3) {
        C2197008cP c2197008cP;
        DCardLynxLayer dCardLynxLayerLIZ;
        DCardLynxLayer.LoadStatus status = (DCardLynxLayer.LoadStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status.isFailed()) {
            CrashlyticsWrapper.log(4, "LynxBackground", "initLynxBackground: failed");
            ViewGroup viewGroup = (ViewGroup) aLambdaS638S0200000_23.l0;
            DCard dCard = ((C1011000cJ5) aLambdaS638S0200000_23.l1).LIZIZ;
            if (dCard != null && (dCardLynxLayerLIZ = C1012160cKx.LIZ(dCard)) != null) {
                c2197008cP = dCardLynxLayerLIZ.LJIIJJI;
            } else {
                c2197008cP = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c2197008cP);
            View view = ((C1011000cJ5) aLambdaS638S0200000_23.l1).LIZ;
            if (view != null) {
                view.setVisibility(0);
            }
        }
        if (status.isSucceed()) {
            CrashlyticsWrapper.log(4, "LynxBackground", "initLynxBackground: success");
            View view2 = ((C1011000cJ5) aLambdaS638S0200000_23.l1).LIZ;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS638S0200000_23 aLambdaS638S0200000_23, Object obj, Object obj2, Object obj3) {
        C2197008cP c2197008cP;
        DCardLynxLayer dCardLynxLayerLIZ;
        DCardLynxLayer.LoadStatus status = (DCardLynxLayer.LoadStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status.isFailed()) {
            ViewGroup viewGroup = (ViewGroup) aLambdaS638S0200000_23.l0;
            if (viewGroup != null) {
                DCard dCard = ((PoiDetailCardWithLynxModulePresenter) aLambdaS638S0200000_23.l1).f;
                if (dCard != null && (dCardLynxLayerLIZ = C1012160cKx.LIZ(dCard)) != null) {
                    c2197008cP = dCardLynxLayerLIZ.LJIIJJI;
                } else {
                    c2197008cP = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c2197008cP);
            }
            ((PoiDetailCardWithLynxModulePresenter) aLambdaS638S0200000_23.l1).e0();
        }
        if (status.isSucceed()) {
            ((PoiDetailCardWithLynxModulePresenter) aLambdaS638S0200000_23.l1).e0();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS638S0200000_23 aLambdaS638S0200000_23, Object obj, Object obj2, Object obj3) {
        View viewRealView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        View viewRealView2;
        int height;
        int height2;
        LynxView lynxView;
        NearbyC2BulletCard nearbyC2BulletCard;
        C996690bw0 c996690bw0;
        IKitViewService kitView;
        LynxView lynxView2;
        NearbyC2BulletCard nearbyC2BulletCard2;
        C996690bw0 c996690bw02;
        IKitViewService kitView2;
        ((Number) obj).floatValue();
        float fFloatValue = ((Number) obj2).floatValue();
        NearbyLongClickFrameLayout itemView = (NearbyLongClickFrameLayout) obj3;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        NearbyC2LynxPresenter nearbyC2LynxPresenter = ((C991940boL) aLambdaS638S0200000_23.l1).s;
        LynxBaseUI lynxBaseUIFindUIByIdSelector2 = null;
        if (nearbyC2LynxPresenter != null && (nearbyC2BulletCard2 = nearbyC2LynxPresenter.r) != null && (c996690bw02 = nearbyC2BulletCard2.h) != null && (kitView2 = c996690bw02.getKitView()) != null) {
            viewRealView = kitView2.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof LynxView) && (lynxView2 = (LynxView) viewRealView) != null) {
            lynxBaseUIFindUIByIdSelector = lynxView2.findUIByIdSelector("main_card");
        } else {
            lynxBaseUIFindUIByIdSelector = null;
        }
        NearbyC2LynxPresenter nearbyC2LynxPresenter2 = ((C991940boL) aLambdaS638S0200000_23.l1).s;
        if (nearbyC2LynxPresenter2 != null && (nearbyC2BulletCard = nearbyC2LynxPresenter2.r) != null && (c996690bw0 = nearbyC2BulletCard.h) != null && (kitView = c996690bw0.getKitView()) != null) {
            viewRealView2 = kitView.realView();
        } else {
            viewRealView2 = null;
        }
        if ((viewRealView2 instanceof LynxView) && (lynxView = (LynxView) viewRealView2) != null) {
            lynxBaseUIFindUIByIdSelector2 = lynxView.findUIByIdSelector("after_recommend_card");
        }
        if (lynxBaseUIFindUIByIdSelector2 != null && lynxBaseUIFindUIByIdSelector2.getHeight() > 0) {
            height = lynxBaseUIFindUIByIdSelector2.getHeight() + DimensUtilKt.LIZIZ(5);
        } else {
            height = 0;
        }
        if (lynxBaseUIFindUIByIdSelector != null) {
            height2 = lynxBaseUIFindUIByIdSelector.getHeight();
        } else {
            height2 = itemView.getHeight() - height;
        }
        if (fFloatValue > height2 && lynxBaseUIFindUIByIdSelector2 != null) {
            InterfaceC985870beY interfaceC985870beY = ((NearbyC2FeedbackPresent) aLambdaS638S0200000_23.l0).n.q0().LJIIJ;
            if (interfaceC985870beY != null) {
                interfaceC985870beY.LJJIIJ(((NearbyC2FeedbackPresent) aLambdaS638S0200000_23.l0).f, itemView, true, lynxBaseUIFindUIByIdSelector2.getHeight());
            }
        } else {
            InterfaceC985870beY interfaceC985870beY2 = ((NearbyC2FeedbackPresent) aLambdaS638S0200000_23.l0).n.q0().LJIIJ;
            if (interfaceC985870beY2 != null) {
                interfaceC985870beY2.LJJIIJ(((NearbyC2FeedbackPresent) aLambdaS638S0200000_23.l0).f, itemView, false, height2);
            }
        }
        return Unit.INSTANCE;
    }
}
