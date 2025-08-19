package com.ss.android.ugc.aweme.material.ui.videocutv2.component;

import X.AbstractC2239808jJ;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detailpage.base.components.content.BaseContentModule;

/* loaded from: classes22.dex */
public final class VideoCutDetailContentModule extends BaseContentModule {
    @Override // com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule
    public final int LJIJJLI() {
        return R.layout.__res_0x7f0d0b0b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VideoCutDetailContentModule";
    }

    public VideoCutDetailContentModule() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule
    public final AbstractC2239808jJ LJIJ() {
        return new VideoCutDetailContentPresenter();
    }
}
