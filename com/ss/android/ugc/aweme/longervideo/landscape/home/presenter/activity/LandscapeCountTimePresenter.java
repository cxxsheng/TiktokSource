package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C2328208xZ;
import X.InterfaceC2327708xU;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes45.dex */
public final class LandscapeCountTimePresenter extends LandscapeActivityBasePresenter {
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        QmiHandler.removeCallbacksAndMessages2(X(), null);
        List<InterfaceC2327708xU> list = C2328208xZ.LIZ;
        ((CopyOnWriteArrayList) C2328208xZ.LIZ).clear();
        ((ArrayList) C2328208xZ.LIZIZ).clear();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        X().postDelayed(new Runnable() { // from class: X.08xc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.U().e.setValue(0);
            }
        }, 1000L);
        X().postDelayed(new Runnable() { // from class: X.08xd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.U().e.setValue(20);
            }
        }, 20000L);
        X().postDelayed(new Runnable() { // from class: X.08xe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.U().e.setValue(30);
            }
        }, 30000L);
        BuildersKt__Builders_commonKt.launch$default(QPresenterKt.LIZ(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LandscapeCountTimePresenter$onBind$4(this, null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(QPresenterKt.LIZ(this), null, null, new LandscapeCountTimePresenter$onBind$5(this, null), 3, null);
    }
}
