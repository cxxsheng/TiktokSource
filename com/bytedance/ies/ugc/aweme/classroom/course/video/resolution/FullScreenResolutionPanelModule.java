package com.bytedance.ies.ugc.aweme.classroom.course.video.resolution;

import com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullscreenPanelModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes14.dex */
public final class FullScreenResolutionPanelModule extends BaseFullscreenPanelModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FullScreenResolutionPanelModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FullScreenResolutionPanelPresenter();
    }
}
