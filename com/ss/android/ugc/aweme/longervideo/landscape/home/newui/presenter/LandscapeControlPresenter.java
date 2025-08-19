package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter;

import X.C2301108tC;
import X.C2302508tQ;
import X.C23529093s;
import X.RunnableC2302408tP;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class LandscapeControlPresenter extends LandscapeFragmentBasePresenter {
    public final RunnableC2302408tP u;
    public final Lazy v;
    public boolean w;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        TimonTransmit.android_view_View_removeCallbacks(getView(), this.u);
    }

    public final void LLLIL() {
        if (!this.w) {
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(getView(), this.u);
        this.w = false;
    }

    public final void LLLIILIL() {
        if (this.w || Intrinsics.areEqual(LLJLLL().a.getValue(), Boolean.TRUE)) {
            return;
        }
        C2302508tQ value = LLJZIJLIL().v1.getValue();
        if (value != null && value.LIZ == 2) {
            return;
        }
        this.w = true;
        TimonTransmit.android_view_View_postDelayed(getView(), this.u, 5000L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.08tP] */
    public LandscapeControlPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = new Runnable() { // from class: X.08tP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLJZIJLIL().v1.postValue(new C2302508tQ(false, 2, true, 14));
            }
        };
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 376));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        int i;
        if (!Intrinsics.areEqual(LLJLLL().a.getValue(), Boolean.TRUE) && z) {
            LLLIILIL();
            LandscapeActivityVM landscapeActivityVMLLJZ = LLJZ();
            C2302508tQ value = LLJZIJLIL().v1.getValue();
            if (value != null) {
                i = value.LIZ;
            } else {
                i = 0;
            }
            landscapeActivityVMLLJZ.f = i;
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        LLJLLL().D.observe(getQContext().lifecycleOwner(), new C2301108tC(new ALambdaS888S0100000_4(this, 376)));
        LLJZIJLIL().T.observe(getQContext().lifecycleOwner(), new C2301108tC(new ALambdaS888S0100000_4(this, 377)));
        LLJZIJLIL().v1.observe(getQContext().lifecycleOwner(), new C2301108tC(new ALambdaS888S0100000_4(this, 378)));
        LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C2301108tC(new ALambdaS888S0100000_4(this, 379)));
        LLJZ().V0.observe(getQContext().lifecycleOwner(), new C2301108tC(new ALambdaS888S0100000_4(this, 380)), false);
        LLJZIJLIL().I.observe(getQContext().lifecycleOwner(), new C2301108tC(new ALambdaS888S0100000_4(this, 381)));
        LLJZIJLIL().o.observe(getQContext().lifecycleOwner(), new C2301108tC(new ALambdaS888S0100000_4(this, 382)));
        C23529093s c23529093s = (C23529093s) this.v.getValue();
        if (c23529093s != null && (mutableLiveData = c23529093s.f1310t) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C2301108tC(new ALambdaS888S0100000_4(this, 383)));
        }
        LLJLLL().a.observe(getQContext().lifecycleOwner(), new C2301108tC(new ALambdaS888S0100000_4(this, 384)), false);
        LLJZIJLIL().V2.observe(getQContext().lifecycleOwner(), new C2301108tC(new ALambdaS888S0100000_4(this, 373)));
        LLJZ().V0.observe(getQContext().lifecycleOwner(), new C2301108tC(new ALambdaS888S0100000_4(this, 374)), true);
        LLJLLL().i.observe(getQContext().lifecycleOwner(), new C2301108tC(new ALambdaS888S0100000_4(this, 375)), false);
    }
}
