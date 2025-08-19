package com.bytedance.ies.ugc.aweme.horizon.presenter;

import X.C1660460tCb;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.ss.android.ugc.aweme.horizon.experiment.ImageBitrateSettings;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonMultiBitratePresenterRegistry implements IHorizonPresenterRegistry {
    public static HorizonMultiBitratePresenterRegistry LIZ() {
        return new HorizonMultiBitratePresenterRegistry();
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final String getId() {
        return IHorizonPresenterRegistry.DefaultImpls.getId(this);
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final IHorizonViewPresenter createPresenter(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new C1660460tCb(params);
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final boolean isEnable(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (ImageBitrateSettings.LIZ() != null) {
            return true;
        }
        return false;
    }
}
