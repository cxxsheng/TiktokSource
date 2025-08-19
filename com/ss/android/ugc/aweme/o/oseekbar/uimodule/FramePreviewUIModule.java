package com.ss.android.ugc.aweme.o.oseekbar.uimodule;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FramePreviewUIModule extends BaseOSeekbarUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FramePreviewUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule
    public final QIPresenter LJIJ() {
        return new FramePreviewPresenter(this.a);
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule
    public final int LJIIZILJ() {
        this.a.getFramePreviewConfig();
        return R.layout.__res_0x7f0d2769;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FramePreviewUIModule(OSeekbarConfig config) {
        super(R.id.sq__res_0x7f0a7bb6, null, config);
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
