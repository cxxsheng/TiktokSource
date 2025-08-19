package com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter;

import X.AbstractC870630Xys;
import X.C866660XsT;
import X.InterfaceC864550Xp4;
import com.GlobalProxyLancet;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.widget.SearchSuperEllipseLinearLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoRoundCornerPresenter<S> extends AbstractC870630Xys<S, C866660XsT> {
    public final Lazy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoRoundCornerPresenter(InterfaceC864550Xp4<S, C866660XsT> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 363));
    }

    @Override // X.AbstractC870630Xys
    public final void T(C866660XsT c866660XsT) {
        C866660XsT moduleModel = c866660XsT;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        SearchSuperEllipseLinearLayout searchSuperEllipseLinearLayout = (SearchSuperEllipseLinearLayout) this.d.getValue();
        if (searchSuperEllipseLinearLayout != null) {
            searchSuperEllipseLinearLayout.LIZIZ(moduleModel.d, DuxUnitExtensionKt.LIZLLL(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getView().getContext(), moduleModel.e), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getView().getContext(), R.color.__res_0x7f0600f2));
        }
    }
}
