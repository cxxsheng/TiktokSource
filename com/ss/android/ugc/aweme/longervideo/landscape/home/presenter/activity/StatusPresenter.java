package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C09A1;
import X.C09A3;
import X.C09A5;
import X.C09A6;
import X.C2330508xw;
import X.C979103lS;
import Y.AObjectS144S0100000_4;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.kiwi.viewpager.QViewPager2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.LandscapeActivityTouchModule;
import com.ss.android.ugc.aweme.o.common.view.ViewGroupStub;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes45.dex */
public final class StatusPresenter extends LandscapeActivityBasePresenter {
    public final C09A5 g = new Runnable() { // from class: X.09A5
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.U().o.postValue(Unit.INSTANCE);
        }
    };
    public final C09A3 h = new Runnable() { // from class: X.09A3
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.U().f1307t.setValue(Boolean.FALSE);
        }
    };

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ViewGroupStub.g = false;
        QmiHandler.removeCallbacksAndMessages2(X(), null);
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void a0() {
        float speed;
        C2330508xw c2330508xwU = U();
        ISimPlayer simPlayer = V().LLIIJLIL();
        c2330508xwU.getClass();
        Intrinsics.checkNotNullParameter(simPlayer, "simPlayer");
        ISimPlayer.IVideoInfoProvider videoInfoProvider = simPlayer.getVideoInfoProvider();
        float f = 1.0f;
        if (videoInfoProvider != null) {
            speed = videoInfoProvider.getSpeed();
        } else {
            speed = 1.0f;
        }
        List<Float> listLIZ = c2330508xwU.P;
        if (listLIZ == null) {
            listLIZ = VideoSpeedService.LJIIL().LIZ();
            c2330508xwU.P = listLIZ;
        }
        if (listLIZ.contains(Float.valueOf(speed))) {
            f = speed;
        }
        c2330508xwU.d.setValue(TuplesKt.to(Float.valueOf(f), 0));
        c2330508xwU.Q = true;
        ViewGroupStub.g = true;
        X().postDelayed(this.g, 1000L);
        C979103lS.LIZ(U().o, getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 150));
        C979103lS.LIZ(U().D, getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 151));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        ((QViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p7_)).getViewPager2().registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.09A4
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                super.onPageScrollStateChanged(i);
                this.a.U().c.postValue(Integer.valueOf(i));
                if (i == 1) {
                    this.a.V().E4 = 0;
                }
            }
        });
        U().B.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 149));
        U().D.observe(getQContext().lifecycleOwner(), new C09A1(new ALambdaS888S0100000_4(this, 489)));
        if ((V().tl1() || V().xl1() || V().yl1() || ((Boolean) V().O4.getValue()).booleanValue() || ((Boolean) V().K4.getValue()).booleanValue() || ((Boolean) V().P4.getValue()).booleanValue()) && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            U().w.observe(getQContext().lifecycleOwner(), new C09A1(new ALambdaS888S0100000_4(this, 490)));
        }
        EventBusWrapper.register(this);
        U().u.observe(getQContext().lifecycleOwner(), new C09A1(new ALambdaS888S0100000_4(this, 491)));
        getQContext().getUiManager().setVisibility(LandscapeActivityTouchModule.class, 0);
        V().s.observe(getQContext().lifecycleOwner(), new C09A1(new ALambdaS888S0100000_4(this, 492)));
        V().L0.observe(getQContext().lifecycleOwner(), new C09A1(new ALambdaS888S0100000_4(this, 493)), true);
    }

    @Subscribe
    public final void onTimingCloseChange(C09A6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        U().M.setValue(Boolean.valueOf(event.LIZ));
    }
}
