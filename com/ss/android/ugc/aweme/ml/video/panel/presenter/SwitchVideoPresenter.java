package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.C0XIK;
import X.C850500XHx;
import X.C850510XHy;
import X.InterfaceC850420XHp;
import Y.AObserverS250S0100000_20;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes14.dex */
public final class SwitchVideoPresenter extends QFragmentPresenter {
    public final Lazy a;

    public final C850500XHx LLJJL() {
        return (C850500XHx) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchVideoPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 532));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        if (!hasBind() && (qModel instanceof EpisodePanelEnterParams)) {
            LLJJL().f.observe(getQContext().lifecycleOwner(), new AObserverS250S0100000_20(this, 32));
        }
    }

    public final void LLJL(C850510XHy c850510XHy) {
        InterfaceC850420XHp interfaceC850420XHpLIZ = C0XIK.LIZ(getQContext().activity());
        Aweme awemeSv = interfaceC850420XHpLIZ.sv(c850510XHy.LIZIZ);
        if (awemeSv != null) {
            LLJJL().b = awemeSv;
            LLJJL().g.postValue("click_selection");
        } else {
            LLJJL().d.postValue(0);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(getQContext().lifecycleOwner()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SwitchVideoPresenter$requestSeqAweme$1(c850510XHy, this, interfaceC850420XHpLIZ, null), 2, null);
        }
    }
}
