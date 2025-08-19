package com.bytedance.android.livesdk.livecommerce.promotionlist;

import X.C2346321GmB;
import com.bytedance.android.livesdk.livecommerce.view.ECLottieAnimationView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final /* synthetic */ class LivePromotionListFragment$observeData$2 extends FunctionReferenceImpl implements Function1<C2346321GmB, Unit> {
    public LivePromotionListFragment$observeData$2(Object obj) {
        super(1, obj, LivePromotionListFragment.class, "updateCartView", "updateCartView(Lcom/bytedance/android/livesdk/livecommerce/promotionlist/viewmodel/LivePromotionListEvent$NotifyUpdateShopCartIconEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2346321GmB c2346321GmB) {
        invoke2(c2346321GmB);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C2346321GmB p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        LivePromotionListFragment livePromotionListFragment = (LivePromotionListFragment) this.receiver;
        livePromotionListFragment.getClass();
        ECLottieAnimationView eCLottieAnimationView = p0.LIZ;
        if (eCLottieAnimationView != null) {
            if (p0.LIZIZ) {
                if (((ArrayList) livePromotionListFragment.h).size() >= 1) {
                    ((ArrayList) livePromotionListFragment.h).set(0, eCLottieAnimationView);
                    return;
                } else {
                    ((ArrayList) livePromotionListFragment.h).add(eCLottieAnimationView);
                    return;
                }
            }
            if (((ArrayList) livePromotionListFragment.h).size() >= 2) {
                ((ArrayList) livePromotionListFragment.h).set(1, eCLottieAnimationView);
            } else {
                if (((ArrayList) livePromotionListFragment.h).size() != 1) {
                    return;
                }
                ((ArrayList) livePromotionListFragment.h).add(eCLottieAnimationView);
            }
        }
    }
}
