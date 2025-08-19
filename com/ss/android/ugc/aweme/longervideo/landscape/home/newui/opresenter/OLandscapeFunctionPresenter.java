package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.C2279708pk;
import X.C2337008yz;
import X.C2337208z1;
import X.C979103lS;
import X.RunnableC2297008sX;
import X.RunnableC2297108sY;
import Y.AObjectS144S0100000_4;
import Y.AObjectS66S0200000_4;
import Y.AObserverS238S0100000_4;
import androidx.fragment.app.Fragment;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.above.LandscapeAboveControlModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeBelowControlModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.LandscapeControlModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class OLandscapeFunctionPresenter extends LandscapeFragmentBasePresenter {
    public final Lazy u;
    public final RunnableC2297008sX v;
    public final RunnableC2297108sY w;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        QmiHandler.removeCallbacksAndMessages2(LLLFF(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.08sX] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.08sY] */
    public OLandscapeFunctionPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 366));
        this.v = new Runnable() { // from class: X.08sX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getQContext().getUiManager().setVisibility(LandscapeControlModule.class, 0);
            }
        };
        this.w = new Runnable() { // from class: X.08sY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getQContext().getUiManager().setVisibility(LandscapeBelowControlModule.class, 0);
                this.a.getQContext().getUiManager().setVisibility(LandscapeAboveControlModule.class, 0);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        LandscapeFeedItem landscapeFeedItem;
        LandscapeFeedItem landscapeFeedItem2;
        if (z) {
            if (LLJLLL().o.getValue() != null) {
                LLLFF().post(this.w);
                return;
            }
            return;
        }
        LandscapeFeedItem landscapeFeedItem3 = this.l;
        if (landscapeFeedItem3 != null && landscapeFeedItem3.getPausePlayOnFeed() && (landscapeFeedItem2 = this.l) != null) {
            landscapeFeedItem2.setPausePlayOnFeed(false);
        }
        LandscapeFeedItem landscapeFeedItem4 = this.l;
        if (landscapeFeedItem4 == null || !landscapeFeedItem4.isMuteOnFeed() || (landscapeFeedItem = this.l) == null) {
            return;
        }
        landscapeFeedItem.setMuteOnFeed(false);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIL(LandscapeFeedItem model) {
        C2337208z1 c2337208z1;
        NextLiveData<C2337008yz> nextLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        if (LLJLLL().o.getValue() == null) {
            C979103lS.LIZ(LLJLLL().o, getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 97));
        } else {
            LLLFF().post(this.v);
        }
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null && !landscapeFeedItem.isFakeLandscape() && (c2337208z1 = (C2337208z1) this.u.getValue()) != null && (nextLiveData = c2337208z1.a) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C2279708pk(new ALambdaS888S0100000_4(this, 343)));
        }
        LLJZIJLIL().I.observe(getQContext().lifecycleOwner(), new C2279708pk(new ALambdaS888S0100000_4(this, 341)));
        LLJZ().G.observe(getQContext().lifecycleOwner(), new AObserverS238S0100000_4(this, 53), true);
        LLJLLL().B.observe(getQContext().lifecycleOwner(), new C2279708pk(new ALambdaS888S0100000_4(this, 342)));
        LLJZ().C.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 106));
        LLJZ().f11116X.observe(getQContext().lifecycleOwner(), new AObjectS66S0200000_4(model, this, 11));
        LLJZIJLIL().V2.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 108));
    }
}
