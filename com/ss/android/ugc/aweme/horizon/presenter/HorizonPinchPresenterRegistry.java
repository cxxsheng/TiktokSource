package com.ss.android.ugc.aweme.horizon.presenter;

import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonPinchPresenterRegistry implements IHorizonPresenterRegistry {
    public static HorizonPinchPresenterRegistry LIZ() {
        return new HorizonPinchPresenterRegistry();
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final String getId() {
        return IHorizonPresenterRegistry.DefaultImpls.getId(this);
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final IHorizonViewPresenter createPresenter(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new HorizonPinchPresenter(params);
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final boolean isEnable(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZIZ().LJJJ != HorizonEnterFrom.SEARCH) {
            return true;
        }
        return false;
    }
}
