package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.C2345211GkO;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryRecyclerView;
import com.bytedance.android.livesdk.livecommerce.iron.ui.tab.CategoryExpandView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public /* synthetic */ class LivePromotionListTabPresenter$init$7 extends FunctionReferenceImpl implements Function1<C2345211GkO, Unit> {
    public LivePromotionListTabPresenter$init$7(Object obj) {
        super(1, obj, LivePromotionListTabPresenter.class, "changeComponentVisibility", "changeComponentVisibility(Lcom/bytedance/android/livesdk/livecommerce/promotionlist/viewmodel/LivePromotionListEvent$ChangeComponentVisibilityEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2345211GkO c2345211GkO) {
        invoke2(c2345211GkO);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C2345211GkO p0) {
        Object objCreateFailure;
        RelativeLayout relativeLayout;
        Intrinsics.checkNotNullParameter(p0, "p0");
        LivePromotionListTabPresenter livePromotionListTabPresenter = (LivePromotionListTabPresenter) this.receiver;
        livePromotionListTabPresenter.getClass();
        if (Intrinsics.areEqual(p0.LIZ, "list_with_tab_banner") && p0.LIZIZ && p0.LIZJ) {
            CategoryExpandView categoryExpandView = livePromotionListTabPresenter.g;
            CategoryRecyclerView categoryRecyclerView = null;
            if (categoryExpandView != null && categoryExpandView.H1()) {
                CategoryRecyclerView categoryRecyclerView2 = livePromotionListTabPresenter.e;
                if (categoryRecyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("categoryList");
                    categoryRecyclerView2 = null;
                }
                FrameLayout frameLayout = (FrameLayout) livePromotionListTabPresenter.getQuery().find(R.id.i75).view();
                View view = livePromotionListTabPresenter.getFragment().getView();
                if (view != null) {
                    relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ox4);
                } else {
                    relativeLayout = null;
                }
                categoryExpandView.E1(categoryRecyclerView2, frameLayout, relativeLayout);
            }
            try {
                CategoryRecyclerView categoryRecyclerView3 = livePromotionListTabPresenter.e;
                if (categoryRecyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("categoryList");
                } else {
                    categoryRecyclerView = categoryRecyclerView3;
                }
                categoryRecyclerView.LJIJJLI(new ALambdaS935S0100000_51(livePromotionListTabPresenter, 85));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.pro23.pre.liv369", "chacom2vis1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }
    }
}
