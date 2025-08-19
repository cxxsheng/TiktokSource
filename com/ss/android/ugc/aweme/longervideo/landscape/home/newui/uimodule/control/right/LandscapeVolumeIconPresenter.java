package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.right;

import X.C1105704Ea;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeVolumeIconPresenter extends LandscapeFragmentBasePresenter {
    public final Lazy u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeVolumeIconPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 392));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1105704Ea c1105704Ea = (C1105704Ea) getQuery().viewNullable();
        if (c1105704Ea != null) {
            c1105704Ea.setDownEventListener(new ALambdaS529S0200000_4(this, qModel, 76));
        }
    }
}
