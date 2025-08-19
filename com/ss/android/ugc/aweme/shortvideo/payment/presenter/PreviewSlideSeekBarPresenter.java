package com.ss.android.ugc.aweme.shortvideo.payment.presenter;

import X.AnonymousClass0962;
import X.C1389190m94;
import X.C1399990mQU;
import X.C1400000mQV;
import X.C1400010mQW;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.shortvideo.payment.view.SliderDragSeekBar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PreviewSlideSeekBarPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;

    public final C1399990mQU LLJJL() {
        return (C1399990mQU) this.b.getValue();
    }

    public final C1389190m94 LLJL() {
        return (C1389190m94) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewSlideSeekBarPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 693));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 692));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        if (hasBind()) {
            return;
        }
        SliderDragSeekBar sliderDragSeekBar = (SliderDragSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4jg_res_0x7f0ac627);
        C1400010mQW c1400010mQW = new C1400010mQW();
        c1400010mQW.LIZ = (int) LLJL().f3302t;
        c1400010mQW.LIZIZ = (int) LLJL().x;
        c1400010mQW.LIZJ = (int) LLJL().y;
        sliderDragSeekBar.LIZ(c1400010mQW);
        C1400000mQV c1400000mQVLIZIZ = sliderDragSeekBar.LIZIZ(getQContext());
        if (c1400000mQVLIZIZ != null) {
            c1400000mQVLIZIZ.a.observe(getQContext().lifecycleOwner(), new AnonymousClass0962(new ALambdaS913S0100000_29(this, 526)));
            c1400000mQVLIZIZ.b.observe(getQContext().lifecycleOwner(), new AnonymousClass0962(new ALambdaS913S0100000_29(this, 527)));
            LLJJL().f.observe(getQContext().lifecycleOwner(), new AnonymousClass0962(new ALambdaS502S0200000_29(this, c1400000mQVLIZIZ, 77)));
        }
        LLJJL().g.observe(getQContext().lifecycleOwner(), new AnonymousClass0962(new ALambdaS502S0200000_29(this, sliderDragSeekBar, 78)));
        LLJJL().h.observe(getQContext().lifecycleOwner(), new AnonymousClass0962(new ALambdaS502S0200000_29(this, sliderDragSeekBar, 79)));
    }
}
