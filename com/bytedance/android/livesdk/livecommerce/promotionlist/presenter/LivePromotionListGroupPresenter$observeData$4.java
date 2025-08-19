package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.C2330211G3c;
import X.C2344931Gjw;
import X.C2345201GkN;
import X.C2347011GnI;
import android.view.View;
import com.bytedance.android.livesdk.livecommerce.iron.ui.IronPromotionListBackgroundView;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final /* synthetic */ class LivePromotionListGroupPresenter$observeData$4 extends FunctionReferenceImpl implements Function1<C2345201GkN, Unit> {
    public LivePromotionListGroupPresenter$observeData$4(Object obj) {
        super(1, obj, LivePromotionListGroupPresenter.class, "setPromotionBackGround", "setPromotionBackGround(Lcom/bytedance/android/livesdk/livecommerce/network/response/ECPromotionList$PromotionBackground;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2345201GkN c2345201GkN) {
        invoke2(c2345201GkN);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C2345201GkN c2345201GkN) {
        Integer numValueOf;
        C2347011GnI c2347011GnI;
        LivePromotionListGroupPresenter livePromotionListGroupPresenter = (LivePromotionListGroupPresenter) this.receiver;
        livePromotionListGroupPresenter.getClass();
        IronPromotionListBackgroundView ironPromotionListBackgroundView = null;
        if (c2345201GkN != null) {
            numValueOf = Integer.valueOf(c2345201GkN.LIZ);
            c2347011GnI = c2345201GkN.LIZIZ;
        } else {
            numValueOf = null;
            c2347011GnI = null;
        }
        if (numValueOf != null && c2347011GnI != null) {
            IronPromotionListBackgroundView ironPromotionListBackgroundView2 = livePromotionListGroupPresenter.g;
            if (ironPromotionListBackgroundView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
                ironPromotionListBackgroundView2 = null;
            }
            IronPromotionListBackgroundView.LIZ(ironPromotionListBackgroundView2, c2347011GnI, numValueOf.intValue(), livePromotionListGroupPresenter.LLJJL().gl1().getRoomId(), livePromotionListGroupPresenter.LLJJL().hl1(), livePromotionListGroupPresenter.LLJJL().q);
            View view = livePromotionListGroupPresenter.getFragment().getView();
            if (view != null) {
                Integer numValueOf2 = Integer.valueOf(view.getWidth());
                if (numValueOf2.intValue() > UtilityKotlinExtentionsKt.LIZIZ(375)) {
                    C2330211G3c.LIZLLL(livePromotionListGroupPresenter.LLJJL(), new C2344931Gjw((numValueOf2.intValue() * 20) / 375.0f));
                    return;
                }
                return;
            }
            return;
        }
        IronPromotionListBackgroundView ironPromotionListBackgroundView3 = livePromotionListGroupPresenter.g;
        if (ironPromotionListBackgroundView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
        } else {
            ironPromotionListBackgroundView = ironPromotionListBackgroundView3;
        }
        ironPromotionListBackgroundView.setVisibility(8);
    }
}
