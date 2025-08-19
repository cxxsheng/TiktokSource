package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter;

import X.C1229530hzY;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS625S0100000_19;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.SimpleOnGestureListenerProxy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ClickDescFeedLayerMaskSwitchPresenter extends FeedKtAsyncPresenter {
    public final Fragment q;
    public final ILargeFontModeService r;
    public final Lazy s;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        return qModel;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        getQContext().setFragment(this.q);
    }

    public ClickDescFeedLayerMaskSwitchPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.q = fragment;
        this.r = LargeFontModeService.LIZ();
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 223));
    }

    public final void LJJJJLI(String str) {
        QLiveData<String> qLiveData;
        C1229530hzY c1229530hzY = (C1229530hzY) this.s.getValue();
        if (c1229530hzY != null && (qLiveData = c1229530hzY.b) != null) {
            qLiveData.postValue(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        GestureDetector gestureDetector = new GestureDetector(getQContext().context(), new SimpleOnGestureListenerProxy() { // from class: X.0VnS
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJJJJLI("click_blank");
                return true;
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null || !C812600VnT.LIZ(motionEvent.getX(), e2.getX(), motionEvent.getY(), e2.getY())) {
                    return false;
                }
                this.a.LJJJJLI("slide_blank");
                return true;
            }
        });
        View viewLJJIJL = getQuery().LJIIJ(R.id.zq7).LJJIJL();
        if (viewLJJIJL != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLJJIJL, new ATListenerS625S0100000_19(gestureDetector, 0));
        }
        getQuery().LJIIJ(R.id.c_x_res_0x7f0a19ab).LJFF(new ACListenerS40S0100000_2(this, 2089));
        if (this.r.isLargeFontMode()) {
            getQuery().LJJ(new ALambdaS850S0100000_19(this, 436));
        }
    }
}
