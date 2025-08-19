package com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter;

import X.AbstractC870630Xys;
import X.C1184770gpM;
import X.C866660XsT;
import X.C866680XsV;
import X.InterfaceC864550Xp4;
import Y.AObjectS159S0100000_21;
import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoVisibilityPresenter<S> extends AbstractC870630Xys<S, C866660XsT> {
    public final Lazy d;
    public final AObjectS159S0100000_21 e;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1184770gpM<Boolean> c1184770gpM;
        super.onUnBind();
        C866680XsV c866680XsV = (C866680XsV) this.d.getValue();
        if (c866680XsV != null && (c1184770gpM = c866680XsV.s) != null) {
            c1184770gpM.removeObserver(this.e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoVisibilityPresenter(InterfaceC864550Xp4<S, C866660XsT> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 364));
        this.e = new AObjectS159S0100000_21(this, BuildConfig.VERSION_CODE);
    }

    @Override // X.AbstractC870630Xys
    public final void T(C866660XsT moduleModel) {
        C1184770gpM<Boolean> c1184770gpM;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C866680XsV c866680XsV = (C866680XsV) this.d.getValue();
        if (c866680XsV != null && (c1184770gpM = c866680XsV.s) != null) {
            c1184770gpM.observe(getQContext().lifecycleOwner(), this.e);
        }
    }
}
