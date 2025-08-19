package com.bytedance.ies.ugc.aweme.horizon.presenter.slides;

import X.C1659130tAS;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.presenter.HorizonGroupPresenter;
import com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesGroupPresenterRegistry implements IHorizonPresenterRegistry {
    public static SlidesGroupPresenterRegistry LIZ() {
        return new SlidesGroupPresenterRegistry();
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final boolean isEnable(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final String getId() {
        return IHorizonPresenterRegistry.DefaultImpls.getId(this);
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final IHorizonViewPresenter createPresenter(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HorizonGroupPresenter horizonGroupPresenter = new HorizonGroupPresenter(params);
        horizonGroupPresenter.LIZ(new HorizonSlidesMobPresenter(params));
        if (params.LIZIZ().LJJJ != HorizonEnterFrom.SEARCH) {
            horizonGroupPresenter.LIZ(new C1659130tAS(params));
        }
        horizonGroupPresenter.LIZ(new HorizonSlidesPresenter(params));
        return horizonGroupPresenter;
    }
}
