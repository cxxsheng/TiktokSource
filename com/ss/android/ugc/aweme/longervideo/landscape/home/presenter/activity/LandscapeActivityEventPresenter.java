package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C03JG;
import X.C979103lS;
import Y.AObjectS170S0100000_33;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public final class LandscapeActivityEventPresenter extends LandscapeActivityBasePresenter {
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void a0() {
        C979103lS.LIZ(U().p, getQContext().lifecycleOwner(), new AObjectS170S0100000_33(this, 248));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        U().i.observe(getQContext().lifecycleOwner(), new C03JG(AFLambdaS356S0000000_4.get$arr$(413)), true);
        U().D.observe(getQContext().lifecycleOwner(), new C03JG(new ALambdaS910S0100000_26(new Ref.LongRef(), 222)));
    }
}
