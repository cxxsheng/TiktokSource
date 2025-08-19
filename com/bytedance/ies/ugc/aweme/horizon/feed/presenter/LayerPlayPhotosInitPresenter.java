package com.bytedance.ies.ugc.aweme.horizon.feed.presenter;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LayerPlayPhotosInitPresenter extends CommonPhotosInitPresenter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayerPlayPhotosInitPresenter(View holderRootView) {
        super(holderRootView);
        Intrinsics.checkNotNullParameter(holderRootView, "holderRootView");
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter
    public final CommonHorizonConfig V(VideoItemParams videoItemParams) {
        CommonHorizonConfig commonHorizonConfigV = super.V(videoItemParams);
        commonHorizonConfigV.LIZ = true;
        commonHorizonConfigV.LIZLLL = false;
        commonHorizonConfigV.LJJIJIL = new ALambdaS917S0100000_33(this, 37);
        return commonHorizonConfigV;
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter
    public final void Y(CommonHorizonConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        super.Y(config);
        config.configProvider(AFLambdaS391S0000000_33.get$arr$(27));
    }
}
