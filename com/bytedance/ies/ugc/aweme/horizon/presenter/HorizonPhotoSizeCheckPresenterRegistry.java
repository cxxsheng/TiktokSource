package com.bytedance.ies.ugc.aweme.horizon.presenter;

import X.C1659880tBf;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonPhotoSizeCheckPresenterRegistry implements IHorizonPresenterRegistry {
    public static HorizonPhotoSizeCheckPresenterRegistry LIZ() {
        return new HorizonPhotoSizeCheckPresenterRegistry();
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final String getId() {
        return IHorizonPresenterRegistry.DefaultImpls.getId(this);
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final IHorizonViewPresenter createPresenter(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new C1659880tBf(params);
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final boolean isEnable(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZIZ().LJJJ == HorizonEnterFrom.FEED) {
            return true;
        }
        return false;
    }
}
