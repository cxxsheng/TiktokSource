package com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter;

import X.AbstractC870630Xys;
import X.C866090XrY;
import X.C866660XsT;
import X.C866680XsV;
import X.InterfaceC864550Xp4;
import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoEnterDetailPresenter<S> extends AbstractC870630Xys<S, C866660XsT> {
    public final Lazy d;
    public final AObjectS159S0100000_21 e;

    public final C866680XsV V() {
        return (C866680XsV) this.d.getValue();
    }

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<C866090XrY> qLiveData;
        super.onUnBind();
        C866680XsV c866680XsVV = V();
        if (c866680XsVV != null && (qLiveData = c866680XsVV.o) != null) {
            qLiveData.removeObserver(this.e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEnterDetailPresenter(InterfaceC864550Xp4<S, C866660XsT> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 352));
        this.e = new AObjectS159S0100000_21(this, 179);
    }

    @Override // X.AbstractC870630Xys
    public final void T(C866660XsT moduleModel) {
        QLiveData<C866090XrY> qLiveData;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C866680XsV c866680XsVV = V();
        if (c866680XsVV != null && (qLiveData = c866680XsVV.o) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.e);
        }
    }
}
