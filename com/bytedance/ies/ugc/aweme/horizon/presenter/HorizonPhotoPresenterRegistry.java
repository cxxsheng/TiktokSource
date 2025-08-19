package com.bytedance.ies.ugc.aweme.horizon.presenter;

import X.C1661940tEz;
import android.view.View;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.aweme.horizon.presenter.HorizonGroupPresenter;
import com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonPhotoPresenterRegistry implements IHorizonPresenterRegistry {
    public static HorizonPhotoPresenterRegistry LIZ() {
        return new HorizonPhotoPresenterRegistry();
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
    public final IHorizonViewPresenter createPresenter(final CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HorizonGroupPresenter horizonGroupPresenter = new HorizonGroupPresenter(params);
        horizonGroupPresenter.LIZ(new HorizonPhotosMobPresenter(params));
        horizonGroupPresenter.LIZ(new HorizonMonitorPresenter(params));
        horizonGroupPresenter.LIZ(new BaseCommonHorizonPresenter(params) { // from class: X.0tAW
            @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
            public final void onBind(CommonHorizonModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
            public final void onUnbind() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                View rootView;
                super(params);
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.LIZIZ().LJJJ == HorizonEnterFrom.FLOW_DETAIL && (rootView = params.getRootView()) != null) {
                    rootView.setBackground(null);
                }
            }
        });
        horizonGroupPresenter.LIZ(new HorizonBeatPresenter(params));
        if (params.LIZIZ().LJJJ == HorizonEnterFrom.FEED) {
            horizonGroupPresenter.LIZ(new HorizonPhotoLayoutPresenter(params));
        }
        horizonGroupPresenter.LIZ(new HorizonVpOffscreenPageLimitPresenter(params));
        if (params.LIZIZ().LJJJIL) {
            horizonGroupPresenter.LIZ(new C1661940tEz(params));
        }
        return horizonGroupPresenter;
    }
}
