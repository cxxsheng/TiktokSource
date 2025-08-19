package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.AbstractC2345521Gkt;
import X.C2219541BnB;
import X.C2344881Gjr;
import X.C2345211GkO;
import android.view.View;
import com.bytedance.android.shopping.ligo.container.event.LiveLigoListJumpToOtherPageEventData;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final /* synthetic */ class LivePromotionListGroupPresenter$observeData$16 extends FunctionReferenceImpl implements Function1<C2345211GkO, Unit> {
    public LivePromotionListGroupPresenter$observeData$16(Object obj) {
        super(1, obj, LivePromotionListGroupPresenter.class, "changeComponentVisibility", "changeComponentVisibility(Lcom/bytedance/android/livesdk/livecommerce/promotionlist/viewmodel/LivePromotionListEvent$ChangeComponentVisibilityEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2345211GkO c2345211GkO) {
        invoke2(c2345211GkO);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C2345211GkO p0) {
        int i;
        C2219541BnB<?> c2219541BnB;
        Intrinsics.checkNotNullParameter(p0, "p0");
        AbstractC2345521Gkt abstractC2345521Gkt = (AbstractC2345521Gkt) this.receiver;
        abstractC2345521Gkt.getClass();
        if (Intrinsics.areEqual(p0.LIZ, "list_with_tab_banner")) {
            View view = abstractC2345521Gkt.getQuery().find(R.id.ox4).view();
            if (p0.LIZIZ) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
            if (!p0.LIZIZ && (c2219541BnB = abstractC2345521Gkt.LLJJL().x) != null) {
                c2219541BnB.sendEvent(new C2344881Gjr(new LiveLigoListJumpToOtherPageEventData("non_live_tab", null)));
            }
        }
    }
}
